package Logger;



class Logger{
    //Instance
    private static Logger instance;

    //Private Constructor
    private Logger(){
        System.out.println("Load intialized.");
    }
    public static synchronized Logger getInstance(){
        if(instance==null){
           instance=new Logger();
        }
        return instance;
    }
    public void load(){
        System.out.println("Loading....");
    }
}
public class Demo {
    public static void main(String[] args) {
        Logger l1=Logger.getInstance();
        Logger l2=Logger.getInstance();
        if(l1==l2){
            System.out.println("Same");
        }
        else{
            System.out.println("Diff");
        }

    }
}
