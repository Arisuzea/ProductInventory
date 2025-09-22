package com.inventory;

import java.util.*;

public class InventoryManager {
    private Map<String, Product> inventory = new HashMap<>();
    private BackendService backend;

    public InventoryManager(BackendService backend) {
        this.backend = backend;
    }

    public void addProduct(Product product) {
        inventory.put(product.getId(), product);
        backend.saveProduct(product); // placeholder for DB
        System.out.println("Product added: " + product);
    }

    public void removeProduct(String id) {
        Product removed = inventory.remove(id);
        if (removed != null) {
            backend.deleteProduct(id); // placeholder
            System.out.println("Removed: " + removed);
        } else {
            System.out.println("Product not found.");
        }
    }

    public void listProducts() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        inventory.values().forEach(System.out::println);
    }
}
