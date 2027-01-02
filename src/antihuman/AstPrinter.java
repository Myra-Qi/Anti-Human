package antihuman;

public class AstPrinter {

    String print(Expr expr) {
        if (expr instanceof Expr.Literal) {
            Expr.Literal literal = (Expr.Literal) expr;
            return String.valueOf(literal.value);
        }

        return "Unknown expression";
    }
}
