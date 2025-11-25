// Interpreter Design Pattern Example in Java

//Expression Interface
interface Expression {
    boolean interpret(String context);
}

class TerminalExpression implements Expression{
    private String data;

    public TerminalExpression(String data){
        this.data=data;
    }

    public boolean interpret(String context){
        return context.contains(data);
    }
}
class AndExpression implements Expression{
    private Expression exp1=null;
    private Expression exp2=null;

    public AndExpression(Expression exp1,Expression exp2){
        this.exp1=exp1;
        this.exp2=exp2;
    }
    public boolean interpret(String context){
        return exp1.interpret(context) && exp2.interpret(context);
    }
}
class OrExpression implements Expression{
    private Expression exp1=null;
    private Expression exp2=null;
    public OrExpression(Expression exp1,Expression exp2){
        this.exp1=exp1;
        this.exp2=exp2;

    }
    public boolean interpret(String context){
        return exp1.interpret(context) || exp2.interpret(context);
    }

}
public class InterpreterExample {
    public static Expression getOrExpression(){
            Expression robert=new TerminalExpression("Robert");
             Expression john=new TerminalExpression("john");
             return new OrExpression(robert, john);
        }

         public static Expression getANDExpression() {
        Expression julie = new TerminalExpression("Julie");
        Expression woman = new TerminalExpression("Woman");
        return new AndExpression(julie, woman);
    }
    public static void main(String[] args) {
        System.out.println("{pattern.title()} pattern running...");

        Expression isMale=getOrExpression();
        Expression isWoman = getANDExpression();  
        System.out.println("ROBERT MALE?" +isMale.interpret("Robert is male"));
        System.out.println("ROBERT MALE?" +isWoman.interpret("Julie woman"));

        
    }
}
