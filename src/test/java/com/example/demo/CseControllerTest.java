package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CseControllerTest {

    CseController controller = new CseController();

    @Test
    void testAdd() {
        int result = controller.cseadd(10, 5);
        assertEquals(15, result);
    }

    @Test
    void testMul() {
        int result = controller.csemul(10, 5);
        assertEquals(50, result);
    }
}