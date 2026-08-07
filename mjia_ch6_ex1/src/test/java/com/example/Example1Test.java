package com.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class Example1Test {

    @Test
    void testGetActiveUserNames() {
        List<Example1.User> users = List.of(
            new Example1.User("Bob", true),
            new Example1.User("Bill", false),
            new Example1.User("Jane", true)
        );

        List<String> result = Example1.getActiveUserNames(users);

        assertEquals(List.of("Bob", "Jane"), result);
    }

    @Test
    void testGetActiveUserNamesEmpty() {
        assertTrue(Example1.getActiveUserNames(List.of()).isEmpty());
    }
}
