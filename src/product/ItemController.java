package product;

import java.util.ArrayList;
import java.util.List;

public class ItemController {
    private final List<Item> items;
    private final List<Item> cart;
    private final ItemView view;

    public ItemController() {
        items = new ArrayList<>();
        cart = new ArrayList<>();
        view = new ItemView();
    }

    public void createItem() {
        Item item = view.createItem();
        items.add(item);
        view.showMessage("Product added successfully!");
    }

    public void displayItems() {
        view.displayItems(items);
    }

    public void updateItem() {
        String id = view.getItemIdToUpdate();
        for (Item item : items) {
            if (item.getId().equals(id)) {
                view.updateItemDetails(item);
                view.showMessage("Item updated successfully!");
                return;
            }
        }
        view.showMessage("Item not found!");
    }

    public void addToCart() {
        String id = view.getItemIdToAddToCart();
        for (Item item : items) {
            if (item.getId().equals(id)) {
                cart.add(item);
                view.showMessage("Item added to cart.");
                return;
            }
        }
        view.showMessage("Item ID not found.");
    }

    public void viewCart() {
        view.showCart(cart);
    }

    public void checkout() {
        double total = 0;
        for (Item item : cart) {
            total += item.getCost();
        }
        view.showCheckout(total);
        cart.clear();
    }
}
