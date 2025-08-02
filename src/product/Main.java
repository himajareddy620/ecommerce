package product;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ItemController controller = new ItemController();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.println("\n--- E-commerce Product Catalogue Menu ---");
            System.out.println("1. Create Product");
            System.out.println("2. Display Products");
            System.out.println("3. Update Product");
            System.out.println("4. Add to Cart");
            System.out.println("5. View Cart");
            System.out.println("6. Checkout");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = 0;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> controller.createItem();
                case 2 -> controller.displayItems();
                case 3 -> controller.updateItem();
                case 4 -> controller.addToCart();
                case 5 -> controller.viewCart();
                case 6 -> controller.checkout();
                case 7 -> {
                    running = false;
                    System.out.println("Exiting application. Goodbye!");
                }
                default -> System.out.println("Please enter a valid choice (1-7).");
            }
        }

        scanner.close();
    }
}


