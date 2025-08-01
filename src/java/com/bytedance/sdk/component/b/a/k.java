/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.b.a;

public final class k
extends Enum<k> {
    public static final /* enum */ k a;
    public static final /* enum */ k b;
    public static final /* enum */ k c;
    public static final /* enum */ k d;
    private static final /* synthetic */ k[] f;
    private final String e;

    static {
        k k2;
        k k3;
        k k4;
        k k5;
        a = k2 = new k("http/1.0");
        b = k3 = new k("http/1.1");
        c = k5 = new k("spdy/3.1");
        d = k4 = new k("h2");
        f = new k[]{k2, k3, k5, k4};
    }

    private k(String string2) {
        this.e = string2;
    }

    public static k valueOf(String string) {
        return (k)Enum.valueOf(k.class, (String)string);
    }

    public static k[] values() {
        return (k[])f.clone();
    }

    public String toString() {
        return this.e;
    }
}

