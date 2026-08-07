package com.example;

import org.junit.jupiter.api.Test;
import java.time.Instant;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class Example1Test {

    @Test
    void testProcessMovementsEmpty() {
        List<StockMovement> movements = List.of();
        List<InventoryAlert> alerts = Example1.processMovements(movements, 10);
        assertTrue(alerts.isEmpty(), "Alerts should be empty for no movements");
    }

    @Test
    void testProcessMovementsTriggersLowStock() {
        Instant now = Instant.now();
        List<StockMovement> movements = List.of(
            new StockMovement(now.minusSeconds(10), 5) // Level 5, threshold 10 -> LOW_STOCK
        );
        List<InventoryAlert> alerts = Example1.processMovements(movements, 10);
        assertEquals(1, alerts.size());
        assertEquals(AlertType.LOW_STOCK, alerts.get(0).type());
        assertEquals(5, alerts.get(0).quantity());
    }

    @Test
    void testProcessMovementsRecovered() {
        Instant now = Instant.now();
        List<StockMovement> movements = List.of(
            new StockMovement(now.minusSeconds(20), 5),  // Level 5 -> LOW_STOCK
            new StockMovement(now.minusSeconds(10), 10)  // Level 15 -> STOCK_RECOVERED
        );
        List<InventoryAlert> alerts = Example1.processMovements(movements, 10);
        assertEquals(2, alerts.size());
        assertEquals(AlertType.LOW_STOCK, alerts.get(0).type());
        assertEquals(AlertType.STOCK_RECOVERED, alerts.get(1).type());
        assertEquals(15, alerts.get(1).quantity());
    }

    @Test
    void testProcessMovementsNoDuplicateAlerts() {
        Instant now = Instant.now();
        List<StockMovement> movements = List.of(
            new StockMovement(now.minusSeconds(30), 5), // Level 5 -> LOW_STOCK
            new StockMovement(now.minusSeconds(20), 2), // Level 7 -> Still LOW_STOCK (no new alert)
            new StockMovement(now.minusSeconds(10), 10) // Level 17 -> STOCK_RECOVERED
        );
        List<InventoryAlert> alerts = Example1.processMovements(movements, 10);
        assertEquals(2, alerts.size());
        assertEquals(AlertType.LOW_STOCK, alerts.get(0).type());
        assertEquals(AlertType.STOCK_RECOVERED, alerts.get(1).type());
    }
}
