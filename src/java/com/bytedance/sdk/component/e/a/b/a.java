/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.component.e.a.b;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.a.e;
import com.bytedance.sdk.component.e.a.c.c;
import com.bytedance.sdk.component.e.a.i;

public class a {
    public static long a(int n2, Context context) {
        long l2 = a.b(n2, context);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ad limit by memory:");
        stringBuilder.append(l2);
        c.a(stringBuilder.toString());
        return l2;
    }

    public static boolean a() {
        e e2 = i.e().b();
        return e2 != null && !TextUtils.isEmpty((CharSequence)e2.a());
    }

    private static long b(int n2, Context context) {
        if (context == null) {
            return n2;
        }
        Runtime runtime = Runtime.getRuntime();
        long l2 = runtime.freeMemory() / 0x100000L;
        long l3 = runtime.totalMemory() / 0x100000L;
        long l4 = runtime.maxMemory() / 0x100000L - l3;
        if (l4 <= 0L) {
            if (l2 <= 2L) {
                return 1L;
            }
            if (l2 <= 10L) {
                return Math.min((int)n2, (int)10);
            }
            return Math.min((long)(10L * (l2 / 2L)), (long)n2);
        }
        long l5 = (l2 + l4 - 10L) / 2L;
        if (l5 <= 2L) {
            return 1L;
        }
        if (l5 <= 10L) {
            return Math.min((int)n2, (int)10);
        }
        return Math.min((long)(l5 * 10L), (long)n2);
    }

    public static boolean b() {
        e e2 = i.e().b();
        return e2 != null && !TextUtils.isEmpty((CharSequence)e2.b());
    }

    public static boolean c() {
        e e2 = i.e().b();
        return e2 != null && !TextUtils.isEmpty((CharSequence)e2.d());
    }

    public static boolean d() {
        e e2 = i.e().b();
        return e2 != null && !TextUtils.isEmpty((CharSequence)e2.e());
    }

    public static boolean e() {
        e e2 = i.e().b();
        return e2 != null && !TextUtils.isEmpty((CharSequence)e2.c());
    }

    public static boolean f() {
        e e2 = i.e().b();
        return e2 != null && !TextUtils.isEmpty((CharSequence)e2.f());
    }
}

