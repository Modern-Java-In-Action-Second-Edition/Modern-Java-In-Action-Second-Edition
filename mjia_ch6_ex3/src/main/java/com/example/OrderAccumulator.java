package com.example;

import java.math.BigDecimal;

public class OrderAccumulator {

    private long orderCount;
    private BigDecimal totalValue = BigDecimal.ZERO;

    public void add(Order order) {
        orderCount++;
        totalValue = totalValue.add(order.value());
    }

    public OrderAccumulator combine(OrderAccumulator other) {
        orderCount += other.orderCount;
        totalValue = totalValue.add(other.totalValue);
        return this;
    }

    public OrderSummary finish() {
        return new OrderSummary(orderCount, totalValue);
    }
}
