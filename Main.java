import model.*;
import service.*;
import exception.*;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CSVService csvService = new CSVService();

        try {
            System.out.println("Loading trades and prices...");

            List<Trade> trades = csvService.readTrades("trades.csv");
            Map<String, Double> prices = csvService.readPrices("prices.csv");

            ValuationService valuationService =
                    new SimpleValuationService();

            PortfolioService portfolioService =
                    new PortfolioService(trades, prices, valuationService);

            // Observer
            AlertService alertService =
                    new AlertService(10, 5); // 10% profit, 5% loss

            portfolioService.addObserver(alertService);

            while (true) {
                System.out.println("\n==== CRYPTO PORTFOLIO MENU ====");
                System.out.println("1. Show Portfolio Report");
                System.out.println("2. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                if (choice == 1) {
                    portfolioService.generateReport();
                } else if (choice == 2) {
                    System.out.println("Exiting...");
                    break;
                } else {
                    System.out.println("Invalid choice");
                }
            }

        } catch (InvalidTradeException e) {
            System.out.println("Trade Error: " + e.getMessage());
        } catch (SymbolNotFoundException e) {
            System.out.println("Symbol Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("System Error: " + e.getMessage());
        }

        sc.close();
    }
}
