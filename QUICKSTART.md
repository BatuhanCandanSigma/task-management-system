# Quick Start Guide

## Prerequisites

Before running this project, you need:

1. **Java Development Kit (JDK) 17 or higher**
   - Download from: https://adoptium.net/ or https://www.oracle.com/java/technologies/downloads/
   - Verify installation: `java -version`

2. **Apache Maven 3.6 or higher**
   - Download from: https://maven.apache.org/download.cgi
   - Verify installation: `mvn -version`

## Installation Steps

### 1. Install Java 17

**Windows:**
```powershell
# Using Chocolatey
choco install openjdk17

# Or download installer from https://adoptium.net/
```

**Linux:**
```bash
sudo apt update
sudo apt install openjdk-17-jdk
```

**macOS:**
```bash
brew install openjdk@17
```

### 2. Install Maven

**Windows:**
```powershell
# Using Chocolatey
choco install maven

# Or download and extract manually from maven.apache.org
```

**Linux:**
```bash
sudo apt update
sudo apt install maven
```

**macOS:**
```bash
brew install maven
```

## Running the Project

### Step 1: Navigate to project directory
```bash
cd task-manager
```

### Step 2: Build the project
```bash
mvn clean install
```

Expected output:
- Downloads dependencies
- Compiles all classes
- Runs unit tests (3 test classes)
- Shows "BUILD SUCCESS"

### Step 3: Run the application
```bash
mvn exec:java
```

The application will:
- Initialize with sample data (5 users, 25 tasks, 2 projects)
- Display comprehensive system reports
- Demonstrate task management workflows
- Show notifications and analytics
- Complete automatically (no user input required)

## Alternative: Run with Compiled JAR

After building with `mvn clean install`:

```bash
java -cp target/task-manager-1.0-SNAPSHOT.jar com.taskmanager.app.TaskManagerApp
```

## Troubleshooting

### Problem: Maven not found
**Solution:** Add Maven to your PATH environment variable

### Problem: Java version mismatch
**Solution:** Ensure JAVA_HOME points to JDK 17+
```bash
echo $JAVA_HOME    # Linux/Mac
echo %JAVA_HOME%   # Windows
```

### Problem: Build fails
**Solution:** Run with verbose output
```bash
mvn clean install -X
```

## What to Expect

When the application runs successfully, you'll see:

1. **System Overview** - Task statistics and system metrics
2. **User Directory** - All users with their skills
3. **Task Listings** - Tasks organized by status
4. **Priority Queue** - Smart task prioritization
5. **Project Status** - Project completion percentages
6. **Workflow Simulation** - Tasks being started/completed/blocked
7. **Notifications** - System-generated notifications
8. **Workload Analysis** - User workload distribution

The entire demo runs in approximately 1-2 seconds.

## Running Tests Only

To run just the unit tests:

```bash
mvn test
```

Expected: All tests pass (3 test classes, ~10 test methods)

## Project Structure Verification

```bash
# Count Java files
find src/main/java -name "*.java" | wc -l
# Should show: 21 classes

# Count test files
find src/test/java -name "*.java" | wc -l
# Should show: 3 test classes

# View project structure
tree src/  # Linux/Mac
# Or
Get-ChildItem -Recurse src/  # Windows PowerShell
```

## Need Help?

See the full documentation in:
- `README.md` - Complete project overview
- `PROJECT_SUMMARY.md` - Detailed technical summary
- `pom.xml` - Maven configuration details
