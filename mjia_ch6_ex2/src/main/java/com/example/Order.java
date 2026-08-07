package com.example;

import java.math.BigDecimal;

public record Order(int id, OrderStatus status, boolean isActive, BigDecimal total, Customer customer) {
    // Constructor for Example 1 compatibility
    public Order(int id, OrderStatus status) {
        this(id, status, true, BigDecimal.ZERO, null);
    }
}
