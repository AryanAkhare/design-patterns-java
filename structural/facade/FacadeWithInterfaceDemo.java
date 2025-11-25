// Interface for Facade
interface CheckoutFacade {
    void checkoutOrder();
}

// Subsystems (same as before)
class PaymentService {
    void processPayment() {
        System.out.println("Processing payment...");
    }
}

class Inventory {
    void updateStock() {
        System.out.println("Updating inventory...");
    }
}

class Invoice {
    void generateInvoice() {
        System.out.println("Generating invoice...");
    }
}

class Shipping {
    void createShipment() {
        System.out.println("Creating shipment...");
    }
}

// Implementation 1: Online Checkout
class OnlineCheckoutFacade implements CheckoutFacade {
    private PaymentService payment = new PaymentService();
    private Inventory inventory = new Inventory();
    private Invoice invoice = new Invoice();
    private Shipping shipping = new Shipping();

    @Override
    public void checkoutOrder() {
        System.out.println("Online Checkout started...");
        payment.processPayment();
        inventory.updateStock();
        invoice.generateInvoice();
        shipping.createShipment();
        System.out.println("Online Checkout Completed!");
    }
}

// Implementation 2: Store Checkout
class StoreCheckoutFacade implements CheckoutFacade {
    private PaymentService payment = new PaymentService();
    private Inventory inventory = new Inventory();
    private Invoice invoice = new Invoice();

    @Override
    public void checkoutOrder() {
        System.out.println("In-Store Checkout started...");
        payment.processPayment();   // maybe cash/card handled here
        inventory.updateStock();
        invoice.generateInvoice();
        System.out.println("In-Store Checkout Completed (No Shipping).");
    }
}
public class FacadeWithInterfaceDemo {
    public static void main(String[] args) {
        CheckoutFacade onlineCheckout = new OnlineCheckoutFacade();
        onlineCheckout.checkoutOrder();

        CheckoutFacade storeCheckout = new StoreCheckoutFacade();
        storeCheckout.checkoutOrder();
    }
}
