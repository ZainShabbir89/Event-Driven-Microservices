package com.dailycode.product.commandApi.model;


import jakarta.persistence.Entity;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class Product {
    private String name;
    private BigDecimal value;
    private Integer quantity;
}
