package com.example;

import java.util.List;
import java.util.stream.Collectors;

public class Example2 {

    private static List<User> users = List.of(
            new User("Bob", true),
            new User("Bill", false)
    );

    static void main() {
        List<String> inactiveUsers = getInactiveUserNames(users);

        inactiveUsers.forEach(System.out::println);
    }

    public static List<String> getInactiveUserNames(List<User> users) {
        return users.stream()
                .filter(u -> !u.isActive())
                .map(User::name)
                .collect(Collectors.toList());
    }

    record User(String name, boolean isActive) {}
}
