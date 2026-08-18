package com.example.productmanagement;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;


@RestController
public class ProductController {
    ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/api/products")
    public ArrayList<Product> getAllProduct () {
        return productService.getAllProduct();
    }

    @PostMapping("/api/products")
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    @PutMapping("/api/products/{id}")
    public Product updateProduct(@PathVariable int id, @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    @DeleteMapping("/api/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        boolean result = productService.deleteProduct(id);
        if (result) {
            return ResponseEntity.ok("Xóa sản phẩm thành cong");
        }
        return ResponseEntity.notFound().build();
    }
}
