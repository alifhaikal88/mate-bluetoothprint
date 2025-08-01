/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.mbridge.msdk.dycreator.b;

import com.mbridge.msdk.dycreator.b.b;

public final class a {
    private int a;
    private String b;

    public a(int n2, String string) {
        this.a = n2;
        this.b = string;
    }

    public a(b b2) {
        if (b2 != null) {
            this.a = b2.a();
            this.b = b2.b();
        }
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DyError{errorCode=");
        stringBuilder.append(this.a);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

