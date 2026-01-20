package com.videocards.scraper;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * Base abstract class providing common functionality for all scrapers.
 */
public abstract class BaseScraper implements VideoCardScraper {
    
    protected static final Logger logger = LoggerFactory.getLogger(BaseScraper.class);
    protected WebDriver driver;
    protected WebDriverWait wait;
    
    protected static final int DEFAULT_TIMEOUT_SECONDS = 10;
    protected static final int PAGE_LOAD_TIMEOUT_SECONDS = 30;
    
    public BaseScraper() {
        initializeDriver();
    }
    
    /**
     * Initializes the WebDriver with common settings.
     */
    protected void initializeDriver() {
        try {
            WebDriverManager.chromedriver().setup();
            
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-blink-features=AutomationControlled");
            options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
            
            // Uncomment for headless mode
            // options.addArguments("--headless");
            
            driver = new ChromeDriver(options);
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(PAGE_LOAD_TIMEOUT_SECONDS));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(DEFAULT_TIMEOUT_SECONDS));
            
            wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT_SECONDS));
            
            logger.info("WebDriver initialized successfully for {}", getVendorName());
        } catch (Exception e) {
            logger.error("Failed to initialize WebDriver: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to initialize WebDriver", e);
        }
    }
    
    @Override
    public void close() {
        if (driver != null) {
            try {
                driver.quit();
                logger.info("WebDriver closed for {}", getVendorName());
            } catch (Exception e) {
                logger.error("Error closing WebDriver: {}", e.getMessage(), e);
            }
        }
    }
    
    /**
     * Pauses execution for the specified number of milliseconds.
     * Use sparingly and prefer explicit waits when possible.
     * 
     * @param milliseconds Time to sleep
     */
    protected void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.warn("Sleep interrupted: {}", e.getMessage());
        }
    }
}
