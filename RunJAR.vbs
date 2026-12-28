Set objShell = CreateObject("WScript.Shell")
objShell.CurrentDirectory = CreateObject("Scripting.FileSystemObject").GetParentFolderName(WScript.ScriptFullName)
objShell.Run "java --module-path lib --add-modules javafx.controls,javafx.fxml -jar AirbnbSystem.jar", 1, False
