@echo off
setlocal

set JAVA_HOME=P:\Softwares\JDK 21
set JAVA=%JAVA_HOME%\bin\java.exe
set BASE_DIR=%~dp0
set TARGET=%BASE_DIR%target\classes

set REPO=%USERPROFILE%\.m2\repository

set MODULE_PATH=%REPO%\org\openjfx\javafx-controls\17.0.2\javafx-controls-17.0.2.jar;%REPO%\org\openjfx\javafx-base\17.0.2\javafx-base-17.0.2.jar;%REPO%\org\openjfx\javafx-graphics\17.0.2\javafx-graphics-17.0.2.jar;%REPO%\org\openjfx\javafx-fxml\17.0.2\javafx-fxml-17.0.2.jar;%REPO%\org\openjfx\javafx-controls\17.0.2\javafx-controls-17.0.2-win.jar;%REPO%\org\openjfx\javafx-base\17.0.2\javafx-base-17.0.2-win.jar;%REPO%\org\openjfx\javafx-graphics\17.0.2\javafx-graphics-17.0.2-win.jar;%REPO%\org\openjfx\javafx-fxml\17.0.2\javafx-fxml-17.0.2-win.jar

set CLASSPATH=%TARGET%;%REPO%\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar

echo Starting Bus Reservation System...
"%JAVA%" --module-path "%MODULE_PATH%" --add-modules javafx.controls,javafx.fxml --enable-native-access=javafx.graphics -cp "%CLASSPATH%" com.busreservation.Main

pause
