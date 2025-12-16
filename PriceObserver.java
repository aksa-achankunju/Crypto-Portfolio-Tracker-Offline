package service;

public interface PriceObserver {

    void update(String symbol,
                double pnlPercentage);
}
