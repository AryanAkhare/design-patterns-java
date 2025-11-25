package PointFactory;


//Creator abstract
public interface Point {
    double length(Point p); //dist between this point and another
}

//Concrete
class Point2d implements Point{
    private int x;
    private int y;
    
    Point2d(int x , int y){
        this.x=x;
        this.y=y;
    }
    public double length(Point p){
        if(!(p instanceof Point2d)){
            throw new IllegalArgumentException("Only 2 points");
        }
        Point2d other=(Point2d) p;
        int x1=x-other.x;
        int y1=y-other.y;

        return (double)Math.sqrt(x1*x1+y1*y1);
    }
}

//Concrete 3d
class Point3d implements Point{
    private int x;
    private int y;
    private int z;
    Point3d(int x , int y , int z){
        this.x=x;
        this.y=y;
        this.z=z;

    }
    public double length(Point p){
        if(!(p instanceof Point3d)){
            throw new IllegalArgumentException("NOT 3");
        }
        Point3d other=(Point3d) p;
        int x1=x-other.x;
        int y1=y-other.y;
        int z1=z-other.z;
        return (double)Math.sqrt(x1*x1+y1*y1+z1*z1);
    }
}

class PointFactory{
    
    public Point getPoint(int ...coords){
       if(coords.length==2){
            return new Point2d(coords[0],coords[1]);
       }
       else if(coords.length==3){
            return new Point3d(coords[0],coords[1],coords[2]);
       }
       else{
        throw new IllegalArgumentException("UNKNOWN");
       }
    }
}

//MAIN
class Main{
    public static void main(String[] args) {
        PointFactory fact=new PointFactory();
        Point p1=fact.getPoint(2,3);
        Point p2=fact.getPoint(5,7);
        System.out.println(p1.length(p2));


        Point p3=fact.getPoint(2,3,5);
        Point p4=fact.getPoint(5,7,8);
        System.out.println(p3.length(p4));
    }
}