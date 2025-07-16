import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/**
 * HW-10 -- StockGame
 * <p>
 * This program creates a Stock Game
 *
 * @author Aneesh Krishna Parthasarathy, L04
 * @version October 31, 2024
 */
public class StockGame extends Thread {
    private static double stockPrice = 100.0;
    private static int availableShares = 100;
    private static int tradeCount = 0;
    private String name;
    private int numShares = 0;
    private String fileName;

    public StockGame(String name, String fileName) {
        this.name = name;
        this.fileName = fileName;
        this.numShares = 0;
    }

    private void initializeOrder(String info) {
        String[] split = info.split(",");
        if (split.length != 2) {
            System.out.println("Error, invalid input!");
            return;
        }
        String buyOrSell = split[0];
        int shareTradeAmount;
        try {
            shareTradeAmount = Integer.parseInt(split[1]);
        } catch (NumberFormatException nfe) {
            System.out.println("Error, invalid input!");
            return;
        }
        synchronized (StockGame.class) {
            System.out.println("----------");
            System.out.println("Stock Price: " + stockPrice);
            System.out.println("Available Shares: " + availableShares);
            System.out.println("Trade Number: " + (tradeCount + 1));
            System.out.println("Name: " + name);

            if (buyOrSell.equals("BUY")) {
                if (shareTradeAmount > availableShares) {
                    System.out.println("Insufficient shares available, cancelling order...");
                    return;
                } else {
                    numShares += shareTradeAmount;
                    availableShares -= shareTradeAmount;
                    stockPrice += 1.5 * shareTradeAmount;
                    System.out.println("Purchasing " + shareTradeAmount + " shares at " + stockPrice + "...");
                }
            } else if (buyOrSell.equals("SELL")) {
                if (shareTradeAmount > numShares) {
                    System.out.println("Insufficient owned shares, cancelling order...");
                    return;
                } else {
                    numShares -= shareTradeAmount;
                    availableShares += shareTradeAmount;
                    stockPrice -= 2.0 * shareTradeAmount;
                    System.out.println("Selling " + shareTradeAmount + " shares at " + stockPrice + "...");
                }
            } else {
                System.out.println("Error, invalid input!");
                return;
            }
            tradeCount++;
        }
    }

    public void run() {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String info = "";
            while ((info = br.readLine()) != null) {
                initializeOrder(info);
            }
        } catch (IOException io) {
            System.out.println("Error processing input from: " + fileName);
        }
    }

    public static void main(String[] args) {
        try {
            // Write to TraderOneMoves.txt
            List<String> traderOneMoves = List.of(
                    "BUY,5",
                    "SELL,3",
                    "BUY,16",
                    "BUY,4",
                    "SELL,2"
            );
            Files.write(Paths.get("TraderOneMoves.txt"), traderOneMoves);

            // Write to TraderTwoMoves.txt
            List<String> traderTwoMoves = List.of(
                    "BUY,8",
                    "BUY,10",
                    "BUY,7",
                    "SELL,9"
            );
            Files.write(Paths.get("TraderTwoMoves.txt"), traderTwoMoves);

            // Run the stock game
            StockGame[] stockTraders = {
                    new StockGame("Xander", "TraderOneMoves.txt"),
                    new StockGame("Afua", "TraderTwoMoves.txt")
            };

            for (int i = 0; i < stockTraders.length; i++) {
                stockTraders[i].start();
            }
            for (int i = 0; i < stockTraders.length; i++) {
                stockTraders[i].join();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}