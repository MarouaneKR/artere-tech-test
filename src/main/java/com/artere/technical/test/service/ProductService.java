package com.artere.technical.test.service;

import com.artere.technical.test.model.Category;
import com.artere.technical.test.model.Product;
import com.artere.technical.test.repository.CategoryRepository;
import com.artere.technical.test.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product updated) {
        Product productToUpdate = productRepository.findById(id).orElseThrow();
        productToUpdate.setName(updated.getName());
        productToUpdate.setPrice(updated.getPrice());
        productToUpdate.setQuantity(updated.getQuantity());
        return productRepository.save(productToUpdate);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public Product assignToCategory(Long productId, Long categoryId) {
        Product product = productRepository.findById(productId).orElseThrow();
        Category category = categoryRepository.findById(categoryId).orElseThrow();
        product.setCategory(category);
        return productRepository.save(product);
    }

    public Product removeFromCategory(Long productId) {
        Product product = productRepository.findById(productId).orElseThrow();
        product.setCategory(null);
        return productRepository.save(product);
    }
}