package shop;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class PromoCodeTest {

    @Test
    void shouldApplyDiscountPercent() {
        PromoCode promo = new PromoCode("SAVE15", 15.0);
        assertEquals("SAVE15", promo.getCode());
        assertEquals(15.0, promo.getDiscountPercent());
        assertEquals(1700.0, promo.apply(2000.0), 1e-6);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void shouldThrowWhenCodeIsBlank(String invalidCode) {
        assertThrows(IllegalArgumentException.class,
                () -> new PromoCode(invalidCode, 10.0));
    }

    @ParameterizedTest
    @ValueSource(doubles = {-5.0, -0.1, 100.1, 120.0})
    void shouldThrowWhenDiscountOutOfRange(double invalidDiscount) {
        assertThrows(IllegalArgumentException.class,
                () -> new PromoCode("SALE", invalidDiscount));
    }

    @Test
    void shouldThrowWhenAmountIsNegative() {
        PromoCode promo = new PromoCode("SALE10", 10.0);
        assertThrows(IllegalArgumentException.class, () -> promo.apply(-1.0));
    }
}