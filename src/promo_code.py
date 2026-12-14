from dataclasses import dataclass


@dataclass(frozen=True)
class PromoCode:
    """Промокод с процентной скидкой."""

    code: str
    discount_percent: float

    def __post_init__(self) -> None:
        if not self.code or not self.code.strip():
            raise ValueError("Код промокода не может быть пустым")
        if self.discount_percent < 0 or self.discount_percent > 100:
            raise ValueError("Скидка должна быть в диапазоне от 0 до 100 процентов")

    def apply(self, amount: float) -> float:
        """Применяет скидку к сумме."""
        if amount < 0:
            raise ValueError("Сумма не может быть отрицательной")
        discount_multiplier = 1.0 - (self.discount_percent / 100.0)
        return amount * discount_multiplier