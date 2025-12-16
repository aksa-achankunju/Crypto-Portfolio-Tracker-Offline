package service;

public interface ValuationService {

    double calculatePnL(double quantity,
                        double avgBuyPrice,
                        double marketPrice);

    double calculatePnLPercentage(double pnl,
                                  double totalInvestment);
}
