/*
 * TCSS 305 Assignment 3 - UW Bookstore tests
 */
package tests;

import model.Item;
import model.ItemOrder;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
/**
 * Unit tests for {@link ItemOrder}.
 */
class ItemOrderTest {

    private ItemOrder myItemOrder;

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        myItemOrder = new ItemOrder(new Item("pen",new BigDecimal("1.25")),2);
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
    }

    /**
     * test if getItem Method work.
     */
    @org.junit.jupiter.api.Test
    void getItem() {
        assertEquals(new Item("pen",new BigDecimal("1.25")),myItemOrder.getItem()
                ,"item were not the same");
    }

    /**
     * test if getQuantity Method work.
     */
    @org.junit.jupiter.api.Test
    void getQuantity() {
        assertEquals(2,myItemOrder.getQuantity(),"item quantity not 2" + myItemOrder.getQuantity());
    }

    /**
     * test ToString Method under isBulk and non-isBulk condition both work..
     */
    @org.junit.jupiter.api.Test
    void testToString() {
        //isBulkFalse
        assertEquals("pen, $1.25 ,unit: 2", myItemOrder.toString());
        //isBulk
        Item bulk = new Item("Button", new BigDecimal("0.95"), 10, new BigDecimal("5.00"));
        ItemOrder order = new ItemOrder(bulk, 23);
        assertEquals("Button, $0.95 (10 for $5.00) ,unit: 23", order.toString());
    }

    /**
     * test if GetItem Method not null.
     */
    @Test
    void testGetItemNull() {
        assertThrows(NullPointerException.class,
                () -> new ItemOrder(null, 1));
    }

    /**
     * test if GetQuantity Method not negative.
     */
    @Test
    void testGetQuantityNegative() {
        Item pen = new Item("pen", new BigDecimal("1.25"));
        assertThrows(IllegalArgumentException.class,
                () -> new ItemOrder(pen, -1));
    }


}