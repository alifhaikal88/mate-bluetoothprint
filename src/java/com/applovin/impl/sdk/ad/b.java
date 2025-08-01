/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.sdk.ad;

public final class b
extends Enum<b> {
    public static final /* enum */ b a;
    public static final /* enum */ b b;
    public static final /* enum */ b c;
    public static final /* enum */ b d;
    public static final /* enum */ b e;
    public static final /* enum */ b f;
    private static final /* synthetic */ b[] h;
    private final int g;

    static {
        b b2;
        b b3;
        b b4;
        b b5;
        b b6;
        b b7;
        a = b7 = new b(0);
        b = b4 = new b(1);
        c = b3 = new b(2);
        d = b2 = new b(3);
        e = b6 = new b(4);
        f = b5 = new b(5);
        h = new b[]{b7, b4, b3, b2, b6, b5};
    }

    private b(int n3) {
        this.g = n3;
    }

    public static b a(int n2) {
        if (n2 == 1) {
            return b;
        }
        if (n2 == 2) {
            return c;
        }
        if (n2 == 3) {
            return d;
        }
        if (n2 == 4) {
            return e;
        }
        if (n2 == 5) {
            return f;
        }
        return a;
    }

    public static b valueOf(String string2) {
        return (b)Enum.valueOf(b.class, (String)string2);
    }

    public static b[] values() {
        return (b[])h.clone();
    }

    public int a() {
        return this.g;
    }
}

