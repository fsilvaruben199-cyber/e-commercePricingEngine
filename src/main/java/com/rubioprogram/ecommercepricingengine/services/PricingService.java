package com.rubioprogram.ecommercepricingengine.services;

import com.rubioprogram.ecommercepricingengine.dtos.PriceRequest;
import com.rubioprogram.ecommercepricingengine.dtos.PriceResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import com.rubioprogram.ecommercepricingengine.repositories.ProductRepository;

import java.math.BigDecimal;

@Service
@AllArgsConstructor
public class PricingService {
    private final ProductRepository productRepository;

    public PriceResponse calculatePrice(PriceRequest request){
        var product = productRepository.findById(request.getProductId()).orElse(null);
        if (product == null){
            throw new RuntimeException("Product not found");
        }
        return new PriceResponse(product.getBasePrice().multiply(BigDecimal.valueOf(request.getQuantity())));
    }
}
