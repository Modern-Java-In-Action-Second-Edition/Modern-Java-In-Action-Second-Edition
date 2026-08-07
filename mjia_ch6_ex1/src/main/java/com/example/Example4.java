package com.example;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Example4 {

    private static final BigDecimal MAXIMUM_PRICE = new BigDecimal("50.00");

    private static List<Product> products = List.of(
            new Product(1L, "Laptop", true, 10, new BigDecimal("1200.00")),
            new Product(2L, "Mouse", true, 50, new BigDecimal("25.00")),
            new Product(3L, "Keyboard", true, 0, new BigDecimal("45.00")),
            new Product(4L, "Monitor", false, 20, new BigDecimal("150.00")),
            new Product(5L, "USB Cable", true, 100, new BigDecimal("10.00")),
            new Product(6L, "Headphones", true, 15, new BigDecimal("49.99"))
    );

    public static void main(String[] args) {
        Map<Long, Product> productsById = getAvailableProductsUnderPrice(products);

        productsById.forEach((id, product) -> System.out.println(id + ": " + product.name()));
    }

    public static Map<Long, Product> getAvailableProductsUnderPrice(List<Product> products) {
        return products.stream()
                .filter(Product::isActive)
                .filter(product -> product.stock() > 0)
                .filter(product -> product.price().compareTo(MAXIMUM_PRICE) <= 0)
                .sorted(Comparator.comparing(Product::name))
                .limit(100)
                .collect(Collectors.toMap(
                        Product::id,
                        Function.identity()
                ));
    }

    record Product(Long id, String name, boolean isActive, int stock, BigDecimal price) {}
}
