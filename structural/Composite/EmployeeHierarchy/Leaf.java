package Composite.EmployeeHierarchy;

public class Leaf implements Employee{
    private String id;
    private String name;
    private String pos;

    public Leaf(String id , String name ,String pos){
        this.id=id;
        this.name=name;
        this.pos=pos;

    }
    public void showEmployeeDetails(){
        System.out.println("ID: "+id+"\tNAME: "+name+"\tPOSITION: "+pos);
    }
    public void addEmployee(Employee e){}
    public void removeEmployee(Employee e){}
}
