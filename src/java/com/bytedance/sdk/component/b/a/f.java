/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.b.a;

public final class f {
    private final String[] a;

    public f(String[] arrstring) {
        this.a = arrstring;
    }

    public int a() {
        return this.a.length / 2;
    }

    public String a(int n2) {
        return this.a[n2 * 2];
    }

    public String b(int n2) {
        return this.a[1 + n2 * 2];
    }
}

