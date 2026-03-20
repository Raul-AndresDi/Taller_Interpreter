package taller_interpretor;

public class OrExpression implements Expression {
    private Expression leftExpression;
    private Expression rightExpression;

    public OrExpression(Expression left, Expression right) {
        this.leftExpression = left;
        this.rightExpression = right;
    }

    @Override
    public boolean interpret(String context) {
        return leftExpression.interpret(context) || rightExpression.interpret(context);
    }
}