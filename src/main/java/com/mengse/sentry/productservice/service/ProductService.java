package com.mengse.sentry.productservice.service;

import com.mengse.sentry.productservice.model.dto.ProductDTO;
import com.mengse.sentry.productservice.model.request.ProductRequest;

import java.util.List;

public interface ProductService {
    ProductDTO createProduct(ProductRequest product);

    List<ProductDTO> findAllProducts();
}
