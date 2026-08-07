package com.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Example1Test {

    @Test
    void testCountOrdersByStatus() {
        List<Order> orders = List.of(
                new Order(1, OrderStatus.ORDERED),
                new Order(2, OrderStatus.DELIVERED),
                new Order(3, OrderStatus.ORDERED),
                new Order(4, OrderStatus.CANCELLED),
                new Order(5, OrderStatus.DELIVERED)
        );

        Map<OrderStatus, Long> result = Example1.countOrdersByStatus(orders);

        assertEquals(2L, result.get(OrderStatus.ORDERED));
        assertEquals(2L, result.get(OrderStatus.DELIVERED));
        assertEquals(1L, result.get(OrderStatus.CANCELLED));
        assertEquals(3, result.size());
    }
}
