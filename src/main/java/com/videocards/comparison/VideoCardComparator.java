package com.videocards.comparison;

import com.videocards.model.VideoCard;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Utility class for comparing video cards across different retailers.
 */
public class VideoCardComparator {
    
    /**
     * Finds the lowest price for each unique video card across all vendors.
     * 
     * @param allCards List of all video cards from all vendors
     * @return Map of card name to lowest price video card
     */
    public static Map<String, VideoCard> findLowestPrices(List<VideoCard> allCards) {
        Map<String, VideoCard> lowestPrices = new HashMap<>();
        
        for (VideoCard card : allCards) {
            if (card.getPrice() == null || card.getName() == null) {
                continue;
            }
            
            String normalizedName = normalizeCardName(card.getName());
            
            if (!lowestPrices.containsKey(normalizedName) ||
                card.getPrice().compareTo(lowestPrices.get(normalizedName).getPrice()) < 0) {
                lowestPrices.put(normalizedName, card);
            }
        }
        
        return lowestPrices;
    }
    
    /**
     * Groups video cards by their normalized name across vendors.
     * 
     * @param allCards List of all video cards
     * @return Map of normalized card name to list of cards from different vendors
     */
    public static Map<String, List<VideoCard>> groupByCardModel(List<VideoCard> allCards) {
        Map<String, List<VideoCard>> grouped = new HashMap<>();
        
        for (VideoCard card : allCards) {
            if (card.getName() == null) {
                continue;
            }
            
            String normalizedName = normalizeCardName(card.getName());
            grouped.computeIfAbsent(normalizedName, k -> new ArrayList<>()).add(card);
        }
        
        return grouped;
    }
    
    /**
     * Sorts video cards by price (ascending).
     * 
     * @param cards List of video cards to sort
     * @return Sorted list
     */
    public static List<VideoCard> sortByPrice(List<VideoCard> cards) {
        return cards.stream()
            .filter(card -> card.getPrice() != null)
            .sorted(Comparator.comparing(VideoCard::getPrice))
            .collect(Collectors.toList());
    }
    
    /**
     * Filters video cards to only include those in stock.
     * 
     * @param cards List of video cards
     * @return Filtered list of in-stock cards
     */
    public static List<VideoCard> filterInStock(List<VideoCard> cards) {
        return cards.stream()
            .filter(VideoCard::isInStock)
            .collect(Collectors.toList());
    }
    
    /**
     * Compares prices for the same card across vendors and returns the savings.
     * 
     * @param cards List of the same card from different vendors
     * @return Price difference between highest and lowest
     */
    public static BigDecimal calculateSavings(List<VideoCard> cards) {
        List<VideoCard> inStockCards = filterInStock(cards);
        
        if (inStockCards.size() < 2) {
            return BigDecimal.ZERO;
        }
        
        BigDecimal minPrice = inStockCards.stream()
            .map(VideoCard::getPrice)
            .filter(Objects::nonNull)
            .min(BigDecimal::compareTo)
            .orElse(BigDecimal.ZERO);
            
        BigDecimal maxPrice = inStockCards.stream()
            .map(VideoCard::getPrice)
            .filter(Objects::nonNull)
            .max(BigDecimal::compareTo)
            .orElse(BigDecimal.ZERO);
            
        return maxPrice.subtract(minPrice);
    }
    
    /**
     * Normalizes card name for comparison (removes extra spaces, converts to lowercase).
     * 
     * @param name Original card name
     * @return Normalized name
     */
    private static String normalizeCardName(String name) {
        return name.toLowerCase()
            .replaceAll("\\s+", " ")
            .trim();
    }
    
    /**
     * Prints a comparison report of video cards grouped by model.
     * 
     * @param allCards List of all video cards
     */
    public static void printComparisonReport(List<VideoCard> allCards) {
        Map<String, List<VideoCard>> grouped = groupByCardModel(allCards);
        
        System.out.println("\n========================================");
        System.out.println("VIDEO CARD PRICE COMPARISON REPORT");
        System.out.println("========================================\n");
        
        for (Map.Entry<String, List<VideoCard>> entry : grouped.entrySet()) {
            String model = entry.getKey();
            List<VideoCard> cards = sortByPrice(filterInStock(entry.getValue()));
            
            if (cards.isEmpty()) {
                continue;
            }
            
            System.out.println("Model: " + model);
            System.out.println("----------------------------------------");
            
            for (VideoCard card : cards) {
                System.out.printf("  %-15s | $%-8.2f | %s%n",
                    card.getVendor(),
                    card.getPrice(),
                    card.isInStock() ? "In Stock" : "Out of Stock");
            }
            
            BigDecimal savings = calculateSavings(entry.getValue());
            if (savings.compareTo(BigDecimal.ZERO) > 0) {
                System.out.printf("  Potential Savings: $%.2f%n", savings);
            }
            
            System.out.println();
        }
    }
}
