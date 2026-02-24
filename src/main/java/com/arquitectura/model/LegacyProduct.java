// Phase 1
// Telescoping constructor
// Creates ambiguity
// It doesn't scale

package com.arquitectura.model;

public class LegacyProduct {
    private String name;
    private double price;
    private int stock;
    private double weight;
    private double discount;

    // Constructor 1
    public LegacyProduct(String name, double price) {
        this(name, price, 0, 0.0, 0.0);
    }

    // Constructor 2, with stock
    public LegacyProduct(String name, double price, int stock) {
        this(name, price, stock, 0.0, 0.0);
    }

    // Constructor 3 (telescope constructor)
    public LegacyProduct(String name, double price, int stock, double weight, double discount) {
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.weight = weight;
        this.discount = discount;
    }
}