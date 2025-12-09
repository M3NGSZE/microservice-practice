package com.mengse.sentry.productservice.controller;

import com.mengse.sentry.productservice.model.dto.ProductDTO;
import com.mengse.sentry.productservice.model.request.ProductRequest;
import com.mengse.sentry.productservice.model.response.ApiResponse;
import com.mengse.sentry.productservice.service.ProductService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/product")
@Tag(name = "Product", description = "Mange product such as sale, add new product, get product, and product detail")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ApiResponse<ProductDTO>> createProduct(@RequestBody ProductRequest request) {

        ProductDTO product = productService.createProduct(request);

        return ResponseEntity.ok()
                .body(ApiResponse.<ProductDTO>builder()
                        .message("New product has successfully created")
                        .status(HttpStatus.CREATED)
                        .payload(product)
                        .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductDTO>>> getAllProducts() {

        List<ProductDTO> products = productService.findAllProducts();

        return ResponseEntity.ok()
                .body(ApiResponse.<List<ProductDTO>>builder()
                        .message("All products has successfully fetched")
                        .status(HttpStatus.OK)
                        .payload(products)
                        .build());
    }
}
