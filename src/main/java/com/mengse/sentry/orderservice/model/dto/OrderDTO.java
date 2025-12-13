package com.mengse.sentry.orderservice.model.dto;

import com.mengse.sentry.orderservice.model.entity.BaseEntity;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
public class OrderDTO extends BaseEntity {
    private UUID orderId;

    private String orderNumber;

    private String skuCode;

    private BigDecimal price;

    private Integer quantity;
}
