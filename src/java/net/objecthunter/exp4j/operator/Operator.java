/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package net.objecthunter.exp4j.operator;

public abstract class Operator {
    public static final char[] ALLOWED_OPERATOR_CHARS = new char[]{'+', '-', '*', '/', '%', '^', '!', '#', '\u00a7', '$', '&', ';', ':', '~', '<', '>', '|', '='};
    public static final int PRECEDENCE_ADDITION = 500;
    public static final int PRECEDENCE_DIVISION = 1000;
    public static final int PRECEDENCE_MODULO = 1000;
    public static final int PRECEDENCE_MULTIPLICATION = 1000;
    public static final int PRECEDENCE_POWER = 10000;
    public static final int PRECEDENCE_SUBTRACTION = 500;
    public static final int PRECEDENCE_UNARY_MINUS = 5000;
    public static final int PRECEDENCE_UNARY_PLUS = 5000;
    protected final boolean leftAssociative;
    protected final int numOperands;
    protected final int precedence;
    protected final String symbol;

    public Operator(String string2, int n2, boolean bl, int n3) {
        this.numOperands = n2;
        this.leftAssociative = bl;
        this.symbol = string2;
        this.precedence = n3;
    }

    public static boolean isAllowedOperatorChar(char c) {
        char[] arrc = ALLOWED_OPERATOR_CHARS;
        int n2 = arrc.length;
        for (int i = 0; i < n2; ++i) {
            if (c != arrc[i]) continue;
            return true;
        }
        return false;
    }

    public /* varargs */ abstract double apply(double ... var1);

    public int getNumOperands() {
        return this.numOperands;
    }

    public int getPrecedence() {
        return this.precedence;
    }

    public String getSymbol() {
        return this.symbol;
    }

    public boolean isLeftAssociative() {
        return this.leftAssociative;
    }
}

