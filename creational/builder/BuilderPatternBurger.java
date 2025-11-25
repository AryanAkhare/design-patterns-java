// Product
class Burger {
    private String bun;
    private String patty;
    private String sauce;
    private boolean cheese;

    public void setBun(String bun) {
        this.bun = bun;
    }

    public void setPatty(String patty) {
        this.patty = patty;
    }

    public void setSauce(String sauce) {
        this.sauce = sauce;
    }

    public void setCheese(boolean cheese) {
        this.cheese = cheese;
    }

    @Override
    public String toString() {
        return "Burger with " + bun + ", " + patty + ", sauce: " + sauce + ", cheese: " + cheese;
    }
}

// Builder interface
interface BurgerBuilder {
    void buildBun();
    void buildPatty();
    void buildSauce();
    void buildCheese();
    Burger getBurger();
}

// Concrete Builder 1
class VegBurgerBuilder implements BurgerBuilder {
    private Burger burger = new Burger();

    public void buildBun() {
        burger.setBun("Whole wheat bun");
    }

    public void buildPatty() {
        burger.setPatty("Veggie patty");
    }

    public void buildSauce() {
        burger.setSauce("Tomato ketchup");
    }

    public void buildCheese() {
        burger.setCheese(true);
    }

    public Burger getBurger() {
        return burger;
    }
}

// Concrete Builder 2
class NonVegBurgerBuilder implements BurgerBuilder {
    private Burger burger = new Burger();

    public void buildBun() {
        burger.setBun("Sesame bun");
    }

    public void buildPatty() {
        burger.setPatty("Chicken patty");
    }

    public void buildSauce() {
        burger.setSauce("Mayo");
    }

    public void buildCheese() {
        burger.setCheese(false);
    }

    public Burger getBurger() {
        return burger;
    }
}

// Director
class BurgerDirector {
    private BurgerBuilder builder;

    public BurgerDirector(BurgerBuilder builder) {
        this.builder = builder;
    }

    public Burger constructBurger() {
        builder.buildBun();
        builder.buildPatty();
        builder.buildSauce();
        builder.buildCheese();
        return builder.getBurger();
    }
}

// Client
public class BuilderPatternBurger {
    public static void main(String[] args) {
        // Veg Burger
        BurgerBuilder vegBuilder = new VegBurgerBuilder();
        BurgerDirector vegDirector = new BurgerDirector(vegBuilder);
        Burger vegBurger = vegDirector.constructBurger();
        System.out.println(vegBurger);

        // Non-Veg Burger
        BurgerBuilder nonVegBuilder = new NonVegBurgerBuilder();
        BurgerDirector nonVegDirector = new BurgerDirector(nonVegBuilder);
        Burger nonVegBurger = nonVegDirector.constructBurger();
        System.out.println(nonVegBurger);
    }
}
