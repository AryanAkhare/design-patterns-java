// Proxy Design Pattern Example in Java





//Subject Interface
interface ObjectX {
    void doSomething();
}

//Real Subject
class RealObject implements ObjectX {
    @Override
    public void doSomething() {
        System.out.println("Performing work with Real Object");
    }
}
//proxy
class ObjectProxy implements ObjectX{
    private RealObject realObject;

    public void doSomething(){
        //pre processing addtional logic , sec checks etc
        System.out.println("Proxy checking access..");

        if(realObject==null){
            realObject=new RealObject();

        }
        realObject.doSomething();
        System.out.println("Proxy finished..");
    }
}
public class ProxyExample {
    public static void main(String[] args) {
        ObjectX proxy = new ObjectProxy();
        proxy.doSomething();
    }
}