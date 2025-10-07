package com.rubioprogram.ecommercepricingengine.exceptions;

public class ProductNotFound404Exception extends RuntimeException {
    public ProductNotFound404Exception() {
        super("product not found");
    }
}
