package com.example.game.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.game.model.CategoryModel;
import com.example.game.service.CategoryService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/category")
@CrossOrigin(origins = "http://127.0.0.1:5500", allowCredentials = "true")
public class CategoryController {
    private CategoryService categoryService;

    @PostMapping
    public ResponseEntity<CategoryModel> createCategory(@RequestBody CategoryModel categoryModel) {
        CategoryModel postCategory = categoryService.createCategory(categoryModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(postCategory);
    }

    @GetMapping
    public ResponseEntity<List<CategoryModel>> readAllCategory() {
        List<CategoryModel> getAllCategory = categoryService.readAllCategory();
        return ResponseEntity.ok(getAllCategory);
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<CategoryModel> readCategoryById(@PathVariable Integer categoryId) {
        CategoryModel getCategoryById = categoryService.readCategoryById(categoryId);
        return ResponseEntity.ok((getCategoryById));
    }

    @PutMapping("/{categoryId}")
    public ResponseEntity<CategoryModel> updateCategory(@PathVariable Integer categoryId,
            @RequestBody CategoryModel categoryModel) {
        CategoryModel putCategory = categoryService.updateCategory(categoryId, categoryModel);
        return ResponseEntity.ok(putCategory);
    }

    @DeleteMapping("/{categoryId}")
    public ResponseEntity<String> deleteCategory(@PathVariable Integer categoryId) {
        categoryService.deleteCategory(categoryId);
        return ResponseEntity.ok("Delete");
    }
}