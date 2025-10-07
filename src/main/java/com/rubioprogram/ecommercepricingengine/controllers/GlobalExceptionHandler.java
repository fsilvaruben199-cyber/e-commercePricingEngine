package com.rubioprogram.ecommercepricingengine.controllers;

import com.rubioprogram.ecommercepricingengine.dtos.ErrorDto;
import com.rubioprogram.ecommercepricingengine.exceptions.PricingRulesNotFound404Exception;
import com.rubioprogram.ecommercepricingengine.exceptions.ProductNotFound404Exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFound404Exception.class)
    public ResponseEntity<ErrorDto> handleProductNotFound404Exception(ProductNotFound404Exception ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorDto(ex.getMessage()));
    }

    @ExceptionHandler(PricingRulesNotFound404Exception.class)
    public ResponseEntity<ErrorDto> handlePricingRulesNotFound404Exception(PricingRulesNotFound404Exception ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorDto(ex.getMessage()));
    }
}
