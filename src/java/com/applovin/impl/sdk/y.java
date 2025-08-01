/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.c.c
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.p
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.applovin.impl.sdk;

import android.util.Log;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.c.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.p;

public class y {
    private static o a;
    private final o b;

    y(o o2) {
        this.b = o2;
        if (!o2.e()) {
            a = o2;
            this.a("SDK Session Begin");
        }
    }

    private void a(String string) {
        p p2 = new p();
        p2.a().a(string).a();
        y.f("AppLovinSdk", p2.toString());
    }

    private void a(String string, String string2, boolean bl) {
        if (!StringUtils.isValidString(string2)) {
            return;
        }
        int n2 = (Integer)this.b.a(b.as);
        if (n2 > 0) {
            int n3 = string2.length();
            int n4 = (-1 + (n3 + n2)) / n2;
            for (int i2 = 0; i2 < n4; ++i2) {
                int n5 = i2 * n2;
                int n6 = Math.min((int)n3, (int)(n5 + n2));
                if (bl) {
                    Log.d((String)string, (String)string2.substring(n5, n6));
                    continue;
                }
                this.b(string, string2.substring(n5, n6));
            }
        }
    }

    public static boolean a() {
        o o2 = a;
        return o2 == null || y.a(o2);
        {
        }
    }

    public static boolean a(o o2) {
        return o2 != null && o2.H().d();
    }

    public static void c(String string, String string2, Throwable throwable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(string);
        stringBuilder.append("] ");
        stringBuilder.append(string2);
        Log.e((String)"AppLovinSdk", (String)stringBuilder.toString(), (Throwable)throwable);
    }

    public static void d(String string, String string2, Throwable throwable) {
        o o2 = a;
        if (o2 == null) {
            return;
        }
        o2.F();
        if (y.a()) {
            a.F().b(string, string2, throwable);
        }
    }

    public static void f(String string, String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(string);
        stringBuilder.append("] ");
        stringBuilder.append(string2);
        Log.d((String)"AppLovinSdk", (String)stringBuilder.toString());
    }

    public static void g(String string, String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(string);
        stringBuilder.append("] ");
        stringBuilder.append(string2);
        Log.i((String)"AppLovinSdk", (String)stringBuilder.toString());
    }

    public static void h(String string, String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(string);
        stringBuilder.append("] ");
        stringBuilder.append(string2);
        Log.w((String)"AppLovinSdk", (String)stringBuilder.toString());
    }

    public static void i(String string, String string2) {
        o o2 = a;
        if (o2 == null) {
            return;
        }
        o2.F();
        if (y.a()) {
            a.F().d(string, string2);
        }
    }

    public static void j(String string, String string2) {
        y.c(string, string2, null);
    }

    public static void k(String string, String string2) {
        y.f(string, string2);
    }

    public void a(String string, String string2) {
        if (y.a(this.b)) {
            this.a(string, string2, false);
        }
    }

    public void a(String string, String string2, Throwable throwable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(string);
        stringBuilder.append("] ");
        stringBuilder.append(string2);
        Log.w((String)"AppLovinSdk", (String)stringBuilder.toString(), (Throwable)throwable);
    }

    public void b(String string, String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(string);
        stringBuilder.append("] ");
        stringBuilder.append(string2);
        Log.d((String)"AppLovinSdk", (String)stringBuilder.toString());
    }

    public void b(String string, String string2, Throwable throwable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(string);
        stringBuilder.append("] ");
        stringBuilder.append(string2);
        Log.e((String)"AppLovinSdk", (String)stringBuilder.toString(), (Throwable)throwable);
    }

    public void c(String string, String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(string);
        stringBuilder.append("] ");
        stringBuilder.append(string2);
        Log.i((String)"AppLovinSdk", (String)stringBuilder.toString());
    }

    public void d(String string, String string2) {
        this.a(string, string2, null);
    }

    public void e(String string, String string2) {
        this.b(string, string2, null);
    }
}

