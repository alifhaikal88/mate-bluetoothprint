/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.ArithmeticException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  net.objecthunter.exp4j.function.Function
 */
package net.objecthunter.exp4j.function;

import net.objecthunter.exp4j.function.Function;

public class Functions {
    private static final int INDEX_ABS = 6;
    private static final int INDEX_ACOS = 7;
    private static final int INDEX_ASIN = 8;
    private static final int INDEX_ATAN = 9;
    private static final int INDEX_CBRT = 10;
    private static final int INDEX_CEIL = 11;
    private static final int INDEX_COS = 1;
    private static final int INDEX_COSH = 16;
    private static final int INDEX_COT = 3;
    private static final int INDEX_EXP = 18;
    private static final int INDEX_EXPM1 = 19;
    private static final int INDEX_FLOOR = 12;
    private static final int INDEX_LOG = 4;
    private static final int INDEX_LOG10 = 20;
    private static final int INDEX_LOG1P = 5;
    private static final int INDEX_LOG2 = 21;
    private static final int INDEX_POW = 17;
    private static final int INDEX_SGN = 22;
    private static final int INDEX_SIN = 0;
    private static final int INDEX_SINH = 13;
    private static final int INDEX_SQRT = 14;
    private static final int INDEX_TAN = 2;
    private static final int INDEX_TANH = 15;
    private static final Function[] builtinFunctions;

    static {
        Function[] arrfunction = new Function[23];
        builtinFunctions = arrfunction;
        arrfunction[0] = new Function("sin"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.sin((double)arrd[0]);
            }
        };
        arrfunction[1] = new Function("cos"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.cos((double)arrd[0]);
            }
        };
        arrfunction[2] = new Function("tan"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.tan((double)arrd[0]);
            }
        };
        arrfunction[3] = new Function("cot"){

            public /* varargs */ double apply(double ... arrd) {
                if (Math.tan((double)arrd[0]) != 0.0) {
                    return 1.0 / Math.tan((double)arrd[0]);
                }
                throw new ArithmeticException("Division by zero in cotangent!");
            }
        };
        arrfunction[4] = new Function("log"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.log((double)arrd[0]);
            }
        };
        arrfunction[21] = new Function("log2"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.log((double)arrd[0]) / Math.log((double)2.0);
            }
        };
        arrfunction[20] = new Function("log10"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.log10((double)arrd[0]);
            }
        };
        arrfunction[5] = new Function("log1p"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.log1p((double)arrd[0]);
            }
        };
        arrfunction[6] = new Function("abs"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.abs((double)arrd[0]);
            }
        };
        arrfunction[7] = new Function("acos"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.acos((double)arrd[0]);
            }
        };
        arrfunction[8] = new Function("asin"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.asin((double)arrd[0]);
            }
        };
        arrfunction[9] = new Function("atan"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.atan((double)arrd[0]);
            }
        };
        arrfunction[10] = new Function("cbrt"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.cbrt((double)arrd[0]);
            }
        };
        arrfunction[12] = new Function("floor"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.floor((double)arrd[0]);
            }
        };
        arrfunction[13] = new Function("sinh"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.sinh((double)arrd[0]);
            }
        };
        arrfunction[14] = new Function("sqrt"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.sqrt((double)arrd[0]);
            }
        };
        arrfunction[15] = new Function("tanh"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.tanh((double)arrd[0]);
            }
        };
        arrfunction[16] = new Function("cosh"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.cosh((double)arrd[0]);
            }
        };
        arrfunction[11] = new Function("ceil"){

            public /* varargs */ double apply(double ... arrd) {
                return Math.ceil((double)arrd[0]);
            }
        };
        arrfunction[17] = new Function("pow", 2){

            public /* varargs */ double apply(double ... arrd) {
                return Math.pow((double)arrd[0], (double)arrd[1]);
            }
        };
        arrfunction[18] = new Function("exp", 1){

            public /* varargs */ double apply(double ... arrd) {
                return Math.exp((double)arrd[0]);
            }
        };
        arrfunction[19] = new Function("expm1", 1){

            public /* varargs */ double apply(double ... arrd) {
                return Math.expm1((double)arrd[0]);
            }
        };
        arrfunction[22] = new Function("signum", 1){

            public /* varargs */ double apply(double ... arrd) {
                if (arrd[0] > 0.0) {
                    return 1.0;
                }
                if (arrd[0] < 0.0) {
                    return -1.0;
                }
                return 0.0;
            }
        };
    }

    public static Function getBuiltinFunction(String string) {
        if (string.equals((Object)"sin")) {
            return builtinFunctions[0];
        }
        if (string.equals((Object)"cos")) {
            return builtinFunctions[1];
        }
        if (string.equals((Object)"tan")) {
            return builtinFunctions[2];
        }
        if (string.equals((Object)"cot")) {
            return builtinFunctions[3];
        }
        if (string.equals((Object)"asin")) {
            return builtinFunctions[8];
        }
        if (string.equals((Object)"acos")) {
            return builtinFunctions[7];
        }
        if (string.equals((Object)"atan")) {
            return builtinFunctions[9];
        }
        if (string.equals((Object)"sinh")) {
            return builtinFunctions[13];
        }
        if (string.equals((Object)"cosh")) {
            return builtinFunctions[16];
        }
        if (string.equals((Object)"tanh")) {
            return builtinFunctions[15];
        }
        if (string.equals((Object)"abs")) {
            return builtinFunctions[6];
        }
        if (string.equals((Object)"log")) {
            return builtinFunctions[4];
        }
        if (string.equals((Object)"log10")) {
            return builtinFunctions[20];
        }
        if (string.equals((Object)"log2")) {
            return builtinFunctions[21];
        }
        if (string.equals((Object)"log1p")) {
            return builtinFunctions[5];
        }
        if (string.equals((Object)"ceil")) {
            return builtinFunctions[11];
        }
        if (string.equals((Object)"floor")) {
            return builtinFunctions[12];
        }
        if (string.equals((Object)"sqrt")) {
            return builtinFunctions[14];
        }
        if (string.equals((Object)"cbrt")) {
            return builtinFunctions[10];
        }
        if (string.equals((Object)"pow")) {
            return builtinFunctions[17];
        }
        if (string.equals((Object)"exp")) {
            return builtinFunctions[18];
        }
        if (string.equals((Object)"expm1")) {
            return builtinFunctions[19];
        }
        if (string.equals((Object)"signum")) {
            return builtinFunctions[22];
        }
        return null;
    }

}

