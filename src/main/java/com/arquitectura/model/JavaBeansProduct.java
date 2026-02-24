// Phase 1
// JavaBeans Pattern: create empty objects and use setters to put the data
// Inconsistent States, if you forget to use the setters your crashes with a NullPointerException
// Mutability, data can change halfway through a transaction

package com.arquitectura.model;

public class JavaBeansProduct {
    private String name;
    private double price;

    // Empty constructor
    public JavaBeansProduct() {}

    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
}
