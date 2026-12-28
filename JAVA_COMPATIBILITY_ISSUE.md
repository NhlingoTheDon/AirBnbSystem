# Java Compatibility Issue - Airbnb System

## Problem
The Airbnb System application fails to launch with the error:
```
Graphics Device initialization failed for : d3d, sw
Error initializing QuantumRenderer: no suitable pipeline found
```

## Root Cause
You have **Java 25** installed, which is incompatible with the JavaFX libraries in this project. Java 25 introduced breaking changes that prevent JavaFX from initializing properly.

## Solutions

### Option 1: Install Compatible Java Version (RECOMMENDED)
1. Download Java 17 or Java 21 from [Adoptium](https://adoptium.net/)
2. Install it alongside Java 25
3. Update your system PATH to point to the compatible Java version
4. Run `AirbnbSystem.bat`

### Option 2: Use the Compatibility Fix Tool
1. Run `AirbnbSystem_Java25_Fix.bat`
2. Follow the on-screen instructions

### Option 3: Manual Java Version Management
If you have multiple Java versions installed:
1. Check your current Java version: `java -version`
2. Update your PATH environment variable to point to Java 17 or 21
3. Restart your command prompt/terminal
4. Run `AirbnbSystem.bat`

## Compatible Java Versions
- ✅ Java 17 (LTS)
- ✅ Java 21 (LTS)
- ❌ Java 25 (Too new, incompatible)

## Technical Details
The error occurs because:
- Java 25 has stricter module access controls
- JavaFX graphics pipeline initialization fails
- The QuantumRenderer cannot find a suitable rendering pipeline

## Files Modified
- `AirbnbSystem.bat` - Updated with Java version detection and better error messages
- `AirbnbSystem_Java25_Fix.bat` - New compatibility fix tool
- `JAVA_COMPATIBILITY_ISSUE.md` - This documentation file

## Need Help?
If you continue to have issues:
1. Ensure you have a compatible Java version installed
2. Check that your PATH environment variable points to the correct Java installation
3. Try running the application from a fresh command prompt
