package PenFactory;

// ======== TUBE ========
interface Tube {
    void material(); 
}

class Metal implements Tube {
    public void material() {
        System.out.println("Metal Tube for Gel Pen");
    }
}

class Fibre implements Tube {
    public void material() {
        System.out.println("Fibre Tube for Sketch Pen");
    }
}

// ======== REFILL ========
interface Refill {
    void type();
}

class Plastic implements Refill {
    public void type() {
        System.out.println("Plastic Refill for Gel Pen");
    }
}

class Sponge implements Refill {
    public void type() {
        System.out.println("Sponge Refill for Sketch Pen");
    }
}

// ======== FACTORY ========
interface PenFactory {
    Tube createTube();
    Refill createRefill();
}

class GelPenFactory implements PenFactory {
    public Tube createTube() { return new Metal(); }
    public Refill createRefill() { return new Plastic(); }
}

class SketchPenFactory implements PenFactory {
    public Tube createTube() { return new Fibre(); }
    public Refill createRefill() { return new Sponge(); }
}

// ======== PRODUCT ========
class Pen {
    private Tube tube;
    private Refill refill;

    Pen(PenFactory factory) {
        tube = factory.createTube();
        refill = factory.createRefill();
    }

    public void show() {
        tube.material();
        refill.type();
    }
}

// ======== CLIENT ========
public class Demo {

    // Factory selector based on string
    public static PenFactory getFactory(String type) {
        if(type.equalsIgnoreCase("GEL")) {
            return new GelPenFactory();
        } else if(type.equalsIgnoreCase("SKETCH")) {
            return new SketchPenFactory();
        } else {
            throw new IllegalArgumentException("Unknown pen type: " + type);
        }
    }

    public static void main(String[] args) {
        // Choose pen type dynamically
        String penType = "GEL";  // can also be "SKETCH"

        PenFactory factory = getFactory(penType);
        Pen pen = new Pen(factory);
        pen.show();

        System.out.println("-----");

        penType = "SKETCH";
        factory = getFactory(penType);
        pen = new Pen(factory);
        pen.show();
    }
}
