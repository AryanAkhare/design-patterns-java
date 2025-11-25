// Prototype Interface
interface Prototype {
    Prototype clone();   // cloning method
}

class Address {
    String city;
    Address(String city) { this.city = city; }
}

// Concrete Prototype
class Student implements Prototype {
    String name;
    Address address;

    Student(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    // Shallow Copy
    @Override
    public Prototype clone() {
        return new Student(name, address); // same reference copied
    }
}

public class ShallowCopyDemo {
    public static void main(String[] args) {
        Address addr = new Address("Nagpur");
        Student s1 = new Student("Aryan", addr);
        Student s2 = (Student) s1.clone();  // Cloning through Prototype interface

        s2.address.city = "Mumbai";

        System.out.println(s1.address.city); // Output: Mumbai
        System.out.println(s2.address.city); // Output: Mumbai
    }
}
