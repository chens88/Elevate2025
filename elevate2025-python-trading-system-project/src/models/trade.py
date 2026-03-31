from abc import ABC, abstractmethod
from decimal import Decimal

#Part 1: Modelling Trades
#For the purposes of this piece of work, all stock trades have:
#a unique trade ID
#an code that identifies the exchange where the trade took place
#a symbol that identitfies what was traded
#a price that the trade was executed at (priced in US Dollars and Cents)
#the quantity traded
#the side (buy or sell)
# A "counter" so each trade gets a unique ID like id1, id2, id3...

trade_counter = 0

def next_id():
    global trade_counter
    trade_counter += 1
    return f"id{trade_counter}"

#FR1: Modelling stock trades
#Use Object-Oriented techniques to model stock trades.
# Identify an apprpriate class hierchy (including abstract classes). Do not implement these classes yet.

class Trade(ABC):

    def __init__(self, trade_id, exchange, symbol, price, quantity, side):
        self.trade_id = trade_id
        self.exchange = exchange
        self.symbol = symbol
        self.price = Decimal(price)       # price in USD
        self.quantity = int(quantity)   # number of shares
        self.side = side                # "buy" or "sell"

    @abstractmethod
    def value(self):
        pass

    def __str__(self):
        return (f"Trade[{self.trade_id}] {self.exchange} | {self.symbol} | "
                f"${self.price:.2f} x {self.quantity} | {self.side.upper()}")

    def __eq__(self, other):
        if not isinstance(other, Trade):
            return NotImplemented
        return self.value() == other.value()

    def __lt__(self, other):
        if not isinstance(other, Trade):
            return NotImplemented
        return self.value() < other.value()

    def __gt__(self, other):
        if not isinstance(other, Trade):
            return NotImplemented
        return self.value() > other.value()


class Stock(Trade):
    def __init__(self, trade_id, exchange, symbol, price, quantity, side):
        super().__init__(trade_id, exchange, symbol, price, quantity, side)

    def value(self):
        return self.price * self.quantity

    def __str__(self):
        return (f"Stock[{self.trade_id}] {self.exchange} | {self.symbol} | "
                f"${self.price:.2f} x {self.quantity} | {self.side.upper()} "
                f"| Value: ${self.value():,.2f}")