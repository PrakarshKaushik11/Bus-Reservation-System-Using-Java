@echo off
setlocal
set "BASE_DIR=%~dp0"
set "TARGET=%BASE_DIR%target\classes"
set "REPO=%USERPROFILE%\.m2\repository"
set "JAVAFX=%REPO%\org\openjfx"
set "MYSQL_JAR=%REPO%\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar"

cd /d "%BASE_DIR%"

where mvn >nul 2>nul
if not errorlevel 1 goto run_with_maven

echo Maven was not found. Trying to build with cached dependencies...
where javac >nul 2>nul
if errorlevel 1 goto missing_jdk
where java >nul 2>nul
if errorlevel 1 goto missing_jdk

if not exist "%MYSQL_JAR%" goto missing_dependencies
if not exist "%JAVAFX%\javafx-controls\17.0.2\javafx-controls-17.0.2-win.jar" goto missing_dependencies
if not exist "%JAVAFX%\javafx-base\17.0.2\javafx-base-17.0.2-win.jar" goto missing_dependencies
if not exist "%JAVAFX%\javafx-graphics\17.0.2\javafx-graphics-17.0.2-win.jar" goto missing_dependencies
if not exist "%JAVAFX%\javafx-fxml\17.0.2\javafx-fxml-17.0.2-win.jar" goto missing_dependencies

if not exist "%TARGET%" mkdir "%TARGET%"
set "SOURCES=%TARGET%\sources.txt"
type nul > "%SOURCES%"
for /r "%BASE_DIR%src\main\java" %%F in (*.java) do call :append_source "%%~fF"

set "MODULE_PATH=%JAVAFX%\javafx-controls\17.0.2\javafx-controls-17.0.2.jar;%JAVAFX%\javafx-base\17.0.2\javafx-base-17.0.2.jar;%JAVAFX%\javafx-graphics\17.0.2\javafx-graphics-17.0.2.jar;%JAVAFX%\javafx-fxml\17.0.2\javafx-fxml-17.0.2.jar;%JAVAFX%\javafx-controls\17.0.2\javafx-controls-17.0.2-win.jar;%JAVAFX%\javafx-base\17.0.2\javafx-base-17.0.2-win.jar;%JAVAFX%\javafx-graphics\17.0.2\javafx-graphics-17.0.2-win.jar;%JAVAFX%\javafx-fxml\17.0.2\javafx-fxml-17.0.2-win.jar"

javac --release 17 --module-path "%MODULE_PATH%" --add-modules javafx.controls,javafx.fxml -cp "%MYSQL_JAR%" -d "%TARGET%" @"%SOURCES%"
if errorlevel 1 goto build_failed

xcopy "%BASE_DIR%src\main\resources\*" "%TARGET%\" /E /I /Y >nul
if errorlevel 1 goto build_failed

echo Starting Bus Reservation System...
java --module-path "%MODULE_PATH%" --add-modules javafx.controls,javafx.fxml --enable-native-access=javafx.graphics -cp "%TARGET%;%MYSQL_JAR%" com.busreservation.Main
if errorlevel 1 goto run_failed
goto done

:run_with_maven
echo Starting Bus Reservation System with Maven...
call mvn javafx:run
if errorlevel 1 goto run_failed
goto done

:missing_jdk
echo A JDK with javac and java is required. Install Java 17 or later and try again.
goto failed

:missing_dependencies
echo Required JavaFX or MySQL jars are not cached locally.
echo Install Maven and run "mvn javafx:run" to download dependencies, then retry.
goto failed

:build_failed
echo Compilation or resource copy failed.
goto failed

:run_failed
echo Application failed to start. Check the error above and database settings in README.md.
goto failed

:append_source
set "SOURCE=%~1"
set "SOURCE=%SOURCE:\=/%"
>>"%SOURCES%" echo "%SOURCE%"
exit /b

:failed
pause
exit /b 1

:done
pause
