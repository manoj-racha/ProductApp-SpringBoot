package com.hartford.product.controller;

import com.hartford.product.model.Product;
import com.hartford.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id) {
        return productService.getProductById(id);
    }
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable int id, @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable int id) {
        productService.deleteProduct(id);
    }
    @DeleteMapping
    public void deleteAllProducts() {
        // Implementation for deleting all products
        productService.deleteAllProducts();
    }
    @PostMapping("/bulk")
    public List<Product> createProducts(@RequestBody List<Product> products) {
        return products.stream().map(productService::createProduct).toList();
    }

}
