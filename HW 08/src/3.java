/**
 * Stocks.java - processes a collection of stocks
 * @author Aneesh, HW 08
 * @version 10-15-2024
 */
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Stocks {

    private static final String INVALID_SECTOR = "Sector must be one of the following: Technology, " +
            "Consumer Discretionary, Communication Services, Financials, Healthcare, Consumer Staples, " +
            "Energy, Industrials, Utilities";
    private static final String INVALID_MARKET_CAPITALIZATION = "Market Capitalization must end in either B for " +
            "Billion or T for Trillion";
    private static final String INVALID_CURRENT_PRICE = "Current Price must be between 0.01 and 10000 inclusive";
    private static final String INVALID_PRICE_TO_EARNINGS = "Price To Earnings must be between 1 and 100 inclusive";

    private List<Stock> stockList = new ArrayList<>();

    public void makeSectorFile(String sector) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("sectors.txt"))) {
            for (Stock stock : stockList) {
                if (stock.getSector().equalsIgnoreCase(sector)) {
                    writer.write(stock.getTicker() + " | " + stock.getCurrentPrice());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void makePriceToEarningsFile(double priceToEarnings, boolean greaterThan) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("priceToEarnings.txt"))) {
            for (Stock stock : stockList) {
                if ((greaterThan && stock.getPriceToEarnings() >= priceToEarnings)
                        || (!greaterThan && stock.getPriceToEarnings() < priceToEarnings)) {
                    writer.write(stock.getTicker() + " | " + stock.getCurrentPrice());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void makeSortedMarketCapFile() {
        List<Stock> sortedStocks = new ArrayList<>(stockList);
        sortedStocks.sort(Comparator.comparingDouble(Stock::getMarketCapitalization));

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("sortedMarketCap.txt"))) {
            for (Stock stock : sortedStocks) {
                writer.write(stock.getTicker() + " | " + stock.getCurrentPrice());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void makeSortedCompanyNameFile() {
        List<Stock> sortedStocks = new ArrayList<>(stockList);
        sortedStocks.sort((s1, s2) -> s2.getTicker().compareTo(s1.getTicker()));

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("sortedCompanyName.txt"))) {
            for (Stock stock : sortedStocks) {
                writer.write(stock.getTicker() + " | " + stock.getCurrentPrice());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void validateInput(String sector, String marketCapitalization, double currentPrice, double priceToEarnings)
            throws InvalidInputException {
        List<String> validSectors = Arrays.asList("Technology", "Consumer Discretionary", "Communication Services",
                "Financials", "Healthcare", "Consumer Staples", "Energy", "Industrials", "Utilities");

        if (!validSectors.contains(sector)) {
            throw new InvalidInputException(INVALID_SECTOR);
        }

        if (!marketCapitalization.endsWith("B") && !marketCapitalization.endsWith("T")) {
            throw new InvalidInputException(INVALID_MARKET_CAPITALIZATION);
        }

        if (currentPrice < 0.01 || currentPrice > 10000) {
            throw new InvalidInputException(INVALID_CURRENT_PRICE);
        }

        if (priceToEarnings < 1 || priceToEarnings > 100) {
            throw new InvalidInputException(INVALID_PRICE_TO_EARNINGS);
        }
    }

    public static void main(String[] args) {
    }
}

class Stock {
    private String ticker;
    private String sector;
    private double currentPrice;
    private double priceToEarnings;
    private double marketCapitalization;

    public Stock(String ticker, String sector, double currentPrice, double priceToEarnings,
                 double marketCapitalization) {
        this.ticker = ticker;
        this.sector = sector;
        this.currentPrice = currentPrice;
        this.priceToEarnings = priceToEarnings;
        this.marketCapitalization = marketCapitalization;
    }

    public String getTicker() {
        return ticker;
    }

    public String getSector() {
        return sector;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public double getPriceToEarnings() {
        return priceToEarnings;
    }

    public double getMarketCapitalization() {
        return marketCapitalization;
    }
}