package com.rubioprogram.ecommercepricingengine.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PriceRequest {
    @NotNull
    @Positive
    private Long productId;
    @Min(1)
    private int  quantity;
    private String customerGroup;
    private String cuponCode;
}
