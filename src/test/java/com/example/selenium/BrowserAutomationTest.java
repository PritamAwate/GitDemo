package com.example.selenium;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test class for OpenYouTube
 */
public class BrowserAutomationTest {
    
    private OpenYouTube automation;
    
    @BeforeEach
    void setUp() {
        automation = new OpenYouTube();
    }
    
    @AfterEach
    void tearDown() {
        automation.closeBrowser();
    }
    
    @Test
    void testOpenYouTube() {
        // Test opening YouTube
        automation.openYouTube();
        
        WebDriver driver = automation.getDriver();
        assertNotNull(driver);
        assertTrue(driver.getCurrentUrl().contains("youtube.com"));
        assertTrue(driver.getTitle().toLowerCase().contains("youtube"));
    }
    
    @Test
    void testBrowserInitialization() {
        // Test that driver is properly initialized
        WebDriver driver = automation.getDriver();
        assertNotNull(driver);
    }

    @Test
    void testBrowserInitialization2() {
        // Test that driver is properly initialized
        WebDriver driver = automation.getDriver();
        assertNotNull(driver);
    }


    @Test
    void testBrowserInitialization3() {
        // Test that driver is properly initialized
        WebDriver driver = automation.getDriver();
        assertNotNull(driver);
    }


}
