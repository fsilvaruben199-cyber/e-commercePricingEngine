package com.rubioprogram.ecommercepricingengine.entities;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@ToString
public class PriceContext {
    private Product product;
    private int quantity;
    private CustomerGroup customerGroup;
    private String cuponCode;
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();

    private BigDecimal unitPrice;
    private BigDecimal totalPrice;

    private final List<AppliedRule> appliedRules =  new ArrayList<>();

    public void addAppliedRule(AppliedRule appliedRule){
        this.appliedRules.add(appliedRule);
    }

    public void subtractToTotalPrice(BigDecimal amount){
        this.totalPrice = totalPrice.subtract(amount);
    }

    /**
     * Apply the percentage discount to unit price and total price
     * @param percentage Discount percentage Between 0-1
     */
    public void applyPercentageDiscount(BigDecimal percentage){
        BigDecimal multiplier = BigDecimal.ONE.subtract(percentage);
        this.unitPrice = unitPrice.multiply(multiplier).setScale(2, RoundingMode.HALF_DOWN);
        this.totalPrice = totalPrice.multiply(multiplier).setScale(2, RoundingMode.HALF_DOWN);
    }

    public void applyTaxes(BigDecimal percentage){
        BigDecimal multiplier = BigDecimal.ONE.add(percentage);
        this.unitPrice = unitPrice.multiply(multiplier).setScale(2, RoundingMode.HALF_DOWN);
        this.totalPrice = totalPrice.multiply(multiplier).setScale(2, RoundingMode.HALF_DOWN);
    }

}
