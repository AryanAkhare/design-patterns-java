// Strategy Interface – defines transport behavior
interface TransportStrategy {
    void travel();
}

// Concrete Strategy – Car
class Car implements TransportStrategy {
    public void travel() {
        System.out.println("[Car] Transport using Car.");
    }
}

// Concrete Strategy – Boat
class Boat implements TransportStrategy {
    public void travel() {
        System.out.println("[Boat] Transport using Boat.");
    }
}

// Concrete Strategy – Airplane
class Airplane implements TransportStrategy {
    public void travel() {
        System.out.println("[Airplane] Transport using Airplane.");
    }
}

// Context – maintains a reference to a TransportStrategy
class TransportContext {
    private TransportStrategy strategy;

    public TransportContext(TransportStrategy strategy) {
        this.strategy = strategy;
    }

    public void setTransportStrategy(TransportStrategy strategy) {
        this.strategy = strategy;
        System.out.println("\n--- Strategy changed to: " + strategy.getClass().getSimpleName() + " ---");
    }

    public void travelVia() {
        System.out.print("Traveling: ");
        strategy.travel();
    }
}

// Main – Client
public class TransportStrat {
    public static void main(String[] args) {
        System.out.println("=== Strategy Pattern Demo: Transport ===\n");

        // Initial strategy: Airplane
        TransportContext context = new TransportContext(new Airplane());
        context.travelVia();

        // Change strategy dynamically: Car
        context.setTransportStrategy(new Car());
        context.travelVia();

        // Change strategy dynamically: Boat
        context.setTransportStrategy(new Boat());
        context.travelVia();

        System.out.println("\n=== End of Demo ===");
    }
}
