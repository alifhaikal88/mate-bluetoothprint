/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalArgumentException
 *  java.lang.String
 */
package net.objecthunter.exp4j.tokenizer;

import net.objecthunter.exp4j.operator.Operator;
import net.objecthunter.exp4j.tokenizer.Token;

public class OperatorToken
extends Token {
    private final Operator operator;

    public OperatorToken(Operator operator) {
        super(2);
        if (operator != null) {
            this.operator = operator;
            return;
        }
        throw new IllegalArgumentException("Operator is unknown for token.");
    }

    public Operator getOperator() {
        return this.operator;
    }
}

