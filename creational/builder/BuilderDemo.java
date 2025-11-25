class Laptop {
    private final String cpu;
    private final int ram;
    private final int storage;
    private final String graphics;

    public Laptop(String cpu, int ram, int storage, String graphics) {
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.graphics = graphics;
    }

    public void showSpecs() {
    if (cpu != null) System.out.println("CPU: " + cpu);
    if (ram > 0) System.out.println("RAM: " + ram + "GB");
    if (storage > 0) System.out.println("Storage: " + storage + "GB");
    if (graphics != null) System.out.println("Graphics: " + graphics);
}

}

// Builder Interface
interface LaptopBuilder {
    LaptopBuilder setCPU(String cpu);
    LaptopBuilder setRAM(int ram);
    LaptopBuilder setStorage(int storage);
    LaptopBuilder setGraphics(String graphics);
    Laptop build();
}

// Concrete Builder
class GamingLaptopBuilder implements LaptopBuilder {
    private String cpu;
    private int ram;
    private int storage;
    private String graphics;

    public LaptopBuilder setCPU(String cpu) { this.cpu = cpu; return this; }
    public LaptopBuilder setRAM(int ram) { this.ram = ram; return this; }
    public LaptopBuilder setStorage(int storage) { this.storage = storage; return this; }
    public LaptopBuilder setGraphics(String graphics) { this.graphics = graphics; return this; }

    public Laptop build() {
        return new Laptop(cpu, ram, storage, graphics);
    }
}


class ThinLaptopBuilder implements LaptopBuilder {
    private String cpu;
    private int ram;
    private int storage;
    private String graphics;

    public LaptopBuilder setCPU(String cpu) { this.cpu = cpu; return this; }
    public LaptopBuilder setRAM(int ram) { this.ram = ram; return this; }
    public LaptopBuilder setStorage(int storage) { this.storage = storage; return this; }
    public LaptopBuilder setGraphics(String graphics) { this.graphics = graphics; return this; }

    public Laptop build() {
        return new Laptop(cpu, ram, storage, graphics);
    }
}
// Client
public class BuilderDemo {
    public static void main(String[] args) {
        Laptop laptop = new GamingLaptopBuilder()
                .setCPU("Intel i9")
                .setRAM(32)
                
                
                .build();

        laptop.showSpecs();


        Laptop laptop2 = new ThinLaptopBuilder()
                .setCPU("Intel i3")
                .setRAM(8)
                .setStorage(1000)
                .setGraphics("RTX 1080")
                .build();

        laptop.showSpecs();


        
    }
}
