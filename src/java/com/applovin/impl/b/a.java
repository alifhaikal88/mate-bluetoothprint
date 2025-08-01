/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.applovin.impl.sdk.c.d
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.b;

import android.content.Context;
import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.c.e;
import com.applovin.impl.sdk.y;

public class a {
    private static final a a = new a("Age Restricted User", (d<Boolean>)d.o);
    private static final a b = new a("Has User Consent", (d<Boolean>)d.n);
    private static final a c = new a("\"Do Not Sell\"", (d<Boolean>)d.p);

    public static a a() {
        return a;
    }

    public static String a(Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(a.a(a, context));
        stringBuilder.append(a.a(b, context));
        stringBuilder.append(a.a(c, context));
        return stringBuilder.toString();
    }

    private static String a(a a2, Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n");
        stringBuilder.append(a2.a);
        stringBuilder.append(" - ");
        stringBuilder.append(a2.b(context));
        return stringBuilder.toString();
    }

    private static boolean a(d<Boolean> d2, Boolean bl, Context context) {
        if (context == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to update compliance value for key: ");
            stringBuilder.append(d2);
            y.j("AppLovinSdk", stringBuilder.toString());
            return false;
        }
        Boolean bl2 = e.b(d2, null, context);
        e.a(d2, bl, context);
        if (bl2 != null) {
            boolean bl3 = false;
            if (bl2 != bl) {
                bl3 = true;
            }
            return bl3;
        }
        return true;
    }

    public static boolean a(boolean bl, Context context) {
        return a.a((d<Boolean>)d.o, bl, context);
    }

    public static a b() {
        return b;
    }

    public static boolean b(boolean bl, Context context) {
        return a.a((d<Boolean>)d.n, bl, context);
    }

    public static a c() {
        return c;
    }

    public static boolean c(boolean bl, Context context) {
        return a.a((d<Boolean>)d.p, bl, context);
    }

    public static class a {
        private final String a;
        private final d<Boolean> b;

        a(String string2, d<Boolean> d2) {
            this.a = string2;
            this.b = d2;
        }

        public Boolean a(Context context) {
            if (context == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to get value for key: ");
                stringBuilder.append(this.b);
                y.j("AppLovinSdk", stringBuilder.toString());
                return null;
            }
            return e.b(this.b, null, context);
        }

        public String a() {
            return this.a;
        }

        public String b(Context context) {
            Boolean bl = this.a(context);
            if (bl != null) {
                return bl.toString();
            }
            return "No value set";
        }
    }

}

