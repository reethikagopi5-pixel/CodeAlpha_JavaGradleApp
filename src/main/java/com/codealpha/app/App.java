package com.codealpha.app;

/**
 * CodeAlpha DevOps Internship - Task 3: Java Application using Gradle
 *
 * Demo entry point showing the InventoryService in action.
 * Run with: ./gradlew run
 */
public class App {

    public static void main(String[] args) {
        InventoryService inventory = new InventoryService();

        System.out.println("=== CodeAlpha DevOps - Inventory Demo (Java + Gradle) ===");

        inventory.addStock("Docker Images", 50);
        inventory.addStock("Jenkins Nodes", 5);
        inventory.addStock("Docker Images", 10);
        inventory.removeStock("Docker Images", 20);

        System.out.println("Docker Images in stock: " + inventory.getQuantity("Docker Images"));
        System.out.println("Jenkins Nodes in stock: " + inventory.getQuantity("Jenkins Nodes"));
        System.out.println("Distinct items tracked: " + inventory.distinctItemCount());
        System.out.println("Total units in inventory: " + inventory.totalUnits());

        System.out.println("Build successful. Gradle + Java DevOps pipeline verified.");
    }
}
