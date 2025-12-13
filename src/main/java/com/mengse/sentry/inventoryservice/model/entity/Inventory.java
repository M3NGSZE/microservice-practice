package com.mengse.sentry.inventoryservice.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Builder
@Data
@Table(name = "inventory")
@AllArgsConstructor
@NoArgsConstructor
public class Inventory extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "inventory_id")
    private UUID inventoryId;

    @Column(name = "sku_code")
    private String skuCode;

    private Integer quantity;
}
