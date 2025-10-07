package com.rubioprogram.ecommercepricingengine.entities;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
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

    public void recalculateTotalPrice(){
        this.totalPrice = totalPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public void addAppliedRule(AppliedRule appliedRule){
        this.appliedRules.add(appliedRule);
    }

    public void subtractToTotalPrice(BigDecimal amount){
        this.totalPrice = totalPrice.subtract(amount);
    }

}
