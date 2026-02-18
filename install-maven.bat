@echo off
echo Maven Installation Helper for Windows
echo ====================================
echo.
echo This script will help you install Maven on Windows.
echo.
echo Step 1: Download Maven
echo ---------------------
echo 1. Go to: https://maven.apache.org/download.cgi
echo 2. Download the Binary zip archive (apache-maven-x.x.x-bin.zip)
echo 3. Extract it to C:\Program Files\Apache\maven
echo.
echo Step 2: Set Environment Variables
echo --------------------------------
echo 1. Open System Properties (Win + R, type sysdm.cpl)
echo 2. Click "Environment Variables"
echo 3. Under System Variables, click "New"
echo 4. Variable name: MAVEN_HOME
echo 5. Variable value: C:\Program Files\Apache\maven\apache-maven-x.x.x
echo 6. Edit PATH variable and add: %%MAVEN_HOME%%\bin
echo.
echo Step 3: Verify Installation
echo --------------------------
echo Open a new command prompt and run: mvn -version
echo.
echo Alternative: Use Maven Wrapper
echo ==============================
echo If you prefer not to install Maven globally, you can use the Maven wrapper.
echo I'll create a mvnw.cmd file for you.
echo.
pause
