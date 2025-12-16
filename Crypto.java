package model;

public class Crypto extends Asset {

    public Crypto(String symbol) {
        super(symbol);
    }

    @Override
    public String getAssetType() {
        return "CRYPTO";
    }
}
