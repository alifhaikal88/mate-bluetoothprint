/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.ironsource.sdk.g;

public final class e {
    public String a;
    public int b;

    public e(int n2, String string2) {
        this.b = n2;
        if (string2 == null) {
            string2 = "";
        }
        this.a = string2;
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder("error - code:");
        stringBuilder.append(this.b);
        stringBuilder.append(", message:");
        stringBuilder.append(this.a);
        return stringBuilder.toString();
    }
}

