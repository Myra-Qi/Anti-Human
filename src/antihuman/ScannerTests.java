package antihuman;

import java.util.List;
import java.util.Objects;

public final class ScannerTests {
    private static int passed;
    private static int failed;

    public static void main(String[] args) {
        test("Integer literals", "123",
                token(TokenType.NUMBER, "123", 123.0),
                token(TokenType.EOF, "", null));
        test("Decimal literals", "123.45",
                token(TokenType.NUMBER, "123.45", 123.45),
                token(TokenType.EOF, "", null));
        test("Large numbers", "6767676767",
                token(TokenType.NUMBER, "6767676767", 6767676767.0),
                token(TokenType.EOF, "", null));
        test("Trailing decimal point", "123.",
                token(TokenType.NUMBER, "123", 123.0),
                token(TokenType.EOF, "", null));
        test("Leading decimal point", ".123",
                token(TokenType.NUMBER, "123", 123.0),
                token(TokenType.EOF, "", null));
        test("Multiple decimal points", "123.45.67",
                token(TokenType.NUMBER, "123.45", 123.45),
                token(TokenType.NUMBER, "67", 67.0),
                token(TokenType.EOF, "", null));
        test("Invalid characters", "123,45",
                token(TokenType.NUMBER, "123", 123.0),
                token(TokenType.NUMBER, "45", 45.0),
                token(TokenType.EOF, "", null));

        System.out.println("Results: " + passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void test(String name, String source, ExpectedToken... expected) {
        List<Token> actual = new Scanner(source).scanTokens();
        if (actual.size() != expected.length) {
            fail(name, "expected " + expected.length + " tokens, got " + actual.size());
            return;
        }

        for (int i = 0; i < expected.length; i++) {
            Token actualToken = actual.get(i);
            ExpectedToken expectedToken = expected[i];
            if (actualToken.type != expectedToken.type
                    || !actualToken.lexeme.equals(expectedToken.lexeme)
                    || !Objects.equals(actualToken.literal, expectedToken.literal)) {
                fail(name, "token " + i + " expected " + expectedToken
                        + ", got " + actualToken);
                return;
            }
        }

        passed++;
        System.out.println("PASS - " + name);
    }

    private static void fail(String name, String detail) {
        failed++;
        System.out.println("FAIL - " + name + ": " + detail);
    }

    private static ExpectedToken token(TokenType type, String lexeme, Object literal) {
        return new ExpectedToken(type, lexeme, literal);
    }

    private static final class ExpectedToken {
        private final TokenType type;
        private final String lexeme;
        private final Object literal;

        private ExpectedToken(TokenType type, String lexeme, Object literal) {
            this.type = type;
            this.lexeme = lexeme;
            this.literal = literal;
        }

        @Override
        public String toString() {
            return type + " " + lexeme + " " + literal;
        }
    }
}
