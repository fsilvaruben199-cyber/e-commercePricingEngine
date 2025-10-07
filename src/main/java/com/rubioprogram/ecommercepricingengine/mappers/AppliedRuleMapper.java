package com.rubioprogram.ecommercepricingengine.mappers;

import com.rubioprogram.ecommercepricingengine.dtos.AppliedRulesDto;
import com.rubioprogram.ecommercepricingengine.entities.AppliedRule;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AppliedRuleMapper {

    AppliedRulesDto toDto(AppliedRule appliedRule);

    List<AppliedRulesDto> toDtoList(List<AppliedRule> appliedRules);
}
