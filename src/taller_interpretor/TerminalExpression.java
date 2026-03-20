package taller_interpretor;

public class TerminalExpression implements Expression {
    private String word;

    public TerminalExpression(String word) {
        this.word = word.toLowerCase();
    }

    @Override
    public boolean interpret(String context) {
        return context.toLowerCase().contains(word);
    }
}