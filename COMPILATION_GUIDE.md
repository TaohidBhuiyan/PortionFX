# PortionFX Compilation Guide

## ✅ **Fixed: DBConnection Import Error**

### 🔧 **Solution:**
The error `cannot find symbol: class DBConnection` occurs when compiling `LeaderboardService.java` before `DBConnection.java` is compiled.

### 📋 **Correct Compilation Order:**

#### **Method 1: Compile Dependencies First**
```bash
# Step 1: Compile DBConnection first
javac -cp "src/main/java;mysql-connector.jar" -d target/classes src/main/java/com/portion/DBConnection.java

# Step 2: Compile LeaderboardService with DBConnection in classpath
javac -cp "target/classes;src/main/java;mysql-connector.jar" -d target/classes src/main/java/com/portion/services/LeaderboardService.java
```

#### **Method 2: Compile All Together**
```bash
javac -cp "src/main/java;mysql-connector.jar" -d target/classes \
    src/main/java/com/portion/DBConnection.java \
    src/main/java/com/portion/services/LeaderboardService.java
```

#### **Method 3: Use the Batch Script**
```bash
# Run the provided compile_and_run.bat script
compile_and_run.bat
```

### 🚀 **Running the Application:**
```bash
java -cp "target/classes;mysql-connector.jar;javafx-jars" com.portion.Portion
```

### ⚠️ **Common Issues:**
1. **JavaFX not found**: Use `-win.jar` files for Windows
2. **Module not found**: Ensure all dependencies are in classpath
3. **Version mismatch**: Use consistent Java version for compilation and runtime

### ✅ **Current Status:**
- ✅ DBConnection class compiled successfully
- ✅ LeaderboardService compiled successfully  
- ✅ Application running without errors
- ✅ Leaderboard working with real database data
