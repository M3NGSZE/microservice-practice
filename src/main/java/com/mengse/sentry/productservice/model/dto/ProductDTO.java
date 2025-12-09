package com.mengse.sentry.productservice.model.dto;

import com.mengse.sentry.productservice.model.entity.BaseEntity;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
public class ProductDTO extends BaseEntity {
    private UUID productId;

    private String productName;

    private String description;

    private BigDecimal price;

    private Double quantity;
}

