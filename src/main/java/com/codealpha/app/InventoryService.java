package com.codealpha.app;

import java.util.HashMap;
import java.util.Map;

/**
 * A simple in-memory inventory management service.
 * Demonstrates core business logic that Gradle will build and test.
 */
public class InventoryService {

    private final Map<String, Integer> stock = new HashMap<>();

    /** Add a given quantity of an item to stock. Negative quantities are rejected. */
    public void addStock(String item, int quantity) {
        if (item == null || item.isBlank()) {
            throw new IllegalArgumentException("Item name must not be blank");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity to add cannot be negative");
        }
        stock.merge(item, quantity, Integer::sum);
    }

    /** Remove a given quantity of an item from stock. Throws if insufficient stock. */
    public void removeStock(String item, int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity to remove cannot be negative");
        }
        int current = stock.getOrDefault(item, 0);
        if (current < quantity) {
            throw new IllegalStateException(
                "Insufficient stock for '" + item + "': have " + current + ", need " + quantity);
        }
        stock.put(item, current - quantity);
    }

    /** Get the current quantity of an item (0 if never added). */
    public int getQuantity(String item) {
        return stock.getOrDefault(item, 0);
    }

    /** Total number of distinct items tracked. */
    public int distinctItemCount() {
        return stock.size();
    }

    /** Total units across all items. */
    public int totalUnits() {
        return stock.values().stream().mapToInt(Integer::intValue).sum();
    }
}
