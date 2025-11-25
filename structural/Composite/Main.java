package Composite;

public class Main {
    public static void main(String[] args) {
        // (individual employees)
        Employee emp1 = new Leaf("Aryan", "E01", "Clerk");
        Employee emp2 = new Leaf("Priya", "E02", "Clerk");
        Employee emp3 = new Leaf("Kabir", "E03", "Sales");
        Employee emp4 = new Leaf("Aarush", "E04", "Sales");

        // Manager 1
        Composite manager1 = new Composite("Cutewala", "M01", "Sales Manager");
        manager1.addEmployee(emp1);
        manager1.addEmployee(emp3);

        // Manager 2
        Composite manager2 = new Composite("Rasmalai", "M02", "HR Manager");
        manager2.addEmployee(emp3);
        manager2.addEmployee(emp4);

        // CEO
        Composite CEOTeam = new Composite("Vivaan", "CEO01", "CEO");
        CEOTeam.addEmployee(manager1);
        CEOTeam.addEmployee(manager2);

        // Display full hierarchy
        CEOTeam.display();
    }
}
