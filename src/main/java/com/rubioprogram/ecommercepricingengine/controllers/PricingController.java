package com.rubioprogram.ecommercepricingengine.controllers;

import com.rubioprogram.ecommercepricingengine.dtos.PriceRequest;
import com.rubioprogram.ecommercepricingengine.dtos.PriceResponse;
import com.rubioprogram.ecommercepricingengine.services.PricingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pricing")
public class PricingController {

    private final PricingService pricingService;

    public PricingController(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    @PostMapping
    public ResponseEntity<PriceResponse> price(
            @Valid @RequestBody PriceRequest request
    ){
        return ResponseEntity.ok(pricingService.calculatePrice(request));
    }
}
