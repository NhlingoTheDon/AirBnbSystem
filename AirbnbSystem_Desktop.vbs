' Airbnb System - Desktop VBScript Launcher
' This file can be placed anywhere and will work independently

Set objShell = CreateObject("WScript.Shell")
Set objFSO = CreateObject("Scripting.FileSystemObject")

' Get the directory where this script is located
strScriptPath = objFSO.GetParentFolderName(WScript.ScriptFullName)

' Change to the application directory
objShell.CurrentDirectory = strScriptPath

' Show welcome message
MsgBox "Welcome to Airbnb System!" & vbCrLf & vbCrLf & "Starting application..." & vbCrLf & "Please wait while the system initializes.", vbInformation, "Airbnb System"

' Check if we're in the right directory
If Not objFSO.FileExists("src\airbnbsystem\AirbnbSystem.java") Then
    MsgBox "ERROR: Cannot find Airbnb System files!" & vbCrLf & vbCrLf & "This launcher must be placed in the AirbnbSystem directory." & vbCrLf & vbCrLf & "Expected structure:" & vbCrLf & "AirbnbSystem/" & vbCrLf & "├── src/airbnbsystem/" & vbCrLf & "├── lib/" & vbCrLf & "├── build/" & vbCrLf & "└── AirbnbSystem_Desktop.vbs", vbCritical, "File Not Found"
    WScript.Quit
End If

' Check Java installation
On Error Resume Next
objShell.Run "java -version", 0, True
If Err.Number <> 0 Then
    MsgBox "ERROR: Java is not installed or not in PATH!" & vbCrLf & vbCrLf & "Please install Java 11 or higher from:" & vbCrLf & "https://adoptium.net/" & vbCrLf & vbCrLf & "After installation, restart your computer and try again.", vbCritical, "Java Not Found"
    WScript.Quit
End If
On Error GoTo 0

' Check JavaFX libraries
If Not objFSO.FileExists("lib\javafx.controls.jar") Then
    MsgBox "ERROR: JavaFX libraries not found!" & vbCrLf & vbCrLf & "Please ensure all JavaFX JAR files are in the lib folder:" & vbCrLf & "- javafx.controls.jar" & vbCrLf & "- javafx.fxml.jar" & vbCrLf & "- javafx.graphics.jar" & vbCrLf & "- javafx.base.jar" & vbCrLf & vbCrLf & "Download JavaFX from: https://openjfx.io/", vbCritical, "JavaFX Libraries Missing"
    WScript.Quit
End If

' Create necessary directories
If Not objFSO.FolderExists("build\classes") Then
    objFSO.CreateFolder "build\classes"
End If
If Not objFSO.FolderExists("txt Files") Then
    objFSO.CreateFolder "txt Files"
End If
If Not objFSO.FolderExists("images") Then
    objFSO.CreateFolder "images"
End If

' Compile the application
strCommand = "javac -cp ""lib/*"" -d build/classes src/airbnbsystem/*.java"
intReturn = objShell.Run(strCommand, 1, True)

If intReturn <> 0 Then
    MsgBox "ERROR: Compilation failed!" & vbCrLf & vbCrLf & "Please check the console output for errors." & vbCrLf & vbCrLf & "Common issues:" & vbCrLf & "- Missing JavaFX libraries" & vbCrLf & "- Java version incompatibility" & vbCrLf & "- Source code errors", vbCritical, "Compilation Failed"
    WScript.Quit
End If

' Run the application
strCommand = "java -cp ""lib/*;build/classes"" --module-path lib --add-modules javafx.controls,javafx.fxml airbnbsystem.AirbnbSystem"
objShell.Run strCommand, 1, False

' Show completion message
MsgBox "Airbnb System has been launched!" & vbCrLf & vbCrLf & "If the application doesn't appear, check for any error messages in the console window.", vbInformation, "Launch Complete"
