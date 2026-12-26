#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
PACKAGE_TYPE="${1:-deb}"
JAVA_BIN="$(command -v jpackage || true)"

if [[ -z "$JAVA_BIN" ]]; then
    echo "jpackage is required; install a JDK 17 or newer." >&2
    exit 1
fi
JDK_BIN="$(cd "$(dirname "$JAVA_BIN")" && pwd)"
JAVAC="$JDK_BIN/javac"
JAR="$JDK_BIN/jar"
JPACKAGE="$JDK_BIN/jpackage"
for tool in "$JAVAC" "$JAR" "$JPACKAGE"; do
    if [[ ! -x "$tool" ]]; then
        echo "Required JDK tool not found: $tool" >&2
        exit 1
    fi
done

case "$PACKAGE_TYPE" in
    deb)
        command -v dpkg-deb >/dev/null || { echo "Install dpkg-deb to build a .deb." >&2; exit 1; }
        command -v fakeroot >/dev/null || { echo "Install fakeroot to build a .deb." >&2; exit 1; }
        ;;
    rpm)
        command -v rpmbuild >/dev/null || { echo "Install rpmbuild to build an .rpm." >&2; exit 1; }
        ;;
    app-image)
        ;;
    *)
        echo "Usage: $0 [deb|rpm|app-image]" >&2
        exit 2
        ;;
esac

CLASS_DIR="$ROOT_DIR/build/classes"
INPUT_DIR="$ROOT_DIR/build/jpackage-input"
OUTPUT_DIR="$ROOT_DIR/dist/installers/linux"
IMAGE_DIR="$CLASS_DIR/ethiopiancalendar3/images"
rm -rf "$CLASS_DIR"
mkdir -p "$CLASS_DIR" "$IMAGE_DIR" "$INPUT_DIR" "$OUTPUT_DIR"

mapfile -t SOURCES < <(find "$ROOT_DIR/src/ethiopiancalendar3" -maxdepth 1 -name '*.java' -print)
"$JAVAC" --release 8 -encoding UTF-8 -d "$CLASS_DIR" "${SOURCES[@]}"
cp -R "$ROOT_DIR/src/ethiopiancalendar3/images/." "$IMAGE_DIR/"
for photo in Afar.jpg abay.jpg addis.jpg aksum.jpg lalibela.jpg nightaddis.jpg tana.jpg; do
    cp "$ROOT_DIR/images/$photo" "$IMAGE_DIR/"
done
"$JAR" --create --file "$INPUT_DIR/EthiopianCalendar.jar" \
    --main-class ethiopiancalendar3.EthiopianCalendar -C "$CLASS_DIR" .

"$JPACKAGE" --type "$PACKAGE_TYPE" --input "$INPUT_DIR" \
    --name EthiopianCalendar --main-jar EthiopianCalendar.jar \
    --main-class ethiopiancalendar3.EthiopianCalendar --dest "$OUTPUT_DIR" \
    --app-version 1.0.1 --vendor 'Nabiyot Software' \
    --description 'Ethiopian Calendar' \
    --icon "$ROOT_DIR/src/ethiopiancalendar3/images/EthioCalendar.png" \
    --license-file "$ROOT_DIR/license.txt" --linux-shortcut \
    --linux-package-name ethiopiancalendar --linux-app-category Office

echo "Linux $PACKAGE_TYPE package created in $OUTPUT_DIR"