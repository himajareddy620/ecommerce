package product;

import java.util.List;
import java.util.Scanner;

public class ItemView {
    private final Scanner scanner = new Scanner(System.in);

    public Item createItem() {
        Item item = new Item();
        System.out.println("\n--- Enter Product Details ---");
        System.out.print("ID: ");
        item.setId(scanner.nextLine());
        System.out.print("Name: ");
        item.setName(scanner.nextLine());
        System.out.print("Brand: ");
        item.setBrand(scanner.nextLine());
        System.out.print("Category: ");
        item.setCategory(scanner.nextLine());
        System.out.print("Size: ");
        item.setSize(scanner.nextLine());
        System.out.print("Cost: ");
        item.setCost(Double.parseDouble(scanner.nextLine()));
        return item;
    }

    public void displayItems(List<Item> items) {
        System.out.println("\n--- Product List ---");
        for (Item item : items) {
            System.out.println("ID: " + item.getId());
            System.out.println("Name: " + item.getName());
            System.out.println("Brand: " + item.getBrand());
            System.out.println("Category: " + item.getCategory());
            System.out.println("Size: " + item.getSize());
            System.out.println("Cost: ₹" + item.getCost());
            System.out.println("-----");
        }
    }

    public String getItemIdToUpdate() {
        System.out.print("Enter Item ID to update: ");
        return scanner.nextLine();
    }

    public void updateItemDetails(Item item) {
        System.out.println("Updating Item: " + item.getName());
        System.out.print("New Name: ");
        item.setName(scanner.nextLine());
        System.out.print("New Brand: ");
        item.setBrand(scanner.nextLine());
        System.out.print("New Category: ");
        item.setCategory(scanner.nextLine());
        System.out.print("New Size: ");
        item.setSize(scanner.nextLine());
        System.out.print("New Cost: ");
        item.setCost(Double.parseDouble(scanner.nextLine()));
    }

    public String getItemIdToAddToCart() {
        System.out.print("Enter Item ID to add to cart: ");
        return scanner.nextLine();
    }

    public void showCart(List<Item> cart) {
        double total = 0;
        System.out.println("\n--- Cart Items ---");
        for (Item item : cart) {
            System.out.println("Name: " + item.getName() + " | ₹" + item.getCost());
            total += item.getCost();
        }
        System.out.println("Total: ₹" + total);
    }

    public void showCheckout(double total) {
        System.out.println("Checkout complete. Amount paid: ₹" + total);
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}


