package com.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class Example2Test {

    @Test
    void testGetInactiveUserNames() {
        List<Example2.User> users = List.of(
            new Example2.User("Bob", true),
            new Example2.User("Bill", false),
            new Example2.User("Jane", false)
        );

        List<String> result = Example2.getInactiveUserNames(users);

        assertEquals(List.of("Bill", "Jane"), result);
    }

    @Test
    void testGetInactiveUserNamesEmpty() {
        assertTrue(Example2.getInactiveUserNames(List.of()).isEmpty());
    }
}
