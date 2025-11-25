package adapter;


//Target interface
interface Shape{
    void area();
}

//adaptee
class LegacyRectangle{
    public void area(int x, int y){
        System.out.println(x*y);
    }
}
//adaptor
class RectangleAdapter implements Shape{
    private LegacyRectangle legacyRectangle;

    public RectangleAdapter(){
    
        legacyRectangle= new LegacyRectangle(); //adaptee object
    }

    public void area(){
        legacyRectangle.area(5,6);
    }
}

//Client
public class AdapterDemo {
    public static void main(String[] args) {

        Shape rectangle = new RectangleAdapter();
        rectangle.area();
    }
}
