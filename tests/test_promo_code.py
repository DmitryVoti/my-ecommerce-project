import pytest
from src.promo_code import PromoCode


def test_valid_promo_code_and_discount():
    promo = PromoCode(code="SAVE15", discount_percent=15.0)
    assert promo.code == "SAVE15"
    assert promo.discount_percent == 15.0
    assert promo.apply(2000.0) == pytest.approx(1700.0)


@pytest.mark.parametrize("bad_code", ["", "   "])
def test_empty_promo_code_raises(bad_code):
    with pytest.raises(ValueError):
        PromoCode(code=bad_code, discount_percent=10.0)


@pytest.mark.parametrize("bad_discount", [-1.0, -0.1, 100.1, 150.0])
def test_invalid_discount_percent_raises(bad_discount):
    with pytest.raises(ValueError):
        PromoCode(code="SALE", discount_percent=bad_discount)


def test_apply_negative_amount_raises():
    promo = PromoCode(code="SALE10", discount_percent=10.0)
    with pytest.raises(ValueError):
        promo.apply(-50.0)