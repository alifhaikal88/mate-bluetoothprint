/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Log
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.a;

public class l {
    private static boolean a = false;
    private static int b = 4;
    private static a c;
    private static String d = "";

    private static /* varargs */ String a(Object ... arrobject) {
        if (arrobject != null && arrobject.length != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            for (Object object : arrobject) {
                if (object != null) {
                    stringBuilder.append(object.toString());
                } else {
                    stringBuilder.append(" null ");
                }
                stringBuilder.append(" ");
            }
            return stringBuilder.toString();
        }
        return "";
    }

    public static void a(int n2) {
        b = n2;
    }

    public static void a(String string) {
        d = string;
    }

    public static void a(String string, String string2) {
        a a2 = c;
        if (a2 != null) {
            a2.a(l.e(string), string2);
        }
        if (!a) {
            return;
        }
        if (string2 == null) {
            return;
        }
        if (b <= 2) {
            Log.v((String)l.e(string), (String)string2);
        }
    }

    public static void a(String string, String string2, String string3, Throwable throwable) {
        if (!a) {
            return;
        }
        l.c(l.f(string, string2), string3, throwable);
    }

    public static void a(String string, String string2, Throwable throwable) {
        a a2 = c;
        if (a2 != null) {
            String string3 = l.e(string);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(Log.getStackTraceString((Throwable)throwable));
            a2.b(string3, stringBuilder.toString());
        }
        if (!a) {
            return;
        }
        if (string2 == null && throwable == null) {
            return;
        }
        if (b <= 3) {
            Log.d((String)l.e(string), (String)string2, (Throwable)throwable);
        }
    }

    public static /* varargs */ void a(String string, Object ... arrobject) {
        a a2 = c;
        if (a2 != null) {
            a2.b(l.e(string), l.a(arrobject));
        }
        if (!a) {
            return;
        }
        if (arrobject == null) {
            return;
        }
        if (b <= 3) {
            Log.d((String)l.e(string), (String)l.a(arrobject));
        }
    }

    public static boolean a() {
        return b <= 3;
    }

    public static void b() {
        a = true;
        l.a(3);
    }

    public static void b(String string) {
        if (!a) {
            return;
        }
        l.b("Logger", string);
    }

    public static void b(String string, String string2) {
        a a2 = c;
        if (a2 != null) {
            a2.b(l.e(string), string2);
        }
        if (!a) {
            return;
        }
        if (string2 == null) {
            return;
        }
        if (b <= 3) {
            Log.d((String)l.e(string), (String)string2);
        }
    }

    public static void b(String string, String string2, Throwable throwable) {
        a a2 = c;
        if (a2 != null) {
            a2.a(l.e(string), string2, throwable);
        }
        if (!a) {
            return;
        }
        if (string2 == null && throwable == null) {
            return;
        }
        if (b <= 5) {
            Log.w((String)l.e(string), (String)string2, (Throwable)throwable);
        }
    }

    public static /* varargs */ void b(String string, Object ... arrobject) {
        a a2 = c;
        if (a2 != null) {
            a2.c(l.e(string), l.a(arrobject));
        }
        if (!a) {
            return;
        }
        if (arrobject == null) {
            return;
        }
        if (b <= 4) {
            Log.i((String)l.e(string), (String)l.a(arrobject));
        }
    }

    public static void c() {
        a = false;
        l.a(7);
    }

    public static void c(String string) {
        if (!a) {
            return;
        }
        l.d("Logger", string);
    }

    public static void c(String string, String string2) {
        a a2 = c;
        if (a2 != null) {
            a2.c(l.e(string), string2);
        }
        if (!a) {
            return;
        }
        if (string2 == null) {
            return;
        }
        if (b <= 4) {
            Log.i((String)l.e(string), (String)string2);
        }
    }

    public static void c(String string, String string2, Throwable throwable) {
        a a2 = c;
        if (a2 != null) {
            a2.b(l.e(string), string2, throwable);
        }
        if (!a) {
            return;
        }
        if (string2 == null && throwable == null) {
            return;
        }
        if (b <= 6) {
            Log.e((String)l.e(string), (String)string2, (Throwable)throwable);
        }
    }

    public static /* varargs */ void c(String string, Object ... arrobject) {
        a a2 = c;
        if (a2 != null) {
            a2.d(l.e(string), l.a(arrobject));
        }
        if (!a) {
            return;
        }
        if (arrobject == null) {
            return;
        }
        if (b <= 5) {
            Log.w((String)l.e(string), (String)l.a(arrobject));
        }
    }

    public static void d(String string) {
        if (!a) {
            return;
        }
        l.e("Logger", string);
    }

    public static void d(String string, String string2) {
        a a2 = c;
        if (a2 != null) {
            a2.d(l.e(string), string2);
        }
        if (!a) {
            return;
        }
        if (string2 == null) {
            return;
        }
        if (b <= 5) {
            Log.w((String)l.e(string), (String)string2);
        }
    }

    public static /* varargs */ void d(String string, Object ... arrobject) {
        a a2 = c;
        if (a2 != null) {
            a2.e(l.e(string), l.a(arrobject));
        }
        if (!a) {
            return;
        }
        if (arrobject == null) {
            return;
        }
        if (b <= 6) {
            Log.e((String)l.e(string), (String)l.a(arrobject));
        }
    }

    public static boolean d() {
        return a;
    }

    public static String e(String string) {
        if (TextUtils.isEmpty((CharSequence)d)) {
            return string;
        }
        Object[] arrobject = new Object[1];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(d);
        stringBuilder.append("]-[");
        stringBuilder.append(string);
        stringBuilder.append("]");
        arrobject[0] = stringBuilder.toString();
        return l.a(arrobject);
    }

    public static void e(String string, String string2) {
        a a2 = c;
        if (a2 != null) {
            a2.e(l.e(string), string2);
        }
        if (!a) {
            return;
        }
        if (string2 == null) {
            return;
        }
        if (b <= 6) {
            Log.e((String)l.e(string), (String)string2);
        }
    }

    public static String f(String string, String string2) {
        if (TextUtils.isEmpty((CharSequence)d)) {
            return string;
        }
        Object[] arrobject = new Object[1];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append("]-[");
        stringBuilder.append(string);
        arrobject[0] = stringBuilder.toString();
        return l.a(arrobject);
    }
}

