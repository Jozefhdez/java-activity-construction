// Phase 3
// Builder Pattern
// Unlike the JavaBeans pattern, the Builder allows us to create complex objects in a single line of code
// without ever leaving the object in an "Inconsistent State." The object is only "born" when .build() is called.

package com.arquitectura.model;

public class Product {
    // All fields are final to prevent "data poisoning"
    private final String name;
    private final double price;
    private final int quantity;
    private final String discountCode;
    private final boolean hasWarranty;

    // private constructor, only the builder can call this
    private Product(Builder builder) {
        this.name = builder.name;
        this.price = builder.price;
        this.quantity = builder.quantity;
        this.discountCode = builder.discountCode;
        this.hasWarranty = builder.hasWarranty;
    }

    // Internal Static Builder Class
    public static class Builder {
        private final String name;
        private final double price;
        private int quantity = 1;
        private String discountCode = "NONE";
        private boolean hasWarranty = false;

        public Builder(String name, double price) {
            this.name = name;
            this.price = price;
        }

        // Method Chaining: returns 'this'
        public Builder setQuantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        public Builder setDiscountCode(String code) {
            this.discountCode = code;
            return this;
        }

        public Builder enableWarranty() {
            this.hasWarranty = true;
            return this;
        }

        // Terminal Build Method
        public Product build() {
            return new Product(this);
        }
    }

    @Override
    public String toString() {
        return "Product: " + name + " | Price: " + price + " | Qty: " + quantity +
                " | Discount: " + discountCode + " | Warranty: " + hasWarranty;
    }
}