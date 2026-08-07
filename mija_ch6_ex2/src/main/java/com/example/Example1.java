package com.example;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

enum Status {
    ORDERED, DELIVERED, CANCELLED
}

record Order(int id, Status status) {
}

public class Example1 {

    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order(1, Status.ORDERED),
                new Order(2, Status.DELIVERED),
                new Order(3, Status.ORDERED),
                new Order(4, Status.CANCELLED),
                new Order(5, Status.DELIVERED)
        );

        Map<Status, Long> orderCountByStatus = countOrdersByStatus(orders);

        System.out.println(orderCountByStatus);
    }

    public static Map<Status, Long> countOrdersByStatus(List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::status,
                        Collectors.counting()
                ));
    }

    /*
    Unit test for countOrdersByStatus method (requires JUnit 5):

    @Test
    void testCountOrdersByStatus() {
        List<Order> orders = List.of(
                new Order(1, Status.ORDERED),
                new Order(2, Status.DELIVERED),
                new Order(3, Status.ORDERED),
                new Order(4, Status.CANCELLED),
                new Order(5, Status.DELIVERED)
        );

        Map<Status, Long> result = Example1.countOrdersByStatus(orders);

        assertEquals(2L, result.get(Status.ORDERED));
        assertEquals(2L, result.get(Status.DELIVERED));
        assertEquals(1L, result.get(Status.CANCELLED));
        assertEquals(3, result.size());
    }
    */
}
