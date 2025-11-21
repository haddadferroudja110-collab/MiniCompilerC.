/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minilang;

/**
 *
 * @author MON DELL
 */
public class Token {
  public enum Type {
        IDENTIFIER, NUMBER,
        PLUS, MINUS, MUL, DIV, ASSIGN,
        SEMICOLON, LPAREN, RPAREN,
        QUESTION, COLON, EOF
    }

    public Type type;
    public String value;
    public int line;
    public int column;

    public Token(Type type, String value, int line, int column) {
        this.type = type;
        this.value = value;
        this.line = line;
        this.column = column;
    }

    @Override
    public String toString() {
        return "Token{" +
                "type=" + type +
                ", value='" + value + '\'' +
                ", line=" + line +
                ", column=" + column +
                '}';
    }
}