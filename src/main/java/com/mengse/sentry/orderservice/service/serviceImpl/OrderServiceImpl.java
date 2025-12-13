package com.mengse.sentry.orderservice.service.serviceImpl;

import com.mengse.sentry.orderservice.client.InventoryClient;
import com.mengse.sentry.orderservice.model.dto.OrderDTO;
import com.mengse.sentry.orderservice.model.entity.Order;
import com.mengse.sentry.orderservice.model.request.OrderRequest;
import com.mengse.sentry.orderservice.reposity.OrderRepository;
import com.mengse.sentry.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final InventoryClient inventoryClient;

    @Override
    public OrderDTO createOrder(OrderRequest orderRequest) {

        // 1. using mockito
        // 2. use wiremock
        Boolean inStock = inventoryClient.isInStock(orderRequest.getSkuCode(), orderRequest.getQuantity());

        if (!inStock) {
            throw new RuntimeException("Product with SkuCode " + orderRequest.getSkuCode() + " is not in stock");
        }

        Order order = orderRequestToOrder(orderRequest);

        Order savedOrder = orderRepository.save(order);

        return orderToOrderDTO(savedOrder);
    }

    @Override
    public List<OrderDTO> findAllOrder() {

        return orderRepository.findAll()
                .stream()
                .map(this::orderToOrderDTO)
                .collect(Collectors.toList());
    }


    private OrderDTO orderToOrderDTO(Order newOrder) {

        OrderDTO orderDTO = OrderDTO.builder()
                .orderId(newOrder.getOrderId())
                .orderNumber(newOrder.getOrderNumber())
                .skuCode(newOrder.getSkuCode())
                .price(newOrder.getPrice())
                .quantity(newOrder.getQuantity())
                .build();

        orderDTO.setCreatedAt(newOrder.getCreatedAt());
        orderDTO.setUpdatedAt(newOrder.getUpdatedAt());

        return orderDTO;
    }

    private Order orderRequestToOrder(OrderRequest request) {
        Order order = Order.builder()
                .orderNumber(UUID.randomUUID().toString())
                .skuCode(request.getSkuCode())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .build();

        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());

        return order;
    }
}
