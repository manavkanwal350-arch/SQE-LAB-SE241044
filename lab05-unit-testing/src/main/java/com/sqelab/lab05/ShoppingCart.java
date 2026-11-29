
package com.sqelab.lab05;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {

    private static class Item {
        double price;
        int quantity;

        Item(double price, int quantity) {
            this.price = price;
            this.quantity = quantity;
        }
    }

    private final Map<String, Item> items = new HashMap<>();
    private double discount = 0;

    public void addItem(String name, double price, int quantity) {
        if (name == null || name.isBlank() || price <= 0 || quantity <= 0) {
            throw new IllegalArgumentException("Invalid item details");
        }

        if (items.containsKey(name)) {
            items.get(name).quantity += quantity;
        } else {
            items.put(name, new Item(price, quantity));
        }
    }

    public double getTotal() {
        double total = 0;

        for (Item item : items.values()) {
            total += item.price * item.quantity;
        }

        return total - (total * discount / 100.0);
    }

    public void applyDiscount(double percent) {
        if (percent < 0 || percent > 50) {
            throw new IllegalArgumentException("Invalid discount");
        }

        discount = percent;
    }

    public boolean removeItem(String name) {
        return items.remove(name) != null;
    }

    public int getItemCount() {
        int count = 0;

        for (Item item : items.values()) {
            count += item.quantity;
        }

        return count;
    }
}
