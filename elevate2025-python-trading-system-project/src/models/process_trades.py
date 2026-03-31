from trade import Stock
from decimal import Decimal

#Write code to prompt for the path to the transaction file, and then have your program read
# the file's contents into a suitable representation.
# time;exchange;symbol;volume;price;side
def load_trades_csv():

    trades = []
    with open(trades.csv, "r") as f:
        for line_number, line in enumerate(f, start=1):
            line = line.strip()
            if not line:
                continue
            parts = line.split(";")
            if len(parts) != 6:
                print(f"  Skipping malformed line {line_number}: {line}")
                continue

            time, exchange, symbol, volume, price, side = parts
            trade_id = f"id{line_number}"

            stock = Stock(trade_id, exchange, symbol,
                          Decimal(price), int(volume), side)
            trades.append(stock)

    return trades


#Summarise the total value of all trades for a given day (see below for a description of what is required for the summary).
def summarize_all(trades):
    buy_total  = sum(t.value() for t in trades if t.side == "buy")
    sell_total = sum(t.value() for t in trades if t.side == "sell")
    print(f"  Total bought : ${buy_total:>15,.2f}")
    print(f"  Total sold   : ${sell_total:>15,.2f}")

#Prompt for and read a specific stock symbol, filter by that symbol and
#summarise the total values for the trades in that stock (see below for a description of what is required for the summary).
def summarize_by_symbol(trades, symbol):
    filtered = [t for t in trades if t.symbol.upper() == symbol.upper()]
    buy_total  = sum(t.value() for t in filtered if t.side == "buy")
    sell_total = sum(t.value() for t in filtered if t.side == "sell")
    print(f"  Total bought : ${buy_total:>15,.2f}")
    print(f"  Total sold   : ${sell_total:>15,.2f}")

##Prompt for and read a specific exchange name, filter by that exchange and
# summarise the total values for the trades performed with the exchange (see below).
def summarize_by_exchange(trades, exchange):
    filtered = [t for t in trades if t.exchange.upper() == exchange.upper()]
    buy_total  = sum(t.value() for t in filtered if t.side == "buy")
    sell_total = sum(t.value() for t in filtered if t.side == "sell")
    print(f"  Total bought : ${buy_total:>15,.2f}")
    print(f"  Total sold   : ${sell_total:>15,.2f}")


if __name__ == "__main__":
    trades = load_trades_csv()

    #full day summary
    summarize_all(trades)

    #filter by symbol
    symbol = input("\nEnter a stock symbol to summarise (e.g. AAPL): ").strip()
    summarize_by_symbol(trades, symbol)

    #filter by exchange
    exchange = input("\nEnter an exchange name to summarise (e.g. NASDAQ): ").strip()
    summarize_by_exchange(trades, exchange)