// Mediator Design Pattern Example in Java

//Mediator interface
import java.util.ArrayList;

//ABS MEDIATOR

interface  Mediator {
    void send(String msg,Colleague colleague);
    
}

//Concrete Mediator

class ApplicationMediator implements Mediator{
    private ArrayList<Colleague> colleagues;

    public ApplicationMediator() {
        colleagues = new ArrayList<>();
    }

    public void addColleague(Colleague colleague){
        colleagues.add(colleague);
    }

    public void send(String msg,Colleague originator){
        for(Colleague colleague:colleagues){
            if(colleague!=originator){
                colleague.receive(msg);
            }
        }
    }
}
//Abstract colleague
abstract class Colleague {
    private Mediator mediator;

    public Colleague(Mediator m){
        mediator=m;
    }

    public void send(String msg){
        mediator.send(msg,this);
    }

    //recreive
    public abstract void receive(String msg);
    
}

//Concrete col 1
class DesktopColleague extends Colleague{
    public DesktopColleague(Mediator m){
        super(m);
    }
    public void receive(String msg){
        System.out.println("Desk received :"+ msg);
    }
}
class MobileColleague extends Colleague{
    public MobileColleague(Mediator m){
        super(m);
    }
    public void receive(String msg){
        System.out.println("Mobile received :"+ msg);
    }
}


public class MediatorExample {
    public static void main(String[] args) {
        System.out.println("{pattern.title()} pattern running...");

        ApplicationMediator mediator=new ApplicationMediator();
        Colleague desktop = new DesktopColleague(mediator);
        Colleague mobile = new MobileColleague(mediator);

        mediator.addColleague(desktop);
        mediator.addColleague(mobile);

        // Desktop sends a message
        desktop.send("Hello from Desktop!");
        // Mobile sends a message
        mobile.send("Hi from Mobile!");
        System.out.println("Now mobile initiates communicating");

        mobile.send("How are you?");
        desktop.send("I am fine!");
    }
}