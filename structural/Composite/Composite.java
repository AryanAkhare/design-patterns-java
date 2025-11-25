package Composite;
import java.util.*;

public class Composite implements Employee {
    private String name;
    private String id;
    private String position;
    private List<Employee> employeeTeam;

    public Composite(String name, String id, String position) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.employeeTeam = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    @Override
    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    @Override
    public void setPosition(String position) {
        this.position = position;
    }

    public void addEmployee(Employee employee) {
        employeeTeam.add(employee);
    }

    public void removeEmployee(Employee employee) {
        employeeTeam.remove(employee);
    }

    @Override
    public void display() {
        System.out.println("Employee: " + name + " | ID: " + id + " | Position: " + position);
        for (Employee employee : employeeTeam) {
            employee.display();
        }
    }
}
