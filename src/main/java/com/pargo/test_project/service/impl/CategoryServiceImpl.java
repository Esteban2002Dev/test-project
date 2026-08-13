package com.pargo.test_project.service.impl;

import java.util.List;
import java.util.Optional;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pargo.test_project.entity.Category;
import com.pargo.test_project.repository.CategoryRepository;
import com.pargo.test_project.service.CategoryService;

import lombok.SneakyThrows;

/**
 * 4. Despues de crear el service, creamos la implementacion heredando la interfaz pa que no se nos olvide nada
 * CategoryServiceImpl
 */
@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    @SneakyThrows
    public Category createCategory(Category category) {
        if (categoryRepository.existByCategoryName(category.getName())) {
            throw new BadRequestException("This category already exists!");
        }
        Category newCategory = categoryRepository.save(category);
        return newCategory;
    }

    @Override
    @SneakyThrows
    public void deleteCategory(Long categoryId) {
        Optional<Category> category = categoryRepository.findById(categoryId);
        if (!category.isPresent()) {
            throw new Exception("Category not found");
        }

        categoryRepository.deleteById(categoryId);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Optional<Category> getCategoryById(Long categoryId) {
        Optional<Category> category = categoryRepository.findById(categoryId);
        return category;
    }

    @Override
    @SneakyThrows
    public Category updateCategory(Long categoryId, Category category) {
        Category existingCategory = categoryRepository.findById(categoryId)
            .orElseThrow(() -> new Exception("Category not found."));

        existingCategory.setName(category.getName());

        return categoryRepository.save(existingCategory);
    }
    

}
