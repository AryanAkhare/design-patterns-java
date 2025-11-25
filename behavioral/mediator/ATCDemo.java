import java.util.ArrayList;

// Mediator interface
interface AirTrafficControl {
    void sendMessage(String message, Airplane airplane);
}

// Concrete Mediator
class ATCTower implements AirTrafficControl {
    private ArrayList<Airplane> airplanes = new ArrayList<>();

    public void registerAirplane(Airplane airplane) {
        airplanes.add(airplane);
    }

    @Override
    public void sendMessage(String message, Airplane sender) {
        for (Airplane airplane : airplanes) {
            if (airplane != sender) {
                airplane.receiveMessage(message);
            }
        }
    }
}

// Abstract Colleague
abstract class Airplane {
    protected AirTrafficControl atc;

    public Airplane(AirTrafficControl atc) {
        this.atc = atc;
    }

    public void sendMessage(String message) {
        atc.sendMessage(message, this);
    }

    public abstract void receiveMessage(String message);
}

// Concrete Colleagues
class PassengerPlane extends Airplane {
    public PassengerPlane(AirTrafficControl atc) {
        super(atc);
    }

    @Override
    public void receiveMessage(String message) {
        System.out.println("PassengerPlane received: " + message);
    }
}

class CargoPlane extends Airplane {
    public CargoPlane(AirTrafficControl atc) {
        super(atc);
    }

    @Override
    public void receiveMessage(String message) {
        System.out.println("CargoPlane received: " + message);
    }
}

// Demo
public class ATCDemo {
    public static void main(String[] args) {
        ATCTower tower = new ATCTower();

        Airplane plane1 = new PassengerPlane(tower);
        Airplane plane2 = new CargoPlane(tower);

        tower.registerAirplane(plane1);
        tower.registerAirplane(plane2);

        plane1.sendMessage("Requesting permission to land.");
        plane2.sendMessage("Requesting takeoff clearance.");
    }
}
