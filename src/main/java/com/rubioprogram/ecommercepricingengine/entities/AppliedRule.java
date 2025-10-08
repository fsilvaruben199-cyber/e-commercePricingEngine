package com.rubioprogram.ecommercepricingengine.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class AppliedRule {
    private String name;
    private Type type;
    private BigDecimal deltaAmount;
    private String description;
}
