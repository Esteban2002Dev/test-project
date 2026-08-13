package com.pargo.test_project.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pargo.test_project.entity.Category;
import com.pargo.test_project.entity.Product;
import com.pargo.test_project.entity.ProductStatus;
import com.pargo.test_project.repository.CategoryRepository;
import com.pargo.test_project.repository.ProductRepository;
import com.pargo.test_project.service.ProductService;

import lombok.SneakyThrows;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Product createProduct(Long categoryId, Product product) {
        // Verificar si la categoría existe
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));
        product.setCategory(category);
        
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return products.stream()
                .filter(product -> product.getStatus() != ProductStatus.DELETED)
                .toList();
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public Optional<Product> getProductByName(String name) {
        Optional<Product> product = productRepository.findByName(name);

        return product;
    }

    @Override
    public List<Product> getProductsByStatus(ProductStatus status) {

        return productRepository.findByStatus(status);
    }

    @Override
    // Permite lanzar excepciones sin necesidad de declararlas en la firma del método
    @SneakyThrows
    public Product updateProduct(Long id, Product product) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new Exception("Product not found with id: " + id));

        existingProduct.setName(product.getName());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setStatus(product.getStatus());

        return productRepository.save(existingProduct);
    }

    @Override
    @SneakyThrows
    public void deleteProduct(Long id) {
        productRepository.findById(id)
            .orElseThrow(() -> new Exception("Product not found with id: " + id));
        
        // productRepository.deleteById(id);
        productRepository.findById(id).ifPresent(product -> {
            product.setStatus(ProductStatus.DELETED);
            productRepository.save(product);
        });
    }

    @Override
    @SneakyThrows
    public Product updateProductStatus(Long id, ProductStatus status) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new Exception("Product not found with id: " + id));
        product.setStatus(status);
        return productRepository.save(product);
    }
    
}
