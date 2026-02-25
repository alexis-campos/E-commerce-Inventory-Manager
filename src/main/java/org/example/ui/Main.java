package org.example.ui;
import org.example.exceptions.InvalidParameter;
import org.example.exceptions.EmptyInventory;
import org.example.exceptions.InvalidProduct;
import org.example.model.Product;
import org.example.service.InventoryService;
import org.example.service.InventoryStatisticsService;

import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        InventoryService inventoryService = new InventoryService();
        Scanner scanner = new Scanner(System.in);
        int option = 0;
        do{
            System.out.println("\n--- SYSTEM ---");
            System.out.println("1. Add product");
            System.out.println("2. Delete Product");
            System.out.println("3. Update Stock");
            System.out.println("4. Search for product by name");
            System.out.println("5. View all products");
            System.out.println("6. Statistics");
            System.out.println("7. Exit");
            System.out.print("Option: ");
            option = scanner.nextInt();

            switch (option) {
                case 1:
                    // Add Product
                    try {
                        System.out.print("Name of product: ");
                        String name = scanner.next();
                        System.out.print("Price: ");
                        double price = Double.parseDouble(scanner.next());
                        System.out.print("Stock: ");
                        int stock = Integer.parseInt(scanner.next());
                        System.out.print("Category: ");
                        String category = scanner.next();

                        Product newProduct = new Product(name, price, stock, category);
                        inventoryService.addProduct(newProduct);
                        System.out.println("Product successfully added.");

                    } catch (NumberFormatException e) {
                        System.out.println("Fatal error: You must enter valid numbers for price and stock. Please try again..");
                    } catch (InvalidParameter e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    //Delete Products
                    System.out.print("Name of product: ");
                    String name = scanner.next();
                    try {
                        inventoryService.deleteProductByName(name);
                        System.out.println("The product "+name+" was deleted");
                    } catch (InvalidProduct e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    //Update Stock
                    System.out.print("Name of product: ");
                    name = scanner.next();
                    System.out.print("New stock arrives: ");
                    int newStock = scanner.nextInt();
                    try {
                        inventoryService.updateStockByName(name, newStock);
                        System.out.println("The new stock of "+ name+ " is: "+newStock);
                    } catch (InvalidProduct e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    //Search for product by name
                    System.out.print("Name of product: ");
                    name = scanner.next();
                    try {
                        System.out.println(inventoryService.getProductByName(name));
                    } catch (InvalidProduct e) {
                        System.out.println(e.getMessage());;
                    }
                    break;
                case 5:
                    //View all products
                    try {
                        System.out.println(inventoryService.getAllProducts());
                    } catch (EmptyInventory e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 6:
                    //Statistics
                    int optionStatistics = 0;
                    do {
                        System.out.println("\n--- STATISTICS ---");
                        System.out.println("1. Products with lower stock");
                        System.out.println("2. Most expensive product");
                        System.out.println("3. Products grouped by category");
                        System.out.println("4. Total value in inventory");
                        System.out.println("5. Exit");
                        System.out.print("Option: ");
                        optionStatistics = scanner.nextInt();
                        switch (optionStatistics){
                            case 1:
                                // Products with lower stock
                                try {
                                    List<Product> data = inventoryService.getAllProducts();
                                    InventoryStatisticsService stats = new InventoryStatisticsService();
                                    System.out.println(stats.getLowerStock(data));
                                }catch (EmptyInventory e){
                                    System.out.println(e.getMessage());
                                }
                                break;
                            case 2:
                                // Most expensive product
                                try {
                                    List<Product> data = inventoryService.getAllProducts();
                                    InventoryStatisticsService stats = new InventoryStatisticsService();
                                    System.out.println(stats.getMostExpensive(data));
                                }catch (EmptyInventory e){
                                    System.out.println(e.getMessage());
                                }
                                break;
                            case 3:
                                // Products grouped by category
                                try {
                                    List<Product> data = inventoryService.getAllProducts();
                                    InventoryStatisticsService stats = new InventoryStatisticsService();
                                    System.out.println(stats.productsByCategory(data));
                                } catch (EmptyInventory e) {
                                    System.out.println(e.getMessage());
                                }
                                break;
                            case 4:
                                // Total value in inventory
                                try {
                                    List<Product> data = inventoryService.getAllProducts();
                                    InventoryStatisticsService stats = new InventoryStatisticsService();
                                    System.out.println(stats.totalValue(data));
                                } catch (EmptyInventory e) {
                                    System.out.println(e.getMessage());
                                }
                                break;
                            case 5:
                                //Exit
                                System.out.println("Thank you for using our system.");
                                break;
                            default:
                                System.out.println("Invalid option.");
                        }
                    }while (optionStatistics != 5);
                    break;
                case 7:
                    //Exit
                    System.out.println("Thank you for using our system.");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (option != 7);
    }
}
