import java.util.*;

class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}

class Portfolio {
    double balance;
    HashMap<String, Integer> holdings;

    Portfolio(double balance) {
        this.balance = balance;
        holdings = new HashMap<>();
    }

    void buyStock(Stock stock, int quantity) {
        double cost = stock.price * quantity;

        if (cost > balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        balance -= cost;
        holdings.put(stock.symbol,
                holdings.getOrDefault(stock.symbol, 0) + quantity);

        System.out.println("Stock purchased successfully!");
    }

    void sellStock(Stock stock, int quantity) {

        if (!holdings.containsKey(stock.symbol) ||
                holdings.get(stock.symbol) < quantity) {

            System.out.println("Not enough shares to sell!");
            return;
        }

        balance += stock.price * quantity;

        holdings.put(stock.symbol,
                holdings.get(stock.symbol) - quantity);

        if (holdings.get(stock.symbol) == 0)
            holdings.remove(stock.symbol);

        System.out.println("Stock sold successfully!");
    }

    void displayPortfolio() {
        System.out.println("\n===== Portfolio =====");
        System.out.println("Balance: $" + balance);

        if (holdings.isEmpty()) {
            System.out.println("No stocks owned.");
        } else {
            for (String symbol : holdings.keySet()) {
                System.out.println(symbol + " : "
                        + holdings.get(symbol) + " shares");
            }
        }
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, Stock> market = new HashMap<>();

        market.put("AAPL", new Stock("AAPL", 180));
        market.put("GOOG", new Stock("GOOG", 150));
        market.put("TSLA", new Stock("TSLA", 250));
        market.put("MSFT", new Stock("MSFT", 320));

        Portfolio portfolio = new Portfolio(10000);

        while (true) {

            System.out.println("\n===== STOCK MARKET =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Stocks:");

                    for (Stock stock : market.values()) {
                        System.out.println(stock.symbol +
                                " - $" + stock.price);
                    }
                    break;

                case 2:
                    System.out.print("Enter Stock Symbol: ");
                    String buySymbol = sc.next().toUpperCase();

                    if (!market.containsKey(buySymbol)) {
                        System.out.println("Invalid Stock!");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();

                    portfolio.buyStock(
                            market.get(buySymbol),
                            buyQty);
                    break;

                case 3:
                    System.out.print("Enter Stock Symbol: ");
                    String sellSymbol = sc.next().toUpperCase();

                    if (!market.containsKey(sellSymbol)) {
                        System.out.println("Invalid Stock!");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    portfolio.sellStock(
                            market.get(sellSymbol),
                            sellQty);
                    break;

                case 4:
                    portfolio.displayPortfolio();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}