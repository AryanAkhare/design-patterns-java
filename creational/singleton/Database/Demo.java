package Database;
    

class Database{
    private static Database instance;

    private Database(){

    }
    public static synchronized Database getInstance(){
        if(instance==null){
            instance= new Database();
        }
        return instance;
    }
    public exi
}
public class Demo {
    public static void main(String[] args) {
        
    }
    
}
