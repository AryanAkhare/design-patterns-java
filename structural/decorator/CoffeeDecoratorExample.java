//Component
interface Coffee {
    String getDesc();
    int getCost();
    
}
//Conc Component
class BasicCoffee implements Coffee{
    public String getDesc(){
        return "Basic coffee";
    }
    public int getCost(){
        return 10;
    }
}
//Base decorator
class CoffeeDecorator implements Coffee{
    protected Coffee coffee;
    public CoffeeDecorator(Coffee coffee){
        this.coffee=coffee;
    }
    public String getDesc(){
        return coffee.getDesc();
    }
    public int getCost(){
        return coffee.getCost();
    }
}

//Deco 1
class Milk extends CoffeeDecorator{
    public Milk(Coffee c){
        super(c);
    }
    public String getDesc(){
        return coffee.getDesc()+" + Milk";
    }
    public int getCost(){
        return coffee.getCost()+5;
    }
}
//Deco 2
class Cream extends CoffeeDecorator{
    public Cream(Coffee c){
        super(c);

    }
    public String getDesc(){
        return coffee.getDesc()+" + Cream";
    }
    public int getCost(){
        return coffee.getCost()+10;
    }
}

public class CoffeeDecoratorExample{
    public static void main(String[] args) {
        Coffee c=new BasicCoffee();
        c=new Milk(c);
        c=new Cream(c);
        System.out.println(c.getDesc());
        System.out.println("Total bill"+c.getCost());
    }
}


