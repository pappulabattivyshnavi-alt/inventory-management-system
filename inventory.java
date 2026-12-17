import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class InventoryManagementSystem {
    static class Product {
        int id;
        String name;
        int quantity;
        double price;

        Product(int id, String name, int quantity, double price) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }
    }

    private static final Scanner input = new Scanner(System.in);
    private static final Map<Integer, Product> inventory = new LinkedHashMap<>();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== Inventory Management System ===");
            System.out.println("1. Add product");
            System.out.println("2. View all products");
            System.out.println("3. Search product");
            System.out.println("4. Update stock");
            System.out.println("5. Delete product");
            System.out.println("0. Exit");

            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    viewProducts();
                    break;
                case 3:
                    searchProduct();
                    break;
                case 4:
                    updateStock();
                    break;
                case 5:
                    deleteProduct();
                    break;
                case 0:
                    running = false;
                    System.out.println("Inventory system closed.");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        input.close();
    }

    private static void addProduct() {
        int id = readInt("Enter product ID: ");

        if (inventory.containsKey(id)) {
            System.out.println("A product with that ID already exists.");
            return;
        }

        String name = readText("Enter product name: ");
        int quantity = readInt("Enter quantity: ");
        double price = readDouble("Enter price: ");

        if (quantity < 0 || price < 0) {
            System.out.println("Quantity and price cannot be negative.");
            return;
        }

        inventory.put(id, new Product(id, name, quantity, price));
        System.out.println("Product added successfully.");
    }

    private static void viewProducts() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        System.out.printf("%-8s %-22s %-12s %-12s%n",
                "ID", "Name", "Quantity", "Price");
        System.out.println("--------------------------------------------------------");

        for (Product product : inventory.values()) {
            System.out.printf("%-8d %-22s %-12d ₹%-11.2f%n",
                    product.id, product.name, product.quantity, product.price);
        }
    }

    private static void searchProduct() {
        int id = readInt("Enter product ID to search: ");
        Product product = inventory.get(id);

        if (product == null) {
            System.out.println("Product not found.");
        } else {
            printProduct(product);
        }
    }

    private static void updateStock() {
        int id = readInt("Enter product ID to update: ");
        Product product = inventory.get(id);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        int newQuantity = readInt("Enter new quantity: ");
        if (newQuantity < 0) {
            System.out.println("Quantity cannot be negative.");
            return;
        }

        product.quantity = newQuantity;
        System.out.println("Stock updated successfully.");
    }

    private static void deleteProduct() {
        int id = readInt("Enter product ID to delete: ");

        if (inventory.remove(id) == null) {
            System.out.println("Product not found.");
        } else {
            System.out.println("Product deleted successfully.");
        }
    }

    private static void printProduct(Product product) {
        System.out.println("Product ID: " + product.id);
        System.out.println("Name: " + product.name);
        System.out.println("Quantity: " + product.quantity);
        System.out.printf("Price: ₹%.2f%n", product.price);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid price.");
            }
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }
}
