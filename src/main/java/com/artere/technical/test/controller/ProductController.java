package com.artere.technical.test.controller;

import com.artere.technical.test.model.Product;
import com.artere.technical.test.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/produits")
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public Product create(@RequestBody Product product) {
        return productService.createProduct(product);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    @PostMapping("/{productId}/category/{categoryId}")
    public Product assign(@PathVariable Long productId, @PathVariable Long categoryId) {
        return productService.assignToCategory(productId, categoryId);
    }

    @DeleteMapping("/{productId}/category")
    public Product unassign(@PathVariable Long productId) {
        return productService.removeFromCategory(productId);
    }

}
