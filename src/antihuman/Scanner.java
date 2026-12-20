 package antihuman;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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


    private int advance(){
        int c = source.codePointAt(current);
        current += Character.charCount(c);
        return c;
}


    private int peek() {
    if (isAtEnd()) return '\0';
    return source.codePointAt(current);
}

   
    private int peekNext() {
    int next = current + Character.charCount(peek());

    if (next >= source.length()) return '\0';

    return source.codePointAt(next);
}


    private boolean match(char expected) {
    if (isAtEnd()) return false;
    if (source.charAt(current) != expected) return false;

    current++;
    return true;
}

    private void addToken(TokenType type) {
    String text = source.substring(start, current);
    tokens.add(new Token(type, text, null, line));
}

    private void addToken(TokenType type, Object literal) {
    String text = source.substring(start, current);
    tokens.add(new Token(type, text, literal, line));
}

    private void scanToken() {
    if (source.startsWith("🖨️", current)) {
        current += "🖨️".length();
        addToken(TokenType.OUTPUT);
        return;
    }

    int c = advance();

    switch (c) {
        case '(':
            addToken(TokenType.LEFT_PAREN);
            break;
        case ')':
            addToken(TokenType.RIGHT_PAREN);
            break;
        case '{':
            addToken(TokenType.LEFT_BRACE);
            break;
        case '}':
            addToken(TokenType.RIGHT_BRACE);
            break;
        case ';':
            addToken(TokenType.SEMICOLON);
            break;
        case '+':
            addToken(TokenType.PLUS);
            break;
        case '-':
            addToken(TokenType.MINUS);
            break;
        case '*':
            addToken(TokenType.STAR);
            break;
        case '/':
            addToken(TokenType.SLASH);
            break;
        case '%':
            addToken(TokenType.PERCENT);
            break;
        case ' ':
        case '\r':
        case '\t':
            break;
        case '\n':
            line++;
            break;
            case '"':
        string();
        break;
            
    default:
    if (isDigit(c)) {
        number();
    } else if (isAlpha(c)) {
        identifier();
    } else {
        System.out.println("Unexpected character: " + c);
    }
    break;}
}

    private boolean isDigit(int c) {
    return c >= '0' && c <= '9';
}

private void number() {
    while (isDigit(peek())) {
        advance();
    }

    if (peek() == '.' && isDigit(peekNext())) {
    advance();

    while (isDigit(peek())) {
        advance();
    }
}
    addToken(TokenType.NUMBER, Double.parseDouble(
    source.substring(start, current)
));
}


private void string() {
    while (peek() != '"' && !isAtEnd()) {
        if (peek() == '\n') {
            line++;
        }
        advance();
    }

    if (isAtEnd()) {
        System.out.println("Unterminated string.");
        return;
    }

    advance();

    String value = source.substring(start + 1, current - 1);
    addToken(TokenType.STRING, value);
}


private boolean isAlpha(int c) {
    return Character.isUnicodeIdentifierStart(c);
}

private void identifier() {
    while (!isAtEnd()){
        int c = peekCodePoint();

        if(!Character.isUnicodeIdentifierPart(c)){
            break;
        }
        advance();
    }

String text = source.substring(start,current);
TokenType type = keywords.get(text);{

if (type == null) {
        type = TokenType.IDENTIFIER;
    }

    addToken(type);}
}

private static final Map<String, TokenType> keywords = Map.of(
    "let", TokenType.LET,
    "if", TokenType.IF,
    "else", TokenType.ELSE,
    "while", TokenType.WHILE,
    "TRUE", TokenType.TRUE,
    "FALSE", TokenType.FALSE,
    "null", TokenType.NULL,
    "🖨️", TokenType.OUTPUT,
    "그리고", TokenType.AND,
    "또는", TokenType.OR
);

private int peekCodePoint() {
    return source.codePointAt(current);
}
};