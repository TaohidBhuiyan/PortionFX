# Manual Compilation Steps (If IDE/Other Methods Fail)

## ✅ **Step-by-Step Solution for DBConnection Error**

### **Method 1: Command Line (Recommended)**

```bash
# Navigate to your project directory
cd "C:\Users\HP\Desktop\PortionFX\PortionFX (8)\PortionFX (5)\PortionFX\PortionFX\Portion"

# Step 1: Compile DBConnection first
javac -cp "src/main/java;C:\Users\HP\.m2\repository\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar" -d target/classes src/main/java/com/portion/DBConnection.java

# Step 2: Compile LeaderboardService with DBConnection in classpath
javac -cp "target/classes;src/main/java;C:\Users\HP\.m2\repository\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar" -d target/classes src/main/java/com/portion/services/LeaderboardService.java

# Step 3: Compile main application
javac -cp "target/classes;src/main/java;C:\Users\HP\.m2\repository\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-controls\17.0.6\javafx-controls-17.0.6-win.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-graphics\17.0.6\javafx-graphics-17.0.6-win.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-base\17.0.6\javafx-base-17.0.6-win.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-fxml\17.0.6\javafx-fxml-17.0.6-win.jar" -d target/classes src/main/java/com/portion/Portion.java
```

### **Method 2: Use the Batch Script**

```bash
# Simply run the provided script
compile_fix.bat
```

### **Method 3: From Source Directory**

```bash
# Navigate to source directory
cd src/main/java

# Compile with current directory in classpath
javac -cp ".;C:\Users\HP\.m2\repository\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar" com/portion/services/LeaderboardService.java
```

### **Method 4: IDE Fix (IntelliJ/Eclipse)**

1. **Clean and Rebuild Project**
2. **Check Module Dependencies**
3. **Ensure DBConnection is compiled first**
4. **Refresh Project**

### **Running the Application:**

```bash
java -cp "target/classes;C:\Users\HP\.m2\repository\com\mysql\mysql-connector-j\8.0.33\mysql-connector-j-8.0.33.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-controls\17.0.6\javafx-controls-17.0.6-win.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-graphics\17.0.6\javafx-graphics-17.0.6-win.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-base\17.0.6\javafx-base-17.0.6-win.jar;C:\Users\HP\.m2\repository\org\openjfx\javafx-fxml\17.0.6\javafx-fxml-17.0.6-win.jar" com.portion.Portion
```

### **Troubleshooting:**

- **Error persists**: Try Method 1 (step-by-step compilation)
- **IDE issues**: Use Method 2 (batch script)
- **Path issues**: Use Method 3 (from source directory)
- **Still failing**: Check if DBConnection.java exists and has correct package declaration
