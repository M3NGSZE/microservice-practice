package com.mengse.sentry.inventoryservice.service.serviceImpl;

import com.mengse.sentry.inventoryservice.model.dto.InventoryDTO;
import com.mengse.sentry.inventoryservice.model.entity.Inventory;
import com.mengse.sentry.inventoryservice.model.request.InventoryRequest;
import com.mengse.sentry.inventoryservice.repository.InventoryRepository;
import com.mengse.sentry.inventoryservice.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {
    private final InventoryRepository inventoryRepository;

    @Override
    public Boolean isInStock(String skuCode, Integer quantity) {
        return inventoryRepository.existsBySkuCodeAndQuantityIsGreaterThanEqual(skuCode, quantity);
    }

    @Override
    public InventoryDTO createInventory(InventoryRequest request) {
        Inventory inventory = inventoryRequestToInventory(request);

        inventory = inventoryRepository.save(inventory);

        return inventoryToInventoryDTO(inventory);
    }

    private Inventory inventoryRequestToInventory(InventoryRequest inventoryDTO) {
        Inventory newInventory = Inventory.builder()
                .quantity(inventoryDTO.getQuantity())
                .skuCode(inventoryDTO.getSkuCode())
                .build();

        newInventory.setCreatedAt(LocalDateTime.now());
        newInventory.setUpdatedAt(LocalDateTime.now());

        return newInventory;
    };

    private InventoryDTO inventoryToInventoryDTO(Inventory inventory) {
        InventoryDTO inventoryDTO = InventoryDTO.builder()
                .inventoryId(inventory.getInventoryId())
                .quantity(inventory.getQuantity())
                .skuCode(inventory.getSkuCode())
                .build();

        inventoryDTO.setCreatedAt(inventory.getCreatedAt());
        inventoryDTO.setUpdatedAt(inventory.getUpdatedAt());

        return inventoryDTO;
    };


}
