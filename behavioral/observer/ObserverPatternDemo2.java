import java.util.ArrayList;
import java.util.List;

// Observer interface
interface Observer {
    void update(String msg);
}

// Abstract Subject
abstract class Subject {
    private List<Observer> observers = new ArrayList<>();

    public void attach(Observer o) {
        observers.add(o);
    }

    public void detach(Observer o) {
        observers.remove(o);
    }

    public void notifyObs(String msg) {
        for (Observer o : observers) {
            o.update(msg);
        }
    }
}

// Concrete Subject
class Publisher extends Subject {
    private String news;

    public void setNews(String news) { // pass news as parameter
        this.news = news;
        notifyObs(news);
    }
}

// Concrete Observer
class EmailObserver implements Observer {
    private String email;

    public EmailObserver(String email) {
        this.email = email;
    }

    @Override
    public void update(String msg) {
        System.out.println("Email sent to " + email + ": " + msg);
    }
}

// Demo
public class ObserverPatternDemo2 {
    public static void main(String[] args) {
        Publisher publisher = new Publisher();

        Observer emailObs = new EmailObserver("aryan@example.com");
        publisher.attach(emailObs);

        publisher.setNews("Observer pattern corrected!");
        publisher.setNews("Design patterns are fun!");
    }
}
