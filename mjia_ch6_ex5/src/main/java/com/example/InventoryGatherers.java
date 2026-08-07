package com.example;

import java.util.function.Supplier;
import java.util.stream.Gatherer;

final class InventoryGatherers {

    private InventoryGatherers() {
    }

    static Gatherer<StockLevel, ?, InventoryAlert> stockAlerts(int threshold) {
        Supplier<InventoryAlertState> initializer = InventoryAlertState::new;

        var integrator = new InventoryAlertIntegrator(threshold);

        return Gatherer.ofSequential(initializer, integrator);
    }
}
