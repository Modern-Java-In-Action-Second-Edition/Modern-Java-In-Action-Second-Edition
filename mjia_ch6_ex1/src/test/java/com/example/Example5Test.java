package com.example;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class Example5Test {

    @Test
    void testGetUnpaidOverdueInvoicesReport() {
        LocalDate today = LocalDate.now();
        Example5.Invoice i1 = new Example5.Invoice("Customer A", 120.50, today.minusDays(5), false); // Overdue, Unpaid
        Example5.Invoice i2 = new Example5.Invoice("Customer B", 80.00, today.plusDays(2), false);   // Not overdue
        Example5.Invoice i3 = new Example5.Invoice("Customer C", 50.25, today.minusDays(10), true);  // Paid
        Example5.Invoice i4 = new Example5.Invoice("Customer D", 200.00, today.minusDays(2), false); // Overdue, Unpaid
        Example5.Invoice i5 = new Example5.Invoice("Customer A", 120.50, today.minusDays(5), false); // Duplicate

        List<Example5.Invoice> invoices = List.of(i1, i2, i3, i4, i5);

        String result = Example5.getUnpaidOverdueInvoicesReport(invoices);

        // Should be sorted by date: i1 (5 days ago) and i4 (2 days ago)
        // Wait, i1 is 5 days ago, i4 is 2 days ago. Correct.
        // Actually i1 and i5 are the same.
        // i1: Customer A, 120.50, -5 days
        // i4: Customer D, 200.00, -2 days
        // Sorted by date: i1, then i4.
        // Result: "Customer A: 120.50 EUR,Customer D: 200.00 EUR"
        
        assertEquals("Customer A: 120.50 EUR,Customer D: 200.00 EUR", result);
    }
}
