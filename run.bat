@echo off
echo Starting Airbnb System...
java -cp "lib/*;build/classes" --module-path lib --add-modules javafx.controls,javafx.fxml airbnbsystem.AirbnbSystem
pause
