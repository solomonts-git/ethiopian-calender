# Platform Installers

The application packages a Java runtime, so end users do not need Java installed separately.

## Windows

Run PowerShell from the project directory:

```powershell
.\scripts\build-windows-installer.ps1
```

The script compiles the application, stages all image resources, and creates a per-user EXE installer with Start menu and desktop shortcuts under `dist/installers/windows`. It downloads the portable WiX 3.14 build tools into `build/tools` if they are not already present; it does not install WiX system-wide.

## Linux

Run the script on the target Linux distribution with JDK 17+ and its native packaging tools installed:

```bash
bash scripts/build-linux-installer.sh deb
```

Use `rpm` instead of `deb` on RPM-based distributions. The script creates the native package under `dist/installers/linux`. Linux packages must be built on Linux; this Windows workspace cannot produce a native Linux installer.