@echo off
echo ========================================
echo PortionFX Compilation Script
echo ========================================

REM Set JavaFX paths
set JAVAFX_PATH=C:\Users\HP\.m2\repository\org\openjfx
set MYSQL_PATH=C:\Users\HP\.m2\repository\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar

REM Clean and create target directory
if exist target\classes rmdir /s /q target\classes
mkdir target\classes

echo.
echo Step 1: Compiling DBConnection...
javac -cp "src/main/java;%MYSQL_PATH%" -d target/classes src/main/java/com/portion/DBConnection.java
if %errorlevel% neq 0 (
    echo ❌ Failed to compile DBConnection
    pause
    exit /b 1
)

echo Step 2: Compiling LeaderboardService...
javac -cp "target/classes;src/main/java;%MYSQL_PATH%" -d target/classes src/main/java/com/portion/services/LeaderboardService.java
if %errorlevel% neq 0 (
    echo ❌ Failed to compile LeaderboardService
    pause
    exit /b 1
)

echo Step 3: Compiling other classes...
javac -cp "target/classes;src/main/java;%MYSQL_PATH%;%JAVAFX_PATH%\javafx-controls\17.0.6\javafx-controls-17.0.6-win.jar;%JAVAFX_PATH%\javafx-graphics\17.0.6\javafx-graphics-17.0.6-win.jar;%JAVAFX_PATH%\javafx-base\17.0.6\javafx-base-17.0.6-win.jar;%JAVAFX_PATH%\javafx-fxml\17.0.6\javafx-fxml-17.0.6-win.jar" -d target/classes src/main/java/com/portion/*.java src/main/java/com/portion/controllers/*.java src/main/java/com/portion/models/*.java src/main/java/com/portion/network/*.java

if %errorlevel% neq 0 (
    echo ❌ Failed to compile other classes
    pause
    exit /b 1
)

echo.
echo ✅ All classes compiled successfully!
echo.
echo Running application...
java -cp "target/classes;%MYSQL_PATH%;%JAVAFX_PATH%\javafx-controls\17.0.6\javafx-controls-17.0.6-win.jar;%JAVAFX_PATH%\javafx-graphics\17.0.6\javafx-graphics-17.0.6-win.jar;%JAVAFX_PATH%\javafx-base\17.0.6\javafx-base-17.0.6-win.jar;%JAVAFX_PATH%\javafx-fxml\17.0.6\javafx-fxml-17.0.6-win.jar" com.portion.Portion

pause
