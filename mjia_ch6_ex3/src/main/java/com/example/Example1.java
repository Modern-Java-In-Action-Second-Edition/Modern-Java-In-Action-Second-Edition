package com.example;

import java.math.BigDecimal;
import java.util.List;

public class Example1 {
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order(new BigDecimal("10.00"), true),
                new Order(new BigDecimal("20.00"), true),
                new Order(new BigDecimal("30.00"), false),
                new Order(new BigDecimal("15.50"), true)
        );

        OrderSummary summary = orders.stream()
                .filter(Order::isCompleted)
                .collect(OrderCollectors.summarizingOrders());

        System.out.println("Summary: " + summary);
    }
}
