/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.g.a;

public final class a
extends Enum<a> {
    public static final /* enum */ a a;
    public static final /* enum */ a b;
    public static final /* enum */ a c;
    public static final /* enum */ a d;
    public static final /* enum */ a e;
    public static final /* enum */ a f;
    public static final /* enum */ a g;
    private static final /* synthetic */ a[] i;
    private final int h;

    static {
        a a2;
        a a3;
        a a4;
        a a5;
        a a6;
        a a7;
        a a8;
        a = a5 = new a(100);
        b = a8 = new a(101);
        c = a3 = new a(301);
        d = a6 = new a(303);
        e = a7 = new a(400);
        f = a4 = new a(600);
        g = a2 = new a(900);
        i = new a[]{a5, a8, a3, a6, a7, a4, a2};
    }

    private a(int n3) {
        this.h = n3;
    }

    public static a valueOf(String string) {
        return (a)Enum.valueOf(a.class, (String)string);
    }

    public static a[] values() {
        return (a[])i.clone();
    }

    public String a() {
        return String.valueOf((int)this.h);
    }
}

