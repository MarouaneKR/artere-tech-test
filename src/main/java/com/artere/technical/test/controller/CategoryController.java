package com.artere.technical.test.controller;

import com.artere.technical.test.model.Category;
import com.artere.technical.test.service.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public Category createCategory(@RequestBody Category category) {
        return categoryService.createCategory(category);
    }

    @GetMapping
    public List<Category> retrieveAllCategories() {
        return categoryService.findAll();
    }

    @PutMapping("/{id}")
    public Category updateCategory(@PathVariable Long id, @RequestBody Category category) {
        return categoryService.updateCategory(id, category);
    }

    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
    }

    @PostMapping("/{parentId}/sub/{childId}")
    public Category addSubCategory(@PathVariable Long parentId, @PathVariable Long childId) {
        return categoryService.addSubCategory(parentId, childId);
    }
}