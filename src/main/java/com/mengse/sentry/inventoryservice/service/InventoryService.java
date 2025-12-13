package com.mengse.sentry.inventoryservice.service;

import com.mengse.sentry.inventoryservice.model.dto.InventoryDTO;
import com.mengse.sentry.inventoryservice.model.request.InventoryRequest;

public interface InventoryService {
    Boolean isInStock(String skuCode, Integer quantity);
    InventoryDTO createInventory(InventoryRequest request);
}
