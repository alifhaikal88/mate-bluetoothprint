/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONException
 */
package com.adcolony.sdk;

import com.adcolony.sdk.a;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.e1;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.w;
import java.io.IOException;
import org.json.JSONException;

class c0 {
    static int a(f1 f12, String string, int n2) {
        return f12.a(string, n2);
    }

    static long a(f1 f12, String string, long l2) {
        return f12.a(string, l2);
    }

    static e1 a() {
        return new e1();
    }

    static e1 a(f1 f12, String string) {
        return f12.k(string);
    }

    static e1 a(String string) {
        try {
            e1 e12 = new e1(string);
            return e12;
        }
        catch (JSONException jSONException) {
            new e0.a().a(jSONException.toString()).a(e0.i);
            return new e1();
        }
    }

    static f1 a(e1 e12, int n2) {
        return e12.c(n2);
    }

    static f1 a(String string, String string2) {
        try {
            f1 f12 = new f1(string);
            return f12;
        }
        catch (JSONException jSONException) {
            String string3;
            if (string2 == null) {
                string3 = "";
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(": ");
                stringBuilder.append(jSONException.toString());
                string3 = stringBuilder.toString();
            }
            new e0.a().a(string3).a(e0.i);
            return new f1();
        }
    }

    static /* varargs */ f1 a(f1 ... arrf1) {
        f1 f12 = new f1();
        int n2 = arrf1.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            f12.a(arrf1[i2]);
        }
        return f12;
    }

    static void a(e1 e12, f1 f12) {
        e12.a(f12);
    }

    static void a(e1 e12, String string) {
        e12.b(string);
    }

    static boolean a(f1 f12, String string, double d2) {
        try {
            f12.b(string, d2);
            return true;
        }
        catch (JSONException jSONException) {
            e0.a a2 = new e0.a().a("JSON error in ADCJSON putDouble(): ");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" with key: ");
            stringBuilder.append(string);
            e0.a a3 = a2.a(stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(" and value: ");
            stringBuilder2.append(d2);
            a3.a(stringBuilder2.toString()).a(e0.i);
            return false;
        }
    }

    static boolean a(f1 f12, String string, e1 e12) {
        try {
            f12.a(string, e12);
            return true;
        }
        catch (JSONException jSONException) {
            e0.a a2 = new e0.a().a("JSON error in ADCJSON putArray(): ").a(jSONException.toString());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" with key: ");
            stringBuilder.append(string);
            e0.a a3 = a2.a(stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(" and value: ");
            stringBuilder2.append((Object)e12);
            a3.a(stringBuilder2.toString()).a(e0.i);
            return false;
        }
    }

    static boolean a(f1 f12, String string, f1 f13) {
        try {
            f12.a(string, f13);
            return true;
        }
        catch (JSONException jSONException) {
            e0.a a2 = new e0.a().a("JSON error in ADCJSON putObject(): ").a(jSONException.toString());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" with key: ");
            stringBuilder.append(string);
            e0.a a3 = a2.a(stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(" and value: ");
            stringBuilder2.append((Object)f13);
            a3.a(stringBuilder2.toString()).a(e0.i);
            return false;
        }
    }

    static boolean a(f1 f12, String string, String string2) {
        try {
            f12.a(string, string2);
            return true;
        }
        catch (JSONException jSONException) {
            e0.a a2 = new e0.a().a("JSON error in ADCJSON putString(): ").a(jSONException.toString());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" with key: ");
            stringBuilder.append(string);
            e0.a a3 = a2.a(stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(" and value: ");
            stringBuilder2.append(string2);
            a3.a(stringBuilder2.toString()).a(e0.i);
            return false;
        }
    }

    static boolean a(f1 f12, String string, boolean bl) {
        return f12.a(string, bl);
    }

    static String[] a(e1 e12) {
        return e12.d();
    }

    static f1 b() {
        return new f1();
    }

    static f1 b(String string) {
        return c0.a(string, null);
    }

    static String b(e1 e12, int n2) {
        return e12.d(n2);
    }

    static boolean b(f1 f12, String string) {
        return f12.f(string);
    }

    static boolean b(f1 f12, String string, int n2) {
        try {
            f12.b(string, n2);
            return true;
        }
        catch (JSONException jSONException) {
            e0.a a2 = new e0.a().a("JSON error in ADCJSON putInteger(): ").a(jSONException.toString());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" with key: ");
            stringBuilder.append(string);
            e0.a a3 = a2.a(stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(" and value: ");
            stringBuilder2.append(n2);
            a3.a(stringBuilder2.toString()).a(e0.i);
            return false;
        }
    }

    static boolean b(f1 f12, String string, long l2) {
        try {
            f12.b(string, l2);
            return true;
        }
        catch (JSONException jSONException) {
            e0.a a2 = new e0.a().a("JSON error in ADCJSON putLong(): ").a(jSONException.toString());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" with key: ");
            stringBuilder.append(string);
            e0.a a3 = a2.a(stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(" and value: ");
            stringBuilder2.append(l2);
            a3.a(stringBuilder2.toString()).a(e0.i);
            return false;
        }
    }

    static boolean b(f1 f12, String string, boolean bl) {
        try {
            f12.b(string, bl);
            return true;
        }
        catch (JSONException jSONException) {
            e0.a a2 = new e0.a().a("JSON error in ADCJSON putBoolean(): ").a(jSONException.toString());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" with key: ");
            stringBuilder.append(string);
            e0.a a3 = a2.a(stringBuilder.toString());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(" and value: ");
            stringBuilder2.append(bl);
            a3.a(stringBuilder2.toString()).a(e0.i);
            return false;
        }
    }

    static f1[] b(e1 e12) {
        return e12.c();
    }

    static double c(f1 f12, String string) {
        return f12.a(string, 0.0);
    }

    static f1 c(String string) {
        try {
            String string2 = a.b().p().a(string, false).toString();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("loadObject from filepath ");
            stringBuilder.append(string);
            f1 f12 = c0.a(string2, stringBuilder.toString());
            return f12;
        }
        catch (IOException iOException) {
            new e0.a().a("IOException in ADCJSON's loadObject: ").a(iOException.toString()).a(e0.i);
            return c0.b();
        }
    }

    static int d(f1 f12, String string) {
        return f12.j(string);
    }

    static e1 e(f1 f12, String string) {
        return f12.l(string);
    }

    static f1 f(f1 f12, String string) {
        return f12.m(string);
    }

    static Object g(f1 f12, String string) {
        Object object = f12.o(string);
        if (object == null) {
            object = Boolean.FALSE;
        }
        return object;
    }

    static String h(f1 f12, String string) {
        return f12.p(string);
    }

    static String i(f1 f12, String string) {
        return f12.q(string);
    }

    static boolean j(f1 f12, String string) {
        try {
            a.b().p().a(string, f12.toString(), false);
            return true;
        }
        catch (IOException iOException) {
            new e0.a().a("IOException in ADCJSON's saveObject: ").a(iOException.toString()).a(e0.i);
            return false;
        }
    }
}

