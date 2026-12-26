# Anti-Human

*A programming language designed to make its developer suffer.*

Anti-Human is an experimental programming language and interpreter written in Java.

It is, first and foremost, a project made for fun. Its design philosophy is simple: whenever there is an opportunity to make a language feature confusing, unintuitive, or unnecessarily inconvenient, take it.

The result is an intentionally questionable programming language that explores just how unconventional language design can get.

## Language Design

Anti-Human is designed around a few unusual ideas:

- **Multilingual syntax:** Keywords and aliases can come from different languages.
- **Unicode identifiers:** Identifiers are intended to support Unicode characters.
- **Unconventional operators:** Some operations deliberately have unexpected semantics.
- **Inconsistent type conversion:** Predictability is required, but consistency is apparently optional.

The language specification is still evolving. These ideas describe the intended language design, not necessarily the current implementation.

See [`docs/language-spec.md`](docs/language-spec.md) for the draft specification.

## Example Syntax

The following example illustrates the proposed syntax:

```text
let name := "Anti-Human";
let counter := 0;

if (counter < 5 그리고 TRUE) {
    输出("Hello, " 加 name);
}
```

This example demonstrates the intended syntax and is not necessarily executable in the current implementation.

## Implementation

Anti-Human is being developed as a **tree-walk interpreter**, with each stage of the language implementation built incrementally.

The implementation is written in Java. The goal is to build the language infrastructure from scratch and explore the internals of programming language implementation.

### Development Progress

- [x] Basic project structure
- [x] Initial scanner implementation
- [ ] AST representation
- [ ] Parser
- [ ] Interpreter
- [ ] Runtime and environment
- [ ] Error handling

This project is a work in progress. Both the language design and its implementation may change as development continues.

## Project Structure

```text
Anti-Human/
├── src/
│   └── antihuman/       # Java source code
├── docs/
│   └── language-spec.md # Language specification draft
└── README.md
```

## Motivation

Why build another programming language?

Partly to understand how programming languages work internally. Partly because designing an intentionally inconvenient language sounded amusing.

The actual goal is to learn by implementing:

- Lexical analysis and tokenization
- Parsing and AST construction
- Expression evaluation
- Variable environments and scope
- Runtime behavior and error handling

## Project Status

Anti-Human is an ongoing personal experiment. It is not intended for production use.

The implementation is incomplete, and some features described in the language specification have not been implemented yet.

Contributions, discussions, questions, and technical feedback are welcome.

