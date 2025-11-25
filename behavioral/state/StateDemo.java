// State interface – defines behavior for mobile alert states
interface MobileAlertState {
    void work(MobileContext c); // Each state implements this behavior
}

// Context – maintains current state
class MobileContext {
    private MobileAlertState state;

    public MobileContext() {
        state = new Ringer(); // Default state is Ringer
    }

    // Allows client to change the current state
    public void setState(MobileAlertState s) {
        state = s;
    }

    // Delegate behavior to current state
    public void work() {
        System.out.println("Checking current state and performing behavior:");
        state.work(this); // State executes its behavior
    }
}

// ConcreteState – Ringer
class Ringer implements MobileAlertState {
    @Override
    public void work(MobileContext c) {
        System.out.println("Mobile is Ringing");
    }
}

// ConcreteState – Vibration
class Vibration implements MobileAlertState {
    @Override
    public void work(MobileContext c) {
        System.out.println("Mobile is Vibrating");
    }
}

// ConcreteState – Silent
class Silent implements MobileAlertState {
    @Override
    public void work(MobileContext c) {
        System.out.println("Mobile is Silent");
    }
}

// Client – controls the state dynamically
public class StateDemo {
    public static void main(String[] args) {
        MobileContext alertStateContext = new MobileContext();

        // Client triggers behavior for default state (Ringer)
        alertStateContext.work();

        System.out.println("===================");

        // Client changes state to Vibration
        alertStateContext.setState(new Vibration());
        alertStateContext.work();

        System.out.println("===================");

        // Client changes state to Silent
        alertStateContext.setState(new Silent());
        alertStateContext.work();
    }
}
