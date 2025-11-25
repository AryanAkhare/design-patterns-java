// State Interface
interface TrafficLightState {
    void signal(TrafficLightContext context);
}

// ConcreteState – Red
class RedLight implements TrafficLightState {
    @Override
    public void signal(TrafficLightContext context) {
        System.out.println("Red Light – Stop!");
        context.setState(new GreenLight()); // automatically change to next state
    }
}

// ConcreteState – Green
class GreenLight implements TrafficLightState {
    @Override
    public void signal(TrafficLightContext context) {
        System.out.println("Green Light – Go!");
        context.setState(new YellowLight()); // automatically change to next state
    }
}

// ConcreteState – Yellow
class YellowLight implements TrafficLightState {
    @Override
    public void signal(TrafficLightContext context) {
        System.out.println("Yellow Light – Prepare to Stop!");
        context.setState(new RedLight()); // automatically change to next state
    }
}

// Context – Traffic Light
class TrafficLightContext {
    private TrafficLightState state;

    public TrafficLightContext() {
        state = new RedLight(); // initial state
    }

    public void setState(TrafficLightState state) {
        this.state = state;
    }

    public void change() {
        state.signal(this); // delegate behavior to current state
    }
}

// Client
public class TrafficLightDemo {
    public static void main(String[] args) {
        TrafficLightContext trafficLight = new TrafficLightContext();

        // Simulate 6 cycles
        for (int i = 0; i < 6; i++) {
            trafficLight.change();
        }
    }
}
// Explanation:

// TrafficLightState → State interface.
// RedLight, GreenLight, YellowLight → Concrete states.
// TrafficLightContext → Holds current state and delegates behavior.
// Each state decides what the next state should be.
// Client just calls signal(); the behavior changes automatically.