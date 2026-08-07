package com.example;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Example3 {

    public static final BigDecimal HIGH_VALUE_LIMIT = new BigDecimal("1000.00");

    public static Map<OrderStatus, Set<String>> getEmailsByStatus(List<Order> orders) {
        return orders.stream()
                .filter(Order::isActive)
                .filter(order ->
                        order.total().compareTo(HIGH_VALUE_LIMIT) >= 0)
                .collect(Collectors.groupingBy(
                        Order::status,
                        Collectors.mapping(
                                order -> order.customer().email(),
                                Collectors.toSet()
                        )
                ));
    }
}
