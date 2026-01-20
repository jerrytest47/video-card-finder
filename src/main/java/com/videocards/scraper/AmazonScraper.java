package com.videocards.scraper;

import com.videocards.model.VideoCard;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Scraper for Amazon video card listings.
 * Note: Amazon's structure changes frequently. This is a template that may need updates.
 */
public class AmazonScraper extends BaseScraper {
    
    private static final String BASE_URL = "https://www.amazon.com";
    private static final String VENDOR_NAME = "Amazon";
    
    @Override
    public List<VideoCard> scrapeVideoCards(String searchQuery) {
        List<VideoCard> videoCards = new ArrayList<>();
        
        try {
            String searchUrl = BASE_URL + "/s?k=" + searchQuery.replace(" ", "+");
            logger.info("Navigating to: {}", searchUrl);
            driver.get(searchUrl);
            
            // Wait for search results to load
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("div[data-component-type='s-search-result']")));
            
            // Find all product items
            List<WebElement> productElements = driver.findElements(
                By.cssSelector("div[data-component-type='s-search-result']"));
            
            logger.info("Found {} product elements", productElements.size());
            
            for (WebElement productElement : productElements) {
                try {
                    VideoCard card = extractVideoCardInfo(productElement);
                    if (card != null && card.getName() != null && card.getPrice() != null) {
                        videoCards.add(card);
                    }
                } catch (Exception e) {
                    logger.warn("Failed to extract product info: {}", e.getMessage());
                }
            }
            
            logger.info("Successfully scraped {} video cards from Amazon", videoCards.size());
            
        } catch (Exception e) {
            logger.error("Error scraping Amazon: {}", e.getMessage(), e);
        }
        
        return videoCards;
    }
    
    private VideoCard extractVideoCardInfo(WebElement productElement) {
        VideoCard card = new VideoCard();
        card.setVendor(VENDOR_NAME);
        card.setCurrency("USD");
        
        try {
            // Extract product name
            WebElement titleElement = productElement.findElement(
                By.cssSelector("h2 a span"));
            card.setName(titleElement.getText());
            
            // Extract product URL
            WebElement linkElement = productElement.findElement(By.cssSelector("h2 a"));
            String relativeUrl = linkElement.getAttribute("href");
            card.setUrl(relativeUrl.contains("http") ? relativeUrl : BASE_URL + relativeUrl);
            
            // Extract price
            try {
                WebElement priceElement = productElement.findElement(
                    By.cssSelector("span.a-price span.a-offscreen"));
                String priceText = priceElement.getAttribute("textContent")
                    .replace("$", "")
                    .replace(",", "")
                    .trim();
                card.setPrice(new BigDecimal(priceText));
                card.setInStock(true);
            } catch (Exception e) {
                logger.debug("No price found for product, may be out of stock");
                card.setInStock(false);
            }
            
        } catch (Exception e) {
            logger.debug("Failed to extract some fields: {}", e.getMessage());
            return null;
        }
        
        return card;
    }
    
    @Override
    public String getVendorName() {
        return VENDOR_NAME;
    }
}
