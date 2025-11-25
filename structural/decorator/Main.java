interface Text{
    String format();
}

class PlainText implements Text{
    private String msg;
    public PlainText(String msg){
        this.msg=msg;
    }

    public String format(){
        return msg;
    }
}
class Decorator implements Text{
    protected Text t;
    public Decorator( Text t){
        this.t=t;
    }
    public String format(){
        return t.format();
    }
}
class Bold extends Decorator{
    protected Text t;
    public Bold(Text t){
        super(t);
    }
    public String format(){
        return "<b>"+t+"</b>";
    }
}
class Italic extends Decorator{
    protected Text t;
    public Italic(Text t){
        super(t);
    }
    public String format(){
        return "<i>"+t+"</i>";
    }
}class Underline extends Decorator{
    protected Text t;
    public Underline(Text t){
        super(t);
    }
    public String format(){
        return "<u>"+t+"</u>";
    }
}
public class Main{
    public static void main(String[] args) {
        Text t=new PlainText("Hello");
        
        System.out.println(t.format());
    }

}