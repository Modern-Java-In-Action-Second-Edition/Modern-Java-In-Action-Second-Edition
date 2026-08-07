package com.example;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Example1 {

    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order(1, OrderStatus.ORDERED),
                new Order(2, OrderStatus.DELIVERED),
                new Order(3, OrderStatus.ORDERED),
                new Order(4, OrderStatus.CANCELLED),
                new Order(5, OrderStatus.DELIVERED)
        );

        Map<OrderStatus, Long> orderCountByStatus = countOrdersByStatus(orders);

        System.out.println(orderCountByStatus);
    }

    public static Map<OrderStatus, Long> countOrdersByStatus(List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::status,
                        Collectors.counting()
                ));
    }
}
