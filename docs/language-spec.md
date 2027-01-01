# Anti-Human Language Specification

**Version:** 0.1-draft  
**Status:** Design Phase  
**Implementation Language:** Java  
**Execution Model:** Tree-walk Interpreter

---

## 1. Introduction

Anti-Human is an experimental programming language designed to make programming unnecessarily difficult.

It combines multilingual keywords, unusual operators, inconsistent type conversion rules, and deliberately inconvenient syntax.

Despite its design philosophy, Anti-Human must remain deterministic and executable.

### Core Principles

1. Inconvenience is intentional.
2. Predictability is mandatory.
3. Unicode is encouraged.
4. Syntax consistency is not a priority.
5. Every language feature must have a formally defined behavior.

## 2. Language Characteristics

| Property | Specification |
|---|---|
| Execution | Interpreted |
| Typing | Dynamically typed |
| Paradigm | Imperative |
| Scope | Lexical scope |
| Case sensitivity | Case-sensitive |
| Character encoding | UTF-8 |
| Identifier support | Unicode |
| Statement terminator | `;` |

## 3. Lexical Structure

### 3.1 Identifiers

Identifiers may contain Unicode letters, digits, and underscores.

Examples:

```text
variable
变量
변수
my_variable
变量123
```

Identifiers are case-sensitive.

### 3.2 Comments

The proposed single-line comment marker is:

```text
※ This is a comment.
```

Comments extend to the end of the line.

### 3.3 Keywords

The language intentionally uses multiple languages.

| Keyword | Meaning |
|---|---|
| `let` | Variable declaration |
| `if` | Conditional statement |
| `else` | Alternative branch |
| `while` | Loop |
| `TRUE` | Boolean true |
| `FALSE` | Boolean false |
| `null` | Null value |
| `输出` | Output |
| `그리고` | Logical AND |
| `또는` | Logical OR |

Reserved keywords cannot be used as identifiers.

Keyword Capitalization Rule
- Keywords must contain at least one uppercase and one lowercase letter.
- All-lowercase, all-uppercase, and PascalCase forms are invalid.
- Identifiers remain case-sensitive.

### 3.4 Keyword Aliases

Anti-Human supports multiple aliases for the same language keyword.

Different aliases represent identical semantics and are mapped to the same internal token type.

For example:

| Alias | Token Type |
|---|---|
| `输出` | OUTPUT |
| `🖨️` | OUTPUT |
| `그리고` | AND |
| `AND` | AND |
| `또는` | OR |
| `OR` | OR |

All aliases are case-sensitive.

Aliases are recognized by the lexer and normalized into their corresponding token types before parsing.

The parser and interpreter operate on token types rather than individual keyword spellings.

Reserved aliases cannot be used as identifiers.

## 4. Data Types

Initial built-in types:

- NUMBER
- STRING
- BOOLEAN
- NULL

Anti-Human uses dynamic typing.

Variables can hold values of different types during execution.

## 5. Operators

### 5.1 Arithmetic

| Operator | Meaning | Rule |
|---|---|---|
| `+` | Addition | Numbers only |
| `-` | Subtraction | Numbers only |
| `*` | Multiplication | Allows numeric string conversion |
| `/` | Division | Numbers only |
| `%` | Modulo | Numbers only |

### 5.2 String Concatenation

The keyword `加` is used for string concatenation.

```text
"Hello" 加 "World"
```

Result:

```text
HelloWorld
```

The `+` operator does not concatenate strings.

### 5.3 Logical Operators

| Operator | Meaning |
|---|---|
| `그리고` | AND |
| `또는` | OR |

Both operators require BOOLEAN operands.

### 5.4 Comparison Operators

| Operator | Meaning |
|---|---|
| `==` | Equal |
| `≠` | Not equal |
| `>` | Greater than |
| `<` | Less than |
| `≥` | Greater than or equal |
| `≤` | Less than or equal |

## 6. Type Conversion

Type conversion rules are deliberately inconsistent.

Initial proposed rules:

- `+` rejects STRING operands.
- `加` accepts STRING operands only.
- `*` converts numeric STRING operands into NUMBER.
- Other arithmetic operators reject STRING operands.
- Logical operators reject non-BOOLEAN operands.

Numeric string conversion must follow a precisely defined numeric format.

Failed conversions produce runtime errors.

## 7. Syntax

### 7.1 Variable Declaration

```text
let x := 10;
let name := "Anti-Human";
let enabled := TRUE;
```

### 7.2 Assignment

```text
x = 20;
```

### 7.3 Output

```text
输出("Hello World");
```

### 7.4 Conditional Statements

```text
if (x ≥ 10 그리고 enabled == TRUE) {
    输出("Condition satisfied");
} else {
    输出("Condition failed");
}
```

### 7.5 Loops

```text
let counter := 0;

while (counter < 5) {
    输出(counter);
    counter = counter + 1;
}
```

## 8. Operator Precedence

Proposed precedence, from highest to lowest:

1. Multiplication, division, modulo
2. Addition, subtraction, string concatenation
3. Comparison
4. Equality
5. Logical AND
6. Logical OR

Operators at the same precedence level are left-associative.

Parentheses can override precedence.

## 9. Error Handling

Errors must be deterministic.

The interpreter should report:

- Error category
- Source line
- Source column
- Relevant operation or expression

The language does not need to provide helpful suggestions.

However, error reporting must remain technically accurate.

## 10. Implementation Roadmap

### Phase 1 — Language Design
- [ ] Finalize lexical rules
- [ ] Finalize keywords
- [ ] Finalize operators
- [ ] Finalize type conversion
- [ ] Define grammar

### Phase 2 — Lexer
- [ ] Token types
- [ ] Scanner
- [ ] Unicode identifiers
- [ ] String literals
- [ ] Comments
- [ ] Lexical errors

### Phase 3 — Parser
- [ ] Expression parsing
- [ ] Statement parsing
- [ ] AST representation
- [ ] Syntax errors

### Phase 4 — Interpreter
- [ ] Runtime values
- [ ] Environment
- [ ] Arithmetic evaluation
- [ ] Variables
- [ ] Control flow
- [ ] Built-in functions

### Phase 5 — Language Completion
- [ ] Function definitions
- [ ] Function calls
- [ ] Standard library
- [ ] Runtime error handling
- [ ] Documentation
- [ ] Example programs

---

**End of Specification Draft**