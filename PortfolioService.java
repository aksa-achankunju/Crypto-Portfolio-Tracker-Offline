package service;

import model.*;
import exception.*;

import java.util.*;

public class PortfolioService {

    private List<Trade> trades;
    private Map<String, Double> marketPrices;
    private ValuationService valuationService;
    private List<PriceObserver> observers = new ArrayList<>();

    public PortfolioService(List<Trade> trades,
                            Map<String, Double> marketPrices,
                            ValuationService valuationService) {
        this.trades = trades;
        this.marketPrices = marketPrices;
        this.valuationService = valuationService;
    }

    // Observer registration
    public void addObserver(PriceObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(String symbol, double pnlPercent) {
        for (PriceObserver observer : observers) {
            observer.update(symbol, pnlPercent);
        }
    }

    public void generateReport() throws SymbolNotFoundException {

        Map<String, List<Trade>> tradeMap = new HashMap<>();

        for (Trade t : trades) {
            String symbol = t.getCrypto().getSymbol();
            tradeMap.putIfAbsent(symbol, new ArrayList<>());
            tradeMap.get(symbol).add(t);
        }

        System.out.println("\n===== PORTFOLIO REPORT =====");

        for (String symbol : tradeMap.keySet()) {

            if (!marketPrices.containsKey(symbol)) {
                throw new SymbolNotFoundException(symbol);
            }

            double totalBuyQty = 0;
            double totalBuyValue = 0;
            double totalSellQty = 0;

            for (Trade t : tradeMap.get(symbol)) {
                if (t instanceof BuyTrade) {
                    totalBuyQty += t.getQuantity();
                    totalBuyValue += t.getQuantity() * t.getPrice();
                } else if (t instanceof SellTrade) {
                    totalSellQty += t.getQuantity();
                }
            }

            double netQty = totalBuyQty - totalSellQty;
            if (netQty <= 0) continue;

            double avgBuyPrice = totalBuyValue / totalBuyQty;
            double marketPrice = marketPrices.get(symbol);

            double pnl = valuationService.calculatePnL(
                    netQty, avgBuyPrice, marketPrice);

            double totalInvestment = avgBuyPrice * netQty;
            double pnlPercent = valuationService
                    .calculatePnLPercentage(pnl, totalInvestment);

            System.out.println("Symbol       : " + symbol);
            System.out.println("Holdings     : " + netQty);
            System.out.println("Avg Buy Price: " + avgBuyPrice);
            System.out.println("Market Price : " + marketPrice);
            System.out.println("P&L          : " + pnl);
            System.out.println("P&L %        : " + pnlPercent + "%");
            System.out.println("---------------------------");

            // Notify observers
            notifyObservers(symbol, pnlPercent);
        }
    }
}
