package com.example.selenium;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for OpenYouTube
 */
public class YouTubeAutomationTest {
    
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
    void testDriverInitialization() {
        // Test that driver is properly initialized
        WebDriver driver = automation.getDriver();
        assertNotNull(driver);
    }


    @Test
    void testDriverInitialization1() {
        // Test that driver is properly initialized
        WebDriver driver = automation.getDriver();
        assertNotNull(driver);
    }


    @Test
    void testDriverInitialization2() {
        // Test that driver is properly initialized
        WebDriver driver = automation.getDriver();
        assertNotNull(driver);
    }


    @Test
    void testDriverInitialization3() {
        // Test that driver is properly initialized
        WebDriver driver = automation.getDriver();
        assertNotNull(driver);
    }


    @Test
    void testDriverInitialization4() {
        // Test that driver is properly initialized
        WebDriver driver = automation.getDriver();
        assertNotNull(driver);
    }

    @Test
    void testDriverInitialization5() {
        // Test that driver is properly initialized
        WebDriver driver = automation.getDriver();
        assertNotNull(driver);

    }
    @Test
    void testDriverInitialization6() {
        // Test that driver is properly initialized
        WebDriver driver = automation.getDriver();
        assertNotNull(driver);

    }

    @Test
    void testDriverInitialization7() {
        // Test that driver is properly initialized
        WebDriver driver = automation.getDriver();
        assertNotNull(driver);

    }

    @Test
    void testDriverInitialization8() {
        // Test that driver is properly initialized
        WebDriver driver = automation.getDriver();
        assertNotNull(driver);

    }

    @Test
    void testDriverInitialization10() {
        // Test that driver is properly initialized
        WebDriver driver = automation.getDriver();
        assertNotNull(driver);

    }
}
