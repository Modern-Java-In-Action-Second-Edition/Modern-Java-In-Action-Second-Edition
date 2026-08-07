package com.example;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class Example3 {

    private static final BigDecimal MINIMUM_TOTAL = new BigDecimal("100.00");

    private static List<Order> orders = List.of(
            new Order(true, new BigDecimal("150.00"), new Customer(true, "alice@example.com")),
            new Order(true, new BigDecimal("50.00"), new Customer(true, "bob@example.com")),
            new Order(false, new BigDecimal("200.00"), new Customer(true, "charlie@example.com")),
            new Order(true, new BigDecimal("120.00"), new Customer(false, "david@example.com")),
            new Order(true, new BigDecimal("130.00"), new Customer(true, null)),
            new Order(true, new BigDecimal("140.00"), new Customer(true, "EVE@EXAMPLE.COM"))
    );

    static void main() {
        Set<String> recipients = getMarketingRecipients(orders);

        recipients.forEach(System.out::println);
    }

    public static Set<String> getMarketingRecipients(List<Order> orders) {
        return orders.stream()
                .filter(Order::isPaid)
                .filter(order -> order.total().compareTo(MINIMUM_TOTAL) >= 0)
                .map(Order::customer)
                .filter(Customer::acceptsMarketing)
                .map(Customer::email)
                .filter(Objects::nonNull)
                .map(String::toLowerCase)
                .collect(Collectors.toSet());
    }

    record Customer(boolean acceptsMarketing, String email) {}

    record Order(boolean isPaid, BigDecimal total, Customer customer) {}
}
