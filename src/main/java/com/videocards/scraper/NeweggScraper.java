package com.videocards.scraper;

import com.videocards.model.VideoCard;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Scraper for Newegg video card listings.
 * Note: Website structure may change. This is a template implementation.
 */
public class NeweggScraper extends BaseScraper {
    
    private static final String BASE_URL = "https://www.newegg.com";
    private static final String VENDOR_NAME = "Newegg";
    
    @Override
    public List<VideoCard> scrapeVideoCards(String searchQuery) {
        List<VideoCard> videoCards = new ArrayList<>();
        
        try {
            String searchUrl = BASE_URL + "/p/pl?d=" + searchQuery.replace(" ", "+");
            logger.info("Navigating to: {}", searchUrl);
            driver.get(searchUrl);
            
            // Wait for search results to load
            sleep(2000); // Brief wait for dynamic content
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("div.item-cell")));
            
            // Find all product items
            List<WebElement> productElements = driver.findElements(
                By.cssSelector("div.item-cell"));
            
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
            
            logger.info("Successfully scraped {} video cards from Newegg", videoCards.size());
            
        } catch (Exception e) {
            logger.error("Error scraping Newegg: {}", e.getMessage(), e);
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
                By.cssSelector("a.item-title"));
            card.setName(titleElement.getText());
            card.setUrl(titleElement.getAttribute("href"));
            
            // Extract price
            try {
                WebElement priceElement = productElement.findElement(
                    By.cssSelector("li.price-current"));
                String priceText = priceElement.getText()
                    .replace("$", "")
                    .replace(",", "")
                    .replaceAll("[^0-9.]", "")
                    .trim();
                
                if (!priceText.isEmpty()) {
                    card.setPrice(new BigDecimal(priceText));
                    card.setInStock(true);
                }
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
