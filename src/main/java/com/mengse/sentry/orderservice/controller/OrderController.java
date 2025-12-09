package com.mengse.sentry.orderservice.controller;

import com.mengse.sentry.orderservice.model.dto.OrderDTO;
import com.mengse.sentry.orderservice.model.request.OrderRequest;
import com.mengse.sentry.orderservice.model.response.ApiResponse;
import com.mengse.sentry.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<ApiResponse<OrderDTO>> createProduct(@RequestBody OrderRequest orderRequest) {

        OrderDTO product = orderService.createOrder(orderRequest);

        return ResponseEntity.ok()
                .body(ApiResponse.<OrderDTO>builder()
                        .message("New order has successfully created")
                        .status(HttpStatus.CREATED)
                        .payload(product)
                        .build());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<List<OrderDTO>>> createProduct() {

        List<OrderDTO> products = orderService.findAllProducts();

        return ResponseEntity.ok()
                .body(ApiResponse.<List<OrderDTO>>builder()
                        .message("All orders has successfully fetched")
                        .status(HttpStatus.CREATED)
                        .payload(products)
                        .build());
    }
}
