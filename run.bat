@echo off
echo Selenium YouTube Automation
echo ==========================
echo.
echo Compiling and running the application...
echo.

REM Compile the project using Maven wrapper
mvnw.cmd clean compile

REM Run the application
mvnw.cmd exec:java -Dexec.mainClass="com.example.selenium.YouTubeAutomation"

echo.
echo Application completed!
pause
