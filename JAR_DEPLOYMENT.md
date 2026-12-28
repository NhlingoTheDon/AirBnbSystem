# JAR Deployment Guide

## 🎉 Your JAR File is Ready!

Your Airbnb System has been successfully packaged into a JAR file that you can double-click to run!

## 📁 Files Created

- **`AirbnbSystem.jar`** - The main executable JAR file (239KB)
- **`RunJAR.bat`** - Batch launcher with JavaFX modules
- **`RunJAR.vbs`** - VBScript launcher (recommended for desktop)
- **`RunJAR-Simple.bat`** - Simple batch launcher

## 🚀 How to Run

### Option 1: Double-click the JAR (Recommended)
1. Simply double-click `AirbnbSystem.jar`
2. If Java is properly installed, it should launch automatically

### Option 2: Use the VBScript Launcher (Best for Desktop)
1. Double-click `RunJAR.vbs`
2. This runs silently without showing command windows

### Option 3: Use the Batch Launcher
1. Double-click `RunJAR.bat`
2. This shows a command window while running

### Option 4: Command Line
```bash
java -jar AirbnbSystem.jar
```

## 📋 Requirements

- **Java 25** (which you have installed ✅)
- The `lib` folder must be in the same directory as the JAR file
- All FXML and CSS files are included in the JAR

## 🔧 Troubleshooting

### If the JAR doesn't run when double-clicked:

1. **Check Java Association:**
   - Right-click `AirbnbSystem.jar`
   - Select "Open with" → "Java Platform SE Binary"

2. **Use the VBScript Launcher:**
   - Double-click `RunJAR.vbs` instead
   - This bypasses file association issues

3. **Use the Batch Launcher:**
   - Double-click `RunJAR.bat`
   - This will show any error messages

### If you get "Java not found" errors:

1. Make sure Java 25 is installed
2. Try running: `java -version` in command prompt
3. If that works, use the batch launcher

### If you get JavaFX errors:

1. Use `RunJAR.bat` (includes JavaFX modules)
2. Make sure the `lib` folder is present

## 📦 Distribution

To share your application:

1. **Copy these files to a new folder:**
   - `AirbnbSystem.jar`
   - `lib` folder (entire folder)
   - `RunJAR.vbs` (optional, for easy launching)

2. **Share the folder** with others
3. **They just need Java installed** to run it

## 🎯 Quick Start

1. **Double-click `AirbnbSystem.jar`** - This should work with Java 25!
2. If that doesn't work, try **`RunJAR.vbs`**
3. If you see errors, try **`RunJAR.bat`** to see what's wrong

## ✅ Success Indicators

- The application window opens
- You see the welcome page with the Airbnb logo
- You can navigate between User and Admin login

---

**Your JAR file is ready to use!** 🎉

The JAR includes all your FXML files, CSS styles, and images, so it's completely self-contained (except for the JavaFX libraries in the `lib` folder).
