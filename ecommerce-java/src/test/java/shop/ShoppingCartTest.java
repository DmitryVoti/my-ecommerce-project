package shop;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {

    @Test
    void shouldAddNewAndExistingItems() {
        ShoppingCart cart = new ShoppingCart();
        Product phone = new Product("prod_102", "Смартфон", 10000.0, 5);

        cart.addItem(phone, 2);
        assertEquals(2, cart.getItems().get("prod_102"));

        cart.addItem(phone, 2);
        assertEquals(4, cart.getItems().get("prod_102"));
    }

    @Test
    void shouldThrowWhenAddingNullProduct() {
        ShoppingCart cart = new ShoppingCart();
        assertThrows(IllegalArgumentException.class, () -> cart.addItem(null, 1));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -5})
    void shouldThrowWhenAddingNonPositiveQuantity(int qty) {
        ShoppingCart cart = new ShoppingCart();
        Product phone = new Product("prod_102", "Смартфон", 10000.0, 5);

        assertThrows(IllegalArgumentException.class, () -> cart.addItem(phone, qty));
    }

    @Test
    void shouldThrowWhenAddingMoreThanStock() {
        ShoppingCart cart = new ShoppingCart();
        Product phone = new Product("prod_102", "Смартфон", 10000.0, 3);

        cart.addItem(phone, 2);
        assertThrows(IllegalArgumentException.class, () -> cart.addItem(phone, 2));
    }

    @Test
    void shouldRemoveItemPartiallyOrCompletely() {
        ShoppingCart cart = new ShoppingCart();
        Product phone = new Product("prod_102", "Смартфон", 10000.0, 10);
        cart.addItem(phone, 5);

        cart.removeItem("prod_102", 2);
        assertEquals(3, cart.getItems().get("prod_102"));

        cart.removeItem("prod_102", 10);
        assertTrue(cart.getItems().isEmpty());
    }

    @Test
    void shouldRemoveItemCompletelyById() {
        ShoppingCart cart = new ShoppingCart();
        Product phone = new Product("prod_102", "Смартфон", 10000.0, 10);
        cart.addItem(phone, 2);

        cart.removeItem("prod_102");
        assertTrue(cart.getItems().isEmpty());
    }

    @Test
    void shouldThrowWhenRemovingMissingItem() {
        ShoppingCart cart = new ShoppingCart();
        assertThrows(NoSuchElementException.class, () -> cart.removeItem("unknown"));
        assertThrows(NoSuchElementException.class, () -> cart.removeItem("unknown", 1));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -2})
    void shouldThrowWhenRemovingNonPositiveQuantity(int qty) {
        ShoppingCart cart = new ShoppingCart();
        Product phone = new Product("prod_102", "Смартфон", 10000.0, 10);
        cart.addItem(phone, 2);

        assertThrows(IllegalArgumentException.class, () -> cart.removeItem("prod_102", qty));
    }

    @Test
    void shouldCalculateTotalWithAndWithoutPromoCode() {
        ShoppingCart cart = new ShoppingCart();
        Product phone = new Product("prod_102", "Смартфон", 10000.0, 5);
        Product cable = new Product("prod_201", "Кабель", 500.0, 20);

        assertEquals(0.0, cart.calculateTotal(), 1e-6);

        cart.addItem(phone, 2);
        cart.addItem(cable, 3);
        assertEquals(21500.0, cart.calculateTotal(), 1e-6);

        PromoCode promo10 = new PromoCode("SPRING10", 10.0);
        assertEquals(19350.0, cart.calculateTotal(promo10), 1e-6);

        PromoCode promo100 = new PromoCode("FREE100", 100.0);
        assertEquals(0.0, cart.calculateTotal(promo100), 1e-6);
    }
}