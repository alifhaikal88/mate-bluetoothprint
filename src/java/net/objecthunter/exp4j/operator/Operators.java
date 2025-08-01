/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.ArithmeticException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package net.objecthunter.exp4j.operator;

import net.objecthunter.exp4j.operator.Operator;

public abstract class Operators {
    private static final int INDEX_ADDITION = 0;
    private static final int INDEX_DIVISION = 3;
    private static final int INDEX_MODULO = 5;
    private static final int INDEX_MUTLIPLICATION = 2;
    private static final int INDEX_POWER = 4;
    private static final int INDEX_SUBTRACTION = 1;
    private static final int INDEX_UNARYMINUS = 6;
    private static final int INDEX_UNARYPLUS = 7;
    private static final Operator[] builtinOperators = new Operator[8];

    static {
        Operators.builtinOperators[0] = new Operator("+", 2, true, 500){

            @Override
            public /* varargs */ double apply(double ... arrd) {
                return arrd[0] + arrd[1];
            }
        };
        Operators.builtinOperators[1] = new Operator("-", 2, true, 500){

            @Override
            public /* varargs */ double apply(double ... arrd) {
                return arrd[0] - arrd[1];
            }
        };
        Operators.builtinOperators[6] = new Operator("-", 1, false, 5000){

            @Override
            public /* varargs */ double apply(double ... arrd) {
                return -arrd[0];
            }
        };
        Operators.builtinOperators[7] = new Operator("+", 1, false, 5000){

            @Override
            public /* varargs */ double apply(double ... arrd) {
                return arrd[0];
            }
        };
        Operators.builtinOperators[2] = new Operator("*", 2, true, 1000){

            @Override
            public /* varargs */ double apply(double ... arrd) {
                return arrd[0] * arrd[1];
            }
        };
        Operators.builtinOperators[3] = new Operator("/", 2, true, 1000){

            @Override
            public /* varargs */ double apply(double ... arrd) {
                if (arrd[1] != 0.0) {
                    return arrd[0] / arrd[1];
                }
                throw new ArithmeticException("Division by zero!");
            }
        };
        Operators.builtinOperators[4] = new Operator("^", 2, false, 10000){

            @Override
            public /* varargs */ double apply(double ... arrd) {
                return Math.pow((double)arrd[0], (double)arrd[1]);
            }
        };
        Operators.builtinOperators[5] = new Operator("%", 2, true, 1000){

            @Override
            public /* varargs */ double apply(double ... arrd) {
                if (arrd[1] != 0.0) {
                    return arrd[0] % arrd[1];
                }
                throw new ArithmeticException("Division by zero!");
            }
        };
    }

    public static Operator getBuiltinOperator(char c2, int n) {
        if (c2 != '%') {
            if (c2 != '-') {
                if (c2 != '/') {
                    if (c2 != '^') {
                        if (c2 != '*') {
                            if (c2 != '+') {
                                return null;
                            }
                            if (n != 1) {
                                return builtinOperators[0];
                            }
                            return builtinOperators[7];
                        }
                        return builtinOperators[2];
                    }
                    return builtinOperators[4];
                }
                return builtinOperators[3];
            }
            if (n != 1) {
                return builtinOperators[1];
            }
            return builtinOperators[6];
        }
        return builtinOperators[5];
    }

}

