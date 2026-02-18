@echo off
echo Selenium YouTube Automation - Direct Java Compilation
echo ====================================================
echo.
echo This script compiles and runs the application without Maven.
echo Make sure you have downloaded the required JAR files first.
echo.

REM Create lib directory if it doesn't exist
if not exist lib mkdir lib

echo Please download the following JAR files to the 'lib' directory:
echo 1. selenium-java-4.15.0.jar
echo 2. webdrivermanager-5.6.2.jar
echo 3. All Selenium dependencies
echo.
echo You can download them from:
echo - https://mvnrepository.com/artifact/org.seleniumhq.selenium/selenium-java/4.15.0
echo - https://mvnrepository.com/artifact/io.github.bonigarcia/webdrivermanager/5.6.2
echo.

REM Check if JAR files exist
if not exist "lib\selenium-java-4.15.0.jar" (
    echo Error: selenium-java-4.15.0.jar not found in lib directory
    echo Please download it first.
    pause
    exit /b 1
)

if not exist "lib\webdrivermanager-5.6.2.jar" (
    echo Error: webdrivermanager-5.6.2.jar not found in lib directory
    echo Please download it first.
    pause
    exit /b 1
)

echo Compiling Java source files...
javac -cp "lib\*" -d target\classes src\main\java\com\example\selenium\*.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo Running the application...
java -cp "target\classes;lib\*" com.example.selenium.YouTubeAutomation

echo.
echo Application completed!
pause
