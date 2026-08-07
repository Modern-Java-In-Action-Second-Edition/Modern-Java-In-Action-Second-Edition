package com.example;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class Example3Test {

    @Test
    void testGetMarketingRecipients() {
        Example3.Customer c1 = new Example3.Customer(true, "alice@example.com");
        Example3.Customer c2 = new Example3.Customer(true, "bob@example.com");
        Example3.Customer c3 = new Example3.Customer(true, "charlie@example.com");
        Example3.Customer c4 = new Example3.Customer(false, "david@example.com");
        Example3.Customer c5 = new Example3.Customer(true, null);
        Example3.Customer c6 = new Example3.Customer(true, "EVE@EXAMPLE.COM");

        List<Example3.Order> orders = List.of(
            new Example3.Order(true, new BigDecimal("150.00"), c1),  // Valid
            new Example3.Order(true, new BigDecimal("50.00"), c2),   // Too cheap
            new Example3.Order(false, new BigDecimal("200.00"), c3), // Unpaid
            new Example3.Order(true, new BigDecimal("120.00"), c4),  // No marketing
            new Example3.Order(true, new BigDecimal("130.00"), c5),  // Null email
            new Example3.Order(true, new BigDecimal("140.00"), c6)   // Valid (uppercase)
        );

        Set<String> result = Example3.getMarketingRecipients(orders);

        assertEquals(Set.of("alice@example.com", "eve@example.com"), result);
    }
}
