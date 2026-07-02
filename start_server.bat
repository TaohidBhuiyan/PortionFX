@echo off
echo Starting PortionFX Chat Server...
echo.

cd /d "C:\Users\HP\Desktop\PortionFX\PortionFXnew (3)\PortionFXnew\PortionFX\PortionFX\Portion"

echo Compiling server...
javac -cp "target/classes;C:\Users\HP\.m2\repository\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar" src/main/java/com/portion/network/Server.java -d target/classes

echo.
echo Starting server...
java -cp "target/classes;C:\Users\HP\.m2\repository\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar" com.portion.network.Server

pause
