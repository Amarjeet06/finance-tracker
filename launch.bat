@echo off
chcp 65001 >nul
cd /d "%~dp0src"
echo Compiling application...
"C:\Program Files\Java\jdk-21\bin\javac.exe" -cp "..\lib\*" *.java 2>compile_errors.txt
if %ERRORLEVEL% NEQ 0 (
    echo Compilation errors found! Check compile_errors.txt
    type compile_errors.txt
    pause
    exit /b 1
)
echo Compilation successful!
echo Starting Finance Tracker...
echo.
"C:\Program Files\Java\jdk-21\bin\java.exe" --module-path "..\lib" --add-modules javafx.controls,javafx.fxml MainMenuWindow
if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Application failed to start. Check JavaFX installation.
    pause
)

