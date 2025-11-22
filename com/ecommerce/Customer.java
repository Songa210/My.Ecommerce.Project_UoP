package com.ecommerce;

import com.ecommerce.orders.Order;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Represents a customer with a shopping cart.
 */
public class Customer {
    private final String customerID;
    private String name;
    private final List<Product> cart = new ArrayList<>();

    public Customer(String customerID, String name) {
        if (customerID == null || customerID.isEmpty()) throw new IllegalArgumentException("customerID required");
        this.customerID = customerID;
        this.name = name == null ? "" : name;
    }

    public String getCustomerID() { return customerID; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    // Cart operations
    public void addToCart(Product p) {
        if (p == null) throw new IllegalArgumentException("product cannot be null");
        cart.add(p);
    }

    public boolean removeFromCart(String productID) {
        Optional<Product> match = cart.stream().filter(p -> p.getProductID().equals(productID)).findFirst();
        if (match.isPresent()) {
            cart.remove(match.get());
            return true;
        }
        return false;
    }

    public List<Product> getCartContents() {
        return Collections.unmodifiableList(cart);
    }

    public double calculateCartTotal() {
        return cart.stream().mapToDouble(Product::getPrice).sum();
    }

    /**
     * Place order from current cart. This clears the cart if successful.
     * @param orderId unique order id
     * @return created Order
     * @throws IllegalStateException if cart is empty
     */
    public Order placeOrder(String orderId) {
        if (cart.isEmpty()) throw new IllegalStateException("Cannot place order with empty cart");
        Order order = new Order(orderId, this, new ArrayList<>(cart));
        cart.clear();
        return order;
    }

    @Override
    public String toString() {
        return String.format("Customer %s (%s) - Cart items: %d - Total: $%.2f",
                customerID, name, cart.size(), calculateCartTotal());
    }
}
