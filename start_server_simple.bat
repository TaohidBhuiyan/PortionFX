@echo off
echo Starting PortionFX Chat Server...
echo.

cd /d "C:\Users\HP\Desktop\PortionFX\PortionFXnew (3)\PortionFXnew\PortionFX\PortionFX\Portion"

echo Current directory: %CD%
echo.

echo Checking if target/classes exists...
if not exist "target\classes" (
    echo target/classes directory not found. Creating it...
    mkdir target\classes
)

echo.
echo Starting server...
java -cp "target/classes" com.portion.network.Server

pause
