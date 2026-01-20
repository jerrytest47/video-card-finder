# Video Card Finder

A Java-based web scraper that uses Selenium to find and compare video cards across multiple online retailers.

## Features

- **Multi-Vendor Scraping**: Automatically scrapes video card listings from Amazon, Newegg, and other retailers
- **Price Comparison**: Compares prices across vendors to help you find the best deals
- **Rich Data Model**: Captures product name, price, availability, specifications, and URLs
- **Extensible Architecture**: Easy to add new retailers by implementing the `VideoCardScraper` interface
- **Automated Browser Control**: Uses Selenium WebDriver with automatic driver management
- **Comparison Reports**: Generates formatted reports showing price differences and potential savings

## Project Structure

```
video-card-finder/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── videocards/
│   │   │           ├── Main.java                    # Application entry point
│   │   │           ├── model/
│   │   │           │   └── VideoCard.java           # Video card data model
│   │   │           ├── scraper/
│   │   │           │   ├── VideoCardScraper.java    # Scraper interface
│   │   │           │   ├── BaseScraper.java         # Base scraper with common functionality
│   │   │           │   ├── AmazonScraper.java       # Amazon implementation
│   │   │           │   └── NeweggScraper.java       # Newegg implementation
│   │   │           ├── comparison/
│   │   │           │   └── VideoCardComparator.java # Comparison utilities
│   │   │           └── util/                        # Utility classes
│   │   └── resources/
│   │       └── application.properties               # Configuration
│   └── test/
│       ├── java/                                    # Test classes
│       └── resources/                               # Test resources
├── pom.xml                                          # Maven configuration
├── .gitignore
└── README.md
```

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Chrome browser (for Selenium)

## Installation

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd video-card-finder
   ```

2. Build the project:
   ```bash
   mvn clean install
   ```

## Usage

### Running the Application

1. Run using Maven:
   ```bash
   mvn exec:java -Dexec.mainClass="com.videocards.Main"
   ```

2. Or compile and run:
   ```bash
   mvn package
   java -jar target/video-card-finder-1.0-SNAPSHOT.jar
   ```

3. Enter your search query when prompted (e.g., "RTX 4090", "RX 7900 XTX")

### Example Output

```
Enter video card search query (e.g., 'RTX 4090', 'RX 7900 XTX'): RTX 4090

Searching for: RTX 4090
=====================================

Scraping Amazon...
Found 15 cards from Amazon
Scraping Newegg...
Found 12 cards from Newegg

Total cards found: 27

========================================
VIDEO CARD PRICE COMPARISON REPORT
========================================

Model: nvidia geforce rtx 4090 24gb
----------------------------------------
  Newegg         | $1599.99 | In Stock
  Amazon         | $1649.99 | In Stock
  Potential Savings: $50.00

...
```

## Configuration

Edit `src/main/resources/application.properties` to customize:

```properties
# Scraper timeouts
scraper.timeout.seconds=10
scraper.page.load.timeout.seconds=30

# Enable headless mode (no browser window)
scraper.headless.mode=false

# Default search query
search.default.query=RTX 4090
```

## Adding New Retailers

To add a new retailer scraper:

1. Create a new class extending `BaseScraper`:
   ```java
   public class BestBuyScraper extends BaseScraper {
       @Override
       public List<VideoCard> scrapeVideoCards(String searchQuery) {
           // Implementation
       }
       
       @Override
       public String getVendorName() {
           return "Best Buy";
       }
   }
   ```

2. Add the scraper to the main application in `Main.java`:
   ```java
   scrapers.add(new BestBuyScraper());
   ```

## Dependencies

- **Selenium WebDriver** (4.16.1) - Browser automation
- **WebDriverManager** (5.6.3) - Automatic driver management
- **TestNG** (7.8.0) - Testing framework
- **Gson** (2.10.1) - JSON processing
- **SLF4J + Logback** - Logging
- **Apache Commons Lang** (3.14.0) - Utility functions

## Important Notes

### Web Scraping Considerations

- **Terms of Service**: Always review and comply with the terms of service of websites you scrape
- **Rate Limiting**: Implement delays between requests to avoid overwhelming servers
- **Dynamic Content**: Website structures change frequently; scrapers may need updates
- **Legal Compliance**: Ensure your use complies with local laws and regulations

### Limitations

- Scraper selectors may break if websites update their HTML structure
- Some retailers may block automated access
- Results depend on website availability and response times

## Troubleshooting

### Chrome Driver Issues
If you encounter Chrome driver errors:
```bash
# WebDriverManager should handle this automatically, but if issues persist:
# Download the appropriate ChromeDriver from https://chromedriver.chromium.org/
```

### Build Errors
```bash
# Clean and rebuild
mvn clean install -U
```

### Selenium Timeouts
Increase timeout values in `application.properties` or `BaseScraper.java`

## Contributing

1. Fork the repository
2. Create a feature branch
3. Add tests for new functionality
4. Submit a pull request

## License

This project is provided as-is for educational purposes.

## Disclaimer

This tool is intended for educational and personal use only. Users are responsible for ensuring their use complies with applicable laws and website terms of service. The authors are not responsible for any misuse of this software.
