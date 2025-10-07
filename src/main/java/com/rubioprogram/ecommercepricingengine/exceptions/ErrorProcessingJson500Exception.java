package com.rubioprogram.ecommercepricingengine.exceptions;

public class ErrorProcessingJson500Exception extends RuntimeException {
    public ErrorProcessingJson500Exception() {
        super("Erro ao processar JSON");
    }
}
