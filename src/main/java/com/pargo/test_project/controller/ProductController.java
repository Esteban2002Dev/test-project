package com.pargo.test_project.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pargo.test_project.entity.Product;
import com.pargo.test_project.entity.ProductStatus;
import com.pargo.test_project.service.ProductService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    // ResponseEntity -> Respresenta la respuesta HTTP completa, incluyendo el estado, los encabezados y el cuerpo.
    // el <?> es el equivalente a un `any` en TypeScript, es decir, que puede ser cualquier tipo de objeto.
    @PostMapping("/create/{categoryId}")
    public ResponseEntity<?> createProduct(
        @PathVariable(required = true) Long categoryId,
        @RequestParam("productName") String productName,
        @RequestParam("productDescription") String productDescription,
        @RequestParam("productPrice") Double productPrice,
        @RequestParam("productQuantity") Integer productQuantity,
        @RequestParam("productStatus") ProductStatus productStatus
    ) {
        // Product createdProduct = productService.createProduct(product);
        Product createdProduct = new Product();
        createdProduct.setName(productName);
        createdProduct.setDescription(productDescription);
        createdProduct.setPrice(java.math.BigDecimal.valueOf(productPrice));
        createdProduct.setQuantity(productQuantity);
        createdProduct.setStatus(productStatus);

        Product savedProduct = productService.createProduct(categoryId, createdProduct);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/search/id/{productId}")
    public ResponseEntity<?> getProductById(
        @PathVariable Long productId
    ) {
        Optional<Product> product = productService.getProductById(productId);

        return product.isPresent()
            ? ResponseEntity.ok(product.get())
            : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
    }
    
    @PostMapping("/bulk-create-products/{categoryId}")
    public ResponseEntity<?> bulkCreateProducts(
        @PathVariable Long categoryId,
        @RequestBody List<Product> products
    ) {
        List<Product> createdProducts = products.stream()
            .map(product -> productService.createProduct(categoryId, product))
            .toList();

        return ResponseEntity.status(HttpStatus.CREATED).body(createdProducts);
    }

    @DeleteMapping("/delete/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long productId) {
        Product existingProduct = productService.getProductById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));

        productService.deleteProduct(existingProduct.getId());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/name/{name}")
    public ResponseEntity<?> getProductByName(@PathVariable String name) {
        Optional<Product> product = productService.getProductByName(name);

        return product.isPresent() ? ResponseEntity.ok(product.get()) : ResponseEntity.notFound().build();
    }
    
    @PutMapping("/update/{productId}")
    public ResponseEntity<?> updateProduct(
        @PathVariable Long productId,
        @RequestBody Product product
    ) {
        try {
            Product updatedProduct = new Product();
            updatedProduct.setDescription(product.getDescription());
            updatedProduct.setName(product.getName());
            updatedProduct.setPrice(product.getPrice());
            updatedProduct.setQuantity(product.getQuantity());
            updatedProduct.setStatus(product.getStatus());
            
            Product newProduct = productService.updateProduct(productId, updatedProduct);

            return ResponseEntity.ok(newProduct);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/status/{productId}")
    public ResponseEntity<?> updateProductStatus(
        @PathVariable Long productId,
        @RequestBody ProductStatus status
    ) {
        try {
            Product product = productService.updateProductStatus(productId, status);
            return ResponseEntity.ok(product);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/search/status/{productStatus}")
    public ResponseEntity<List<Product>> getByStatus(
        @PathVariable ProductStatus productStatus
    ) {
        List<Product> products = productService.getProductsByStatus(productStatus);
        return ResponseEntity.ok(products);
    }
    
}
