//Component
interface Weapon {
    String getSpecs();
    int getPower();
}

//Conc component
class BasicGun implements Weapon{
    
    public String getSpecs(){
        return "AK47";
    }
    public int getPower(){
        return 100;
    }
}

//Deco abs class
abstract class WeaponDecorator implements Weapon{
    protected Weapon weapon;
    public WeaponDecorator(Weapon weapon){
        this.weapon=weapon;
    } 
    public String getSpecs(){
        return weapon.getSpecs();
    }
    public int getPower(){
        return weapon.getPower();
    }
}

//Conc deco 1
class Silencer extends WeaponDecorator{
    Silencer(Weapon weapon){
        super(weapon);
    }
    public String getSpecs(){
        return weapon.getSpecs()+" + Silencer";
    }
    public int getPower(){
        return weapon.getPower()+ 20;
}
}

//Conc deco 2
class Scope extends WeaponDecorator{
    Scope(Weapon weapon){
        super(weapon);
    }
    public String getSpecs(){
        return weapon.getSpecs()+" + Scope";
    }
    public int getPower(){
        return weapon.getPower()+ 10;
}
}

class Stock extends WeaponDecorator{
    Stock(Weapon weapon){
        super(weapon);
    }
    public String getSpecs(){
        return weapon.getSpecs()+" + Stock";
    }
    public int getPower(){
        return weapon.getPower()+ 30;
}
}

public class WeaponExample{
    public static void main(String[] args) {
        Weapon w=new BasicGun();
        w=new Scope(w);
        w=new Silencer(w);
        w=new Stock(w);
        System.out.println(w.getSpecs());
        System.out.println(w.getPower());
    }
}