// Facade Design Pattern Example in Java

//for booting computer--? start cpu , load Memory, read harddisk

//Subsystems
class CPU{
    void start(){
        System.out.println("Starting CPU.");
    }
}
class Memory{
    void load(){
        System.out.println("Loading RAM.");
    }
}
class HardDisk{
    void read(){
        System.out.println("Reading HardDisk.");
    }
}

//FACADE
class ComputerBoot{
    //hide complexity thats why private
    private CPU cpu;
    private Memory ram;
    private HardDisk disk;

    public ComputerBoot(){
        this.cpu= new CPU();
        this.ram= new Memory();
        this.disk= new HardDisk();
    }
    public void startComputer(){
        cpu.start();
        ram.load();
        disk.read();
        System.out.println("Computer Booted");
    }

}
public class FacadeExample {
    public static void main(String[] args) {
        ComputerBoot boot=new ComputerBoot();
        boot.startComputer();
    }
}