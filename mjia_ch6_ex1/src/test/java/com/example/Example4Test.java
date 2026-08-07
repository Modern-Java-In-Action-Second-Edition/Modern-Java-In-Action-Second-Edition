package com.example;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class Example4Test {

    @Test
    void testGetAvailableProductsUnderPrice() {
        Example4.Product p1 = new Example4.Product(1L, "Laptop", true, 10, new BigDecimal("1200.00")); // Too expensive
        Example4.Product p2 = new Example4.Product(2L, "Mouse", true, 50, new BigDecimal("25.00"));    // Valid
        Example4.Product p3 = new Example4.Product(3L, "Keyboard", true, 0, new BigDecimal("45.00")); // Out of stock
        Example4.Product p4 = new Example4.Product(4L, "Monitor", false, 20, new BigDecimal("150.00")); // Inactive
        Example4.Product p5 = new Example4.Product(5L, "USB Cable", true, 100, new BigDecimal("10.00")); // Valid
        Example4.Product p6 = new Example4.Product(6L, "Headphones", true, 15, new BigDecimal("49.99")); // Valid

        List<Example4.Product> products = List.of(p1, p2, p3, p4, p5, p6);

        Map<Long, Example4.Product> result = Example4.getAvailableProductsUnderPrice(products);

        assertEquals(3, result.size());
        assertTrue(result.containsKey(2L));
        assertTrue(result.containsKey(5L));
        assertTrue(result.containsKey(6L));
        assertEquals("Mouse", result.get(2L).name());
    }
}
