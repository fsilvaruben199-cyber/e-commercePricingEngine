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
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();

    private BigDecimal productPrice;
    private BigDecimal initialTotalPrice;
    private BigDecimal finalTotalPrice;

    private final List<AppliedRule> appliedRules =  new ArrayList<>();

    public void recalculateTotalPrice(){
        this.finalTotalPrice = productPrice.multiply(BigDecimal.valueOf(quantity));
    }

    /**
     * Method to get Delta value
     * Delta value is the difference between the finalTotalPrice and initialTotalPrice
     * @return BigDecimal
     */
    public BigDecimal calculateDelta(){
        return this.finalTotalPrice.subtract(this.initialTotalPrice);
    }

    public void addAppliedRule(AppliedRule appliedRule){
        this.appliedRules.add(appliedRule);
    }

}
