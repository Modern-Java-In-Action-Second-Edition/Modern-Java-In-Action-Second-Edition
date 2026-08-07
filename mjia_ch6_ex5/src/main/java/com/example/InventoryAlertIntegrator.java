package com.example;

import java.util.stream.Gatherer;

final class InventoryAlertIntegrator
        implements Gatherer.Integrator<
            InventoryAlertState,
            StockLevel,
            InventoryAlert
        > {

    private final int threshold;

    InventoryAlertIntegrator(int threshold) {
        this.threshold = threshold;
    }

    @Override
    public boolean integrate(
            InventoryAlertState state,
            StockLevel level,
            Gatherer.Downstream<? super InventoryAlert> downstream) {

        boolean currentlyLow =
            level.quantity() < threshold;

        if (currentlyLow == state.low) {
            return true;
        }

        state.low = currentlyLow;

        InventoryAlert alert = new InventoryAlert(
            level.recordedAt(),
            level.quantity(),
            currentlyLow
                ? AlertType.LOW_STOCK
                : AlertType.STOCK_RECOVERED
        );

        return downstream.push(alert);
    }
}
