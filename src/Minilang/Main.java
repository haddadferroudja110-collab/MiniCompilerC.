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
public class Main {
   

    public static void main(String[] args) {
     String code = "123 + 456;";
        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();
        for (Token t : tokens) {
            System.out.println(t);
        }
    }

}
