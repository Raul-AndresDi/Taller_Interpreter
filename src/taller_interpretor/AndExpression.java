package taller_interpretor;

public class AndExpression implements Expression {
    private Expression leftExpression;
    private Expression rightExpression;

    public AndExpression(Expression left, Expression right) {
        this.leftExpression = left;
        this.rightExpression = right;
    }

    @Override
    public boolean interpret(String context) {
        return leftExpression.interpret(context) && rightExpression.interpret(context);
    }
}