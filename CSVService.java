package service;

import model.*;
import exception.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class CSVService {

    // Read trades from CSV file
    public List<Trade> readTrades(String filePath)
            throws Exception {

        List<Trade> trades = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;

        // Skip header
        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            String symbol = data[0];
            String type = data[1];
            double quantity = Double.parseDouble(data[2]);
            double price = Double.parseDouble(data[3]);

            if (quantity <= 0 || price <= 0) {
                throw new InvalidTradeException("Invalid trade data in CSV");
            }

            Crypto crypto = new Crypto(symbol);
            Trade trade;

            if (type.equalsIgnoreCase("BUY")) {
                trade = new BuyTrade(crypto, quantity, price);
            } else if (type.equalsIgnoreCase("SELL")) {
                trade = new SellTrade(crypto, quantity, price);
            } else {
                throw new InvalidTradeException("Unknown trade type");
            }

            trades.add(trade);
        }

        br.close();
        return trades;
    }

    // Read prices from CSV file
    public Map<String, Double> readPrices(String filePath)
            throws Exception {

        Map<String, Double> priceMap = new HashMap<>();
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;

        // Skip header
        br.readLine();

        while ((line = br.readLine()) != null) {
            String[] data = line.split(",");

            String symbol = data[0];
            double price = Double.parseDouble(data[1]);

            priceMap.put(symbol, price);
        }

        br.close();
        return priceMap;
    }
}
