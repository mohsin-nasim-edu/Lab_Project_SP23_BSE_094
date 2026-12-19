
package shop;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

public class Cart {

    private static final int MAX_QUANTITY = 10;

    private static final Map<String, Integer> CATALOGUE = Map.of(
        "Pen", 2,
        "Notebook", 5,
        "Backpack", 40,
        "Headphones", 60
    );

    private final Map<String, Integer> items = new HashMap<>();

    private String discountCode;

    // Add an item
    public void addItem(String item, int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException(
                "Quantity must be at least 1"
            );
        }

        if (!CATALOGUE.containsKey(item)) {
            throw new IllegalArgumentException("Invalid item");
        }

        int newQuantity = items.getOrDefault(item, 0) + quantity;

        if (newQuantity > MAX_QUANTITY) {
            throw new IllegalArgumentException(
                "Maximum quantity is 10"
            );
        }

        items.put(item, newQuantity);
    }

    // Remove an item
    public void removeItem(String item, int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException(
                "Quantity must be at least 1"
            );
        }

        int currentQuantity = items.getOrDefault(item, 0);

        if (currentQuantity < quantity) {
            throw new IllegalArgumentException(
                "Not enough items in cart"
            );
        }

        int remaining = currentQuantity - quantity;

        if (remaining == 0) {
            items.remove(item);
        } else {
            items.put(item, remaining);
        }
    }

    // Get item quantity
    public int getItemQuantity(String item) {
        return items.getOrDefault(item, 0);
    }

    // Check whether cart is empty
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Calculate original subtotal
    public int getSubtotal() {

        int subtotal = 0;

        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            int price = CATALOGUE.get(entry.getKey());
            subtotal += price * entry.getValue();
        }

        return subtotal;
    }

    // Apply a discount code
    public void applyDiscount(String code) {

        if (!"SAVE10".equals(code) && !"SAVE20".equals(code)) {
            throw new IllegalArgumentException("Invalid code");
        }

        discountCode = code;
    }

    // Calculate discount amount
    public BigDecimal getDiscountAmount() {

        BigDecimal subtotal = BigDecimal.valueOf(getSubtotal());

        if ("SAVE10".equals(discountCode)) {
            return subtotal.multiply(new BigDecimal("0.10"))
                    .setScale(2, RoundingMode.HALF_UP);
        }

        if ("SAVE20".equals(discountCode) && getSubtotal() >= 100) {
            return subtotal.multiply(new BigDecimal("0.20"))
                    .setScale(2, RoundingMode.HALF_UP);
        }

        return BigDecimal.ZERO.setScale(2);
    }

    // Calculate subtotal after discount
    public BigDecimal getDiscountedSubtotal() {

        return BigDecimal.valueOf(getSubtotal())
                .subtract(getDiscountAmount())
                .setScale(2, RoundingMode.HALF_UP);
    }

    // Calculate shipping using discounted subtotal
    public int getShippingCost() {

        return getDiscountedSubtotal()
                .compareTo(new BigDecimal("50.00")) >= 0 ? 0 : 5;
    }

    // Calculate final total
    public BigDecimal getTotal() {

        return getDiscountedSubtotal()
                .add(BigDecimal.valueOf(getShippingCost()))
                .setScale(2, RoundingMode.HALF_UP);
    }
}
