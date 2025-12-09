package com.mengse.sentry.productservice.model.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequest {
    private String productName;

    private String description;

    private BigDecimal price;

    private Double quantity;
}
