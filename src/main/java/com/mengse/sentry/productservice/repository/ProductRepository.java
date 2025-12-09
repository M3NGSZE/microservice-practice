package com.mengse.sentry.productservice.repository;

import com.mengse.sentry.productservice.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
}
