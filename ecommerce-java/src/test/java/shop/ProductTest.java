package shop;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void shouldCreateValidProduct() {
        Product product = new Product("prod_102", "Смартфон", 25000.0, 5);
        assertEquals("prod_102", product.getId());
        assertEquals("Смартфон", product.getName());
        assertEquals(25000.0, product.getPrice());
        assertEquals(5, product.getStock());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void shouldThrowWhenIdIsBlank(String invalidId) {
        assertThrows(IllegalArgumentException.class,
                () -> new Product(invalidId, "Товар", 100.0, 1));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void shouldThrowWhenNameIsBlank(String invalidName) {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("prod_1", invalidName, 100.0, 1));
    }

    @Test
    void shouldThrowWhenPriceIsNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("prod_1", "Товар", -10.0, 1));
    }

    @Test
    void shouldThrowWhenStockIsNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("prod_1", "Товар", 100.0, -1));
    }

    @Test
    void shouldCompareProductsById() {
        Product p1 = new Product("prod_1", "Товар А", 100.0, 2);
        Product p2 = new Product("prod_1", "Товар Б", 200.0, 5);
        Product p3 = new Product("prod_2", "Товар А", 100.0, 2);

        assertEquals(p1, p1);
        assertEquals(p1, p2);
        assertEquals(p1.hashCode(), p2.hashCode());
        assertNotEquals(p1, p3);
        assertNotEquals(p1, "not a product");
    }
}