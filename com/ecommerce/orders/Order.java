package com.ecommerce.orders;

import com.ecommerce.Customer;
import com.ecommerce.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a placed order.
 */
public class Order {
    public enum Status { NEW, PROCESSING, SHIPPED, DELIVERED, CANCELLED }

    private final String orderID;
    private final Customer customer;
    private final List<Product> products;
    private double total;
    private Status status;

    public Order(String orderID, Customer customer, List<Product> products) {
        if (orderID == null || orderID.isEmpty()) throw new IllegalArgumentException("orderID required");
        if (customer == null) throw new IllegalArgumentException("customer required");
        if (products == null || products.isEmpty()) throw new IllegalArgumentException("products required");
        this.orderID = orderID;
        this.customer = customer;
        this.products = new ArrayList<>(products);
        this.total = this.products.stream().mapToDouble(Product::getPrice).sum();
        this.status = Status.NEW;
    }

    public String getOrderID() { return orderID; }
    public Customer getCustomer() { return customer; }
    public List<Product> getProducts() { return Collections.unmodifiableList(products); }
    public double getTotal() { return total; }
    public Status getStatus() { return status; }

    public void setStatus(Status status) { this.status = status; }

    public String summary() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order ").append(orderID).append(" for ").append(customer.getName()).append("\n");
        sb.append("Status: ").append(status).append("\n");
        sb.append("Items:\n");
        for (Product p : products) {
            sb.append("  - ").append(p.toString()).append("\n");
        }
        sb.append(String.format("Total: $%.2f\n", total));
        return sb.toString();
    }

    @Override
    public String toString() {
        return String.format("Order[%s] customer=%s total=%.2f status=%s",
                orderID, customer.getCustomerID(), total, status);
    }
}
