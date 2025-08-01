/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Double
 *  java.lang.String
 */
package net.objecthunter.exp4j.tokenizer;

import net.objecthunter.exp4j.tokenizer.Token;

public final class NumberToken
extends Token {
    private final double value;

    public NumberToken(double d2) {
        super(1);
        this.value = d2;
    }

    NumberToken(char[] arrc, int n, int n2) {
        this(Double.parseDouble((String)String.valueOf((char[])arrc, (int)n, (int)n2)));
    }

    public double getValue() {
        return this.value;
    }
}

