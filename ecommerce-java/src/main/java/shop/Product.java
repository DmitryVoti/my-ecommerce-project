package shop;

import java.util.Objects;

public class Product {
    private final String id;
    private final String name;
    private final double price;
    private final int stock;

    public Product(String id, String name, double price, int stock) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID товара не может быть пустым");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название товара не может быть пустым");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Цена товара не может быть отрицательной");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("Количество на складе не может быть отрицательным");
        }
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product product)) return false;
        return Objects.equals(id, product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}