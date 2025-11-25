// Abstract Class – defines template method and primitive operations
abstract class Game {

    // Hook operation – optional step, can be overridden by subclasses
    public void initialize() {
        System.out.println("Welcome Screen");
        System.out.println("Company logo design");
    }

    // Primitive operations – must be implemented by subclasses
    protected abstract void startPlay();
    protected abstract void endPlay();

    // Template method – final to prevent overriding by subclasses
    public final void play() {
        initialize();    // invariant step (hook)
        startPlay();     // customizable step (primitive)
        endPlay();       // customizable step (primitive)
    }
}

// ConcreteClass – Cricket game implementation
class Cricket extends Game {
    @Override
    protected void startPlay() {
        System.out.println("Cricket Game Started. Enjoy!");
    }

    @Override
    protected void endPlay() {
        System.out.println("Cricket Game Finished!");
    }
}

// ConcreteClass – Football game implementation
class Football extends Game {
    @Override
    protected void startPlay() {
        System.out.println("Football Game Started. Enjoy!");
    }

    @Override
    protected void endPlay() {
        System.out.println("Football Game Finished!");
    }
}

// Client – runs the template method
public class TemplateDemo {
    public static void main(String[] args) {
        Game game = new Cricket();  // Cricket game
        game.play();                // Executes template method

        System.out.println();

        game = new Football();      // Football game
        game.play();                // Executes template method
    }
}
