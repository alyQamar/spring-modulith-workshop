package com.sivalabs.bookstore.catalog;

import com.sivalabs.bookstore.catalog.domain.ProductService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CatalogApi {
    private final ProductService productService;
    public CatalogApi(ProductService productService) {
        this.productService = productService;
    }

    public Optional<Product> getByCode(String code) {
        return productService.getByCode(code);
    }
}