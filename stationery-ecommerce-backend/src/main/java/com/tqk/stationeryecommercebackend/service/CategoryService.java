package com.tqk.stationeryecommercebackend.service;

import com.tqk.stationeryecommercebackend.dto.request.AddUpdateCategoryRequest;
import com.tqk.stationeryecommercebackend.dto.response.CategoryResponse;
import com.tqk.stationeryecommercebackend.exception.category.CategoryNotFoundException;
import com.tqk.stationeryecommercebackend.model.Category;
import com.tqk.stationeryecommercebackend.repository.CategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.tqk.stationeryecommercebackend.model.Category.CategoryStatus.ACTIVE;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    @Autowired
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryResponse> getActiveCategories() {
        List<Category> categories = categoryRepository.findByStatusAndParentIsNull(ACTIVE);
        List<CategoryResponse> categoriesDto = new ArrayList<>();
        categories.forEach(category -> categoriesDto.add(convertToDto(category)));
        return categoriesDto;
    }

    public CategoryResponse getCategoryResponseById(Integer id) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new CategoryNotFoundException("Không tìm thấy danh mục với ID: " + id));
        return convertToDto(category);
    }

    public Category getCategoryById(Integer id) {
        return categoryRepository.findById(id).orElseThrow(() -> new CategoryNotFoundException("Không tìm thấy danh mục với ID: " + id));
    }

    public CategoryResponse getCategoryResponseBySlug(String slug) {
        Category category = categoryRepository.findBySlug(slug).orElseThrow(() -> new CategoryNotFoundException("Không tìm thấy danh mục với slug: " + slug));
        return convertToDto(category);
    }

    public Category getCategoryBySlug(String slug) {
        return categoryRepository.findBySlug(slug).orElseThrow(() -> new CategoryNotFoundException("Không tìm thấy danh mục với slug: " + slug));
    }

    public List<CategoryResponse> getAllCategories() {
        List<Category> categories = categoryRepository.findByParentIsNull();
        List<CategoryResponse> categoriesDto = new ArrayList<>();
        categories.forEach(category -> categoriesDto.add(convertToDto(category)));
        return categoriesDto;
    }

    @Transactional
    public CategoryResponse createCategory(AddUpdateCategoryRequest request) {
        Category category = new Category();
        category.setName(request.getName());
        category.setSlug(request.getSlug());

        // Kiểm tra parentId:
        // Nếu parentId == null --> Danh mục cần tạo mới chính là root
        // Nếu parentId != null --> Danh mục cân tạo mới chính là danh mục con
        if (request.getParentId() != null) {
            category.setParent(categoryRepository.findById(request.getParentId()).orElse(null));
        }

        //Gán giá trị status (ACTIVE/INACTIVE) cho danh mục
        category.setStatus(Category.CategoryStatus.valueOf(request.getStatus()));
        categoryRepository.save(category);
        return convertToDto(category);
    }

    @Transactional
    public CategoryResponse updateCategory(Integer id, AddUpdateCategoryRequest request) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new CategoryNotFoundException("Không tìm thấy danh mục với ID: " + id));
        category.setName(request.getName());
        category.setSlug(request.getSlug());
        if (request.getParentId() != null) {
            category.setParent(categoryRepository.findById(request.getParentId()).orElseThrow(() -> new CategoryNotFoundException("Không tìm thấy danh mục với ID: " + id)));
        } else {
            category.setParent(null);
        }
        category.setStatus(Category.CategoryStatus.valueOf(request.getStatus()));
        categoryRepository.save(category);
        return convertToDto(category);
    }

    @Transactional
    public Integer deleteCategory(Integer id) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new CategoryNotFoundException("Không tìm thấy danh mục với ID: " + id));
        categoryRepository.delete(category);
        return id;
    }

    public Integer getCategoryIdBySlug(String slug) {
        Category category = categoryRepository.findBySlug(slug).orElseThrow(() -> new CategoryNotFoundException("Không tìm thấy danh mục với slug: " + slug));
        return category.getId();
    }

    public CategoryResponse convertToDto(Category category) {
        CategoryResponse dto = new CategoryResponse();
        dto.setId(category.getId());
        dto.setParentId(category.getParent() != null ? category.getParent().getId() : null);
        dto.setName(category.getName());
        dto.setSlug(category.getSlug());
        dto.setStatus(String.valueOf(category.getStatus()));
        dto.setCreatedAt(category.getCreatedAt());
        dto.setUpdatedAt(category.getUpdatedAt());
        List<CategoryResponse> childrenDto = new ArrayList<>();
        category.getChildren().forEach(child -> childrenDto.add(convertToDto(child)));
        dto.setChildren(childrenDto);
        return dto;
    }
}
