// // Builder Design Pattern Example in Java

// // Laptop class
// class Laptop {
//     private String os;
//     private int ram;
//     private int screenSize;

//     public Laptop(String os, int ram, int screenSize) {
//         this.os = os;
//         this.ram = ram;
//         this.screenSize = screenSize;
//     }

//     @Override
//     public String toString() {
//         return "Laptop with [OS: " + os + "\tRAM: " + ram + "\tScreen: " + screenSize + "]";
//     }
// }

// // Phone class
// class Phone {
//     private String os;
//     private int ram;
//     private int screenSize;

//     public Phone(String os, int ram, int screenSize) {
//         this.os = os;
//         this.ram = ram;
//         this.screenSize = screenSize;
//     }

//     @Override
//     public String toString() {
//         return "Phone with [OS: " + os + "\tRAM: " + ram + "\tScreen: " + screenSize + "]";
//     }
// }

// // Builder interface
// interface Builder<T> {
//     T build();
// }

// // LaptopBuilder
// class LaptopBuilder implements Builder<Laptop> {
//     private String os = "Windows"; // default
//     private int ram = 8;           // default
//     private int screenSize = 15;   // default

//     public LaptopBuilder setOS(String os) { this.os = os; return this; }
//     public LaptopBuilder setRAM(int ram) { this.ram = ram; return this; }
//     public LaptopBuilder setSIZE(int screenSize) { this.screenSize = screenSize; return this; }

//     @Override
//     public Laptop build() {
//         return new Laptop(os, ram, screenSize);
//     }
// }

// // PhoneBuilder
// class PhoneBuilder implements Builder<Phone> {
//     private String os = "Android"; // default
//     private int ram = 4;           // default
//     private int screenSize = 6;    // default

//     public PhoneBuilder setOS(String os) { this.os = os; return this; }
//     public PhoneBuilder setRAM(int ram) { this.ram = ram; return this; }
//     public PhoneBuilder setSIZE(int screenSize) { this.screenSize = screenSize; return this; }

//     @Override
//     public Phone build() {
//         return new Phone(os, ram, screenSize);
//     }
// }

// // Client
// public class BuilderExample {
//     public static void main(String[] args) {
//         Laptop myLaptop = new LaptopBuilder()
//                 .setOS("Windows 11")
//                 .setRAM(16)
//                 .setSIZE(17)
//                 .build();
//         System.out.println(myLaptop);

//         Phone myPhone = new PhoneBuilder()
//                 .setOS("Android 14")
//                 .setRAM(8)
//                 .setSIZE(6)
//                 .build();
//         System.out.println(myPhone);

//         // Example using defaults
//         Phone defaultPhone = new PhoneBuilder().build();
//         System.out.println(defaultPhone);
//     }
// }
