package com.mengse.sentry.inventoryservice.model.dto;

import com.mengse.sentry.inventoryservice.model.entity.BaseEntity;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Builder
@Data
public class InventoryDTO extends BaseEntity {
    private UUID inventoryId;

    private String skuCode;

    private Integer quantity;
}
