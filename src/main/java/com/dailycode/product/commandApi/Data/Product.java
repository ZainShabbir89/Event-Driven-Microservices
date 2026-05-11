package com.dailycode.product.commandApi.Data;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
public class Product {
    @Id
    private String productId;
    private String name;
    private BigDecimal value;
    private Integer quantity;
}
