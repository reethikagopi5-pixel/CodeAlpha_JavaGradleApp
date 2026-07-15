package com.codealpha.app;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InventoryServiceTest {

    private InventoryService inventory;

    @BeforeEach
    void setUp() {
        inventory = new InventoryService();
    }

    @Test
    void addStock_increasesQuantity() {
        inventory.addStock("Widgets", 10);
        assertEquals(10, inventory.getQuantity("Widgets"));
    }

    @Test
    void addStock_accumulatesAcrossCalls() {
        inventory.addStock("Widgets", 10);
        inventory.addStock("Widgets", 5);
        assertEquals(15, inventory.getQuantity("Widgets"));
    }

    @Test
    void removeStock_decreasesQuantity() {
        inventory.addStock("Widgets", 10);
        inventory.removeStock("Widgets", 4);
        assertEquals(6, inventory.getQuantity("Widgets"));
    }

    @Test
    void removeStock_throwsWhenInsufficient() {
        inventory.addStock("Widgets", 2);
        assertThrows(IllegalStateException.class, () -> inventory.removeStock("Widgets", 5));
    }

    @Test
    void addStock_rejectsNegativeQuantity() {
        assertThrows(IllegalArgumentException.class, () -> inventory.addStock("Widgets", -1));
    }

    @Test
    void addStock_rejectsBlankItemName() {
        assertThrows(IllegalArgumentException.class, () -> inventory.addStock("  ", 5));
    }

    @Test
    void getQuantity_returnsZeroForUnknownItem() {
        assertEquals(0, inventory.getQuantity("Nonexistent"));
    }

    @Test
    void distinctItemCount_tracksUniqueItems() {
        inventory.addStock("Widgets", 1);
        inventory.addStock("Gadgets", 1);
        inventory.addStock("Widgets", 1);
        assertEquals(2, inventory.distinctItemCount());
    }

    @Test
    void totalUnits_sumsAcrossAllItems() {
        inventory.addStock("Widgets", 10);
        inventory.addStock("Gadgets", 5);
        assertEquals(15, inventory.totalUnits());
    }
}
