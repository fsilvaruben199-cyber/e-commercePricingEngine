package com.rubioprogram.ecommercepricingengine.repositories;

import com.rubioprogram.ecommercepricingengine.entities.PricingRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PricingRuleRepository extends JpaRepository<PricingRule, Long> {
    List<PricingRule> findByEnabledTrueOrderByPriority();
}