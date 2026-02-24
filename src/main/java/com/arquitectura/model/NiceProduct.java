// Phase 2
// Static Factory implementation
// In this phase, we hide the constructor to ensure the object is always created through a specific, named method.
// REMEMBER, HERE WE USE PRIVATE CONSTRUCTOR

package com.arquitectura.model;

public class NiceProduct {
    private final String name;
    private final double price;
    private final String category;

    // Encapsulation, constructor is private
    // this forces the use of the factory and prevents "empty" objects
    private NiceProduct(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    // Static Factory Method, descriptive naming
    public static NiceProduct createElectronicsProduct(String name, double price) {
        // business logic is hidden from the user
        return new NiceProduct(name, price, "ELECTRONICS");
    }

    // Static Factory Method, independent functionality
    public static NiceProduct createImportedProduct(String name, double price) {
        double importTax = 1.15; // 15% tax
        return new NiceProduct(name, price * importTax, "IMPORTED");
    }

    @Override
    public String toString() {
        return "Product: " + name + " | Category: " + category + " | Total Price: $" + price;
    }
}