/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.g.c;

public final class b
extends Enum<b> {
    public static final /* enum */ b a;
    public static final /* enum */ b b;
    public static final /* enum */ b c;
    public static final /* enum */ b d;
    private static final /* synthetic */ b[] e;

    static {
        b b2;
        b b3;
        b b4;
        b b5;
        a = b2 = new b();
        b = b3 = new b();
        c = b5 = new b();
        d = b4 = new b();
        e = new b[]{b2, b3, b5, b4};
    }

    public static b valueOf(String string) {
        return (b)Enum.valueOf(b.class, (String)string);
    }

    public static b[] values() {
        return (b[])e.clone();
    }
}

