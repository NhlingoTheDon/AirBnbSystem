' Airbnb System - VBScript Launcher
' This version uses VBScript for better double-click compatibility

Set objShell = CreateObject("WScript.Shell")
Set objFSO = CreateObject("Scripting.FileSystemObject")

' Get the directory where the script is located
strScriptPath = objFSO.GetParentFolderName(WScript.ScriptFullName)

' Change to the application directory
objShell.CurrentDirectory = strScriptPath

' Show a message
MsgBox "Starting Airbnb System..." & vbCrLf & vbCrLf & "Please wait while the application loads.", vbInformation, "Airbnb System"

' Check if Java is available
On Error Resume Next
objShell.Run "java -version", 0, True
If Err.Number <> 0 Then
    MsgBox "ERROR: Java is not installed or not in PATH!" & vbCrLf & vbCrLf & "Please install Java 11 or higher from:" & vbCrLf & "https://adoptium.net/" & vbCrLf & vbCrLf & "After installation, restart your computer and try again.", vbCritical, "Java Not Found"
    WScript.Quit
End If
On Error GoTo 0

' Check if source files exist
If Not objFSO.FileExists("src\airbnbsystem\AirbnbSystem.java") Then
    MsgBox "ERROR: Cannot find source files!" & vbCrLf & vbCrLf & "Please ensure you're running this from the AirbnbSystem directory.", vbCritical, "Source Files Not Found"
    WScript.Quit
End If

' Check if JavaFX libraries exist
If Not objFSO.FileExists("lib\javafx.controls.jar") Then
    MsgBox "ERROR: JavaFX libraries not found!" & vbCrLf & vbCrLf & "Please ensure all JAR files are in the lib folder.", vbCritical, "JavaFX Libraries Not Found"
    WScript.Quit
End If

' Create directories if they don't exist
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
    MsgBox "ERROR: Compilation failed!" & vbCrLf & vbCrLf & "Please check the console output for errors.", vbCritical, "Compilation Failed"
    WScript.Quit
End If

' Run the application
strCommand = "java -cp ""lib/*;build/classes"" --module-path lib --add-modules javafx.controls,javafx.fxml airbnbsystem.AirbnbSystem"
objShell.Run strCommand, 1, False

' Show completion message
MsgBox "Airbnb System has been launched!" & vbCrLf & vbCrLf & "If the application doesn't appear, check the console window for any error messages.", vbInformation, "Launch Complete"
