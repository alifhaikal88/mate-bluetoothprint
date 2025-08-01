/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Character
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package net.objecthunter.exp4j.function;

public abstract class Function {
    protected final String name;
    protected final int numArguments;

    public Function(String string2) {
        this(string2, 1);
    }

    public Function(String string2, int n) {
        if (n >= 0) {
            if (Function.isValidFunctionName(string2)) {
                this.name = string2;
                this.numArguments = n;
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("The function name '");
            stringBuilder.append(string2);
            stringBuilder.append("' is invalid");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The number of function arguments can not be less than 0 for '");
        stringBuilder.append(string2);
        stringBuilder.append("'");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public static char[] getAllowedFunctionCharacters() {
        char[] arrc = new char[53];
        int n = 0;
        for (int i = 65; i < 91; ++i) {
            int n2 = n + 1;
            arrc[n] = (char)i;
            n = n2;
        }
        for (int i = 97; i < 123; ++i) {
            int n3 = n + 1;
            arrc[n] = (char)i;
            n = n3;
        }
        arrc[n] = 95;
        return arrc;
    }

    public static boolean isValidFunctionName(String string2) {
        if (string2 == null) {
            return false;
        }
        int n = string2.length();
        if (n == 0) {
            return false;
        }
        for (int i = 0; i < n; ++i) {
            char c2 = string2.charAt(i);
            if (Character.isLetter((char)c2) || c2 == '_' || Character.isDigit((char)c2) && i > 0) continue;
            return false;
        }
        return true;
    }

    public /* varargs */ abstract double apply(double ... var1);

    public String getName() {
        return this.name;
    }

    public int getNumArguments() {
        return this.numArguments;
    }
}

