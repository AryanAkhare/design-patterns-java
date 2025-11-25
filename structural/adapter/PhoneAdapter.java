package adapter;

//what expects
interface Phone {

    void charge();
} 
//adaptee
class CommonCharger{
    void chargewith5volt(){
        System.out.println("Common");
    }
}
//adaptor
class TypeCadapter implements Phone{
    private CommonCharger charger;
    public TypeCadapter(){
        charger=new CommonCharger();
    }
    public void charge(){
        System.out.println("Type-C");
        charger.chargewith5volt();
    }
}
//client
public class PhoneAdapter{
    public static void main(String[] args) {
        Phone phone=new TypeCadapter();
        phone.charge();
    }
}