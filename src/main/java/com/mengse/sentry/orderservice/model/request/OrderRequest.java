package com.mengse.sentry.orderservice.model.request;

import jakarta.persistence.Column;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class OrderRequest {
    private UUID productId;

    private String orderNumber;

    private String skuCode;

    private BigDecimal price;

    private Integer quantity;
}
