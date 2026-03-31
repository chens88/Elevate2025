import decimal
import unittest
from models.trade import Stock

#FR2: Using tests to undertake a TDD approach to developing trade classes
#Using an appropriate testing framework, and using a TDD approach, write tests to verify that an instance of a
#Stock object had been successfully created, and that any behaviour that is should exhibit is correct.

#The order in which the arguments will passed to the constructor for Stock trades is:
#Trade ID, Exchange, Symbol, Price, Quantity, Side

class TestStock(unittest.TestCase):

    def setUp(self):
        self.stock_buy  = Stock("id1", "NASDAQ", "AAPL", 208.88, 100, "buy")
        self.stock_sell = Stock("id2", "NYSE",    "FB",   100.10, 50, "sell")

    def test_trade_id_stored(self):
        self.assertEqual(self.stock_buy.trade_id, "id1")

    def test_exchange_stored(self):
        self.assertEqual(self.stock_buy.exchange, "NASDAQ")

    def test_symbol_stored(self):
        self.assertEqual(self.stock_buy.symbol, "AAPL")

    def test_price_stored_as_decimal(self):
        self.assertIsInstance(self.stock_buy.price, decimal.Decimal)
        self.assertAlmostEqual(self.stock_buy.price, 208.88)

    def test_quantity_stored_as_int(self):
        self.assertIsInstance(self.stock_buy.quantity, int)
        self.assertEqual(self.stock_buy.quantity, 100)

    def test_side_stored(self):
        self.assertEqual(self.stock_buy.side, "buy")
        self.assertEqual(self.stock_sell.side, "sell")

    def test_value_buy(self):
        #208.88 * 100
        self.assertAlmostEqual(self.stock_buy.value(), 20888.00)

    def test_value_sell(self):
        #100.10 * 50
        self.assertAlmostEqual(self.stock_sell.value(), 5005.00)

    def test_less_than(self):
        self.assertTrue(self.stock_sell < self.stock_buy)

    def test_greater_than(self):
        self.assertTrue(self.stock_buy > self.stock_sell)

    def test_equal_values(self):
        same_value = Stock("id3", "NYSE", "GOOG", 208.88, 100, "buy")
        self.assertEqual(self.stock_buy, same_value)

    def test_str_contains_symbol(self):
        self.assertIn("AAPL", str(self.stock_buy))

    def test_str_contains_side(self):
        self.assertIn("BUY", str(self.stock_buy))

    def test_str_contains_value(self):
        self.assertIn("20888.00", str(self.stock_buy))


if __name__ == "__main__":
    unittest.main()