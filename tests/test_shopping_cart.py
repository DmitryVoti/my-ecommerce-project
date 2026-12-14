import pytest
from src.product import Product
from src.shopping_cart import ShoppingCart
from src.promo_code import PromoCode



def test_add_new_and_existing_item():
    cart = ShoppingCart()
    phone = Product(id="prod_102", name="Смартфон", price=10000.0, stock=5)

    cart.add_item(phone, 2)
    assert cart.items == {"prod_102": 2}

    cart.add_item(phone, 2)
    assert cart.items == {"prod_102": 4}


@pytest.mark.parametrize("qty", [0, -1, -10])
def test_add_non_positive_quantity_raises(qty):
    cart = ShoppingCart()
    phone = Product(id="prod_102", name="Смартфон", price=10000.0, stock=5)

    with pytest.raises(ValueError):
        cart.add_item(phone, qty)


def test_add_more_than_stock_raises():
    cart = ShoppingCart()
    phone = Product(id="prod_102", name="Смартфон", price=10000.0, stock=3)

    cart.add_item(phone, 2)
    with pytest.raises(ValueError):
        cart.add_item(phone, 2)


def test_remove_item_partial_and_full():
    cart = ShoppingCart()
    phone = Product(id="prod_102", name="Смартфон", price=10000.0, stock=10)
    cart.add_item(phone, 5)

    cart.remove_item("prod_102", 2)
    assert cart.items == {"prod_102": 3}

    cart.remove_item("prod_102", 10)
    assert cart.items == {}


def test_remove_item_completely_when_quantity_none():
    cart = ShoppingCart()
    phone = Product(id="prod_102", name="Смартфон", price=10000.0, stock=10)
    cart.add_item(phone, 2)

    cart.remove_item("prod_102")
    assert cart.items == {}


def test_remove_missing_item_raises():
    cart = ShoppingCart()
    with pytest.raises(KeyError):
        cart.remove_item("unknown")


@pytest.mark.parametrize("qty", [0, -3])
def test_remove_non_positive_quantity_raises(qty):
    cart = ShoppingCart()
    phone = Product(id="prod_102", name="Смартфон", price=10000.0, stock=10)
    cart.add_item(phone, 2)

    with pytest.raises(ValueError):
        cart.remove_item("prod_102", qty)


def test_calculate_total():
    cart = ShoppingCart()
    phone = Product(id="prod_102", name="Смартфон", price=10000.0, stock=5)
    cable = Product(id="prod_201", name="Кабель", price=500.0, stock=20)

    assert cart.calculate_total() == 0.0
    cart.add_item(phone, 2)
    cart.add_item(cable, 3)
    assert cart.calculate_total() == 21500.0


def test_calculate_total_with_promo_code():
    cart = ShoppingCart()
    phone = Product(id="prod_102", name="Смартфон", price=10000.0, stock=5)
    cart.add_item(phone, 2)

    assert cart.calculate_total() == 20000.0

    promo_10 = PromoCode(code="SPRING10", discount_percent=10.0)
    assert cart.calculate_total(promo_10) == pytest.approx(18000.0)

    promo_100 = PromoCode(code="FREE100", discount_percent=100.0)
    assert cart.calculate_total(promo_100) == pytest.approx(0.0)