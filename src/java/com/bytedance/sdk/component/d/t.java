/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.d;

public final class t
extends Enum<t> {
    public static final /* enum */ t a;
    public static final /* enum */ t b;
    private static final /* synthetic */ t[] c;

    static {
        t t2;
        t t3;
        a = t3 = new t();
        b = t2 = new t();
        c = new t[]{t3, t2};
    }

    public static t valueOf(String string) {
        return (t)Enum.valueOf(t.class, (String)string);
    }

    public static t[] values() {
        return (t[])c.clone();
    }
}

