package com.rubioprogram.ecommercepricingengine.entities;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
public class PriceContext {
    private Product product;
    private int quantity;
    private CustomerGroup customerGroup;
    private String cuponCode;
    private LocalDateTime timestamp = LocalDateTime.now();

    private BigDecimal productPrice;
    private BigDecimal totalPrice;

    private final List<AppliedRule> appliedRules =  new ArrayList<>();

}
