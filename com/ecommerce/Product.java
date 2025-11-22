package com.ecommerce;

/**
 * Represents a product in the store.
 */
public class Product {
    private final String productID;
    private String name;
    private double price;

    public Product(String productID, String name, double price) {
        if (productID == null || productID.isEmpty()) throw new IllegalArgumentException("productID required");
        if (name == null) name = "";
        if (price < 0) throw new IllegalArgumentException("price cannot be negative");
        this.productID = productID;
        this.name = name;
        this.price = price;
    }

    public String getProductID() { return productID; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public void setName(String name) { this.name = name; }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("price cannot be negative");
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("%s - %s : $%.2f", productID, name, price);
    }
}
