@echo off
cd "%~dp0src"
"C:\Program Files\Java\jdk-21\bin\javac.exe" -cp "..\lib\*" *.java
if %ERRORLEVEL% EQU 0 (
    echo Compilation successful! Starting application...
    "C:\Program Files\Java\jdk-21\bin\java.exe" --module-path "..\lib" --add-modules javafx.controls,javafx.fxml MainMenuWindow
) else (
    echo Compilation failed!
    pause
)

