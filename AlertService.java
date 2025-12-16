package service;

import java.io.FileWriter;
import java.io.IOException;

public class AlertService implements PriceObserver {

    private double profitThreshold;
    private double lossThreshold;

    public AlertService(double profitThreshold,
                        double lossThreshold) {
        this.profitThreshold = profitThreshold;
        this.lossThreshold = lossThreshold;
    }

    @Override
    public void update(String symbol,
                       double pnlPercentage) {

        try (FileWriter writer = new FileWriter("alerts.txt", true)) {

            if (pnlPercentage >= profitThreshold) {
                writer.write("PROFIT ALERT: " + symbol +
                        " profit = " + pnlPercentage + "%\n");
            }

            if (pnlPercentage <= -lossThreshold) {
                writer.write("LOSS ALERT: " + symbol +
                        " loss = " + pnlPercentage + "%\n");
            }

        } catch (IOException e) {
            System.out.println("Error writing alerts");
        }
    }
}
