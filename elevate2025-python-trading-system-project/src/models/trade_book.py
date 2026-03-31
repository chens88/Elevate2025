class Tradebook:

    def __init__(self):
        self.reference_trades = []
        self.small_trades     = []
        self.large_trades     = []

    def add(self, trade):
        if not self.reference_trades:
            self.reference_trades.append(trade)
        else:
            first_trade = self.reference_trades[0]
            if trade > first_trade:
                self.large_trades.append(trade)
            elif trade < first_trade:
                self.small_trades.append(trade)
            else:
                self.reference_trades.append(trade)

    def print_stats(self, label, trade_list):
        count = len(trade_list)
        if count == 0:
            avg = 0.0
        else:
            avg = sum(t.value() for t in trade_list) / count
        print(f"  {label}: {count} trade(s) | Average value: ${avg:,.2f}")

    def print_reference_trades_statistics(self):
        print("Reference Trades")
        self._print_stats("Reference", self.reference_trades)

    def print_small_trades_statistics(self):
        print("Small Trades")
        self._print_stats("Small", self.small_trades)

    def print_large_trades_statistics(self):
        print("Large Trades")
        self._print_stats("Large", self.large_trades)