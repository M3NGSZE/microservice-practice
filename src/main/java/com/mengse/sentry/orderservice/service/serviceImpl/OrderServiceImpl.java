package com.mengse.sentry.orderservice.service.serviceImpl;

import com.mengse.sentry.orderservice.model.dto.OrderDTO;
import com.mengse.sentry.orderservice.model.entity.Order;
import com.mengse.sentry.orderservice.model.request.OrderRequest;
import com.mengse.sentry.orderservice.reposity.OrderRepository;
import com.mengse.sentry.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    @Override
    public OrderDTO createOrder(OrderRequest orderRequest) {
        return null;
    }

    @Override
    public List<OrderDTO> findAllProducts() {
        return List.of();
    }


//    private OrderDTO productToProductDTO(Order newProduct) {
//
//        OrderDTO productDTO = OrderDTO.builder()
//                .productId(newProduct.getProductId())
//                .productName(newProduct.getProductName())
//                .description(newProduct.getDescription())
//                .price(newProduct.getPrice())
//                .quantity(newProduct.getQuantity())
//                .build();
//
//        productDTO.setCreatedAt(newProduct.getCreatedAt());
//        productDTO.setUpdatedAt(newProduct.getUpdatedAt());
//
//        return productDTO;
//    }
//
//    private Product productDTOToProduct(ProductRequest request) {
//        Product product = Product.builder()
//                .productName(request.getProductName())
//                .description(request.getDescription())
//                .price(request.getPrice())
//                .quantity(request.getQuantity())
//                .build();
//
//        product.setCreatedAt(LocalDateTime.now());
//        product.setUpdatedAt(LocalDateTime.now());
//
//        return product;
//    }
}
