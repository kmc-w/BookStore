/*
 * TCSS 305 Assignment 3 - UW Bookstore
 * include extra credit compareTo & order by price method
 */
package model;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Objects;

/**
 * Immutable value object representing a purchasable item in the bookstore.
 * @author MingChun Kao
 * @version October 2025
 */
public final class Item implements Comparable<Item> {
    /**
     * Shared currency formatter for US locale.
     */
    private static final NumberFormat CURRENCY =
            NumberFormat.getCurrencyInstance(Locale.US);

    /**
     * The item name (non-null, non-empty).
     */
    private final String myItemName;
    /**
     * The unit price (non-null).
     */
    private final BigDecimal myItemPrice;
    /**
     * The bulk quantity. 0 means no bulk pricing.
     */
    private final int myBulkQuantity;
    /**
     * The bulk price for one bulk group. 0 when there is no bulk pricing.
     */
    private final BigDecimal myBulkPrice;

    /**
     * Constructs a non-bulk {@code Item} with the given name and unit price.
     * Bulk fields default to quantity {@code 0} and price {@code 0.00}.
     *
     * @param theName  the item name (non-null, non-empty)
     * @param thePrice the unit price (non-null, {@code >= 0})
     * @throws NullPointerException     if {@code theName} or {@code thePrice} is null
     * @throws IllegalArgumentException if {@code theName} is empty or {@code thePrice < 0}
     */
    public Item(final String theName, final BigDecimal thePrice) {

        this(theName, thePrice, 0, new  BigDecimal("0.00"));

    }

    /**
     * Constructs an {@code Item} with optional bulk pricing.
     *
     * @param theName         the item name (non-null, non-empty)
     * @param thePrice        the unit price (non-null, {@code >= 0})
     * @param theBulkQuantity the bulk quantity (must be {@code >= 0})
     * @param theBulkPrice    the bulk price for one group (non-null, {@code >= 0})
     * @throws NullPointerException     if {@code theName}, {@code thePrice}, or {@code theBulkPrice} is null
     * @throws IllegalArgumentException if {@code theName} is empty, or any price is negative,
     *                                  or {@code theBulkQuantity < 0}
     */
    public Item(final String theName, final BigDecimal thePrice, final int theBulkQuantity,
                final BigDecimal theBulkPrice) {
        myItemName = Objects.requireNonNull(theName);
        if (myItemName.isEmpty()) {
            throw new IllegalArgumentException("name must not be empty");
        }
        myItemPrice = Objects.requireNonNull(thePrice);
        if (myItemPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price must be greater than zero" + myItemPrice);
        }
        myBulkPrice = Objects.requireNonNull(theBulkPrice);
        if (myBulkPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("bulk price must be >= 0: " + myBulkPrice);
        }
        if  (theBulkQuantity < 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero" + theBulkQuantity);
        } else {
            myBulkQuantity = theBulkQuantity;
        }

    }

    /**
     * @return the unit price (non-null, {@code >= 0})
     */
    public BigDecimal getPrice() {
        return myItemPrice;
    }

    /**
     * Returns the bulk quantity for this item.
     * A value of {@code 0} indicates that no bulk pricing is available.
     *
     * @return the bulk quantity
     */
    public int getBulkQuantity() {
        return myBulkQuantity;
    }

    /**
     * Returns the bulk price for one bulk group.
     * When isBulk() is false, this value is {@code 0.00}.
     *
     * @return the bulk price (non-null, {@code >= 0})
     */
    public BigDecimal getBulkPrice() {
        return myBulkPrice;
    }

    /**
     * Returns whether this item offers bulk pricing.
     */
    public boolean isBulk() {
        return myBulkQuantity > 0;
    }

    /**
     * Returns a human-readable summary of this item.
     */
    @Override
    public String toString() {

        final String receipt = myItemName + ", " + CURRENCY.format(myItemPrice);
        return isBulk()
                ? receipt + " (" + myBulkQuantity + " for " + CURRENCY.format(myBulkPrice) + ")"
                : receipt;
    }

    /**
     * Compares this item to another for equality.
     */
    @Override
    public boolean equals(final Object theOther) {
        if (this == theOther) return true;
        if (!(theOther instanceof Item other)) return false;
        return Objects.equals(myItemName, other.myItemName)
                && Objects.equals(myItemPrice, other.myItemPrice)
                && myBulkQuantity == other.myBulkQuantity
                && Objects.equals(myBulkPrice, other.myBulkPrice);
    }

    /**
     * @return a hash code for this item
     */
    @Override
    public int hashCode() {

        return Objects.hash(myItemName, myItemPrice, myBulkQuantity, myBulkPrice);
    }

    /**
     * Natural ordering: by name, then by unit price.
     *
     * @param other the other item to compare to
     * @return a negative integer, zero, or a positive integer as this item is less than, equal to,
     *         or greater than the compared item
     * @throws NullPointerException if {@code other} is null
     */
    @Override
    public int compareTo(final Item other) {
        if (other == null) return 1;
        int nameCompare = myItemName.compareTo(other.myItemName);
        if (nameCompare != 0) return nameCompare;
        return myItemPrice.compareTo(other.myItemPrice);
    }

    /**
     * Returns a comparator that orders items by unit price.
     * @return a comparator that compares items by getPrice()
     */
    public static java.util.Comparator<Item> orderByPrice() {
        return (a, b) -> a.getPrice().compareTo(b.getPrice());
    }

}
