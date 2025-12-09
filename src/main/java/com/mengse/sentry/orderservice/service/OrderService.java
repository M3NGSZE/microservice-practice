package com.mengse.sentry.orderservice.service;

import com.mengse.sentry.orderservice.model.dto.OrderDTO;
import com.mengse.sentry.orderservice.model.request.OrderRequest;

import java.util.List;

public interface OrderService {
    OrderDTO createOrder(OrderRequest orderRequest);

    List<OrderDTO> findAllProducts();
}
