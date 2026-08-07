package com.example;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Gatherers;

public class Example1 {
    public static void main(String[] args) {
        List<StockMovement> movements = List.of(
            new StockMovement(Instant.now().minusSeconds(100), 15),
            new StockMovement(Instant.now().minusSeconds(80), -7),
            new StockMovement(Instant.now().minusSeconds(60), -3),
            new StockMovement(Instant.now().minusSeconds(40), 10),
            new StockMovement(Instant.now().minusSeconds(20), -12)
        );

        List<InventoryAlert> alerts = processMovements(movements, 10);

        alerts.forEach(System.out::println);
    }

    public static List<InventoryAlert> processMovements(List<StockMovement> movements, int threshold) {
        return movements.stream()
            .sorted(Comparator.comparing(StockMovement::recordedAt))
            .gather(Gatherers.scan(
                () -> new StockLevel(Instant.MIN, 0),
                (level, movement) -> new StockLevel(
                    movement.recordedAt(),
                    level.quantity() + movement.quantityChange()
                )
            ))
            .gather(InventoryGatherers.stockAlerts(threshold))
            .toList();
    }
}
