package com.ecommerce.core;

import org.apache.commons.lang3.StringUtils;

public class Product {

    private final String id;
    private final String name;
    private final double price;

    public Product(String id, String name, double price) {
        this.id = StringUtils.trimToEmpty(id);
        this.name = StringUtils.trimToEmpty(name);
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format(
            "Product{id='%s', name='%s', price=%.2f}",
            id,
            name,
            price
        );
    }
}