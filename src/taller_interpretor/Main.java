package taller_interpretor;

public class Main  {
    public static void main(String[] args) {

        Expression sujeto = new OrExpression(
            new TerminalExpression("Arrendatario"), 
            new TerminalExpression("Inquilino")
        );

        Expression accion = new OrExpression(
            new TerminalExpression("pagará"), 
            new TerminalExpression("abonará")
        );

        Expression objeto = new OrExpression(
            new TerminalExpression("renta"), 
            new TerminalExpression("canon")
        );

        Expression tiempo = new OrExpression(
            new TerminalExpression("mensual"), 
            new OrExpression(
                new TerminalExpression("anticipado"), 
                new TerminalExpression("anticipada")
            )
        );

        Expression prohibicion = new NotExpression(new TerminalExpression("subarrendar"));

        Expression estructura = new AndExpression(sujeto, 
                                 new AndExpression(accion, 
                                 new AndExpression(objeto, tiempo)));
        
        Expression validadorFinal = new AndExpression(estructura, prohibicion);

        String c1 = "El Arrendatario pagará el canon mensual.";
        String c2 = "El Inquilino abonará la renta de forma anticipada.";
        String c3 = "El Arrendatario pagará la renta pero puede subarrendar.";

        System.out.println("1: " + validadorFinal.interpret(c1));
        System.out.println("2: " + validadorFinal.interpret(c2));
        System.out.println("3: " + validadorFinal.interpret(c3));
    }
}