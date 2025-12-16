package service;

public class SimpleValuationService implements ValuationService {

    @Override
    public double calculatePnL(double quantity,
                               double avgBuyPrice,
                               double marketPrice) {

        return quantity * (marketPrice - avgBuyPrice);
    }

    @Override
    public double calculatePnLPercentage(double pnl,
                                         double totalInvestment) {

        return (pnl / totalInvestment) * 100;
    }
}
