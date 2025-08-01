/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalArgumentException
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package net.objecthunter.exp4j.tokenizer;

public class UnknownFunctionOrVariableException
extends IllegalArgumentException {
    private static final long serialVersionUID = 1L;
    private final String expression;
    private final String message;
    private final int position;
    private final String token;

    public UnknownFunctionOrVariableException(String string2, int n, int n2) {
        this.expression = string2;
        this.token = UnknownFunctionOrVariableException.token(string2, n, n2);
        this.position = n;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown function or variable '");
        stringBuilder.append(this.token);
        stringBuilder.append("' at pos ");
        stringBuilder.append(n);
        stringBuilder.append(" in expression '");
        stringBuilder.append(string2);
        stringBuilder.append("'");
        this.message = stringBuilder.toString();
    }

    private static String token(String string2, int n, int n2) {
        int n3;
        int n4 = string2.length();
        if (n4 < (n3 = -1 + (n2 + n))) {
            n3 = n4;
        }
        return string2.substring(n, n3);
    }

    public String getExpression() {
        return this.expression;
    }

    public String getMessage() {
        return this.message;
    }

    public int getPosition() {
        return this.position;
    }

    public String getToken() {
        return this.token;
    }
}

