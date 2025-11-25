// Loan.java – The request object
class Loan {
    private int amount;

    public Loan(int amount) {
        this.amount = amount;
    }

    public int getAmount() {
        return amount;
    }
}

// LoanApprover.java – Abstract Handler
abstract class LoanApprover {
    protected LoanApprover nextApprover; // Successor in the chain

    // Set the next handler
    public void setNextApprover(LoanApprover nextApprover) {
        this.nextApprover = nextApprover;
    }

    // Handle the request
    public abstract void approveLoan(Loan loan);
}

// Manager.java – Concrete Handler
class Manager extends LoanApprover {
    public void approveLoan(Loan loan) {
        if (loan.getAmount() <= 500000) {
            System.out.println("Loan amount of " + loan.getAmount() + " approved by the Manager");
        } else if (nextApprover != null) {
            nextApprover.approveLoan(loan); // Pass request along the chain
        }
    }
}

// Director.java – Concrete Handler
class Director extends LoanApprover {
    public void approveLoan(Loan loan) {
        if (loan.getAmount() <= 1000000) {
            System.out.println("Loan amount of " + loan.getAmount() + " approved by the Director");
        } else if (nextApprover != null) {
            nextApprover.approveLoan(loan);
        }
    }
}

// President.java – Concrete Handler
class President extends LoanApprover {
    public void approveLoan(Loan loan) {
        System.out.println("Loan amount of " + loan.getAmount() + " approved by the President");
    }
}

// Chain.java – Client
public class COR {
    public static void main(String[] args) {
        // Create handlers
        LoanApprover manager = new Manager();
        LoanApprover director = new Director();
        LoanApprover president = new President();

        // Set up the chain: Manager -> Director -> President
        manager.setNextApprover(director);
        director.setNextApprover(president);

        // Client sends requests
        manager.approveLoan(new Loan(500000));   // Handled by Manager
        manager.approveLoan(new Loan(1000000));  // Handled by Director
        manager.approveLoan(new Loan(1500000));  // Handled by President
    }
}
