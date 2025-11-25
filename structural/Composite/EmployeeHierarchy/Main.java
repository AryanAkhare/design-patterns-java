package Composite.EmployeeHierarchy;

public class Main {
    public static void main(String[] args) {
        Employee ceo=new Leaf("101","Aryan","CEO");
            Employee SalesManager=new Leaf("102","yen","sales manager");
            Employee LogisticsManager=new Leaf("103","rejo","log manager");

                Employee salesemployee1=new Leaf("201","Ryan","sales");Employee salesEmployee1 = new Leaf("201", "Ryan", "Sales");
                Employee salesEmployee2 = new Leaf("202", "Meera", "Sales");
                Employee clerk1 = new Leaf("203", "Kabir", "Clerk");

        
                Employee salesEmployee3 = new Leaf("204", "Ananya", "Sales");
                Employee salesEmployee4 = new Leaf("205", "Arjun", "Sales");
                Employee clerk2 = new Leaf("206", "Ishita", "Clerk");

        
        Employee CEOTeam=new Composite();
        Employee SalesTeam=new Composite();
        Employee LogisticsTeam=new Composite();

        CEOTeam.addEmployee(ceo);
        CEOTeam.addEmployee(SalesTeam);
        CEOTeam.addEmployee(LogisticsTeam);

        SalesTeam.addEmployee(SalesManager);
        SalesTeam.addEmployee(salesEmployee1);
        SalesTeam.addEmployee(salesEmployee1);
        SalesTeam.addEmployee(clerk1);

        LogisticsTeam.addEmployee(LogisticsManager);
        LogisticsTeam.addEmployee(salesEmployee3);
        LogisticsTeam.addEmployee(salesEmployee4);
        LogisticsTeam.addEmployee(clerk2);
        
        CEOTeam.showEmployeeDetails();

    }
}
