package com.rubioprogram.ecommercepricingengine.repositories;

import com.rubioprogram.ecommercepricingengine.entities.PricingRule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PricingRuleRepository extends JpaRepository<PricingRule, Long> {
}