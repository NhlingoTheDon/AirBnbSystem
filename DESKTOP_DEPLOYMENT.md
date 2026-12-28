# Airbnb System - Desktop Deployment Guide

This guide will help you create a standalone desktop application that can be run independently of any IDE.

## Quick Setup

### Step 1: Create Desktop Shortcut
1. **Double-click `CreateDesktopShortcut.bat`**
2. This will create desktop shortcuts for you
3. **Double-click "Airbnb System" on your desktop**

### Step 2: Manual Setup (Alternative)
If the automatic setup doesn't work:

1. **Copy `AirbnbSystem_Desktop.vbs` to your desktop**
2. **Double-click it to run**

## Files for Desktop Deployment

### Main Executables
- **`AirbnbSystem_Desktop.vbs`** - **RECOMMENDED** (VBScript version)
- **`AirbnbSystem_Desktop.bat`** - Alternative (Batch file version)

### Setup Tools
- **`CreateDesktopShortcut.bat`** - Creates desktop shortcuts automatically

## How to Use

### Option 1: Desktop Shortcut (Easiest)
1. Run `CreateDesktopShortcut.bat`
2. Double-click "Airbnb System" on your desktop
3. The application will start automatically

### Option 2: Direct File Execution
1. Copy `AirbnbSystem_Desktop.vbs` to your desktop
2. Double-click the file
3. The application will start automatically

### Option 3: Batch File
1. Copy `AirbnbSystem_Desktop.bat` to your desktop
2. Double-click the file
3. The application will start automatically

## Requirements

### System Requirements
- **Windows 10/11** (recommended)
- **Java 11 or higher** - Download from [Adoptium](https://adoptium.net/)
- **JavaFX libraries** in the `lib` folder

### File Structure
Your AirbnbSystem folder should contain:
```
AirbnbSystem/
├── src/airbnbsystem/          # Source code
├── lib/                      # JavaFX libraries
│   ├── javafx.controls.jar
│   ├── javafx.fxml.jar
│   ├── javafx.graphics.jar
│   └── javafx.base.jar
├── build/classes/            # Compiled classes (auto-created)
├── txt Files/               # Data files (auto-created)
├── images/                  # Image files (auto-created)
├── AirbnbSystem_Desktop.vbs # Main launcher
├── AirbnbSystem_Desktop.bat # Alternative launcher
└── CreateDesktopShortcut.bat # Setup tool
```

## Troubleshooting

### Common Issues

#### 1. "Java not found"
**Solution:**
- Install Java from [Adoptium](https://adoptium.net/)
- Restart your computer after installation
- Verify with: `java -version` in command prompt

#### 2. "JavaFX libraries missing"
**Solution:**
- Download JavaFX from [OpenJFX](https://openjfx.io/)
- Extract JAR files to the `lib` folder
- Ensure these files exist:
  - `javafx.controls.jar`
  - `javafx.fxml.jar`
  - `javafx.graphics.jar`
  - `javafx.base.jar`

#### 3. "Source files not found"
**Solution:**
- Ensure the launcher is in the same folder as your source code
- Check that `src/airbnbsystem/` folder exists
- Verify `AirbnbSystem.java` is present

#### 4. "Compilation failed"
**Solution:**
- Check Java version compatibility
- Verify JavaFX libraries are correct
- Check for source code errors

### Advanced Solutions

#### For JavaFX Issues:
1. Download JavaFX SDK from [OpenJFX](https://openjfx.io/)
2. Extract to a folder (e.g., `C:\javafx-sdk-17`)
3. Copy JAR files from `lib` folder to your project's `lib` folder

#### For Path Issues:
1. Add Java to your system PATH
2. Restart your computer
3. Test with `java -version` in command prompt

## Features

### Automatic Setup
- ✅ Checks Java installation
- ✅ Verifies JavaFX libraries
- ✅ Creates necessary directories
- ✅ Compiles application automatically
- ✅ Launches with proper configuration

### Error Handling
- ✅ Clear error messages
- ✅ Step-by-step diagnostics
- ✅ Helpful troubleshooting tips
- ✅ Graceful failure handling

### User Experience
- ✅ Professional welcome screen
- ✅ Progress indicators
- ✅ Status messages
- ✅ Easy-to-understand interface

## Distribution

### For End Users
1. **Package the entire AirbnbSystem folder**
2. **Include the desktop launchers**
3. **Provide installation instructions**
4. **Include Java installation guide**

### For Developers
1. **Use `AirbnbSystem_Desktop.vbs` for distribution**
2. **Include all dependencies in the package**
3. **Test on target systems**
4. **Provide setup documentation**

## Security Notes

- VBScript files may trigger Windows security warnings
- Allow execution when prompted
- Consider using batch files if security is a concern
- Always verify file sources before running

## Support

If you encounter issues:
1. **Check the console output for error messages**
2. **Verify all requirements are met**
3. **Try the alternative launcher**
4. **Check system compatibility**

## Success Indicators

When everything is working correctly, you should see:
- ✅ Java installation confirmed
- ✅ JavaFX libraries found
- ✅ Compilation successful
- ✅ Application launches with GUI
- ✅ No error messages

Your Airbnb System is now ready for desktop deployment! 🚀
