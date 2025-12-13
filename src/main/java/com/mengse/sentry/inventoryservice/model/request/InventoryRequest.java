package com.mengse.sentry.inventoryservice.model.request;

import lombok.Data;

@Data
public class InventoryRequest {
    private String skuCode;
    private Integer quantity;
}
