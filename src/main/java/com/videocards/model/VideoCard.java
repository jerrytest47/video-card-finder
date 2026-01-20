package com.videocards.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Represents a video card with its details scraped from online retailers.
 */
public class VideoCard {
    private String name;
    private String model;
    private String manufacturer;
    private BigDecimal price;
    private String currency;
    private String vendor;
    private String url;
    private boolean inStock;
    private LocalDateTime scrapedAt;
    
    // Specifications
    private String chipset;
    private String memory;
    private String memoryType;
    private String coreClock;
    private String boostClock;

    public VideoCard() {
        this.scrapedAt = LocalDateTime.now();
    }

    public VideoCard(String name, BigDecimal price, String vendor, String url) {
        this.name = name;
        this.price = price;
        this.vendor = vendor;
        this.url = url;
        this.scrapedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getVendor() {
        return vendor;
    }

    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public boolean isInStock() {
        return inStock;
    }

    public void setInStock(boolean inStock) {
        this.inStock = inStock;
    }

    public LocalDateTime getScrapedAt() {
        return scrapedAt;
    }

    public void setScrapedAt(LocalDateTime scrapedAt) {
        this.scrapedAt = scrapedAt;
    }

    public String getChipset() {
        return chipset;
    }

    public void setChipset(String chipset) {
        this.chipset = chipset;
    }

    public String getMemory() {
        return memory;
    }

    public void setMemory(String memory) {
        this.memory = memory;
    }

    public String getMemoryType() {
        return memoryType;
    }

    public void setMemoryType(String memoryType) {
        this.memoryType = memoryType;
    }

    public String getCoreClock() {
        return coreClock;
    }

    public void setCoreClock(String coreClock) {
        this.coreClock = coreClock;
    }

    public String getBoostClock() {
        return boostClock;
    }

    public void setBoostClock(String boostClock) {
        this.boostClock = boostClock;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VideoCard videoCard = (VideoCard) o;
        return Objects.equals(name, videoCard.name) &&
               Objects.equals(model, videoCard.model) &&
               Objects.equals(vendor, videoCard.vendor) &&
               Objects.equals(url, videoCard.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, model, vendor, url);
    }

    @Override
    public String toString() {
        return "VideoCard{" +
                "name='" + name + '\'' +
                ", model='" + model + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", price=" + price +
                ", currency='" + currency + '\'' +
                ", vendor='" + vendor + '\'' +
                ", inStock=" + inStock +
                ", chipset='" + chipset + '\'' +
                ", memory='" + memory + '\'' +
                '}';
    }
}
