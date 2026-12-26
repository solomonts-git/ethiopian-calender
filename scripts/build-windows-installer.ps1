$ErrorActionPreference = 'Stop'

$root = Split-Path -Parent $PSScriptRoot
Set-Location $root

$jpackageCommand = Get-Command jpackage -ErrorAction Stop
$jdkBin = Split-Path $jpackageCommand.Source
$javac = Join-Path $jdkBin 'javac.exe'
$jar = Join-Path $jdkBin 'jar.exe'
$jpackage = Join-Path $jdkBin 'jpackage.exe'
foreach ($tool in @($javac, $jar, $jpackage)) {
    if (-not (Test-Path $tool)) {
        throw "Required JDK tool not found: $tool"
    }
}

$classDir = Join-Path $root 'build\classes'
$imageDir = Join-Path $classDir 'ethiopiancalendar3\images'
$inputDir = Join-Path $root 'build\jpackage-input'
$outputDir = Join-Path $root 'dist\installers\windows'
$wixRoot = Join-Path $root 'build\tools\wix314'
$wixArchive = Join-Path $root 'build\tools\wix314-binaries.zip'
if (Test-Path $classDir) {
    Remove-Item $classDir -Recurse -Force
}
New-Item -ItemType Directory -Force -Path $classDir, $imageDir, $inputDir, $outputDir, (Split-Path $wixRoot) | Out-Null

$sources = Get-ChildItem (Join-Path $root 'src\ethiopiancalendar3') -Filter '*.java' |
    ForEach-Object { $_.FullName }
& $javac --release 8 -encoding UTF-8 -d $classDir $sources
if ($LASTEXITCODE -ne 0) { throw 'Java compilation failed.' }

Copy-Item (Join-Path $root 'src\ethiopiancalendar3\images\*') `
    $imageDir -Recurse -Force
$photoNames = @('Afar.jpg', 'abay.jpg', 'addis.jpg', 'aksum.jpg', 'lalibela.jpg', 'nightaddis.jpg', 'tana.jpg')
foreach ($photoName in $photoNames) {
    Copy-Item (Join-Path (Join-Path $root 'images') $photoName) $imageDir -Force
}
& $jar --create --file (Join-Path $inputDir 'EthiopianCalendar.jar') `
    --main-class 'ethiopiancalendar3.EthiopianCalendar' -C $classDir .
if ($LASTEXITCODE -ne 0) { throw 'Application JAR creation failed.' }

if (-not (Test-Path (Join-Path $wixRoot 'candle.exe'))) {
    if (-not (Test-Path $wixArchive)) {
        Invoke-WebRequest `
            -Uri 'https://github.com/wixtoolset/wix3/releases/download/wix3141rtm/wix314-binaries.zip' `
            -OutFile $wixArchive
    }
    Expand-Archive -LiteralPath $wixArchive -DestinationPath $wixRoot -Force
}
if (-not (Test-Path (Join-Path $wixRoot 'candle.exe'))) {
    throw 'WiX candle.exe was not found in the portable WiX archive.'
}
$env:PATH = "$wixRoot;$env:PATH"

& $jpackage --type exe --input $inputDir --name 'EthiopianCalendar' `
    --main-jar 'EthiopianCalendar.jar' --main-class 'ethiopiancalendar3.EthiopianCalendar' `
    --dest $outputDir --app-version '1.0.1' --vendor 'Nabiyot Software' `
    --description 'Ethiopian Calendar' --icon (Join-Path $root 'EthioCalendar.ico') `
    --license-file (Join-Path $root 'license.txt') --win-menu --win-shortcut --win-per-user-install
if ($LASTEXITCODE -ne 0) { throw 'Windows EXE packaging failed.' }

Write-Output "Windows installer created in $outputDir"