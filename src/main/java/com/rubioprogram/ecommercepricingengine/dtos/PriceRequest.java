package com.rubioprogram.ecommercepricingengine.dtos;

import lombok.Data;

@Data
public class PriceRequest {
    private Long productId;
    private int  quantity;
}
