package com.example;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class Example2Test {

    @Test
    void testGetEmailsByStatus() {
        Customer alice = new Customer("Alice", "alice@example.com");
        Customer bob = new Customer("Bob", "bob@example.com");
        Customer charlie = new Customer("Charlie", "charlie@example.com");

        List<Order> orders = List.of(
                // Active, High Value
                new Order(1, OrderStatus.ACTIVE, true, new BigDecimal("1200.00"), alice),
                // Active, Low Value (Should be filtered out by filtering collector)
                new Order(2, OrderStatus.ACTIVE, true, new BigDecimal("500.00"), bob),
                // Inactive (Should be filtered out by stream filter)
                new Order(3, OrderStatus.ACTIVE, false, new BigDecimal("2000.00"), charlie),
                // Delivered, High Value
                new Order(4, OrderStatus.DELIVERED, true, new BigDecimal("1000.00"), bob),
                // Delivered, High Value (Duplicate email in same status)
                new Order(5, OrderStatus.DELIVERED, true, new BigDecimal("1500.00"), bob)
        );

        Map<OrderStatus, Set<String>> result = Example2.getEmailsByStatus(orders);

        // Check ACTIVE status
        assertTrue(result.containsKey(OrderStatus.ACTIVE));
        assertEquals(Set.of("alice@example.com"), result.get(OrderStatus.ACTIVE));

        // Check DELIVERED status
        assertTrue(result.containsKey(OrderStatus.DELIVERED));
        assertEquals(Set.of("bob@example.com"), result.get(OrderStatus.DELIVERED));

        // CANCELLED should not be in map because no active orders with high value exist for it
        assertFalse(result.containsKey(OrderStatus.CANCELLED));

        // Size check
        assertEquals(2, result.size());
    }
}
