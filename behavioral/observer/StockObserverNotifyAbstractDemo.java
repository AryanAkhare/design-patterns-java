import java.util.ArrayList;
import java.util.List;

// Helper class/record to bundle the subject's state for notification
// This replaces passing symbol and price separately.
class StockUpdate {
    public final String symbol;
    public final double price;

    public StockUpdate(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}

// 1. Observer interface
interface Investor {
    // Now accepts the bundled state object
    void update(StockUpdate update); 
}

// 2. Concrete Observer
class ConcreteInvestor implements Investor {
    private String name;

    public ConcreteInvestor(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public void update(StockUpdate update) {
        // Observer extracts data from the bundled state
        System.out.println(name + " received an update: " + update.symbol + " is now $" + update.price);
        
        if (update.price < 100.00) {
            System.out.println("  -> " + name + " ALERT: Price is below $100. Consider buying!");
        }
    }
}

// 3. Abstract Subject Class - The centralized template
abstract class AbstractSubject {
    protected List<Investor> investors = new ArrayList<>(); 

    public void registerInvestor(Investor investor) {
        investors.add(investor);
        System.out.println(investor.toString() + " is now tracking a subject.");
    }

    public void unregisterInvestor(Investor investor) {
        investors.remove(investor);
        System.out.println(investor.toString() + " stopped tracking a subject.");
    }

    // NEW: Abstract method for the Concrete Subject to provide its state
    protected abstract StockUpdate getSubjectState();

    // NEW: Concrete implementation of notifyInvestors() (Template Method)
    public void notifyInvestors() {
        // 1. Get the state from the Concrete Subject (Polymorphism)
        StockUpdate currentUpdate = getSubjectState();
        
        // 2. Execute the centralized notification loop
        for (Investor investor : investors) {
            investor.update(currentUpdate); 
        }
    }
}

// 4. Concrete Subject (The specific stock being tracked)
class Stock extends AbstractSubject {
    private String symbol;
    private double price;
    
    public Stock(String symbol, double initialPrice) {
        this.symbol = symbol;
        this.price = initialPrice;
        System.out.println("Stock created: " + symbol + " (ConcreteSubject) at $" + initialPrice);
    }
    
    // Public method to change the state (price) and trigger notification
    public void setPrice(double newPrice) {
        if (this.price != newPrice) {
            System.out.println("\n--- Price Change Event for " + symbol + " ---");
            System.out.println("New market price is $" + newPrice);
            this.price = newPrice;
            // Calls the fully implemented notifyInvestors() in the AbstractSubject
            notifyInvestors(); 
        }
    }

    // IMPLEMENTATION: Provides the necessary data for the notification loop
    @Override
    protected StockUpdate getSubjectState() {
        return new StockUpdate(this.symbol, this.price);
    }
}

// 5. Main Execution Class
public class StockObserverNotifyAbstractDemo {
    public static void main(String[] args) {
        // 1. Create the Concrete Subject (The Stock)
        Stock googleStock = new Stock("GOOG", 150.50);

        // 2. Create Concrete Observers (The Investors)
        ConcreteInvestor traderBot = new ConcreteInvestor("Automated Trading Bot");
        ConcreteInvestor mobileAlerts = new ConcreteInvestor("Mobile Alert Service");
        ConcreteInvestor fundManager = new ConcreteInvestor("Hedge Fund Manager");

        // 3. Register/Attach Investors to the Stock (Subscription)
        googleStock.registerInvestor(traderBot);
        googleStock.registerInvestor(mobileAlerts);
        
        // --- SCENARIO 1: Minor Price Fluctuation ---
        googleStock.setPrice(151.00); 

        // --- SCENARIO 2: Major Price Drop (Alert criteria met) ---
        googleStock.setPrice(98.75); 

        // 4. Unregister an Investor
        System.out.println("\n--- Investor Unsubscribes ---");
        googleStock.unregisterInvestor(mobileAlerts);
        
        // Fund Manager finally subscribes
        googleStock.registerInvestor(fundManager);

        // --- SCENARIO 3: Another Price Change (Two investors are now notified) ---
        googleStock.setPrice(105.00);
    }
}