@echo off
REM This script allows you to specify JavaFX path and run the application
REM Usage: run_with_javafx.bat [javafx_path]
REM Example: run_with_javafx.bat "C:\javafx-sdk-21\lib"

if "%1"=="" (
    echo Usage: run_with_javafx.bat "path_to_javafx_lib"
    echo Example: run_with_javafx.bat "C:\javafx-sdk-21\lib"
    echo.
    echo Or if you know the path, edit this file and set JAVAFX_PATH directly.
    pause
    exit /b 1
)

set JAVAFX_PATH=%1

echo Using JavaFX at: %JAVAFX_PATH%
echo.

cd /d "%~dp0src"
echo Compiling...
"C:\Program Files\Java\jdk-21\bin\javac.exe" -cp "..\lib\*" *.java
if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo Starting application...
echo.
"C:\Program Files\Java\jdk-21\bin\java.exe" --module-path "%JAVAFX_PATH%" --add-modules javafx.controls,javafx.fxml MainMenuWindow

