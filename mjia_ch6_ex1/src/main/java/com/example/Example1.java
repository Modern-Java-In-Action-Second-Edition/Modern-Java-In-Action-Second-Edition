package com.example;

import java.util.List;
import java.util.stream.Collectors;

public class Example1 {

    private static List<User> users = List.of(
            new User("Bob", true),
            new User("Bill", false)
    );

    static void main() {
        List<String> activeUsers = getActiveUserNames(users);

        activeUsers.forEach(System.out::println);
    }

    public static List<String> getActiveUserNames(List<User> users) {
        return users.stream()
                .filter(User::isActive)
                .map(User::name)
                .collect(Collectors.toList());
    }

    record User(String name, boolean isActive) {}
}
