// ==== Abstract Products ====
interface Model {
    void model();
}

interface Display {
    void size();
}

// ==== Concrete Products for Android ====
class AndroidModel implements Model {
    public void model() {
        System.out.println("Android Model");
    }
}

class AndroidDisplay implements Display {
    public void size() {
        System.out.println("6.7 inches");
    }
}

// ==== Concrete Products for iPhone ====
class IPhoneModel implements Model {
    public void model() {
        System.out.println("iPhone Model");
    }
}

class IPhoneDisplay implements Display {
    public void size() {
        System.out.println("6.1 inches");
    }
}

// ==== Abstract Factory ====
interface MobileFactory {
    Model createModel();
    Display createDisplay();
}

// ==== Concrete Factories ====
class AndroidFactory implements MobileFactory {
    public Model createModel() {
        return new AndroidModel();
    }
    public Display createDisplay() {
        return new AndroidDisplay();
    }
}

class IPhoneFactory implements MobileFactory {
    public Model createModel() {
        return new IPhoneModel();
    }
    public Display createDisplay() {
        return new IPhoneDisplay();
    }
}

// ==== Product ====
class Smartphone {
    private Model model;
    private Display display;


    //MOST IMPORTANT
    Smartphone(MobileFactory fac) {
        model = fac.createModel();
        display = fac.createDisplay();
    }

    public void specs() {
        model.model();
        display.size();
    }
}

// ==== Client ====
public class AbsMobileFactory {
    public static void main(String[] args) {
        MobileFactory androidFactory = new AndroidFactory();
        Smartphone phone1 = new Smartphone(androidFactory);
        phone1.specs();

        System.out.println("-----");

        MobileFactory iphoneFactory = new IPhoneFactory();
        Smartphone phone2 = new Smartphone(iphoneFactory);
        phone2.specs();
    }
}
