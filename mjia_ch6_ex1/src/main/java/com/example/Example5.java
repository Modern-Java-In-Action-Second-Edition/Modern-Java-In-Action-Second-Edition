package com.example;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Example5 {

    public static void main(String[] args) {
        List<Invoice> invoices = List.of(
                new Invoice("Customer A", 120.50, LocalDate.now().minusDays(5), false),
                new Invoice("Customer B", 80.00, LocalDate.now().plusDays(2), false),
                new Invoice("Customer C", 50.25, LocalDate.now().minusDays(10), true),
                new Invoice("Customer D", 200.00, LocalDate.now().minusDays(2), false),
                new Invoice("Customer A", 120.50, LocalDate.now().minusDays(5), false) // Duplicate for distinct check
        );

        String report = getUnpaidOverdueInvoicesReport(invoices);

        System.out.println(report);
    }

    public static String getUnpaidOverdueInvoicesReport(List<Invoice> invoices) {
        return invoices.stream()
                .filter(invoice -> !invoice.isPaid())
                .filter(invoice -> invoice.dueDate().isBefore(LocalDate.now()))
                .sorted(Comparator.comparing(Invoice::dueDate))
                .map(invoice -> "%s: %.2f EUR"
                        .formatted(invoice.customerName(), invoice.amount()))
                .distinct()
                .collect(Collectors.joining(","));
    }

    record Invoice(String customerName, double amount, LocalDate dueDate, boolean isPaid) {}
}
