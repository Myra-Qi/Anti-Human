package antihuman;

import java.util.ArrayList;
import java.util.List;

public class Scanner {
   private final String source;
    private final List<Token> tokens = new ArrayList<>();

    private int start = 0;
    private int current = 0;
    private int line = 1;

    Scanner(String source) {
        this.source = source;
    }

List<Token> scanTokens() {
        while (!isAtEnd()) {
            start = current;
            scanToken();
        }

        tokens.add(new Token(TokenType.EOF, "", null, line));

        return tokens;
    }

    private boolean isAtEnd() {
        return current >= source.length();
    }


    private char advance() {
    return source.charAt(current++);
}


    private char peek() {
    if (isAtEnd()) return '\0';
    return source.charAt(current);
}

   
    private char peekNext() {
    if (current + 1 >= source.length()) return '\0';
    return source.charAt(current + 1);
}


    private boolean match(char expected) {
    if (isAtEnd()) return false;
    if (source.charAt(current) != expected) return false;

    current++;
    return true;
}



    private void scanToken() {
        // TODO: Recognize individual characters and create tokens.
    }
}

    private void addToken(TokenType type) {
    String text = source.substring(start, current);
    tokens.add(new Token(type, text, null, line));
}
