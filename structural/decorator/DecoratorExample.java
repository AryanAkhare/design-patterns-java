// Decorator Design Pattern Example in Java


interface Currency{
    String getDesc();
    int getCost();
}
class Base implements Currency{
    public String getDesc(){
        return "Base Currency";
    }
    public int getCost(){
        return 100;
    }
}
class BaseDecorator implements Currency{
    protected Currency c;
    public BaseDecorator(Currency c){
        this.c=c;
    
    }
    public String getDesc(){
        return c.getDesc();
    }
    public int getCost(){
        return c.getCost();
    }
}

class USD extends BaseDecorator{
    public USD(Currency c){
        super(c);
    }public String getDesc(){
        return c.getDesc()+" USD";
    }
    public int getCost(){
        return c.getCost()*2;
    }
}
class SGD extends BaseDecorator{
    public SGD(Currency c){
        super(c);
    }public String getDesc(){
        return c.getDesc()+" SGD";
    }
    public int getCost(){
        return c.getCost()*3;
    }
}
public class DecoratorExample {
    public static void main(String[] args) {
        Currency c = new Base();
        System.out.println(c.getDesc());
        System.out.println(c.getCost());
        c=new USD(c);
        System.out.println(c.getDesc());
        System.out.println(c.getCost());
        c=new SGD(c);
        System.out.println(c.getDesc());
        System.out.println(c.getCost());

    }
}