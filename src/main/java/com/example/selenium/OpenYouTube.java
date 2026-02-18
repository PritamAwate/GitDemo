package com.example.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class OpenYouTube {
    private WebDriver driver;
    private WebDriverWait wait;
    
    public OpenYouTube() {
        setupChromeDriver();
    }
    
    private void setupChromeDriver() {
        // Setup ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();

        // Set Chrome options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized"); // Maximize browser window
        options.addArguments("--disable-notifications"); // Disable notifications
        options.addArguments("--disable-popup-blocking"); // Disable popup blocking

        // Initialize WebDriver
        driver = new ChromeDriver(options);
        
        // Initialize WebDriverWait with 10 seconds timeout
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        System.out.println("ChromeDriver initialized successfully!");
    }
    
    public void openYouTube() {
        System.out.println("Opening YouTube...");
        driver.get("https://www.youtube.com");
        
        // Wait for the page to load - use a more reliable element
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input#search")));
        
        System.out.println("YouTube opened successfully!");
        System.out.println("Current page title: " + driver.getTitle());
        System.out.println("Current URL: " + driver.getCurrentUrl());
    }
    
    public void searchVideo(String searchTerm) {
        System.out.println("Searching for: " + searchTerm);
        
        try {
            // Find the search box and enter the search term
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input#search")));
            driver.findElement(By.cssSelector("input#search")).sendKeys(searchTerm);
            
            // Click the search button - use the button element
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button#search-icon-legacy")));
            driver.findElement(By.cssSelector("button#search-icon-legacy")).click();
            
            // Wait for search results to load
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("div#contents")));
            
            System.out.println("Search completed successfully!");
            
        } catch (Exception e) {
            System.out.println("Search failed: " + e.getMessage());
            // Try alternative approach
            try {
                driver.findElement(By.cssSelector("input#search")).sendKeys(searchTerm);
                driver.findElement(By.cssSelector("input#search")).submit();
                System.out.println("Search completed using alternative method!");
            } catch (Exception e2) {
                System.out.println("Alternative search also failed: " + e2.getMessage());
            }
        }
    }
    
    public void waitForSeconds(int seconds) {
        System.out.println("Waiting for " + seconds + " seconds...");
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    public void closeBrowser() {
        if (driver != null) {
            System.out.println("Closing browser...");
            driver.quit();
            System.out.println("Browser closed successfully!");
        }
    }
    
    public WebDriver getDriver() {
        return driver;
    }
    
    public static void main(String[] args) {
        OpenYouTube automation = new OpenYouTube();
        
        // Open YouTube
        automation.openYouTube();
        
        // Wait for 3 seconds
        automation.waitForSeconds(3);
        
        // Search for a video
        automation.searchVideo("Selenium tutorial");
        
        // Wait for 5 seconds to see the result
        automation.waitForSeconds(5);
        
        // Close browser
        automation.closeBrowser();
    }
}
