package GUI;

// ===== Abstract Products =====
interface Button {
    void paint();
}

class WinButton implements Button {
    public void paint() {
        System.out.println("Windows Button Painted");
    }
}

class MacButton implements Button {
    public void paint() {
        System.out.println("Mac Button Painted");
    }
}

// ===== Abstract Products =====
interface Checkbox {
    void check();
}

class WinCheck implements Checkbox {
    public void check() {
        System.out.println("Windows Checkbox Checked");
    }
}

class MacCheck implements Checkbox {
    public void check() {
        System.out.println("Mac Checkbox Checked");
    }
}

// ===== Abstract Factory =====
interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
}

// ===== Concrete Factories =====
class WindowsFactory implements GUIFactory {
    public Button createButton() {
        return new WinButton();
    }
    public Checkbox createCheckbox() {
        return new WinCheck();
    }
}

class MacFactory implements GUIFactory {
    public Button createButton() {
        return new MacButton();
    }
    public Checkbox createCheckbox() {
        return new MacCheck();
    }
}

// ===== Product =====
class Product {
    private Button button;
    private Checkbox checkbox;

    Product(GUIFactory factory) {
        button = factory.createButton();
        checkbox = factory.createCheckbox();
    }

    public void show() {
        button.paint();
        checkbox.check();
    }
}

// ===== Client =====
public class Demo {
    public static void main(String[] args) {
        GUIFactory winFactory = new WindowsFactory();
        Product winProduct = new Product(winFactory);
        winProduct.show();

        System.out.println("-----");

        GUIFactory macFactory = new MacFactory();
        Product macProduct = new Product(macFactory);
        macProduct.show();
    }
}
