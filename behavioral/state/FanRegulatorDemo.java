// State interface
interface FanState {
    void turnUp(Fan fan);       // move to next state
    void current();             // show current state
}

// Concrete State – OFF
class OffState implements FanState {
    public void turnUp(Fan fan) {
        System.out.println("Fan is OFF. Turning to LOW speed.");
        fan.setState(new LowState());
    }
    public void current() {
        System.out.println("Current state: OFF");
    }
}

// Concrete State – LOW
class LowState implements FanState {
    public void turnUp(Fan fan) {
        System.out.println("Fan is on LOW. Turning to MEDIUM speed.");
        fan.setState(new MediumState());
    }
    public void current() {
        System.out.println("Current state: LOW");
    }
}

// Concrete State – MEDIUM
class MediumState implements FanState {
    public void turnUp(Fan fan) {
        System.out.println("Fan is on MEDIUM. Turning to HIGH speed.");
        fan.setState(new HighState());
    }
    public void current() {
        System.out.println("Current state: MEDIUM");
    }
}

// Concrete State – HIGH
class HighState implements FanState {
    public void turnUp(Fan fan) {
        System.out.println("Fan is on HIGH. Turning OFF.");
        fan.setState(new OffState());
    }
    public void current() {
        System.out.println("Current state: HIGH");
    }
}

// Context – Fan
class Fan {
    private FanState state;

    public Fan() {
        state = new OffState(); // initial state
    }

    public void setState(FanState state) {
        this.state = state;
    }

    public void pressButton() {
        state.turnUp(this);
        state.current(); // show state after each press
    }
}

// Client
public class FanRegulatorDemo {
    public static void main(String[] args) {
        Fan fan = new Fan();

        System.out.println("=== Fan Regulator State Pattern Demo ===\n");

        // Simulate pressing the regulator button multiple times
        for (int i = 0; i < 8; i++) {
            fan.pressButton();
        }

        // Manually set to MEDIUM state and press
        System.out.println("\nManually setting fan to MEDIUM state:");
        fan.setState(new MediumState());
        fan.pressButton();
    }
}
