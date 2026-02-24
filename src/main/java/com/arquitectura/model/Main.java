package com.arquitectura.model;

public class Main {
    public static void main(String[] args) {
        // Phase 2: Static Factory Results
        // We use descriptive names instead of generic constructors
        NiceProduct electronics = NiceProduct.createElectronicsProduct("MacBook Pro", 2500.0);
        NiceProduct imported = NiceProduct.createImportedProduct("Designer Watch", 500.0);

        System.out.println("Phase 2: Static Factory Results");
        System.out.println(electronics);
        System.out.println(imported);

        // Phase 3: Builder Pattern Results
        // We use method chaining to handle optional parameters safely
        Product order = new Product.Builder("Gaming Monitor", 450.0)
                .setQuantity(2)
                .setDiscountCode("DISCONT")
                .enableWarranty()
                .build();

        System.out.println("\nPhase 3: Builder Pattern Results");
        System.out.println(order);
    }
}