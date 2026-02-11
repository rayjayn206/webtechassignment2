package com.myproject.myapp.controller;

import com.myproject.myapp.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    
    private List<Product> products = new ArrayList<>(Arrays.asList(
        new Product(1L, "Laptop", "High-performance laptop", 999.99, "Electronics", 5, "Dell"),
        new Product(2L, "Mouse", "Wireless mouse", 29.99, "Electronics", 20, "Logitech"),
        new Product(3L, "Keyboard", "Mechanical keyboard", 89.99, "Electronics", 15, "Corsair"),
        new Product(4L, "Monitor", "4K monitor", 399.99, "Electronics", 8, "Samsung"),
        new Product(5L, "Headphones", "Noise-cancelling headphones", 199.99, "Electronics", 12, "Sony"),
        new Product(6L, "Coffee Maker", "Automatic coffee maker", 79.99, "Home & Kitchen", 10, "Philips"),
        new Product(7L, "Blender", "High-speed blender", 49.99, "Home & Kitchen", 0, "Ninja"),
        new Product(8L, "Toaster", "4-slice toaster", 39.99, "Home & Kitchen", 7, "Breville"),
        new Product(9L, "Running Shoes", "Comfortable running shoes", 119.99, "Sports", 25, "Nike"),
        new Product(10L, "Yoga Mat", "Non-slip yoga mat", 24.99, "Sports", 18, "Adidas")
    ));

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit) {
        List<Product> result = products;
        if (page != null && limit != null && page > 0 && limit > 0) {
            int start = (page - 1) * limit;
            int end = Math.min(start + limit, products.size());
            result = products.subList(start, end);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProductById(@PathVariable Long productId) {
        Optional<Product> product = products.stream().filter(p -> p.getProductId().equals(productId)).findFirst();
        return product.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        List<Product> results = products.stream()
            .filter(p -> p.getCategory().equalsIgnoreCase(category))
            .toList();
        return ResponseEntity.ok(results);
    }

    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<Product>> getProductsByBrand(@PathVariable String brand) {
        List<Product> results = products.stream()
            .filter(p -> p.getBrand().equalsIgnoreCase(brand))
            .toList();
        return ResponseEntity.ok(results);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchByKeyword(@RequestParam String keyword) {
        List<Product> results = products.stream()
            .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                    p.getDescription().toLowerCase().contains(keyword.toLowerCase()))
            .toList();
        return ResponseEntity.ok(results);
    }

    @GetMapping("/price-range")
    public ResponseEntity<List<Product>> getProductsByPriceRange(
            @RequestParam Double min,
            @RequestParam Double max) {
        List<Product> results = products.stream()
            .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
            .toList();
        return ResponseEntity.ok(results);
    }

    @GetMapping("/in-stock")
    public ResponseEntity<List<Product>> getInStockProducts() {
        List<Product> results = products.stream()
            .filter(p -> p.getStockQuantity() > 0)
            .toList();
        return ResponseEntity.ok(results);
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        if (products.isEmpty()) {
            product.setProductId(1L);
        } else {
            Long maxId = products.stream().mapToLong(Product::getProductId).max().orElse(0L);
            product.setProductId(maxId + 1);
        }
        products.add(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long productId, @RequestBody Product productDetails) {
        Optional<Product> productOpt = products.stream().filter(p -> p.getProductId().equals(productId)).findFirst();
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            product.setName(productDetails.getName());
            product.setDescription(productDetails.getDescription());
            product.setPrice(productDetails.getPrice());
            product.setCategory(productDetails.getCategory());
            product.setStockQuantity(productDetails.getStockQuantity());
            product.setBrand(productDetails.getBrand());
            return ResponseEntity.ok(product);
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{productId}/stock")
    public ResponseEntity<Product> updateStock(@PathVariable Long productId, @RequestParam Integer quantity) {
        Optional<Product> productOpt = products.stream().filter(p -> p.getProductId().equals(productId)).findFirst();
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            product.setStockQuantity(quantity);
            return ResponseEntity.ok(product);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {
        boolean removed = products.removeIf(p -> p.getProductId().equals(productId));
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
