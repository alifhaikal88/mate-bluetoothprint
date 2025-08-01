/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.l;

public final class d
extends Enum<d> {
    public static final /* enum */ d a;
    public static final /* enum */ d b;
    public static final /* enum */ d c;
    public static final /* enum */ d d;
    public static final /* enum */ d e;
    public static final /* enum */ d f;
    private static final /* synthetic */ d[] h;
    private String g;

    static {
        d d2;
        d d3;
        d d4;
        d d5;
        d d6;
        d d7;
        a = d4 = new d("2g");
        b = d2 = new d("3g");
        c = d6 = new d("4g");
        d = d5 = new d("5g");
        e = d7 = new d("wifi");
        f = d3 = new d("mobile");
        h = new d[]{d4, d2, d6, d5, d7, d3};
    }

    private d(String string2) {
        this.g = string2;
    }

    public static d valueOf(String string) {
        return (d)Enum.valueOf(d.class, (String)string);
    }

    public static d[] values() {
        return (d[])h.clone();
    }

    public String toString() {
        return this.g;
    }
}

