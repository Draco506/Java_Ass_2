import java.security.SecureRandom;
import java.util.Scanner;

public class Lunch {
    private static final int MAX_ORDERS = 100;
    private static Lunchbox[] orders = new Lunchbox[MAX_ORDERS];
    private static int orderCount = 0;
    private static String[] desserts = {"Chocolate Cake", "Apple Pie", "Ice Cream", "Brownie", "Cheesecake"};
    private static SecureRandom random = new SecureRandom();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1:
                    addNewOrder();
                    break;
                case 2:
                    addQuantityToOrder();
                    break;
                case 3:
                    markOrderDelivered();
                    break;
                case 4:
                    calculateTotalSales();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\nMain Menu:");
        System.out.println("1. Add a NEW order!");
        System.out.println("2. Add quantity to an order (needs order number)");
        System.out.println("3. Mark an order as delivered (needs order number)");
        System.out.println("4. Calculate total sales (total of all orders)");
        System.out.println("5. Exit");
    }

    private static void addNewOrder() {
        if (orderCount >= MAX_ORDERS) {
            System.out.println("Maximum orders reached.");
            return;
        }
        System.out.println("Adding a new order:");
        String customerName = getStringInput("Enter customer name: ");
        String mainItem = getValidMainItem();
        int quantity = getValidQuantity();
        double price = getDoubleInput("Enter price per item: ");
        Lunchbox order = new Lunchbox(customerName, mainItem, quantity, price);
        // Add random free dessert
        int randomIndex = random.nextInt(desserts.length);
        order.setDessert(desserts[randomIndex]);
        orders[orderCount++] = order;
        System.out.println("Order added successfully with a free dessert: " + order.getDessert());
    }

    private static void addQuantityToOrder() {
        viewAllOrders();
        if (orderCount == 0) {
            System.out.println("No orders to update.");
            return;
        }
        int orderNumber = getIntInput("Enter order number to add quantity: ") - 1;
        if (orderNumber < 0 || orderNumber >= orderCount) {
            System.out.println("Invalid order number.");
            return;
        }
        int additionalQuantity = getIntInput("Enter quantity to add: ");
        Lunchbox order = orders[orderNumber];
        order.setQuantity(order.getQuantity() + additionalQuantity);
        System.out.println("Quantity updated!");
    }

    private static void markOrderDelivered() {
        viewAllOrders();
        if (orderCount == 0) {
            System.out.println("No orders to mark.");
            return;
        }
        int orderNumber = getIntInput("Enter order number to mark as delivered: ") - 1;
        if (orderNumber < 0 || orderNumber >= orderCount) {
            System.out.println("Invalid order number.");
            return;
        }
        orders[orderNumber].markDelivered();
        System.out.println("Order marked as delivered!");
    }

    private static void calculateTotalSales() {
        double total = 0;
        for (int i = 0; i < orderCount; i++) {
            total += orders[i].getPrice() * orders[i].getQuantity();
        }
        System.out.println("Total sales: $" + total);
    }

    private static void viewAllOrders() {
        if (orderCount == 0) {
            System.out.println("No orders yet.");
            return;
        }
        System.out.println("All Lunch Orders:");
        for (int i = 0; i < orderCount; i++) {
            System.out.println((i + 1) + ". ");
            orders[i].displayOrder();
            System.out.println();
        }
    }

    private static String getValidMainItem() {
        String[] validItems = {"pizza", "sandwich", "soup", "pasta", "burger"};
        while (true) {
            String item = getStringInput("Enter main item (pizza, sandwich, soup, pasta, burger): ").toLowerCase();
            for (String valid : validItems) {
                if (valid.equals(item)) {
                    return item;
                }
            }
            System.out.println("Invalid item. Please choose from: pizza, sandwich, soup, pasta, burger.");
        }
    }

    private static int getValidQuantity() {
        while (true) {
            int qty = getIntInput("Enter quantity (1 or 2): ");
            if (qty == 1 || qty == 2) {
                return qty;
            }
            System.out.println("Quantity must be 1 or 2.");
        }
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}