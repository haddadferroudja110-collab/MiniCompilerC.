/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minilang.AST;

/**
 *
 * @author MON DELL
 */
public class BinaryExpr  extends Expr {
     public final Expr left;
    public final String op;
    public final Expr right;

    public BinaryExpr(Expr left, String op, Expr right) {
        this.left = left;
        this.op = op;
        this.right = right;
        
    }
}
