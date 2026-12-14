package shop;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public class ShoppingCart {
    private final Map<String, Integer> items = new HashMap<>();
    private final Map<String, Product> products = new HashMap<>();

    public Map<String, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }

    public void addItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Товар не может быть null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество добавляемого товара должно быть больше нуля");
        }

        int currentQty = items.getOrDefault(product.getId(), 0);
        int newQty = currentQty + quantity;
        if (newQty > product.getStock()) {
            throw new IllegalArgumentException("Недостаточно товара на складе");
        }

        products.put(product.getId(), product);
        items.put(product.getId(), newQty);
    }

    public void removeItem(String productId) {
        if (productId == null || !items.containsKey(productId)) {
            throw new NoSuchElementException("Товар с id '" + productId + "' отсутствует в корзине");
        }
        items.remove(productId);
        products.remove(productId);
    }

    public void removeItem(String productId, int quantity) {
        if (productId == null || !items.containsKey(productId)) {
            throw new NoSuchElementException("Товар с id '" + productId + "' отсутствует в корзине");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество для удаления должно быть больше нуля");
        }

        int currentQty = items.get(productId);
        if (quantity >= currentQty) {
            items.remove(productId);
            products.remove(productId);
        } else {
            items.put(productId, currentQty - quantity);
        }
    }

    public double calculateTotal() {
        return calculateTotal(null);
    }

    public double calculateTotal(PromoCode promoCode) {
        double total = 0.0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            Product product = products.get(entry.getKey());
            total += product.getPrice() * entry.getValue();
        }
        if (promoCode != null) {
            total = promoCode.apply(total);
        }
        return total;
    }
}