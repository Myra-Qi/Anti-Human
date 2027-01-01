package antihuman;

public abstract class Expr {

    public static class Literal extends Expr {
        final Object value;

        public Literal(Object value) {
            this.value = value;

        }
    }

    public static class Grouping extends Expr {
        final Expr expression;

        public Grouping(Expr expression) {
            this.expression = expression;
        }
    }

    public static class Unary extends Expr {
        final Token operator;
        final Expr right;
    }
}