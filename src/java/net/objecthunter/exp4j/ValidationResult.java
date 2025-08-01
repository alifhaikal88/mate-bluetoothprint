/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package net.objecthunter.exp4j;

import java.util.List;

public class ValidationResult {
    public static final ValidationResult SUCCESS = new ValidationResult(true, null);
    private final List<String> errors;
    private final boolean valid;

    public ValidationResult(boolean bl, List<String> list) {
        this.valid = bl;
        this.errors = list;
    }

    public List<String> getErrors() {
        return this.errors;
    }

    public boolean isValid() {
        return this.valid;
    }
}

