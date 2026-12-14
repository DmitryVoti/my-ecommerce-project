import pytest
from src.product import Product


def test_create_valid_product():
    product = Product(id="prod_102", name="Смартфон", price=25000.0, stock=5)
    assert product.id == "prod_102"
    assert product.name == "Смартфон"
    assert product.price == 25000.0
    assert product.stock == 5


@pytest.mark.parametrize("bad_id", ["", "   "])
def test_product_empty_id_raises(bad_id):
    with pytest.raises(ValueError):
        Product(id=bad_id, name="Товар", price=100.0, stock=1)


@pytest.mark.parametrize("bad_name", ["", "   "])
def test_product_empty_name_raises(bad_name):
    with pytest.raises(ValueError):
        Product(id="prod_1", name=bad_name, price=100.0, stock=1)


def test_product_negative_price_raises():
    with pytest.raises(ValueError):
        Product(id="prod_1", name="Товар", price=-1.0, stock=1)


def test_product_negative_stock_raises():
    with pytest.raises(ValueError):
        Product(id="prod_1", name="Товар", price=100.0, stock=-2)