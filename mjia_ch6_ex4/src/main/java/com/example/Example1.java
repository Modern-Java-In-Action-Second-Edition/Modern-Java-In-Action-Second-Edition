package com.example;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Gatherers;

public class Example1 {

    public List<StockLevel> getLowStockHistory(List<StockMovement> movements) {
        return movements.stream()
            .sorted(Comparator.comparing(StockMovement::recordedAt))
            .gather(
                Gatherers.scan(
                    () -> new StockLevel(Instant.MIN, 0),
                    (level, movement) -> new StockLevel(
                        movement.recordedAt(),
                        level.quantity() + movement.quantityChange()
                    )
                ))
            .filter(level -> level.quantity() < 10)
            .toList();
    }
}
