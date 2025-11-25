// State interface
interface TCPState {
    void handle(TCPConnection context);
}

// Context – maintains current state
class TCPConnection {
    private TCPState state;

    public TCPConnection() {
        state = new Closed(); // default state
    }

    public void setState(TCPState state) {
        this.state = state;
    }

    public TCPState getState() {
        return state;
    }

    public void request() {
        state.handle(this); // delegate to current state
    }
}

// ConcreteState – Closed
class Closed implements TCPState {
    @Override
    public void handle(TCPConnection context) {
        System.out.println("TCP Connection is Closed. Opening...");
        context.setState(new Established()); // transition to Established
    }
}

// ConcreteState – Established
class Established implements TCPState {
    @Override
    public void handle(TCPConnection context) {
        System.out.println("TCP Connection is Established. Closing...");
        context.setState(new Closed()); // transition back to Closed
    }
}

// Client
public class TCPStateDemo {
    public static void main(String[] args) {
        TCPConnection connection = new TCPConnection();

        // Simulate TCP state changes
        for (int i = 0; i < 4; i++) {
            connection.request(); // state changes itself
            System.out.println("==================");
        }
    }
}
