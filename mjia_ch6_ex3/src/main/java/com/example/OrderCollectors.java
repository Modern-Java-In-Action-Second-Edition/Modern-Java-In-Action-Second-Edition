package com.example;

import java.util.stream.Collector;

public final class OrderCollectors {

    private OrderCollectors() {
    }

    public static Collector<Order, ?, OrderSummary> summarizingOrders() {
        return Collector.of(
                OrderAccumulator::new,
                OrderAccumulator::add,
                OrderAccumulator::combine,
                OrderAccumulator::finish
        );
    }
}
