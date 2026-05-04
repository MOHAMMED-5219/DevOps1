package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void testAdd() {
        App calc = new App();
        assertEquals(8, calc.add(5, 3));
    }

    @Test
    void testApp() {
        assertTrue(true);
    }
}
