package com.example.game.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.game.model.CategoryModel;
import com.example.game.repository.CategoryRepo;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
@Transactional
public class CategoryService {
    private CategoryRepo categoryRepo;

    public CategoryModel createCategory(CategoryModel categoryModel) {
        return categoryRepo.save(categoryModel);
    }

    public List<CategoryModel> readAllCategory() {
        return categoryRepo.findAll();
    }

    public CategoryModel readCategoryById(Integer categoryId) {
        return categoryRepo.findById(categoryId).orElse(null);
    }

    public CategoryModel updateCategory(Integer categoryId, CategoryModel categoryModel) {
        CategoryModel hasCategory = categoryRepo.findById(categoryId).orElse(null);

        hasCategory.setCategoryName(categoryModel.getCategoryName());
        hasCategory.setCategoryDescription(categoryModel.getCategoryDescription());
        hasCategory.setCategoryIcon(categoryModel.getCategoryIcon());

        return categoryRepo.save(hasCategory);
    }

    public void deleteCategory(Integer categoryId) {
        categoryRepo.deleteById(categoryId);
    }
}
