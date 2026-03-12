package com.tqk.stationeryecommercebackend.controller;

import com.tqk.stationeryecommercebackend.dto.request.AddUpdateCategoryRequest;
import com.tqk.stationeryecommercebackend.dto.response.CategoryResponse;
import com.tqk.stationeryecommercebackend.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    private final CategoryService categoryService;

    @Autowired
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public ResponseEntity<?> getActiveCategories() {
        List<CategoryResponse> categories = categoryService.getActiveCategories();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/admin")
    public ResponseEntity<?> getAllCategories() {
        List<CategoryResponse> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Integer id) {
        CategoryResponse category = categoryService.getCategoryResponseById(id);
        return ResponseEntity.ok(category);
    }

    @GetMapping("/by-slug/{slug}")
    public ResponseEntity<?> getCategoryBySlug(@PathVariable String slug) {
        CategoryResponse category = categoryService.getCategoryResponseBySlug(slug);
        return ResponseEntity.ok(category);
    }

    @GetMapping("get-id-by-slug/{slug}")
    public ResponseEntity<?> getCategoryIdBySlug(@PathVariable String slug) {
        Integer categoryId = categoryService.getCategoryIdBySlug(slug);
        return ResponseEntity.ok(categoryId);
    }

    @PostMapping("/admin")
    public ResponseEntity<?> updateCategory(@RequestBody AddUpdateCategoryRequest request) {
        CategoryResponse category = categoryService.createCategory(request);
        return ResponseEntity.ok(category);
    }

    @PutMapping("/admin/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Integer id, @RequestBody AddUpdateCategoryRequest request) {
        CategoryResponse category = categoryService.updateCategory(id, request);
        return ResponseEntity.ok(category);
    }

    @DeleteMapping("/admin/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Integer id) {
        Integer categoryId = categoryService.deleteCategory(id);
        return ResponseEntity.ok(categoryId);
    }
}
