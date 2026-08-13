package com.pargo.test_project.service;

import java.util.List;
import java.util.Optional;

import com.pargo.test_project.entity.Category;

/**
 * 3. Creamo esta interfaz con las funciones que habra en el service.
 * CategoryService
 */
public interface CategoryService {

    List<Category> getAllCategories();

    Category createCategory(Category category);

    Optional<Category> getCategoryById(Long categoryId);

    Category updateCategory(Long categoryId, Category category);

    void deleteCategory(Long categoryId);
}
