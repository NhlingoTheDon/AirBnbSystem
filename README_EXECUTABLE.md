# Airbnb System - Executable Creation Guide

This guide will help you create an executable version of the Airbnb System application.

## Quick Start

### Option 1: Simple Batch File (Recommended)
1. Double-click `AirbnbSystem.bat`
2. The application will compile and run automatically

### Option 2: VBScript (No Command Window)
1. Run `CreateExecutable.ps1` in PowerShell
2. Double-click `AirbnbSystem.vbs`
3. The application runs without showing a command window

### Option 3: JAR File
1. Double-click `CreateJAR.bat`
2. Double-click `RunJAR.bat`
3. The application runs from a JAR file

## Setup Instructions

### First Time Setup
1. Run `Setup.bat` to set up the application
2. This will create necessary directories and compile the application
3. Optionally create a desktop shortcut

### Requirements
- Java 11 or higher
- JavaFX libraries in the `lib` folder
- Windows operating system

## File Descriptions

### Launcher Files
- `AirbnbSystem.bat` - Main launcher with error checking
- `AirbnbSystem.vbs` - Silent launcher (no command window)
- `RunJAR.bat` - JAR file launcher

### Setup Files
- `Setup.bat` - Initial setup and compilation
- `CreateExecutable.ps1` - PowerShell setup script
- `CreateJAR.bat` - Creates JAR file version

### Application Files
- `AirbnbSystem.jar` - Executable JAR file (created by CreateJAR.bat)
- `manifest.mf` - JAR manifest file

## Troubleshooting

### Common Issues

1. **"Java is not recognized"**
   - Install Java from https://adoptium.net/
   - Add Java to your system PATH

2. **"JavaFX libraries not found"**
   - Ensure all JAR files are in the `lib` folder
   - Check that JavaFX JAR files are present

3. **"Compilation failed"**
   - Check that all source files are in `src/airbnbsystem/`
   - Ensure JavaFX is properly installed

4. **Application won't start**
   - Run `Setup.bat` first
   - Check that all dependencies are present

### Advanced Options

#### Creating a True .exe File
For a true Windows executable, you can use tools like:
- Launch4j (free)
- jpackage (Java 14+)
- Excelsior JET (commercial)

#### Using jpackage (Java 14+)
```bash
jpackage --input . --main-jar AirbnbSystem.jar --main-class airbnbsystem.AirbnbSystem --name "Airbnb System" --type exe
```

## File Structure
```
AirbnbSystem/
├── src/airbnbsystem/          # Source code
├── lib/                      # JavaFX libraries
├── build/classes/            # Compiled classes
├── txt Files/               # Data files
├── AirbnbSystem.bat         # Main launcher
├── AirbnbSystem.vbs         # Silent launcher
├── Setup.bat               # Setup script
├── CreateJAR.bat           # JAR creator
└── README_EXECUTABLE.md     # This file
```

## Support

If you encounter issues:
1. Check that Java is properly installed
2. Verify all JavaFX libraries are present
3. Run `Setup.bat` to recompile
4. Check the console output for error messages

The application is now ready to run as a standalone executable!
