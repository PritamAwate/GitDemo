# Selenium YouTube Automation

A simple Java application that demonstrates how to automate YouTube using Selenium WebDriver and Chrome browser.

## Features

- Automatically opens YouTube in Chrome browser
- Configures ChromeDriver using WebDriverManager (no manual driver setup needed)
- Includes search functionality
- Maximizes browser window and disables notifications
- Proper error handling and logging
- JUnit test cases included

## Prerequisites

Before running this application, make sure you have the following installed:

1. **Java Development Kit (JDK) 11 or higher**
   - Download from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/)
   - Verify installation: `java -version`

2. **Apache Maven**
   - Download from [Maven website](https://maven.apache.org/download.cgi)
   - Verify installation: `mvn -version`

3. **Google Chrome Browser**
   - Download from [Chrome website](https://www.google.com/chrome/)
   - The application will automatically download the appropriate ChromeDriver

## Project Structure

```
selenium-youtube-automation/
├── pom.xml                                    # Maven configuration
├── README.md                                  # This file
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── example/
    │               └── selenium/
    │                   └── YouTubeAutomation.java  # Main automation class
    └── test/
        └── java/
            └── com/
                └── example/
                    └── selenium/
                        └── YouTubeAutomationTest.java  # Test cases
```

## Setup Instructions

### Option 1: Using Maven (Recommended)

1. **Install Maven** (if not already installed)
   - Download from [Maven website](https://maven.apache.org/download.cgi)
   - Or run `install-maven.bat` for Windows installation instructions

2. **Navigate to the project directory**
   ```bash
   cd selenium-youtube-automation
   ```

3. **Compile and run using Maven**
   ```bash
   mvn clean compile exec:java -Dexec.mainClass="com.example.selenium.YouTubeAutomation"
   ```

### Option 2: Using Maven Wrapper (No Maven Installation Required)

1. **Navigate to the project directory**
   ```bash
   cd selenium-youtube-automation
   ```

2. **Run using Maven wrapper**
   ```bash
   mvnw.cmd clean compile exec:java -Dexec.mainClass="com.example.selenium.YouTubeAutomation"
   ```

### Option 3: Using Batch Scripts (Windows)

1. **Double-click `run.bat`** - This will compile and run the application automatically

### Option 4: Direct Java Compilation (Advanced)

1. **Download required JAR files** to the `lib` directory:
   - selenium-java-4.15.0.jar
   - webdrivermanager-5.6.2.jar
   - All Selenium dependencies

2. **Run `run-direct.bat`** - This will compile and run without Maven

## Running Tests

To run the included JUnit tests:

**Using Maven:**
```bash
mvn test
```

**Using Maven Wrapper:**
```bash
mvnw.cmd test
```

## How It Works

1. **WebDriverManager Setup**: The application uses WebDriverManager to automatically download and configure the ChromeDriver
2. **Chrome Configuration**: Chrome browser is launched with optimized settings (maximized window, disabled notifications)
3. **YouTube Navigation**: Opens YouTube website and waits for the page to load
4. **Search Functionality**: Optional search feature to demonstrate interaction with YouTube elements
5. **Cleanup**: Properly closes the browser after execution

## Key Components

### YouTubeAutomation Class

- `setupChromeDriver()`: Configures ChromeDriver with WebDriverManager
- `openYouTube()`: Opens YouTube website
- `searchVideo(String searchTerm)`: Searches for videos on YouTube
- `waitForSeconds(int seconds)`: Utility method for waiting
- `closeBrowser()`: Properly closes the browser

### Chrome Options

The application configures Chrome with the following options:
- `--start-maximized`: Maximizes the browser window
- `--disable-notifications`: Disables browser notifications
- `--disable-popup-blocking`: Disables popup blocking

## Troubleshooting

### Common Issues

1. **ChromeDriver Issues**
   - WebDriverManager automatically handles ChromeDriver downloads
   - Ensure Chrome browser is installed and up to date

2. **Java Version Issues**
   - Make sure you're using JDK 11 or higher
   - Check with `java -version`

3. **Maven Issues**
   - Ensure Maven is properly installed and in PATH
   - Check with `mvn -version`

4. **Network Issues**
   - Ensure you have internet connection for WebDriverManager to download drivers
   - Check firewall settings if downloads fail

### Error Messages

- **"ChromeDriver not found"**: WebDriverManager will automatically download it
- **"Chrome browser not found"**: Install Google Chrome browser
- **"Timeout waiting for YouTube to load"**: Check internet connection

## Dependencies

The project uses the following main dependencies:

- **Selenium Java 4.15.0**: WebDriver automation framework
- **WebDriverManager 5.6.2**: Automatic driver management
- **JUnit Jupiter 5.10.0**: Testing framework

## Customization

You can customize the application by:

1. **Modifying Chrome Options**: Add more Chrome arguments in `setupChromeDriver()`
2. **Adding More Actions**: Extend the automation with more YouTube interactions
3. **Changing Wait Times**: Adjust timeout values in WebDriverWait
4. **Adding More Tests**: Create additional test cases in the test class

## Example Usage

```java
public static void main(String[] args) {
    YouTubeAutomation automation = new YouTubeAutomation();
    
    try {
        // Open YouTube
        automation.openYouTube();
        
        // Wait for 3 seconds
        automation.waitForSeconds(3);
        
        // Search for a video
        automation.searchVideo("Selenium tutorial");
        
        // Wait for 5 seconds to see the result
        automation.waitForSeconds(5);
        
    } finally {
        // Always close the browser
        automation.closeBrowser();
    }
}
```

## License

This project is open source and available under the MIT License.

## Support

If you encounter any issues or have questions, please check the troubleshooting section above or create an issue in the project repository.
