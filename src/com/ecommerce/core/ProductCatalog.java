package com.ecommerce.core;

import java.util.ArrayList;
import java.util.List;

public class ProductCatalog {

    public List<Product> loadSampleProducts() {

        List<Product> products = new ArrayList<>();

        products.add(
            new Product(
                "P001",
                "Mechanical Keyboard",
                89.99
            )
        );

        products.add(
            new Product(
                "P002",
                "Wireless Mouse",
                39.99
            )
        );

        products.add(
            new Product(
                "P003",
                "USB-C Monitor",
                299.00
            )
        );

        return products;
    }
}