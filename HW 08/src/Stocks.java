import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
/**
 * Stocks.java - processes a collection of stocks
 * @author Aneesh, HW 08
 * @version 10-15-2024
 */
import java.util.Scanner;

public class Stocks {

    private static final String INVALID_SECTOR = "Sector must be one of the following: Technology, Consumer" +
            " Discretionary, " +
            "Communication Services, Financials, Healthcare, Consumer Staples, Energy, Industrials, Utilities";
    private static final String INVALID_MARKET_CAPITALIZATION = "Market Capitalization must end in either B" +
            " for Billion or T for Trillion";
    private static final String INVALID_CURRENT_PRICE = "Current Price must be between 0.01 and 10000 inclusive";
    private static final String INVALID_PRICE_TO_EARNINGS = "Price To Earnings must be between 1 and 100 inclusive";

    private ArrayList<Stock> stockList = new ArrayList<>();

    public void validateInput(String sector, String marketCapitalization, double currentPrice, double priceToEarnings)
        throws InvalidInputException {
        String[] validSectors = {"Technology", "Consumer Discretionary", "Communication Services", "Financials",
                "Healthcare", "Consumer Staples", "Energy", "Industrials", "Utilities"};
        boolean validSector = false;
        for (String valid : validSectors) {
            if (sector.equals(valid)) {
                validSector = true;
                break;
            }
        }
        if (!validSector) {
            throw new InvalidInputException(INVALID_SECTOR);
        }
        if (!(marketCapitalization.endsWith("T")) || !marketCapitalization.endsWith("B")) {
            throw new InvalidInputException(INVALID_MARKET_CAPITALIZATION);
        }
        if (currentPrice < 0.01 || currentPrice > 10000) {
            throw new InvalidInputException(INVALID_CURRENT_PRICE);
        }
        if (priceToEarnings < 1 || priceToEarnings > 100) {
            throw new InvalidInputException(INVALID_PRICE_TO_EARNINGS);
        }
    }

    public void makeSectorFile(String sector) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(new File("sectors.txt")));
            for (Stock stock : stockList) {
                if (stock.getSector().equals(sector)) {
                    writer.write(stock.getTicker() + " | " + stock.getCurrentPrice());
                    writer.newLine();
                }
            }
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void makePriceToEarningsFile(double priceToEarnings, boolean greaterThan) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(new File("priceToEarnings.txt")));
            for (Stock stock : stockList) {
                if ((greaterThan && stock.getPriceToEarnings() >= priceToEarnings) ||
                        (!greaterThan && stock.getPriceToEarnings() < priceToEarnings)) {
                    writer.write(stock.getTicker() + " | " + stock.getCurrentPrice());
                    writer.newLine();
                }
            }
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void makeSortedMarketCapFile() {
        try {
            int n = stockList.size();
            for (int i = 0; i < n - 1; i++) {
                int minIndex = i;
                for (int j = i + 1; j < n; j++) {
                    Stock currentStock = stockList.get(j);
                    Stock minStock = stockList.get(minIndex);

                    double currentMarketCap = parseMarketCapitalization(currentStock.getMarketCapitalization());
                    double minMarketCap = parseMarketCapitalization(minStock.getMarketCapitalization());

                    if (currentMarketCap < minMarketCap) {
                        minIndex = j;
                    }
                }
                if (minIndex != i) {
                    Stock temp = stockList.get(i);
                    stockList.set(i, stockList.get(minIndex));
                    stockList.set(minIndex, temp);
                }
            }
            BufferedWriter writer = new BufferedWriter(new FileWriter(new File("sortedMarketCap.txt")));
            for (Stock stock : stockList) {
                writer.write(stock.getTicker() + " | " + stock.getCurrentPrice());
                writer.newLine();
            }
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private double parseMarketCapitalization(String marketCap) {
        if (marketCap.endsWith("B")) {
            return Double.parseDouble(marketCap.substring(0, marketCap.length() - 1)) * 1_000_000_000;
        } else if (marketCap.endsWith("T")) {
            return Double.parseDouble(marketCap.substring(0, marketCap.length() - 1)) * 1_000_000_000_000.0;
        }
        return 0.0;
    }

    public void makeSortedCompanyNameFile() {
        try {
            int n = stockList.size();
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - 1; j++) {
                    Stock s1 = stockList.get(i);
                    Stock s2 = stockList.get(j + 1);
                    if (s1.getCompanyName().compareTo(s2.getCompanyName()) < 0) {
                        stockList.set(j, s2);
                        stockList.set(j + 1, s1);
                    }
                }
            }
            BufferedWriter writer = new BufferedWriter(new FileWriter(new File("sortedCompanyName.txt")));
            for (Stock stock : stockList) {
                writer.write(stock.getTicker() + " | " + stock.getCurrentPrice());
                writer.newLine();
            }
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Stocks stocks = new Stocks();
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the Sector that the company belongs to:");
        String sector = scan.nextLine();

        System.out.println("Enter the company's Market Capitalization:");
        String marketCapitalization = scan.nextLine();

        System.out.println("Enter the Current Price of the company's stock:");
        double currentPrice = scan.nextDouble();

        System.out.println("Will the filter be greater or less than?");
        boolean greaterThan = scan.nextBoolean();

        System.out.println("Enter the Price to Earnings ratio for the company's stock:");
        double priceToEarnings = scan.nextDouble();

        try {
            stocks.validateInput(sector, marketCapitalization, currentPrice, priceToEarnings);
            stocks.makeSectorFile(sector);
            stocks.makePriceToEarningsFile(priceToEarnings, greaterThan);
            stocks.makeSortedMarketCapFile();
            stocks.makeSortedCompanyNameFile();
        } catch(InvalidInputException e) {
            e.printStackTrace();
        }
    }
}

class Stock {
    private String ticker;
    private String marketCapitalization;
    private String sector;
    private String companyName;
    private double currentPrice;
    private double priceToEarnings;

    public Stock(String ticker, String marketCapitalization, String sector, String companyName, double currentPrice,
                 double priceToEarnings) {
        this.ticker = ticker;
        this.marketCapitalization = marketCapitalization;
        this.sector = sector;
        this.companyName = companyName;
        this.currentPrice = currentPrice;
        this.priceToEarnings = priceToEarnings;
    }
    public String getTicker() {
        return ticker;
    }
    public String getMarketCapitalization() {
        return marketCapitalization;
    }
    public String getSector() {
        return sector;
    }
    public String getCompanyName() {
        return companyName;
    }
    public double getCurrentPrice() {
        return currentPrice;
    }
    public double getPriceToEarnings() {
        return priceToEarnings;
    }
}