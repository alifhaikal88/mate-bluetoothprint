/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.l;

public class f {
    private static a a;

    public static void a(a a2) {
        a = a2;
    }

    public static void a(String string, String string2) {
        a a2 = a;
        if (a2 == null) {
            return;
        }
        a2.a(string, string2);
    }

    public static void a(String string, String string2, Throwable throwable) {
        if (a == null) {
            return;
        }
        if (throwable == null) {
            throwable = new Throwable();
        }
        a.a(string, string2, throwable);
    }

    public static boolean a() {
        return a != null;
    }

    public static interface a {
        public void a(String var1, String var2);

        public void a(String var1, String var2, Throwable var3);
    }

}

