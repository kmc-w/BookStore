/*
 * TCSS 305 Assignment 3 - UW Bookstore tests
 */
package tests;

import model.Cart;
import model.Item;
import model.ItemOrder;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
/**
 * Unit tests for {@link Cart}.
 */
class CartTest {

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }
    /**
     * test if add method work.
     */
    @Test
    void add() {
        Cart c = new Cart();
        Item pen = new Item("Pen", new BigDecimal("1.50"));

        c.add(new ItemOrder(pen, 2)); // 3.00
        c.add(new ItemOrder(pen, 5)); // 取代成 7.50

        assertEquals(1, c.getCartSize(), "replace and keep only one item");
        assertEquals(new BigDecimal("7.50"), c.calculateTotal());

        String s = c.toString();
        assertTrue(s.contains("Pen, $1.50 ,unit: 5"), "toString show ,unit: 5");
        assertFalse(s.contains("Pen, $1.50 ,unit: 2"), ",unit: 2 be replaced");
    }

    /**
     * test if calculateTotal work under non-member condition
     */
    @Test
    void calculateTotalNonMember() {
        Cart c = new Cart();
        Item button = new Item("Button", new BigDecimal("0.95"), 10, new BigDecimal("5.00"));

        c.setMembership(false);
        c.add(new ItemOrder(button, 10));

        assertEquals(new BigDecimal("9.50"), c.calculateTotal());
    }

    /**
     * test if calculateTotal work under member condition.
     */
    @Test
    void calculateTotalMember() {
        Cart c = new Cart();
        Item button = new Item("Button", new BigDecimal("0.95"), 10, new BigDecimal("5.00"));

        c.setMembership(true);
        c.add(new ItemOrder(button, 23));

        assertEquals(new BigDecimal("12.85"), c.calculateTotal());
    }

    /**
     * test if calculateTotal work under 0 quantity.
     */
    @Test
    void calculateTotalZero() {
        Cart c = new Cart();
        Item button = new Item("Button", new BigDecimal("0.95"), 10, new BigDecimal("5.00"));

        c.setMembership(true);
        c.add(new ItemOrder(button, 0));

        assertEquals(new BigDecimal("0.00"), c.calculateTotal());
    }

    /**
     * test clear
     */
    @Test
    void clear() {
        Cart c = new Cart();
        Item pen = new Item("Pen", new BigDecimal("1.50"));
        c.add(new ItemOrder(pen, 1));

        c.clear();

        assertEquals(0, c.getCartSize());
        assertEquals(new BigDecimal("0.00"), c.calculateTotal());
    }


    @Test
    void getCartSize() {
    }

    @Test
    void testToString() {
    }
}