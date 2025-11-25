import java.util.ArrayList;
import java.util.List;

// Observer interface
interface Observer {
    void update(String message);
}

// Concrete Observer
class ConcreteObserver implements Observer {
    private String name;

    public ConcreteObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + " received update: " + message);
    }
}

// Subject (Observable) abstract class
abstract class Subject {
    private List<Observer> observers = new ArrayList<>();

    public void attach(Observer observer) {
        observers.add(observer);
    }

    public void detach(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}

// Concrete Subject
class NewsAgency extends Subject {
    private String news;

    public void setNews(String news) {
        this.news = news;
        notifyObservers(news);
    }
}

// Demo
public class ObserverPatternDemo {
    public static void main(String[] args) {
        NewsAgency agency = new NewsAgency();

        Observer observer1 = new ConcreteObserver("Aryan");
        Observer observer2 = new ConcreteObserver("Neha");

        agency.attach(observer1);
        agency.attach(observer2);

        agency.setNews("New Java version released!");
        agency.setNews("Observer pattern example updated!");
    }
}
// Observer interface defines the update method.

// ConcreteObserver implements Observer and reacts to updates.

// Subject keeps a list of observers and notifies them when a state changes.

// NewsAgency is a concrete subject that sends updates to all observers.