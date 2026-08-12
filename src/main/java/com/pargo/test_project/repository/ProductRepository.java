package com.pargo.test_project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pargo.test_project.entity.Product;
import com.pargo.test_project.entity.ProductStatus;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByName(String name);

    Optional<Product> findById(Long id);

    List<Product> findByStatus(ProductStatus status);
}
