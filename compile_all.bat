@echo off
echo ========================================
echo PortionFX Complete Compilation Script
echo ========================================

REM Set paths
set JAVAFX_PATH=C:\Users\HP\.m2\repository\org\openjfx
set MYSQL_PATH=C:\Users\HP\.m2\repository\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar

REM Clean and create target directory
if exist target\classes rmdir /s /q target\classes
mkdir target\classes

echo.
echo Step 1: Compiling core classes...
javac -cp "src/main/java;%MYSQL_PATH%" -d target/classes src/main/java/com/portion/DBConnection.java src/main/java/com/portion/DonationHistory.java
if %errorlevel% neq 0 (
    echo ❌ Failed to compile core classes
    pause
    exit /b 1
)

echo Step 2: Compiling services...
javac -cp "target/classes;src/main/java;%MYSQL_PATH%" -d target/classes src/main/java/com/portion/services/DBConnection.java src/main/java/com/portion/services/EnhancedNotification.java
if %errorlevel% neq 0 (
    echo ❌ Failed to compile services
    pause
    exit /b 1
)

echo Step 3: Compiling service classes...
javac -cp "target/classes;src/main/java;%MYSQL_PATH%" -d target/classes src/main/java/com/portion/services/LeaderboardService.java src/main/java/com/portion/services/NotificationService.java
if %errorlevel% neq 0 (
    echo ❌ Failed to compile service classes
    pause
    exit /b 1
)

echo Step 4: Compiling controller models...
javac -cp "target/classes;src/main/java;%MYSQL_PATH%" -d target/classes src/main/java/com/portion/controllers/ChatMessage.java src/main/java/com/portion/controllers/Donor.java
if %errorlevel% neq 0 (
    echo ❌ Failed to compile controller models
    pause
    exit /b 1
)

echo Step 5: Compiling network classes...
javac -cp "target/classes;src/main/java;%MYSQL_PATH%" -d target/classes src/main/java/com/portion/network/*.java
if %errorlevel% neq 0 (
    echo ❌ Failed to compile network classes
    pause
    exit /b 1
)

echo Step 6: Compiling DAO classes...
javac -cp "target/classes;src/main/java;%MYSQL_PATH%;%JAVAFX_PATH%\javafx-controls\17.0.6\javafx-controls-17.0.6-win.jar;%JAVAFX_PATH%\javafx-graphics\17.0.6\javafx-graphics-17.0.6-win.jar;%JAVAFX_PATH%\javafx-base\17.0.6\javafx-base-17.0.6-win.jar;%JAVAFX_PATH%\javafx-fxml\17.0.6\javafx-fxml-17.0.6-win.jar" -d target/classes src/main/java/com/portion/DonationDAO.java
if %errorlevel% neq 0 (
    echo ❌ Failed to compile DAO classes
    pause
    exit /b 1
)

echo Step 7: Compiling controllers...
javac -cp "target/classes;src/main/java;%MYSQL_PATH%;%JAVAFX_PATH%\javafx-controls\17.0.6\javafx-controls-17.0.6-win.jar;%JAVAFX_PATH%\javafx-graphics\17.0.6\javafx-graphics-17.0.6-win.jar;%JAVAFX_PATH%\javafx-base\17.0.6\javafx-base-17.0.6-win.jar;%JAVAFX_PATH%\javafx-fxml\17.0.6\javafx-fxml-17.0.6-win.jar" -d target/classes src/main/java/com/portion/controllers/*.java
if %errorlevel% neq 0 (
    echo ❌ Failed to compile controllers
    pause
    exit /b 1
)

echo Step 8: Compiling main application...
javac -cp "target/classes;src/main/java;%MYSQL_PATH%;%JAVAFX_PATH%\javafx-controls\17.0.6\javafx-controls-17.0.6-win.jar;%JAVAFX_PATH%\javafx-graphics\17.0.6\javafx-graphics-17.0.6-win.jar;%JAVAFX_PATH%\javafx-base\17.0.6\javafx-base-17.0.6-win.jar;%JAVAFX_PATH%\javafx-fxml\17.0.6\javafx-fxml-17.0.6-win.jar" -d target/classes src/main/java/com/portion/Portion.java
if %errorlevel% neq 0 (
    echo ❌ Failed to compile main application
    pause
    exit /b 1
)

echo.
echo ✅ All classes compiled successfully!
echo.
echo Running application...
java -cp "target/classes;%MYSQL_PATH%;%JAVAFX_PATH%\javafx-controls\17.0.6\javafx-controls-17.0.6-win.jar;%JAVAFX_PATH%\javafx-graphics\17.0.6\javafx-graphics-17.0.6-win.jar;%JAVAFX_PATH%\javafx-base\17.0.6\javafx-base-17.0.6-win.jar;%JAVAFX_PATH%\javafx-fxml\17.0.6\javafx-fxml-17.0.6-win.jar" com.portion.Portion

pause
