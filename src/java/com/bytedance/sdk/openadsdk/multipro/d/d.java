/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.multipro.d;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.b;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.multipro.d.a;
import com.bytedance.sdk.openadsdk.multipro.d.b;

public class d {
    public static int a(String string, String string2, int n2) {
        if (d.a()) {
            return n2;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return a.a(d.b(string), string2, n2);
        }
        return a.a(o.a(), d.b(string), string2, n2);
    }

    public static long a(String string, String string2, long l2) {
        if (d.a()) {
            return l2;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return a.a(d.b(string), string2, l2);
        }
        return a.a(o.a(), d.b(string), string2, l2);
    }

    public static void a(String string) {
        if (d.a()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            a.a(d.b(string));
            return;
        }
        b.b(o.a(), d.b(string));
    }

    public static void a(String string, String string2) {
        if (d.a()) {
            return;
        }
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                a.b(d.b(string), string2);
                return;
            }
            b.b(o.a(), d.b(string), string2);
        }
        catch (Throwable throwable) {}
    }

    public static void a(String string, String string2, Boolean bl) {
        if (d.a()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            a.a(d.b(string), string2, bl);
            return;
        }
        d.a(d.b(string), string2, bl);
    }

    public static void a(String string, String string2, Integer n2) {
        if (d.a()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            a.a(d.b(string), string2, n2);
            return;
        }
        d.a(d.b(string), string2, n2);
    }

    public static void a(String string, String string2, Long l2) {
        if (d.a()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            a.a(d.b(string), string2, l2);
            return;
        }
        d.a(d.b(string), string2, l2);
    }

    private static <T> void a(String string, String string2, T t2) {
        String string3 = a.a(string, string2);
        if (Build.VERSION.SDK_INT >= 19 && h.e(string3)) {
            b.c c2 = com.bytedance.sdk.component.b.a(o.a(), d.b(string3)).b();
            b.a(c2, string2, t2);
            c2.apply();
            return;
        }
        SharedPreferences sharedPreferences = b.a(o.a(), d.b(string3));
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editor = sharedPreferences.edit();
        b.a(editor, string2, t2);
        editor.apply();
    }

    public static void a(String string, String string2, String string3) {
        if (d.a()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            a.a(d.b(string), string2, string3);
            return;
        }
        d.a(d.b(string), string2, string3);
    }

    private static boolean a() {
        return o.a() == null;
    }

    public static boolean a(String string, String string2, boolean bl) {
        if (d.a()) {
            return bl;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return a.a(d.b(string), string2, bl);
        }
        return a.a(o.a(), d.b(string), string2, bl);
    }

    private static String b(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            string = "tt_sp";
        }
        return string;
    }

    public static String b(String string, String string2, String string3) {
        if (d.a()) {
            return string3;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return a.b(d.b(string), string2, string3);
        }
        return a.a(o.a(), d.b(string), string2, string3);
    }
}

