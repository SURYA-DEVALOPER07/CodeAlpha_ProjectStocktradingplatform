import java.util.*;

class Stock {
    String symbol;
    String name;
    double price;

    public Stock(String symbol, String name, double price) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
    }

    public void updatePrice(double newPrice) {
        this.price = newPrice;
    }

    @Override
    public String toString() {
        return symbol + " - " + name + " : $" + price;
    }
}

class Portfolio {
    Map<String, Integer> holdings = new HashMap<>();
    double balance;

    public Portfolio(double initialBalance) {
        this.balance = initialBalance;
    }

    public void buyStock(Stock stock, int quantity) {
        double cost = stock.price * quantity;
        if (cost > balance) {
            System.out.println("❌ Not enough balance to buy " + quantity + " shares of " + stock.symbol);
            return;
        }
        balance -= cost;
        holdings.put(stock.symbol, holdings.getOrDefault(stock.symbol, 0) + quantity);
        System.out.println("✅ Bought " + quantity + " shares of " + stock.symbol);
    }

    public void sellStock(Stock stock, int quantity) {
        int owned = holdings.getOrDefault(stock.symbol, 0);
        if (quantity > owned) {
            System.out.println("❌ You don’t own enough shares to sell!");
            return;
        }
        double revenue = stock.price * quantity;
        balance += revenue;
        holdings.put(stock.symbol, owned - quantity);
        System.out.println("✅ Sold " + quantity + " shares of " + stock.symbol);
    }

    public void viewPortfolio(Map<String, Stock> market) {
        System.out.println("\n📊 === PORTFOLIO REPORT ===");
        double totalValue = balance;
        for (String symbol : holdings.keySet()) {
            int qty = holdings.get(symbol);
            double price = market.get(symbol).price;
            double value = qty * price;
            totalValue += value;
            System.out.println(symbol + " - Shares: " + qty + ", Value: $" + value);
        }
        System.out.println("Cash Balance: $" + balance);
        System.out.println("Total Portfolio Value: $" + totalValue);
        System.out.println("=============================\n");
    }
}

public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize market stocks
        Map<String, Stock> market = new HashMap<>();
        market.put("AAPL", new Stock("AAPL", "Apple Inc.", 190.50));
        market.put("GOOG", new Stock("GOOG", "Alphabet Inc.", 2800.25));
        market.put("TSLA", new Stock("TSLA", "Tesla Inc.", 240.70));
        market.put("AMZN", new Stock("AMZN", "Amazon.com Inc.", 133.80));

        // Create user portfolio
        Portfolio portfolio = new Portfolio(10000.00);

        int choice;
        do {
            System.out.println("===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Prices");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n💹 Market Data:");
                    for (Stock s : market.values()) {
                        System.out.println(s);
                    }
                    System.out.println();
                    break;

                case 2:
                    System.out.print("Enter Stock Symbol to Buy: ");
                    String buySymbol = sc.nextLine().toUpperCase();
                    if (market.containsKey(buySymbol)) {
                        System.out.print("Enter Quantity: ");
                        int qty = sc.nextInt();
                        portfolio.buyStock(market.get(buySymbol), qty);
                    } else {
                        System.out.println("❌ Invalid Stock Symbol!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Stock Symbol to Sell: ");
                    String sellSymbol = sc.nextLine().toUpperCase();
                    if (market.containsKey(sellSymbol)) {
                        System.out.print("Enter Quantity: ");
                        int qty = sc.nextInt();
                        portfolio.sellStock(market.get(sellSymbol), qty);
                    } else {
                        System.out.println("❌ Invalid Stock Symbol!");
                    }
                    break;

                case 4:
                    portfolio.viewPortfolio(market);
                    break;

                case 5:
                    System.out.println("👋 Exiting the platform. Goodbye!");
                    break;

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
