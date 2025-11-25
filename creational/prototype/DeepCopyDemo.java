// Prototype Interface
interface Prototype {
    Prototype clone();  // cloning method
}

class Address {
    String city;
    Address(String city) { this.city = city; }

    public Address copy() {      // helper for deep clone
        return new Address(city);
    }
}

// Concrete Prototype
class Student implements Prototype {
    String name;
    Address address;

    Student(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    // Deep Copy
    @Override
    public Prototype clone() {
        return new Student(name, address.copy()); // NEW address object
    }
}

public class DeepCopyDemo {
    public static void main(String[] args) {
        Address addr = new Address("Nagpur");
        Student s1 = new Student("Aryan", addr);
        Student s2 = (Student) s1.clone();  // Deep clone

        s2.address.city = "Mumbai";

        System.out.println(s1.address.city); // Output: Nagpur
        System.out.println(s2.address.city); // Output: Mumbai
    }
}
