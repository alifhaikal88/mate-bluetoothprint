/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 */
package net.objecthunter.exp4j.tokenizer;

import net.objecthunter.exp4j.tokenizer.Token;

public class VariableToken
extends Token {
    private final String name;

    public VariableToken(String string2) {
        super(6);
        this.name = string2;
    }

    public String getName() {
        return this.name;
    }
}

