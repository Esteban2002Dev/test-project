package com.pargo.test_project.service;

import java.util.List;
import java.util.Optional;

import com.pargo.test_project.entity.Product;
import com.pargo.test_project.entity.ProductStatus;

public interface ProductService {
    
    Product createProduct(Long categoryId, Product product);

    List<Product> getAllProducts();

    Optional<Product> getProductByName(String name);

    Optional<Product> getProductById(Long id);

    Product updateProduct(Long id, Product product);

    void deleteProduct(Long id);

    Product updateProductStatus(Long id, ProductStatus status);

    List<Product> getProductsByStatus(ProductStatus status);
}
