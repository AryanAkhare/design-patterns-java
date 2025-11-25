import java.util.ArrayList;

// Memento class: stores the state
class Memento {
    private String state;

    public Memento(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }

    @Override
    public String toString() {
        return state;
    }
}

// Originator class: creates and restores mementos
class Originator {
    private String state;

    public void setState(String state) {
        this.state = state;
        System.out.println("Originator: Setting state to " + state);
    }

    public Memento save() {
        System.out.println("Originator: Saving to Memento.");
        return new Memento(state);
    }

    public void restore(Memento memento) {
        state = memento.getState();
        System.out.println("Originator: State after restoring from Memento: " + state);
    }
}

// Caretaker class: keeps track of mementos
class Caretaker {
    private ArrayList<Memento> mementos;

    public Caretaker() {
        mementos = new ArrayList<>();
    }

    public void addMemento(Memento m) {
        mementos.add(m);
        System.out.println("Caretaker: Added Memento. Current list: " + mementos);
        System.out.println("Caretaker: SIZE = " + mementos.size());
    }

    public Memento getMemento() {
        if (mementos.size() == 0) {
            System.out.println("Caretaker: No mementos to retrieve.");
            return null;
        }
        Memento m = mementos.get(mementos.size() - 1);
        mementos.remove(mementos.size() - 1);
        System.out.println("Caretaker: Removed Memento. Remaining list: " + mementos);
        System.out.println("Caretaker: SIZE = " + mementos.size());
        return m;
    }
}

// Demo class
public class MementoDemo {
    public static void main(String[] args) {
        Originator originator = new Originator();
        Caretaker caretaker = new Caretaker();

        originator.setState("State1");
        caretaker.addMemento(originator.save());

        originator.setState("State2");
        caretaker.addMemento(originator.save());

        originator.setState("State3");
        caretaker.addMemento(originator.save());

        originator.setState("State4");
        caretaker.addMemento(originator.save());

        // Restore last two states
        originator.restore(caretaker.getMemento());
        originator.restore(caretaker.getMemento());
    }
} 