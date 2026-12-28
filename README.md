# Ethiopian Calendar

A desktop Ethiopian calendar with Ethiopian/Gregorian date conversion, Christian and Islamic holidays, and a task list.
<img width="816" height="609" alt="image" src="https://github.com/user-attachments/assets/2b33a9bd-9420-4ae6-b588-c673bd2cecb1" />

## Features

- Browse Ethiopian calendar months and years.
- Convert dates between the Ethiopian and Gregorian calendars.
- View Ethiopian holidays and fasts; Islamic observance dates are approximate.
- Add, edit, delete, and export tasks as UTF-8 CSV. Tasks are kept for the current application session.
- Choose Amharic, English, Afaan Oromoo, Tigrigna, or Soomaali, and select a color theme.

## Requirements

- JDK 17 or newer to package the application.
- Apache Ant 1.8 or newer to build with the command-line instructions below.
- Windows to build the Windows installer, or Linux to build a Linux package.

The generated installers include a Java runtime, so end users do not need to install Java separately.

## Download

After the GitHub release workflow completes, download the latest packages:

- [Windows installer (.exe)](https://github.com/solomonts-git/ethiopian-calender/releases/latest/download/EthiopianCalendar-1.0.1.exe)
- [Java application (.jar)](https://github.com/solomonts-git/ethiopian-calender/releases/latest/download/EthiopianCalendar-1.0.1.jar) — requires Java 17 or newer.
- [Ubuntu/Debian package (.deb)](https://github.com/solomonts-git/ethiopian-calender/releases/latest/download/EthiopianCalendar-1.0.1.deb)
- [All release files and notes](https://github.com/solomonts-git/ethiopian-calender/releases/latest)

The release workflow builds and publishes these assets when a matching `v1.0.1` release tag is pushed. The direct links work after that workflow completes successfully.

## Build and run from source

1. Clone this repository and open a terminal in the project directory:

   ```shell
   git clone https://github.com/solomonts-git/ethiopian-calender.git
   cd ethiopian-calender
   ```

2. Build with Apache Ant:

   ```shell
   ant clean jar
   ```

3. Run the application:

   ```shell
   java -jar dist/EthiopianCalendar.jar
   ```

Alternatively, open the project in Apache NetBeans and use **Run Project**.

## Build an installer

### Windows

In PowerShell, from the project directory, run:

```powershell
.\scripts\build-windows-installer.ps1
```

The script requires a JDK with `jpackage`. If the portable WiX 3.14 tools are not already staged under `build\tools`, it downloads and extracts them there. The installer is written to `dist\installers\windows`.

### Linux

On the target Linux distribution, install a JDK 17+ and the packaging tools for your package type, then run:

```bash
bash scripts/build-linux-installer.sh deb
```

Use `rpm` for an RPM package or `app-image` for an unpackaged application image. Debian packages require `dpkg-deb` and `fakeroot`; RPM packages require `rpmbuild`. The output is written to `dist/installers/linux`. Build Linux packages on Linux.

See [INSTALLERS.md](INSTALLERS.md) for additional packaging details.

## Using the application

- **Calendar:** Use the month and year arrows to navigate. In English, Ethiopian month names show their Gregorian month equivalent (Pagume remains unchanged). Monthly holidays appear next to the calendar.
- **Date converter:** Select a conversion direction, choose or enter the date, and select **Convert**.
- **Holidays and fasts:** View the current Ethiopian year or enter another year. Islamic dates are estimates.
- **Tasks:** Select **Add task** to enter a task name, details, start and end dates, end time, and status. Select a task to edit or delete it; double-click a task to edit. Use **Export tasks** to save a CSV, optionally filtered by date.
- **Language and theme:** Open the gear menu and choose a language or color scheme. The language choice is saved for future launches.

## Configuration

Language is selected from the gear menu and saved in the current user's Java Preferences. The color theme can also be selected there, but currently applies only for the current application run. No configuration file or environment variables are required.

To configure the project for local development, use JDK 17+ and Apache Ant or open the included NetBeans project. The application source is under `src/ethiopiancalendar3`.
