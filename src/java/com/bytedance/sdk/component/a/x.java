/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.a;

import android.text.TextUtils;

public final class x
extends Enum<x> {
    public static final /* enum */ x a;
    public static final /* enum */ x b;
    public static final /* enum */ x c;
    private static final /* synthetic */ x[] d;

    static {
        x x2;
        x x3;
        x x4;
        a = x3 = new x();
        b = x4 = new x();
        c = x2 = new x();
        d = new x[]{x3, x4, x2};
    }

    static x a(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return a;
        }
        String string3 = string2.toLowerCase();
        if (TextUtils.equals((CharSequence)"protected", (CharSequence)string3)) {
            return b;
        }
        if (TextUtils.equals((CharSequence)"private", (CharSequence)string3)) {
            return c;
        }
        return a;
    }

    public static x valueOf(String string2) {
        return (x)Enum.valueOf(x.class, (String)string2);
    }

    public static x[] values() {
        return (x[])d.clone();
    }

    public String toString() {
        if (this == c) {
            return "private";
        }
        if (this == b) {
            return "protected";
        }
        return "public";
    }
}

