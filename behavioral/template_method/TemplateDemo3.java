//abs class

abstract class Order{

    //imp
    public final void processOrder(){
        validateOrder(); //invariant
        calculateDiscount();
        makePayment();
        shipOrder(); //invar
        postProcessing(); //optional hook
    }

    //prmitive -must be imp by subclass
    protected abstract void calculateDiscount();
    protected abstract void makePayment();
    

    //invar
    protected void validateOrder(){
        System.out.println("Validating order details...");
    }
    protected void shipOrder(){
        System.out.println("Shipping...");
    }
    //hook-optinal
    protected void postProcessing(){
        //default do nothing
    }
}

class CreditCardOrder extends Order{
    protected void calculateDiscount(){
        System.out.println("Calc disc for credit");
    }
    protected void makePayment(){
        System.out.println("paid using credit...");
    }
    protected void validateOrder(){
        System.out.println("Validation of credit card");
    }
}

class CashOrder extends Order{
    protected void calculateDiscount(){
        System.out.println("Calc disc Cash");
    }
    protected void makePayment(){
        System.out.println("paid using Cash...");
    }
    protected void postProcessing(){
        System.out.println("Calc change");
    }
}

public class TemplateDemo3{
    public static void main(String[] args) {
        Order credit=new CreditCardOrder();
    credit.processOrder();
    System.out.println();
    Order cash=new CashOrder();
    cash.processOrder();
    }
    
}