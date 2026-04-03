interface Expression {
    boolean interpret(String context);
}

// Terminal Expression
class TerminalExpression implements Expression {

    private String data;

    public TerminalExpression(String data) {
        this.data = data;
    }

    public boolean interpret(String context) {
        return context.contains(data);
    }
}

// Or Expression
class OrExpression implements Expression {

    private Expression expr1;
    private Expression expr2;

    public OrExpression(Expression expr1, Expression expr2) {
        this.expr1 = expr1;
        this.expr2 = expr2;
    }

    public boolean interpret(String context) {
        return expr1.interpret(context) || expr2.interpret(context);
    }
}

// And Expression
class AndExpression implements Expression {

    private Expression expr1;
    private Expression expr2;

    public AndExpression(Expression expr1, Expression expr2) {
        this.expr1 = expr1;
        this.expr2 = expr2;
    }

    public boolean interpret(String context) {
        return expr1.interpret(context) && expr2.interpret(context);
    }
}

// Main Class (same as file name)
public class Interpreter {

    public static void main(String[] args) {

        Expression rohit = new TerminalExpression("Rohit");
        Expression ravi = new TerminalExpression("Ravi");
        Expression rohitAndRavi = new AndExpression(rohit, ravi);
        Expression rohitOrRavi = new OrExpression(rohit, ravi);

        System.out.println(rohitAndRavi.interpret("Rohit Ravi")); // true
        System.out.println(rohitAndRavi.interpret("Rohit"));      // false
        System.out.println(rohitOrRavi.interpret("Ravi"));        // true
        System.out.println(rohitOrRavi.interpret("Suresh"));      // false
    }
}
