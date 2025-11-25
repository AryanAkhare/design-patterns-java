package Composite.EmployeeHierarchy;

import java.util.ArrayList;
import java.util.List;
public class Composite implements Employee{
    private List<Employee> list=new ArrayList<>();
    public void showEmployeeDetails(){
        for(Employee e: list){
            e.showEmployeeDetails();
        }
    }
    public void addEmployee(Employee emp){
        list.add(emp);
    }
    public void removeEmployee(Employee emp){
        list.remove(emp);
    }
}
