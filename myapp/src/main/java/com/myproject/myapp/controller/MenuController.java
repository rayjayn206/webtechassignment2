package com.myproject.myapp.controller;

import com.myproject.myapp.model.MenuItem;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/menu")
public class MenuController {
    
    private List<MenuItem> menuItems = new ArrayList<>(Arrays.asList(
        new MenuItem(1L, "Spring Rolls", "Vietnamese appetizer with shrimp", 5.99, "Appetizer", true),
        new MenuItem(2L, "Caesar Salad", "Fresh romaine lettuce salad", 8.99, "Appetizer", true),
        new MenuItem(3L, "Grilled Salmon", "Fresh salmon with lemon butter", 18.99, "Main Course", true),
        new MenuItem(4L, "Ribeye Steak", "Premium cut steak", 24.99, "Main Course", true),
        new MenuItem(5L, "Pasta Carbonara", "Italian pasta with bacon and cream", 14.99, "Main Course", false),
        new MenuItem(6L, "Chocolate Cake", "Rich chocolate layer cake", 7.99, "Dessert", true),
        new MenuItem(7L, "Cheesecake", "New York style cheesecake", 8.99, "Dessert", true),
        new MenuItem(8L, "Iced Tea", "Refreshing sweet tea", 2.99, "Beverage", true)
    ));

    @GetMapping
    public ResponseEntity<List<MenuItem>> getAllMenuItems() {
        return ResponseEntity.ok(menuItems);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getMenuItemById(@PathVariable Long id) {
        Optional<MenuItem> item = menuItems.stream().filter(m -> m.getId().equals(id)).findFirst();
        return item.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<MenuItem>> getItemsByCategory(@PathVariable String category) {
        List<MenuItem> results = menuItems.stream()
            .filter(m -> m.getCategory().equalsIgnoreCase(category))
            .toList();
        return ResponseEntity.ok(results);
    }

    @GetMapping("/available")
    public ResponseEntity<List<MenuItem>> getAvailableItems(@RequestParam(required = false) Boolean available) {
        List<MenuItem> results = menuItems.stream()
            .filter(m -> available == null || m.isAvailable() == available)
            .toList();
        return ResponseEntity.ok(results);
    }

    @GetMapping("/search")
    public ResponseEntity<List<MenuItem>> searchByName(@RequestParam String name) {
        List<MenuItem> results = menuItems.stream()
            .filter(m -> m.getName().toLowerCase().contains(name.toLowerCase()))
            .toList();
        return ResponseEntity.ok(results);
    }

    @PostMapping
    public ResponseEntity<MenuItem> addMenuItem(@RequestBody MenuItem menuItem) {
        if (menuItems.isEmpty()) {
            menuItem.setId(1L);
        } else {
            Long maxId = menuItems.stream().mapToLong(MenuItem::getId).max().orElse(0L);
            menuItem.setId(maxId + 1);
        }
        menuItems.add(menuItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(menuItem);
    }

    @PutMapping("/{id}/availability")
    public ResponseEntity<MenuItem> toggleAvailability(@PathVariable Long id) {
        Optional<MenuItem> itemOpt = menuItems.stream().filter(m -> m.getId().equals(id)).findFirst();
        if (itemOpt.isPresent()) {
            MenuItem item = itemOpt.get();
            item.setAvailable(!item.isAvailable());
            return ResponseEntity.ok(item);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable Long id) {
        boolean removed = menuItems.removeIf(m -> m.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
