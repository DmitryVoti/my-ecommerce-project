from dataclasses import dataclass


@dataclass
class Product:
    """Товар интернет-магазина."""

    id: str
    name: str
    price: float
    stock: int

    def __post_init__(self) -> None:
        if not self.id or not self.id.strip():
            raise ValueError("ID товара не может быть пустым")
        if not self.name or not self.name.strip():
            raise ValueError("Название товара не может быть пустым")
        if self.price < 0:
            raise ValueError("Цена товара не может быть отрицательной")
        if self.stock < 0:
            raise ValueError("Количество на складе не может быть отрицательным")