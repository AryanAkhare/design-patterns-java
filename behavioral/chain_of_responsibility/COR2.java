// Ticket.java – Request
class Ticket {
    private String issue;
    public Ticket(String issue) { this.issue = issue; }
    public String getIssue() { return issue; }
}

// SupportHandler.java – Abstract Handler
abstract class SupportHandler {
    protected SupportHandler nextHandler; // Successor in the chain

    public void setNextHandler(SupportHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    // Abstract method to handle the ticket
    public abstract void handleTicket(Ticket ticket);
}

// Level1Support.java – Concrete Handler
class Level1Support extends SupportHandler {
    public void handleTicket(Ticket ticket) {
        if (ticket.getIssue().equalsIgnoreCase("password reset")) {
            System.out.println("Level 1 handled ticket: " + ticket.getIssue());
        } else if (nextHandler != null) {
            nextHandler.handleTicket(ticket); // Pass to next handler
        }
    }
}

// Level2Support.java – Concrete Handler
class Level2Support extends SupportHandler {
    public void handleTicket(Ticket ticket) {
        if (ticket.getIssue().equalsIgnoreCase("software bug")) {
            System.out.println("Level 2 handled ticket: " + ticket.getIssue());
        } else if (nextHandler != null) {
            nextHandler.handleTicket(ticket);
        }
    }
}

// Level3Support.java – Concrete Handler
class Level3Support extends SupportHandler {
    public void handleTicket(Ticket ticket) {
        System.out.println("Level 3 handled ticket: " + ticket.getIssue());
    }
}

// Client
public class COR2 {
    public static void main(String[] args) {
        SupportHandler level1 = new Level1Support();
        SupportHandler level2 = new Level2Support();
        SupportHandler level3 = new Level3Support();

        // Chain: Level1 -> Level2 -> Level3
        level1.setNextHandler(level2);
        level2.setNextHandler(level3);

        // Tickets
        level1.handleTicket(new Ticket("password reset"));   // Level1
        level1.handleTicket(new Ticket("software bug"));     // Level2
        level1.handleTicket(new Ticket("network outage"));   // Level3
    }
}
