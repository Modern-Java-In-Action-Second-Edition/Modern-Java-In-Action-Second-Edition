package com.example;

import org.junit.jupiter.api.Test;
import java.time.Instant;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Example1Test {

    @Test
    public void testGetLowStockHistory() {
        Example1 example = new Example1();
        Instant now = Instant.now();
        
        List<StockMovement> movements = List.of(
            new StockMovement(now.minusSeconds(100), 5),
            new StockMovement(now.minusSeconds(50), 6),
            new StockMovement(now, -3)
        );

        List<StockLevel> result = example.getLowStockHistory(movements);

        assertEquals(2, result.size());
        assertEquals(5, result.get(0).quantity());
        assertEquals(now.minusSeconds(100), result.get(0).recordedAt());
        assertEquals(8, result.get(1).quantity());
        assertEquals(now, result.get(1).recordedAt());
    }

    @Test
    public void testEmptyMovements() {
        Example1 example = new Example1();
        List<StockLevel> result = example.getLowStockHistory(List.of());
        assertEquals(0, result.size());
    }
}