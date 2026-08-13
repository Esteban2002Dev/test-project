package com.pargo.test_project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pargo.test_project.entity.Category;

/**
 * 2. Despues de crear el entity, configuramos el repository
 * Aqui van todas las funciones que se implementaran en el servicio para tenerlas para heredar.
 * CategoryRepository
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    Optional<Category> findByCategory(String categoryName);

    Boolean existByCategoryName(String categoryName);
}
