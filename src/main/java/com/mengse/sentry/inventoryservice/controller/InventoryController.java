package com.mengse.sentry.inventoryservice.controller;

import com.mengse.sentry.inventoryservice.model.dto.InventoryDTO;
import com.mengse.sentry.inventoryservice.model.request.InventoryRequest;
import com.mengse.sentry.inventoryservice.model.response.ApiResponse;
import com.mengse.sentry.inventoryservice.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/inventory")
public class InventoryController {
    private final InventoryService inventoryService;

    @GetMapping
    public ResponseEntity<ApiResponse<Boolean>> isInStock(@RequestParam String skuCode, @RequestParam Integer quantity) {
        Boolean inStock = inventoryService.isInStock(skuCode, quantity);
        ApiResponse<Boolean> response = ApiResponse.<Boolean>builder()
                .message(inStock ? "In stock" : "Not in stock")
                .payload(inStock)
                .status(HttpStatus.OK)
                .build();

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<InventoryDTO>> createInventory(@RequestBody InventoryRequest request) {
        InventoryDTO inventoryDTO = inventoryService.createInventory(request);
        ApiResponse<InventoryDTO> response = ApiResponse.<InventoryDTO>builder()
                .message("New inventory has successfully been created")
                .payload(inventoryDTO)
                .status(HttpStatus.CREATED)
                .build();

        return ResponseEntity.ok(response);
    }
}
