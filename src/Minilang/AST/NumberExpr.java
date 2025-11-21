/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minilang.AST;

/**
 *
 * @author MON DELL
 */
public class NumberExpr extends Expr {
    public final String value;

    public NumberExpr(String value) {
        this.value = value;
    }
}
