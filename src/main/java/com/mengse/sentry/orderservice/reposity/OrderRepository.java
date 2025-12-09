package com.mengse.sentry.orderservice.reposity;

import com.mengse.sentry.orderservice.model.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
}
