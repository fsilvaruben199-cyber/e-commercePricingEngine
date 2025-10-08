package com.rubioprogram.ecommercepricingengine.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "pricing_rules")
@Getter
@Setter
@ToString
public class PricingRule {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private Type type;

    private Boolean enabled = true;

    private int priority;

    @Column(name = "config_json", columnDefinition = "json")
    private String configJson;
}
