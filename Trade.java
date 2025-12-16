package model;

public abstract class Trade {

    protected Crypto crypto;
    protected double quantity;
    protected double price;

    public Trade(Crypto crypto, double quantity, double price) {
        this.crypto = crypto;
        this.quantity = quantity;
        this.price = price;
    }

    public Crypto getCrypto() {
        return crypto;
    }

    public double getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    // Polymorphic method
    public abstract String getTradeType();
}
