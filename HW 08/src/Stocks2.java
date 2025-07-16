import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.Scanner;
import java.util.Arrays;
import java.util.ArrayList;
import java.io.*;
import java.util.*;

/**
 * HW-08 -- Stocks
 * The program works with a selection of stocks from the stock market.
 *
 * @author Aneesh Krishna Parthasarathy
 * @version 10-15-2024
 */
public class Stocks {

    private static final String INVALID_SECTOR = "Sector must be one of the following: Technology, Consumer" +
            " Discretionary, " +
            "Communication Services, Financials, Healthcare, Consumer Staples, Energy, Industrials, Utilities";
    private static final String INVALID_MARKET_CAPITALIZATION = "Market Capitalization must end in either B" +
            " for Billion or T for Trillion";
    private static final String INVALID_CURRENT_PRICE = "Current Price must be between 0.01 and 10000 inclusive";
    private static final String INVALID_PRICE_TO_EARNINGS = "Price To Earnings must be between 1 and 100 inclusive";

    private List<String[]> stockData;

    public Stocks() {
        stockData = new ArrayList<>();
        bringStockData();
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

        stocks.makeSectorFile(sector);
        stocks.makePriceToEarningsFile(priceToEarnings, greaterThan);
        stocks.makeSortedMarketCapFile();
        stocks.makeSortedCompanyNameFile();
    }

    private void bringStockData() {
        try (BufferedReader reader = new BufferedReader(new FileReader("stockData.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                stockData.add(line.split(","));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void makeSectorFile(String sector) {
        try (BufferedWriter write = new BufferedWriter(new FileWriter("sectors.txt"))) {
            for (String[] stock : stockData) {
                if (stock[2].equals(sector)) {
                    write.write(stock[0] + " | " + stock[4]);
                    write.newLine();
                }
            }
            write.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void makePriceToEarningsFile(double priceToEarnings, boolean greaterThan) {
        try (BufferedWriter write = new BufferedWriter(new FileWriter("priceToEarnings.txt"))) {
            for (String[] stock : stockData) {
                double peRatio = Double.parseDouble(stock[5]);
                if ((greaterThan && peRatio >= priceToEarnings) || (!greaterThan && peRatio < priceToEarnings)) {
                    write.write(stock[0] + " | " + stock[4]);
                    write.newLine();
                }
            }
            write.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void makeSortedMarketCapFile() {
        List<String[]> stocksSorted = new ArrayList<>(stockData);
        for (int i = 0; i < stocksSorted.size() - 1; i++) {
            for (int j = 0; j < stocksSorted.size() - i - 1; j++) {
                if (marketCapComparision(stocksSorted.get(j)[3], stocksSorted.get(j + 1)[3]) > 0) {
                    String[] middle = stocksSorted.get(j);
                    stocksSorted.set(j, stocksSorted.get(j + 1));
                    stocksSorted.set(j + 1, middle);
                }
            }
        }
        try (BufferedWriter write = new BufferedWriter(new FileWriter("sortedMarketCap.txt"))) {
            for (String[] stock : stocksSorted) {
                write.write(stock[0] + " | " + stock[4]);
                write.newLine();
            }
            write.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private int marketCapComparision(String cap1, String cap2) {
        double value1 = Double.parseDouble(cap1.substring(0, cap1.length() - 1));
        double value2 = Double.parseDouble(cap2.substring(0, cap2.length() - 1));
        char unit1 = cap1.charAt(cap1.length() - 1);
        char unit2 = cap2.charAt(cap2.length() - 1);
        if (unit1 == 'T' && unit2 == 'B')
            return 1;
        if (unit1 == 'B' && unit2 == 'T')
            return -1;
        return Double.compare(value1, value2);
    }

    public void makeSortedCompanyNameFile() {
        List<String[]> stocksSorted2 = new ArrayList<>(stockData);
        for (int i = 0; i < stocksSorted2.size() - 1; i++) {
            for (int j = 0; j < stocksSorted2.size() - i - 1; j++) {
                if (stocksSorted2.get(j)[1].compareTo(stocksSorted2.get(j + 1)[1]) < 0) {
                    String[] inter = stocksSorted2.get(j);
                    stocksSorted2.set(j, stocksSorted2.get(j + 1));
                    stocksSorted2.set(j + 1, inter);
                }
            }
        }

        try (BufferedWriter write = new BufferedWriter(new FileWriter("sortedCompanyName.txt"))) {
            for (String[] stock : stocksSorted2) {
                write.write(stock[0] + " | " + stock[4]);
                write.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void validateInput(String sector, String marketCapitalization, double currentPrice, double priceToEarnings)
            throws InvalidInputException {
        String[] validSectors = {"Technology", "Consumer Discretionary", "Communication Services",
                "Financials", "Healthcare", "Consumer Staples", "Energy", "Industrials", "Utilities"};
        if (!Arrays.asList(validSectors).contains(sector)) {
            throw new InvalidInputException(INVALID_SECTOR);
        }
        if (!marketCapitalization.endsWith("T") && !marketCapitalization.endsWith("B")) {
            throw new InvalidInputException(INVALID_MARKET_CAPITALIZATION);
        }
        if ((currentPrice > 10000) || (currentPrice < 0.01)) {
            throw new InvalidInputException(INVALID_CURRENT_PRICE);
        }
        if (priceToEarnings > 100 || priceToEarnings < 1) {
            throw new InvalidInputException(INVALID_PRICE_TO_EARNINGS);
        }
    }
}