package VehicleFactory;


//Abstract Product
public interface Vehicle {
    void drive();
} 
//Concrete Vehicles
class Bike implements Vehicle{
    public void drive(){
        System.out.println("Driving a Bike.");
    }

}class Car implements Vehicle{
    public void drive(){
        System.out.println("Driving a Car.");
    }
    

}class Truck implements Vehicle{
    public void drive(){
        System.out.println("Driving a Truck.");
    }
}
//Creator //Factory Class //Vehicle Factory
class VehicleFactory {
    public Vehicle getVehicle(String type) {
        if (type == null) return null;

        if(type.equalsIgnoreCase("bike")){
            return new Bike();
        }
        else if(type.equalsIgnoreCase("car")){
            return new Bike();
        }
        else if(type.equalsIgnoreCase("truck")){
            return new Bike();
        }else{
            return null;
        }
    }
}
class Main{
    public static void main(String[] args) {
        VehicleFactory factory=new VehicleFactory();
        Vehicle v1=factory.getVehicle("bike");
        v1.drive();
    }
}
