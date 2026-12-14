from src.product import Product
from src.promo_code import PromoCode


class ShoppingCart:

    def __init__(self) -> None:
        self._items: dict[str, int] = {}
        self._products: dict[str, Product] = {}

    @property
    def items(self) -> dict[str, int]:
        return dict(self._items)

    def add_item(self, product: Product, quantity: int = 1) -> None:
        if quantity <= 0:
            raise ValueError("Количество добавляемого товара должно быть больше нуля")

        current_qty = self._items.get(product.id, 0)
        new_qty = current_qty + quantity

        if new_qty > product.stock:
            raise ValueError("Недостаточно товара на складе")

        self._products[product.id] = product
        self._items[product.id] = new_qty

    def remove_item(self, product_id: str, quantity: int | None = None) -> None:
        """Уменьшает количество товара в корзине или удаляет позицию полностью.

        Если quantity is None — позиция удаляется полностью.
        Если quantity >= текущего количества — позиция также удаляется полностью.
        """
        if product_id not in self._items:
            raise KeyError(f"Товар с id '{product_id}' отсутствует в корзине")

        if quantity is None:
            del self._items[product_id]
            del self._products[product_id]
            return

        if quantity <= 0:
            raise ValueError("Количество для удаления должно быть больше нуля")

        current_qty = self._items[product_id]
        if quantity >= current_qty:
            del self._items[product_id]
            del self._products[product_id]
        else:
            self._items[product_id] = current_qty - quantity

    def calculate_total(self, promo_code: PromoCode | None = None) -> float:
        """Вычисляет общую стоимость товаров в корзине с учётом промокода."""
        total = 0.0
        for product_id, qty in self._items.items():
            total += self._products[product_id].price * qty

        if promo_code is not None:
            total = promo_code.apply(total)

        return total