package shop;

import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {

    // The shop catalogue: item name -> price in dollars
    private static final Map<String, Integer> CATALOGUE = new LinkedHashMap<>();
    static {
        CATALOGUE.put("Pen", 2);
        CATALOGUE.put("Notebook", 5);
        CATALOGUE.put("Backpack", 40);
        CATALOGUE.put("Headphones", 60);
    }

    private static final int MAX_PER_ITEM = 10;

    // What is currently in the cart: item name -> quantity
    private final Map<String, Integer> items = new LinkedHashMap<>();
    private String discountCode = null;

    public void add(String item, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (!CATALOGUE.containsKey(item)) {
            throw new IllegalArgumentException("Invalid item");
        }
        int updated = items.getOrDefault(item, 0) + quantity;
        if (updated > MAX_PER_ITEM) {
            throw new IllegalArgumentException("Cannot have more than 10 of an item");
        }
        items.put(item, updated);
    }

    public void remove(String item) {
        items.remove(item);
    }

    public int quantityOf(String item) {
        return items.getOrDefault(item, 0);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int subtotal() {
        int total = 0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            total += CATALOGUE.get(entry.getKey()) * entry.getValue();
        }
        return total;
    }

    // ---- Used from Task 2 onward (discount codes & shipping) ----

    public void applyCode(String code) {
        if (!code.equals("SAVE10") && !code.equals("SAVE20")) {
            throw new IllegalArgumentException("Invalid code");
        }
        this.discountCode = code;
    }

    public double discountedSubtotal() {
        int sub = subtotal();
        if ("SAVE10".equals(discountCode)) {
            return sub * 0.90;
        }
        if ("SAVE20".equals(discountCode) && sub >= 100) {
            return sub * 0.80;
        }
        return sub;
    }

    public int shipping() {
        return discountedSubtotal() >= 50 ? 0 : 5;
    }

    public double total() {
        return discountedSubtotal() + shipping();
    }
}