/*
 * TCSS 305 Assignment 3 - UW Bookstore
 */

package model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * A mutable shopping cart that holds {@link ItemOrder}s and can compute total.
 * @author MingChun KAO
 * @version October 2025
 */
public class Cart {

    /** The list of orders currently in the cart (never null). */
    private List<ItemOrder> myCart;
    /** Membership flag; when {@code true}, bulk pricing is applied where available. */
    private boolean myMember;

    /**
     * Constructs an empty cart with membership disabled by default.
     */
    public Cart() {
        myCart = new ArrayList<ItemOrder>();
        myMember = false;

    }

    /**
     * Adds an order to this cart. If an order for the same {@link Item} already exists,
     * the existing order is replaced not accumulated.
     *
     * @param theOrder the order to add (non-null)
     * @throws NullPointerException if {@code theOrder} is {@code null}
     */
    public void add(final ItemOrder theOrder) {
        if (theOrder == null) {
            throw new NullPointerException("order is null");
        }
        for (int i =  0; i < myCart.size(); i++) {
            if (myCart.get(i).getItem().equals(theOrder.getItem())) {
                myCart.set(i, theOrder);
                return;
            }
        }
        myCart.add(theOrder);

    }

    /**
     * Sets membership flag which controls whether bulk pricing is applied.
     *
     * @param theMembership {@code true} to enable membership pricing; {@code false} otherwise
     */
    public void setMembership(final boolean theMembership) {
        myMember = theMembership;

    }

    /**
     * Computes the grand total for all orders in this cart.
     * The returned value is scaled to 2 decimal places using {@link RoundingMode#HALF_EVEN}.
     *
     * @return the total as a non-negative {@link BigDecimal} with scale 2
     */
    public BigDecimal calculateTotal() {
        BigDecimal total = BigDecimal.ZERO;

        for (final ItemOrder order : myCart) {
            final Item item = order.getItem();
            final int quantity = order.getQuantity();
            if (quantity <= 0) {
                continue;
            }
            if (myMember && item.isBulk()) {
                final int bulkQuantity = item.getBulkQuantity();
                final int groups = quantity / bulkQuantity;
                final int remainder = quantity % bulkQuantity;
                final BigDecimal bulkPart;
                bulkPart = item.getBulkPrice().multiply(BigDecimal.valueOf(groups));
                final BigDecimal bulkRemainder;
                bulkRemainder = item.getPrice().multiply(BigDecimal.valueOf(remainder));
                total = total.add(bulkPart).add(bulkRemainder);
            } else {
                total = total.add(item.getPrice().multiply(BigDecimal.valueOf(quantity)));
            }
        }
        return total.setScale(2, BigDecimal.ROUND_HALF_EVEN);
    }

    /**
     * Removes all orders from this cart.
     */
    public void clear() {
        myCart.clear();
    }

    /**
     * Returns the number of orders currently in the cart.
     *
     * @return the number of distinct {@link ItemOrder}s
     */
    public int getCartSize() {
        return myCart.size();
    }


    /**
     * Returns a human-readable summary of this cart including membership flag and orders.
     *
     * @return a string representation of the cart
     */
    @Override
    public String toString() {
        return "Cart{member=" + myMember + ", orders=" + myCart + "}";
    }

}
