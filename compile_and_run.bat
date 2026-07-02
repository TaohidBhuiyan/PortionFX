@echo off
echo Compiling PortionFX Application...

REM Clean target directory
if exist target\classes rmdir /s /q target\classes
mkdir target\classes

REM Compile all Java files with proper classpath
javac -cp "src/main/java;C:\Users\HP\.m2\repository\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-controls\17.0.6\javafx-controls-17.0.6-win.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-graphics\17.0.6\javafx-graphics-17.0.6-win.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-base\17.0.6\javafx-base-17.0.6-win.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-fxml\17.0.6\javafx-fxml-17.0.6-win.jar" -d target/classes src/main/java/com/portion/*.java src/main/java/com/portion/services/*.java src/main/java/com/portion/controllers/*.java src/main/java/com/portion/models/*.java src/main/java/com/portion/network/*.java

if %errorlevel% equ 0 (
    echo ✅ Compilation successful!
    echo Running application...
    java -cp "target/classes;C:\Users\HP\.m2\repository\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-controls\17.0.6\javafx-controls-17.0.6-win.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-graphics\17.0.6\javafx-graphics-17.0.6-win.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-base\17.0.6\javafx-base-17.0.6-win.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-fxml\17.0.6\javafx-fxml-17.0.6-win.jar" com.portion.Portion
) else (
    echo ❌ Compilation failed!
    pause
)
