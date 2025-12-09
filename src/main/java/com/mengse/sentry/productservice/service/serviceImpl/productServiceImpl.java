package com.mengse.sentry.productservice.service.serviceImpl;

import com.mengse.sentry.productservice.model.dto.ProductDTO;
import com.mengse.sentry.productservice.model.entity.Product;
import com.mengse.sentry.productservice.model.request.ProductRequest;
import com.mengse.sentry.productservice.repository.ProductRepository;
import com.mengse.sentry.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class productServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public ProductDTO createProduct(ProductRequest request) {

        Product newProduct = productDTOToProduct(request);

        Product product = productRepository.save(newProduct);

        return productToProductDTO(product);
    }

    @Override
    public List<ProductDTO> findAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::productToProductDTO)
                .collect(Collectors.toList());
    }

    private ProductDTO productToProductDTO(Product newProduct) {

        ProductDTO productDTO = ProductDTO.builder()
                .productId(newProduct.getProductId())
                .productName(newProduct.getProductName())
                .description(newProduct.getDescription())
                .price(newProduct.getPrice())
                .quantity(newProduct.getQuantity())
                .build();

        productDTO.setCreatedAt(newProduct.getCreatedAt());
        productDTO.setUpdatedAt(newProduct.getUpdatedAt());

        return productDTO;
    }

    private Product productDTOToProduct(ProductRequest request) {
        Product product = Product.builder()
                .productName(request.getProductName())
                .description(request.getDescription())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .build();

        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());

        return product;
    }
}
