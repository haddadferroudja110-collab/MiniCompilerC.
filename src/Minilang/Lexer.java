/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minilang;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author MON DELL
 */
public class Lexer {
   private final String input;
    private int pos = 0;
    private int line = 1;
    private int column = 1;

    public Lexer(String input) {
        this.input = input;
    }

    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();
        while (pos < input.length()) {
            char current = input.charAt(pos);

            if (Character.isWhitespace(current)) {
                if (current == '\n') { line++; column = 1; }
                else { column++; }
                pos++;
            } else if (Character.isDigit(current)) {
                StringBuilder number = new StringBuilder();
                while (pos < input.length() && Character.isDigit(input.charAt(pos))) {
                    number.append(input.charAt(pos));
                    pos++; column++;
                }
                tokens.add(new Token(Token.Type.NUMBER, number.toString(), line, column));
            } else if (Character.isLetter(current)) {
                StringBuilder id = new StringBuilder();
                while (pos < input.length() && Character.isLetterOrDigit(input.charAt(pos))) {
                    id.append(input.charAt(pos));
                    pos++; column++;
                }
                tokens.add(new Token(Token.Type.IDENTIFIER, id.toString(), line, column));
            } else {
                switch (current) {
                    case '+': tokens.add(new Token(Token.Type.PLUS, "+", line, column)); break;
                    case '-': tokens.add(new Token(Token.Type.MINUS, "-", line, column)); break;
                    case '*': tokens.add(new Token(Token.Type.MUL, "*", line, column)); break;
                    case '/': tokens.add(new Token(Token.Type.DIV, "/", line, column)); break;
                    case '=': tokens.add(new Token(Token.Type.ASSIGN, "=", line, column)); break;
                    case ';': tokens.add(new Token(Token.Type.SEMICOLON, ";", line, column)); break;
                    case '(': tokens.add(new Token(Token.Type.LPAREN, "(", line, column)); break;
                    case ')': tokens.add(new Token(Token.Type.RPAREN, ")", line, column)); break;
                    case '?': tokens.add(new Token(Token.Type.QUESTION, "?", line, column)); break;
                    case ':': tokens.add(new Token(Token.Type.COLON, ":", line, column)); break;
                    default: break; // Ignorer les caractères inconnus
                }
                pos++; column++;
            }
        }
        tokens.add(new Token(Token.Type.EOF, "", line, column));
        return tokens;
    }
}
