package com.artere.technical.test.service;

import com.artere.technical.test.model.Category;
import com.artere.technical.test.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Category updateCategory(Long id, Category updated) {
        Category categoryToUpdate = categoryRepository.findById(id).orElseThrow();
        categoryToUpdate.setName(updated.getName());
        categoryToUpdate.setDescription(updated.getDescription());
        return categoryRepository.save(categoryToUpdate);
    }

    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

    public Category addSubCategory(Long parentId, Long childId) {
        Category parent = categoryRepository.findById(parentId).orElseThrow();
        Category child = categoryRepository.findById(childId).orElseThrow();
        child.setParent(parent);
        return categoryRepository.save(child);
    }
}
