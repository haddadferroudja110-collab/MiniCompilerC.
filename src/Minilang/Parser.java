/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minilang;

import java.util.List;

/**
 *
 * @author MON DELL
 */
public class Parser {
    private final List<Token> tokens;
    private int pos = 0;

    public Parser(List<Token> tokens) { this.tokens = tokens; }

    private Token currentToken() {
        if (pos < tokens.size()) return tokens.get(pos);
        return new Token(Token.Type.EOF, "", 0,0);
    }

    private void advance() { pos++; }

    private void eat(Token.Type type) {
        if (currentToken().type == type) advance();
        else throw new RuntimeException("Erreur syntaxique à la ligne " + currentToken().line + 
                                        " : attendu " + type + ", trouvé " + currentToken().type);
    }

    // factor -> NUMBER | IDENTIFIER | '(' expr ')'
    private Expr factor() {
        Token token = currentToken();
        if (token.type == Token.Type.NUMBER) { advance(); return new NumberExpr(token.value); }
        else if (token.type == Token.Type.LPAREN) {
            advance();
            Expr node = expr();
            eat(Token.Type.RPAREN);
            return node;
        } else {
            throw new RuntimeException("Factor inattendu : " + token);
        }
    }

    // term -> factor ((*|/) factor)*
    private Expr term() {
        Expr node = factor();
        while (currentToken().type == Token.Type.MUL || currentToken().type == Token.Type.DIV) {
            Token token = currentToken(); advance();
            node = new BinaryExpr(node, token.value, factor());
        }
        return node;
    }

    // expr -> term ((+|-) term)*
    private Expr simpleExpr() {
        Expr node = term();
        while (currentToken().type == Token.Type.PLUS || currentToken().type == Token.Type.MINUS) {
            Token token = currentToken(); advance();
            node = new BinaryExpr(node, token.value, term());
        }
        return node;
    }

    // expr -> simpleExpr ('?' expr ':' expr)?
    public Expr expr() {
        Expr condition = simpleExpr();
        if (currentToken().type == Token.Type.QUESTION) {
            advance(); // consommer '?'
            Expr trueExpr = expr();
            eat(Token.Type.COLON);
            Expr falseExpr = expr();
            return new TernaryExpr(condition, trueExpr, falseExpr);
        }
        return condition;
    }
}
