package com.sliit.product_service.controller;

import com.sliit.product_service.model.Product;
import com.sliit.product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

//    POST: create a new product
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }

//    GET: Get all products
    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

//    Get by ID: Get a specific product
    @GetMapping("/{id}")
    public Product getProductId(@PathVariable Long id){
        Optional<Product> product = productRepository.findById(id);
        return product.orElse(null); // Returns the product if found, or null if not
    }

//    DELETE: Delete a product by ID
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id){
        productRepository.deleteById(id);
        return "Product delete with id: " + id;
    }
}
