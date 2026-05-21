# Personal Finance Manager - Setup & Execution Guide

Complete step-by-step guide to run the Personal Finance Manager project in Visual Studio Code.

## 📋 System Requirements

- **OS**: Windows, macOS, or Linux
- **Java**: JDK 8 or higher (JDK 11+ recommended)
- **RAM**: Minimum 2GB
- **Disk Space**: 500MB minimum
- **IDE**: Visual Studio Code (Latest version)

---

## 🔧 Step 1: Install Java Development Kit (JDK)

### For Windows:

1. **Download JDK**
   - Visit [Oracle JDK Download](https://www.oracle.com/java/technologies/javase-downloads.html)
   - Or [OpenJDK Adoptium](https://adoptium.net/)
   - Select JDK 11 LTS or JDK 17 LTS

2. **Install JDK**
   - Run the downloaded installer
   - Choose installation location (e.g., `C:\Program Files\Java\jdk-17`)
   - Complete the installation wizard

3. **Set Environment Variables**
   - Right-click "This PC" → Properties
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Under "System variables", click "New"
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk-17` (adjust version number)
   - Click OK and apply

4. **Verify Installation**
   - Open Command Prompt (cmd)
   - Type: `java -version`
   - Expected output: Java version information

### For macOS:

```bash
# Using Homebrew
brew install openjdk@17

# Set JAVA_HOME
export JAVA_HOME=$(/usr/libexec/java_home -v 17)

# Add to .zshrc or .bash_profile for persistence
echo 'export JAVA_HOME=$(/usr/libexec/java_home -v 17)' >> ~/.zshrc
source ~/.zshrc

# Verify
java -version
```

### For Linux:

```bash
# Ubuntu/Debian
sudo apt-get update
sudo apt-get install openjdk-17-jdk

# Fedora/RHEL
sudo dnf install java-17-openjdk

# Verify
java -version
```

---

## 🎯 Step 2: Install Visual Studio Code

1. **Download VS Code**
   - Visit [code.visualstudio.com](https://code.visualstudio.com/)
   - Download for your operating system

2. **Install VS Code**
   - Run installer and follow setup wizard
   - Choose installation directory
   - Complete installation

3. **Verify Installation**
   - Launch VS Code
   - You should see the welcome screen

---

## 📦 Step 3: Install Java Extensions in VS Code

1. **Open Extensions View**
   - Press `Ctrl+Shift+X` (Windows/Linux) or `Cmd+Shift+X` (macOS)
   - Or click the Extensions icon on the left sidebar

2. **Install Extension Pack for Java**
   - Search for "Extension Pack for Java"
   - Click on the result by Microsoft
   - Click "Install"
   - Wait for installation to complete

3. **Additional Recommended Extensions**
   - **Code Runner** - For quick execution
   - **Prettier** - Code formatter
   - **GitLens** - Git integration

---

## 📂 Step 4: Clone/Download Project

### Option A: Using Git

```bash
# Open terminal/command prompt
git clone <repository-url>
cd "Personal Finance Manager"
```

### Option B: Direct Download

1. Download the project folder
2. Extract to your desired location
3. Navigate to the project folder

---

## 🔓 Step 5: Open Project in VS Code

1. **Launch VS Code**

2. **Open Folder**
   - File → Open Folder
   - Navigate to "Personal Finance Manager" folder
   - Click "Select Folder"

3. **Wait for Project Load**
   - VS Code will automatically detect Java project
   - Extension Pack for Java will initialize
   - Wait for "Updating Java Language Server..." to complete

---

## ⚙️ Step 6: Compile the Project

### Method 1: Using VS Code (Recommended)

1. **Open Main.java**
   - Expand `src` folder in Explorer
   - Expand `com/financialmanager`
   - Click on `Main.java`

2. **Compile Project**
   - Right-click on Main.java
   - Select "Run" (to compile and execute)
   - Or use Ctrl+Shift+D to run with debugging

### Method 2: Using Terminal

1. **Open Terminal in VS Code**
   - Press `Ctrl+` (backtick)
   - Or View → Terminal

2. **Compile Command**
   ```bash
   cd src
   javac com/financialmanager/*.java
   ```

3. **Expected Output**
   - No output means successful compilation
   - Any error messages should be displayed

---

## ▶️ Step 7: Run the Application

### Method 1: Using VS Code Run Button

1. **Open Main.java**
2. **Run Application**
   - Click the "Run" button (play icon) in the top-right corner
   - Or press Ctrl+Shift+D
   - Or right-click → Run

3. **View Output**
   - Terminal at bottom will show output
   - You can interact with the application here

### Method 2: Using Terminal

```bash
cd src
java com.financialmanager.Main
```

### Method 3: Using Code Runner

1. Install Code Runner extension
2. Open Main.java
3. Right-click → Run Code
4. Output appears in Output panel

---

## 🎮 Step 8: Using the Application

### Startup Screen
```
╔════════════════════════════════════════════╗
║  WELCOME TO PERSONAL FINANCE MANAGER       ║
║  Manage Your Money Wisely!                 ║
╚════════════════════════════════════════════╝

========== AUTHENTICATION MENU ==========
1. Login
2. Register
3. Exit
```

### Sample Account (Pre-loaded)
```
Username: demo
Password: demo123
```

### Menu Navigation
- Type the number of your choice
- Press Enter
- Follow on-screen prompts

### Sample Workflow
1. Select "1" to Login
2. Enter username: `demo`
3. Enter password: `demo123`
4. Select "2" to Add Expense
5. Enter amount: `500`
6. Select category
7. Enter description
8. View balance, reports, etc.

---

## 📁 Project Structure Verification

After opening in VS Code, you should see:

```
Personal Finance Manager/
├── src/
│   └── com/
│       └── financialmanager/
│           ├── Main.java
│           ├── User.java
│           ├── Expense.java
│           ├── Income.java
│           ├── FinanceManager.java
│           └── FileHandler.java
├── data/
│   ├── users.txt
│   ├── expenses.txt
│   └── income.txt
├── README.md
├── SETUP_GUIDE.md (this file)
└── .gitignore
```

---

## ✅ Troubleshooting

### Issue 1: "Java is not recognized"
**Cause**: JAVA_HOME not set properly
**Solution**:
- Verify JAVA_HOME environment variable
- Restart command prompt/terminal
- Check `java -version` again

### Issue 2: "Cannot find Main.java"
**Cause**: Incorrect file path
**Solution**:
- Make sure you're in the project root
- Check file exists: `src/com/financialmanager/Main.java`

### Issue 3: "Compilation errors"
**Cause**: Java version mismatch or syntax errors
**Solution**:
- Check JDK version: `javac -version`
- Ensure all .java files are in correct package structure
- Clean and rebuild: Delete .class files and recompile

### Issue 4: "data directory not found"
**Cause**: Missing data folder
**Solution**:
- Application creates it automatically on first run
- If not, manually create `data` folder in project root

### Issue 5: "Extension Pack for Java not installing"
**Solution**:
- Restart VS Code
- Clear VS Code cache
- Try installing individual components:
  - Language Support for Java (Red Hat)
  - Debugger for Java
  - Test Runner for Java
  - Maven for Java

### Issue 6: "Port already in use" (if using debugger)
**Solution**:
- Close other Java instances
- Or VS Code will use different port automatically

---

## 🚀 Performance Tips

1. **Faster Compilation**
   - Close unused VS Code windows
   - Disable unnecessary extensions
   - Use SSD for better performance

2. **Better Debugging**
   - Set breakpoints with F9
   - Use Debug Console for inspection
   - Step through code with F10/F11

3. **Data Management**
   - Regularly backup data/ folder
   - Export reports periodically
   - Delete old expense records if needed

---

## 📝 Running from Command Line Permanently

Create a batch file (Windows) or shell script (Linux/Mac):

### Windows Batch File (run.bat)

```batch
@echo off
cd src
java com.financialmanager.Main
pause
```

Save as `run.bat` in project folder and double-click to run.

### Linux/Mac Shell Script (run.sh)

```bash
#!/bin/bash
cd src
java com.financialmanager.Main
```

Save as `run.sh` and run: `bash run.sh`

---

## 🔍 Verify Everything Works

After running the application:

1. **Registration Test**
   - Select Register option
   - Create new account
   - Verify user.txt file is created

2. **Data Persistence Test**
   - Add income and expense
   - Exit application (Logout)
   - Re-open application
   - Login and verify data is still there

3. **File Creation Test**
   - Check `data/` folder
   - Should contain: `users.txt`, `expenses.txt`, `income.txt`

---

## 📚 Additional Resources

- [Java Official Documentation](https://docs.oracle.com/javase/8/docs/)
- [VS Code Java Guide](https://code.visualstudio.com/docs/languages/java)
- [OpenJDK Documentation](https://openjdk.java.net/)

---

## 🎓 College Mini-Project Submission

This setup is ready for college submission:

1. ✅ All source files included
2. ✅ Proper package structure
3. ✅ Comprehensive documentation
4. ✅ Sample data included
5. ✅ Easy to run and test
6. ✅ Professional code quality

### Submission Checklist
- [ ] All Java files present
- [ ] data/ folder created
- [ ] README.md included
- [ ] Code runs without errors
- [ ] Sample data loads
- [ ] All features functional

---

## 🆘 Getting Help

If you encounter issues:

1. **Check Error Messages**: Read them carefully
2. **Review Logs**: Check VS Code output panel
3. **Verify Paths**: Ensure correct file locations
4. **Test Java**: Run `java -version` and `javac -version`
5. **Restart**: Close and reopen VS Code

---

## ✨ Quick Start Summary

```
1. Install JDK → Verify with: java -version
2. Install VS Code
3. Install "Extension Pack for Java"
4. Open project folder in VS Code
5. Open Main.java
6. Click "Run" button (top-right)
7. Interact with the application
8. Use demo/demo123 to login
```

**You're ready to go! Start managing your finances! 💰**

---

Last Updated: May 2024
Version: 1.0
