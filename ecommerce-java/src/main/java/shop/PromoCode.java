package shop;

public class PromoCode {
    private final String code;
    private final double discountPercent;

    public PromoCode(String code, double discountPercent) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Код промокода не может быть пустым");
        }
        if (discountPercent < 0.0 || discountPercent > 100.0) {
            throw new IllegalArgumentException("Скидка должна быть в диапазоне от 0 до 100 процентов");
        }
        this.code = code;
        this.discountPercent = discountPercent;
    }

    public String getCode() {
        return code;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public double apply(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Сумма не может быть отрицательной");
        }
        return amount * (1.0 - discountPercent / 100.0);
    }
}