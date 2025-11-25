//Product
class Pizza{
    private final String size; ///req
    private final boolean cheese;
    private final boolean olives;
    private final boolean mushrooms;
    private final boolean extraSauce;



    public Pizza(String size,boolean cheese,boolean olives,boolean mushrooms,boolean extraSauce){
        this.size=size;
        this.cheese=cheese;
        this.extraSauce=extraSauce;
        this.mushrooms=mushrooms;
        this.olives=olives;
    }
    public void showPizza(){
        System.out.println("Size : "+size);
        if(cheese) System.out.println("Cheese Added");
        if(olives) System.out.println("Olives Added");
        if(extraSauce) System.out.println("ExtraSauce Added");
        if(mushrooms) System.out.println("Mushrooms Added");
    }
}
//Builder Interface
interface PizzaBuilder {

    PizzaBuilder setCheese(boolean value);
    PizzaBuilder setOlives(boolean value);
    PizzaBuilder setMushrooms(boolean value);
    PizzaBuilder setExtraSauce(boolean value);
    Pizza build();
}

//Builder Concrete
class CustomPizzaBuilder implements PizzaBuilder {

    private String size;   // required
    private boolean cheese;
    private boolean olives;
    private boolean mushrooms;
    private boolean extraSauce;

    CustomPizzaBuilder(String size) {  // required
        this.size = size;
    }

    public PizzaBuilder setCheese(boolean value) { this.cheese = value; return this; }
    public PizzaBuilder setOlives(boolean value) { this.olives = value; return this; }
    public PizzaBuilder setMushrooms(boolean value) { this.mushrooms = value; return this; }
    public PizzaBuilder setExtraSauce(boolean value) { this.extraSauce = value; return this; }

    public Pizza build() {
        return new Pizza(size, cheese, olives, mushrooms, extraSauce);
    }
}

//Client
public class PizzaDemo {
    public static void main(String[] args) {

        Pizza pizza = new CustomPizzaBuilder("Large")
                .setCheese(true)
                .setOlives(true)
                .setExtraSauce(true)
                .build();

        pizza.showPizza();
    }
}

