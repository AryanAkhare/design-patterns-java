// Product
class Phone {
    private final String os;
    private final int ram;
    private final int screenSize;
    private final boolean has5G;

    public Phone(String os, int ram, int screenSize, boolean has5G) {
        this.os = os;
        this.ram = ram;
        this.screenSize = screenSize;
        this.has5G = has5G;
    }

    @Override
    public String toString() {
        return "Phone [OS=" + os + ", RAM=" + ram + "GB, Screen=" + screenSize + "inch, 5G=" + has5G + "]";
    }
}

// Simple Builder Interface for Phone only
interface PhoneBuilderInterface {
    PhoneBuilderInterface setOS(String os);
    PhoneBuilderInterface setRAM(int ram);
    PhoneBuilderInterface setScreenSize(int size);
    PhoneBuilderInterface set5G(boolean has5G);
    Phone build();
}

// Concrete Builder
class PhoneBuilder implements PhoneBuilderInterface {
    private String os = "Android";
    private int ram = 4;
    private int screenSize = 6;
    private boolean has5G = false;

    public PhoneBuilderInterface setOS(String os) { this.os = os; return this; }
    public PhoneBuilderInterface setRAM(int ram) { this.ram = ram; return this; }
    public PhoneBuilderInterface setScreenSize(int size) { this.screenSize = size; return this; }
    public PhoneBuilderInterface set5G(boolean has5G) { this.has5G = has5G; return this; }

    public Phone build() { return new Phone(os, ram, screenSize, has5G); }
}

// Client
public class SimplePhoneBuilderDemo {
    public static void main(String[] args) {
        Phone phone = new PhoneBuilder()
                          .setOS("Android 14")
                          .setRAM(8)
                          .setScreenSize(6)
                          .set5G(true)
                          .build();

        System.out.println(phone);
    }
}
