/*
 * TCSS 305 Assignment 3 - UW Bookstore tests
 * include extra credit compareTo & order by price method
 */
package tests;

import application.BookstoreMain;
import model.Cart;
import model.Item;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Item}.
 */
class ItemTest {


    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    /**
     * test if constructor name null
     */
    @Test
    void testConstructorNullName() {
        assertThrows(NullPointerException.class, () -> {
                    Item testItem = new Item(null, BigDecimal.ZERO);
                }, "null pointer exception not thrown!"
        );
    }

    /**
     * test if constructor price < o
     */
    @Test
    void testConstructorPriceNegative() {

        assertThrows(IllegalArgumentException.class, () -> {
            Item testItem = new Item("pen", new BigDecimal("-1.00"));},
            "illegalArgumentException not thrown for negative price!"
        );
    }

    /**
     * test if getPrice method work
     */
    @Test
    void getPrice() {
        Item testItem = new Item("pen", BigDecimal.ONE);
        assertEquals(BigDecimal.ONE, testItem.getPrice(),
                "price was not bigdecimal.one");
    }

    /**
     * test if GetBulkQuantity method < 0.
     */
    @Test
    void testGetBulkQuantityNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> new Item("Pen", new BigDecimal("1.00"), -1, new BigDecimal("5.00")),
                "bulk quantity < 0 throw IllegalArgumentException");
    }

    /**
     * test if GetBulkPrice null.
     */
    @Test
    void testGetBulkPriceNull() {
        assertThrows(NullPointerException.class,
                () -> new Item("Pen", new BigDecimal("1.00"), 10, null),
                "bulkPrice=null throw NullPointerException");
    }

    /**
     * test if GetBulkPrice < 0.
     */
    @Test
    void testGetBulkPriceNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> new Item("Pen", new BigDecimal("1.00"), 10, new BigDecimal("-5.00")),
                "bulkPrice < 0 throw NullPointerException");
    }

    /**
     * test if IsBulk true.
     */
    @Test
    void TestIsBulk() {
        Item pen = new Item("Pen", new BigDecimal("1.50"));
        assertEquals(new BigDecimal("1.50"), pen.getPrice());
        assertFalse(pen.isBulk());
        assertEquals(0, pen.getBulkQuantity());
    }

    /**
     * test ToString work.
     */
    @Test
    void testToString() {
        Item a = new Item("A", new BigDecimal("1.00"));
        assertEquals("A, $1.00", a.toString());

        Item b = new Item("B", new BigDecimal("1.00"), 5, new BigDecimal("4.00"));
        assertEquals("B, $1.00 (5 for $4.00)", b.toString());
    }

    @Test
    void testEqualsFieldEqual() {
        Item x1 = new Item("X", new BigDecimal("1.00"), 5, new BigDecimal("3.99"));
        Item x2 = new Item("X", new BigDecimal("1.00"), 5, new BigDecimal("3.99"));
        assertEquals(x1, x2, "should equal");
        assertEquals(x1.hashCode(), x2.hashCode(), "same item hashCode should equal");
    }

    @Test
    void testEqualsFieldNotEqual() {
        Item base = new Item("X", new BigDecimal("1.00"), 5, new BigDecimal("3.99"));
        assertNotEquals(base, new Item("Y", new BigDecimal("1.00"), 5, new BigDecimal("3.99")));
        assertNotEquals(base, new Item("X", new BigDecimal("1.01"), 5, new BigDecimal("3.99")));
    }

    @Test
    void testHashCode() {
    }

    /**
     * test extra credit compareTo work.
     */
    @Test
    void compareTo() {
        java.util.List<model.Item> items1 = new java.util.ArrayList<>();
        items1.add(new model.Item("ABC", new java.math.BigDecimal("10.99")));
        items1.add(new model.Item("XYZ", new java.math.BigDecimal("0.99")));
        items1.add(new model.Item("AAA", new java.math.BigDecimal("0.99")));
        items1.add(new model.Item("XYZ", new java.math.BigDecimal("0.01")));
        items1.add(new model.Item("ABC", new java.math.BigDecimal("9.99")));

        Collections.sort(items1);

        assertTrue(items1.get(0).toString().startsWith("AAA"));
        assertTrue(items1.get(1).toString().startsWith("ABC"));
        assertTrue(items1.get(2).toString().startsWith("ABC"));
        assertTrue(items1.get(1).getPrice()
                .compareTo(items1.get(2).getPrice()) < 0);
        assertTrue(items1.get(3).toString().startsWith("XYZ"));
        assertTrue(items1.get(4).toString().startsWith("XYZ"));
        assertTrue(items1.get(3).getPrice()
                .compareTo(items1.get(4).getPrice()) < 0);
    }

    /**
     * test extra credit orderByPrice by using comparator work.
     */
    @Test
    void orderByPrice() {
        java.util.List<model.Item> items2 = new java.util.ArrayList<>();
        items2.add(new model.Item("ABC", new java.math.BigDecimal("10.99")));
        items2.add(new model.Item("XYZ", new java.math.BigDecimal("0.99")));
        items2.add(new model.Item("AAA", new java.math.BigDecimal("0.99")));
        items2.add(new model.Item("XYZ", new java.math.BigDecimal("0.01")));
        items2.add(new model.Item("ABC", new java.math.BigDecimal("9.99")));

        items2.sort(Item.orderByPrice());

        for (int i = 1; i < items2.size(); i++) {
            assertTrue(items2.get(i - 1).getPrice().compareTo(items2.get(i).getPrice()) <= 0);
        }
    }

}