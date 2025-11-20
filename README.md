# Logic Gate Circuit Simulator

A Java project demonstrating digital logic circuit simulation with a custom DSL built using ANTLR.

## Features

- **Circuit Components**: Implementation of AND, OR, NOT gates and switches
- **Custom DSL**: Define circuits using a custom boolean equation language
- **ANTLR Parser**: Lexer and parser for the circuit definition language
- **Evaluation System**: Execute circuits with different input values
- **GUI Testeur**: Interactive testing interface for circuits

## Project Structure

### EqBool2/
Main project with complete implementation:
- **circuits/**: Core gate implementations (And, Or, Not, Porte, etc.)
- **ihm/**: GUI testing interface (Testeur)
- **test/**: Test cases and circuit evaluation
- **\*.g4**: ANTLR grammar files for the DSL

### ArithExprAST/
Example showing AST (Abstract Syntax Tree) construction with ANTLR:
- Demonstrates parsing arithmetic expressions
- Shows how to build and traverse abstract syntax trees

## Language Syntax

Define circuits with the custom DSL:

```
myCircuit eq_circuit(a, b) returns(out)
  out = a & b | !a;
end

descr(myCircuit);
eval(myCircuit, true, false);
```

## Components

- **Porte**: Base class for logic gates
- **Composant**: Component interface
- **Circuit/EquationCircuit**: Circuit representation and evaluation
- **Sonde**: Measurement probe for circuit outputs
- **Interrupteur**: Switch component (constant true/false)

## ANTLR Grammar

The project includes two grammar files:
- **EqBoolLexer.g4**: Tokenization of the circuit language
- **EqBoolParser.g4**: Parsing rules with embedded Java actions for circuit building

The parser directly constructs circuit objects during parsing through ANTLR action code.

## Building

Standard Java compilation. ANTLR lexer/parser classes are pre-generated.

## Usage

```java
// Create circuits programmatically or via the DSL
// Test with the Testeur GUI or through test classes
TestCircuits.main(args);
```
