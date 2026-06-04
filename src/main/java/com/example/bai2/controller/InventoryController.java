package com.example.bai2.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @PostMapping("/products")
    public Map<String, Object> addProduct(@RequestBody Map<String, Object> product) {
        return Map.of(
                "message", "Product created",
                "product", product
        );
    }

    @PutMapping("/products/{id}/quantity")
    public Map<String, Object> updateQuantity(@PathVariable Long id, @RequestBody Map<String, Object> payload) {
        return Map.of(
                "message", "Product quantity updated",
                "productId", id,
                "quantity", payload.get("quantity")
        );
    }

    @DeleteMapping("/products/{id}")
    public Map<String, Object> deleteProduct(@PathVariable Long id) {
        return Map.of(
                "message", "Product deleted",
                "productId", id
        );
    }
}
