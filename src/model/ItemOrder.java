/*
 * TCSS 305 Assignment 3 - UW Bookstore
 */
package model;
import java.util.Objects;

/**
 * Immutable value object representing an order for a specific {@link Item}
 * and a non-negative quantity.
 * @author MingChun Kao
 * @version October 2025
 */
public final class ItemOrder {

    /** The item being ordered (non-null). */
    private final Item myItem;

    /** The quantity ordered (non-negative). */
    private final int myQuantity;

    /**
     * Constructs an {@code ItemOrder}.
     *
     * @param theItem     the item being ordered (non-null)
     * @param theQuantity the quantity being ordered (must be {@code >= 0})
     * @throws NullPointerException     if {@code theItem} is {@code null}
     * @throws IllegalArgumentException if {@code theQuantity < 0}
     */
    public ItemOrder(final Item theItem, final int theQuantity) {
        myItem = Objects.requireNonNull(theItem, "item is null");
        if (theQuantity < 0) {
            throw new IllegalArgumentException("quantity must be >= 0: " + theQuantity);
        }
        myQuantity = theQuantity;


    }


    /**
     * Returns the item being ordered.
     */
    public Item getItem() {
        return myItem;
    }

    /**
     * Returns the quantity being ordered.
     */
    public int getQuantity() {
        return myQuantity;
    }

    /**
     * Returns a human-readable summary of this order.
     * @return a string describing the item and quantity
     */
    @Override
    public String toString() {

        return myItem + " ,unit: " + myQuantity;
    }

}
