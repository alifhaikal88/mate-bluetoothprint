/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.f.d;

public class b {
    private a a = a.d;
    private b b = new com.bytedance.sdk.component.f.d.a();

    private b() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(a a2) {
        Class<b> class_ = b.class;
        synchronized (b.class) {
            c.a().a = a2;
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return;
        }
    }

    public static void a(String string, String string2) {
        if (c.a().a.compareTo((Enum)a.c) <= 0) {
            c.a().b.a(string, string2);
        }
    }

    public static void b(String string, String string2) {
        if (c.a().a.compareTo((Enum)a.a) <= 0) {
            c.a().b.b(string, string2);
        }
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        private static final /* synthetic */ a[] e;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a = a2 = new a();
            b = a4 = new a();
            c = a5 = new a();
            d = a3 = new a();
            e = new a[]{a2, a4, a5, a3};
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])e.clone();
        }
    }

    public static interface b {
        public void a(String var1, String var2);

        public void b(String var1, String var2);
    }

    private static class c {
        private static final b a = new b();

        static /* synthetic */ b a() {
            return a;
        }
    }

}

