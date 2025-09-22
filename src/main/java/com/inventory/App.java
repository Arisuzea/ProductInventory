package com.inventory;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        BackendService backend = new BackendService();
        InventoryManager manager = new InventoryManager(backend);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Inventory System ---");
            System.out.println("1. List Products");
            System.out.println("2. Add Product");
            System.out.println("3. Remove Product");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine();
            switch (choice) {
                case "1" -> manager.listProducts();
                case "2" -> {
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Quantity: ");
                    int qty = Integer.parseInt(sc.nextLine());
                    manager.addProduct(new Product(id, name, qty));
                }
                case "3" -> {
                    System.out.print("ID to remove: ");
                    String id = sc.nextLine();
                    manager.removeProduct(id);
                }
                case "0" -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }
}
