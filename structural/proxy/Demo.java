import java.security.PublicKey;

interface Card{
    void pay(double amount);
}

//real
class RealCard implements Card{
    private String cardNum;
    public RealCard(String cardNum){
        this.cardNum=cardNum;
    }

    public void pay(double amount){
        System.out.println("Payment of amount $"+amount+"processed using card number"+cardNum);
    }
}

//proxy
class CardProxy implements Card{
    private RealCard realCard;
    private String cardNum;
    
    private String pin;
    private int dailyLimit = 1000; // Daily limit for demo
    private int spentToday = 0;

    public CardProxy(String cardNum,String pin){
        this.cardNum=cardNum;
        this.pin=pin;
    }

    public void pay(double amount){
    //pre prcess
    if(!authenticate()){
        System.out.println("Wrong pin.Process Failed");
        return;
    }if(spentToday+amount>dailyLimit){
        System.out.println("Limit reached for 24 hours.Process Failed");
        return;
    }
    if(realCard==null){
        realCard=new RealCard(cardNum);
    }
    //Delegation
    realCard.pay(amount);
    spentToday+=amount;
    System.out.println("Payment completed");
    }



    private boolean authenticate(){
        return pin.equals("1234");
    }
}


public class Demo {
    public static void main(String[] args) {
        Card myCard=new CardProxy("1111222233334444", "1234");
        myCard.pay(500);
        myCard.pay(6000);
        
    }
}
