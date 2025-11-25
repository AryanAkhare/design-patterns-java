package Composite;

public class Leaf implements  Employee{
    String name;
    String id;
    String position;

    Leaf(String name,
    String id,
    String position){
        this.id = id;
        this.name=name;
        this.position=position;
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
    public void display() {
        System.out.println("Employee id : " + id);
        System.out.println("Employee name : " + name);
        System.out.println("Employee position : " + position);

    }
}
