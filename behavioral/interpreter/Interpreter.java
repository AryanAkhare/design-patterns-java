// Expression.java
interface Expression {
    boolean interpret(String context);
}

// TerminalExpression.java
class TerminalExpression implements Expression {
    private String data;

    public TerminalExpression(String data) {
        this.data = data;
    }

    @Override
    public boolean interpret(String context) {
        return context.contains(data);
    }
}

// AndExpression.java
class AndExpression implements Expression {
    private Expression expr1;
    private Expression expr2;

    public AndExpression(Expression expr1, Expression expr2) {
        this.expr1 = expr1;
        this.expr2 = expr2;
    }

    @Override
    public boolean interpret(String context) {
        return expr1.interpret(context) && expr2.interpret(context);
    }
}

// OrExpression.java
class OrExpression implements Expression {
    private Expression expr1;
    private Expression expr2;

    public OrExpression(Expression expr1, Expression expr2) {
        this.expr1 = expr1;
        this.expr2 = expr2;
    }

    @Override
    public boolean interpret(String context) {
        return expr1.interpret(context) || expr2.interpret(context);
    }


// EmailFilterDemo.java
public class Interpreter {
    public static void main(String[] args) {
        // Define terminal expressions
        Expression fromBoss = new TerminalExpression("boss@example.com");
        Expression fromHR = new TerminalExpression("hr@example.com");
        Expression containsMeeting = new TerminalExpression("Meeting");
        Expression containsToday = new TerminalExpression("Today");

        // Combine rules using nonterminal expressions
        Expression importantEmail = new OrExpression(fromBoss, fromHR);       // Boss OR HR
        Expression urgentEmail = new AndExpression(containsMeeting, containsToday); // Meeting AND Today

        // Test emails
        String email1 = "From: boss@example.com; Subject: Meeting Today";
        String email2 = "From: hr@example.com; Subject: Lunch Invitation";
        String email3 = "From: friend@example.com; Subject: Meeting Today";
        String email4 = "From: boss@example.com; Subject: Weekend Party";

        System.out.println("Email1 -> Important? " + importantEmail.interpret(email1));
        System.out.println("Email1 -> Urgent? " + urgentEmail.interpret(email1));

        System.out.println("Email2 -> Important? " + importantEmail.interpret(email2));
        System.out.println("Email2 -> Urgent? " + urgentEmail.interpret(email2));

        System.out.println("Email3 -> Important? " + importantEmail.interpret(email3));
        System.out.println("Email3 -> Urgent? " + urgentEmail.interpret(email3));

        System.out.println("Email4 -> Important? " + importantEmail.interpret(email4));
        System.out.println("Email4 -> Urgent? " + urgentEmail.interpret(email4));
    }
}
