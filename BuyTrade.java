package model;

public class BuyTrade extends Trade {

    public BuyTrade(Crypto crypto, double quantity, double price) {
        super(crypto, quantity, price);
    }

    @Override
    public String getTradeType() {
        return "BUY";
    }
}
