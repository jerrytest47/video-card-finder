package com.videocards;

import com.videocards.comparison.VideoCardComparator;
import com.videocards.model.VideoCard;
import com.videocards.scraper.AmazonScraper;
import com.videocards.scraper.NeweggScraper;
import com.videocards.scraper.VideoCardScraper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Main application entry point for the Video Card Finder.
 */
public class Main {
    
    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    
    public static void main(String[] args) {
        logger.info("Starting Video Card Finder...");
        
        Scanner scanner = new Scanner(System.in);
        
        // Get search query from user
        System.out.print("Enter video card search query (e.g., 'RTX 4090', 'RX 7900 XTX'): ");
        String searchQuery = scanner.nextLine().trim();
        
        if (searchQuery.isEmpty()) {
            searchQuery = "RTX 4090";
            System.out.println("Using default search query: " + searchQuery);
        }
        
        List<VideoCard> allCards = new ArrayList<>();
        List<VideoCardScraper> scrapers = new ArrayList<>();
        
        try {
            // Initialize scrapers
            logger.info("Initializing scrapers...");
            scrapers.add(new AmazonScraper());
            scrapers.add(new NeweggScraper());
            
            System.out.println("\nSearching for: " + searchQuery);
            System.out.println("=====================================\n");
            
            // Scrape from each vendor
            for (VideoCardScraper scraper : scrapers) {
                try {
                    System.out.println("Scraping " + scraper.getVendorName() + "...");
                    List<VideoCard> cards = scraper.scrapeVideoCards(searchQuery);
                    allCards.addAll(cards);
                    System.out.println("Found " + cards.size() + " cards from " + scraper.getVendorName());
                } catch (Exception e) {
                    logger.error("Error scraping {}: {}", scraper.getVendorName(), e.getMessage(), e);
                    System.err.println("Error scraping " + scraper.getVendorName() + ": " + e.getMessage());
                }
            }
            
            System.out.println("\nTotal cards found: " + allCards.size());
            
            // Compare and display results
            if (!allCards.isEmpty()) {
                VideoCardComparator.printComparisonReport(allCards);
            } else {
                System.out.println("\nNo video cards found. Try a different search query.");
            }
            
        } catch (Exception e) {
            logger.error("Fatal error in main application: {}", e.getMessage(), e);
            System.err.println("An error occurred: " + e.getMessage());
        } finally {
            // Clean up all scrapers
            for (VideoCardScraper scraper : scrapers) {
                try {
                    scraper.close();
                } catch (Exception e) {
                    logger.error("Error closing scraper: {}", e.getMessage());
                }
            }
            scanner.close();
        }
        
        logger.info("Video Card Finder completed.");
    }
}
