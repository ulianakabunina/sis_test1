package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MultiplyTest {

    @Test
    void testMultiplyByAddition() {
        assertEquals(0, Multiply.multiplyByAddition(0, 5));
        assertEquals(15, Multiply.multiplyByAddition(3, 5));
        assertEquals(-15, Multiply.multiplyByAddition(-3, 5));
        assertEquals(-15, Multiply.multiplyByAddition(3, -5));
        assertEquals(15, Multiply.multiplyByAddition(-3, -5));
        assertEquals(6, Multiply.multiplyByAddition(2, 3));
    }

    @Test
    void testMultiplyRecursive() {
        assertEquals(0, Multiply.multiplyRecursive(0, 7));
        assertEquals(21, Multiply.multiplyRecursive(3, 7));
        assertEquals(-21, Multiply.multiplyRecursive(-3, 7));
        assertEquals(-21, Multiply.multiplyRecursive(3, -7));
        assertEquals(21, Multiply.multiplyRecursive(-3, -7));
        assertEquals(10, Multiply.multiplyRecursive(2, 5));
    }

    @Test
    void testMultiplyRussianPeasant() {
        assertEquals(0, Multiply.multiplyRussianPeasant(0, 10));
        assertEquals(50, Multiply.multiplyRussianPeasant(5, 10));
        assertEquals(-50, Multiply.multiplyRussianPeasant(-5, 10));
        assertEquals(-50, Multiply.multiplyRussianPeasant(5, -10));
        assertEquals(50, Multiply.multiplyRussianPeasant(-5, -10));
        assertEquals(12, Multiply.multiplyRussianPeasant(3, 4));
    }

    @Test
    void testMultiplyByDoubling() {
        assertEquals(0, Multiply.multiplyByDoubling(0, 12));
        assertEquals(36, Multiply.multiplyByDoubling(3, 12));
        assertEquals(-36, Multiply.multiplyByDoubling(-3, 12));
        assertEquals(-36, Multiply.multiplyByDoubling(3, -12));
        assertEquals(36, Multiply.multiplyByDoubling(-3, -12));
        assertEquals(8, Multiply.multiplyByDoubling(2, 4));
    }
}