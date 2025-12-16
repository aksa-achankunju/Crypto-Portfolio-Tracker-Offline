package model;

public class SellTrade extends Trade {

    public SellTrade(Crypto crypto, double quantity, double price) {
        super(crypto, quantity, price);
    }

    @Override
    public String getTradeType() {
        return "SELL";
    }
}
