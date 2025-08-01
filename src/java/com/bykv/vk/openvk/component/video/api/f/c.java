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
package com.bykv.vk.openvk.component.video.api.f;

import android.text.TextUtils;
import android.util.Log;

public class c {
    private static boolean a = false;
    private static int b = 4;
    private static String c = "";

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

    public static void a() {
        a = true;
        c.a(3);
    }

    public static void a(int n2) {
        b = n2;
    }

    public static void a(String string2) {
        c = string2;
    }

    public static void a(String string2, String string3) {
        if (!a) {
            return;
        }
        if (string3 == null) {
            return;
        }
        if (b <= 3) {
            Log.d((String)c.c(string2), (String)string3);
        }
    }

    public static void a(String string2, String string3, Throwable throwable) {
        if (!a) {
            return;
        }
        if (string3 == null && throwable == null) {
            return;
        }
        if (b <= 3) {
            Log.d((String)c.c(string2), (String)string3, (Throwable)throwable);
        }
    }

    public static /* varargs */ void a(String string2, Object ... arrobject) {
        if (!a) {
            return;
        }
        if (arrobject == null) {
            return;
        }
        if (b <= 3) {
            Log.v((String)c.c(string2), (String)c.a(arrobject));
        }
    }

    public static void b() {
        a = false;
        c.a(7);
    }

    public static void b(String string2) {
        if (!a) {
            return;
        }
        c.b("Logger", string2);
    }

    public static void b(String string2, String string3) {
        if (!a) {
            return;
        }
        if (string3 == null) {
            return;
        }
        if (b <= 4) {
            Log.i((String)c.c(string2), (String)string3);
        }
    }

    public static void b(String string2, String string3, Throwable throwable) {
        if (!a) {
            return;
        }
        if (string3 == null && throwable == null) {
            return;
        }
        if (b <= 4) {
            Log.i((String)c.c(string2), (String)string3, (Throwable)throwable);
        }
    }

    public static /* varargs */ void b(String string2, Object ... arrobject) {
        if (!a) {
            return;
        }
        if (arrobject == null) {
            return;
        }
        if (b <= 4) {
            Log.v((String)c.c(string2), (String)c.a(arrobject));
        }
    }

    private static String c(String string2) {
        if (TextUtils.isEmpty((CharSequence)c)) {
            return string2;
        }
        Object[] arrobject = new Object[1];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(c);
        stringBuilder.append("]-[");
        stringBuilder.append(string2);
        stringBuilder.append("]");
        arrobject[0] = stringBuilder.toString();
        return c.a(arrobject);
    }

    public static void c(String string2, String string3) {
        if (!a) {
            return;
        }
        if (string3 == null) {
            return;
        }
        if (b <= 6) {
            Log.e((String)c.c(string2), (String)string3);
        }
    }

    public static void c(String string2, String string3, Throwable throwable) {
        if (!a) {
            return;
        }
        if (string3 == null && throwable == null) {
            return;
        }
        if (b <= 6) {
            Log.e((String)c.c(string2), (String)string3, (Throwable)throwable);
        }
    }

    public static boolean c() {
        return a;
    }
}

