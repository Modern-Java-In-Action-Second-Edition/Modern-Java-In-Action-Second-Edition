package com.example;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderCollectorsTest {

    @Test
    void testSummarizingOrdersEmpty() {
        OrderSummary summary = Stream.<Order>empty()
                .collect(OrderCollectors.summarizingOrders());

        assertEquals(0, summary.orderCount());
        assertEquals(BigDecimal.ZERO, summary.totalValue());
    }

    @Test
    void testSummarizingOrdersSingle() {
        OrderSummary summary = Stream.of(new Order(new BigDecimal("100.50"), true))
                .collect(OrderCollectors.summarizingOrders());

        assertEquals(1, summary.orderCount());
        assertEquals(new BigDecimal("100.50"), summary.totalValue());
    }

    @Test
    void testSummarizingOrdersMultiple() {
        List<Order> orders = List.of(
                new Order(new BigDecimal("10.00"), true),
                new Order(new BigDecimal("20.00"), true),
                new Order(new BigDecimal("30.00"), false),
                new Order(new BigDecimal("15.50"), true)
        );

        OrderSummary summary = orders.stream()
                .filter(Order::isCompleted)
                .collect(OrderCollectors.summarizingOrders());

        assertEquals(3, summary.orderCount());
        assertEquals(new BigDecimal("45.50"), summary.totalValue());
    }

    @Test
    void testSummarizingOrdersParallel() {
        List<Order> orders = List.of(
                new Order(new BigDecimal("10.00"), true),
                new Order(new BigDecimal("20.00"), true),
                new Order(new BigDecimal("30.00"), true),
                new Order(new BigDecimal("40.00"), true),
                new Order(new BigDecimal("50.00"), true)
        );

        OrderSummary summary = orders.parallelStream()
                .collect(OrderCollectors.summarizingOrders());

        assertEquals(5, summary.orderCount());
        assertEquals(new BigDecimal("150.00"), summary.totalValue());
    }
}
