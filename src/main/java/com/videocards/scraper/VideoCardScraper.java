package com.videocards.scraper;

import com.videocards.model.VideoCard;
import java.util.List;

/**
 * Interface for video card scrapers from different retailers.
 */
public interface VideoCardScraper {
    
    /**
     * Scrapes video cards from the retailer's website based on a search query.
     * 
     * @param searchQuery The search term (e.g., "RTX 4090", "RX 7900 XTX")
     * @return List of video cards found
     */
    List<VideoCard> scrapeVideoCards(String searchQuery);
    
    /**
     * Gets the name of the retailer/vendor this scraper is for.
     * 
     * @return Vendor name
     */
    String getVendorName();
    
    /**
     * Closes the web driver and cleans up resources.
     */
    void close();
}
