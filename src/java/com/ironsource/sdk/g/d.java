/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.ironsource.sdk.g;

public class d {
    private int a;
    private int b;
    private int c;
    private boolean d;

    public d() {
    }

    public d(int n2, int n3, int n4, boolean bl) {
        this.a = n2;
        this.b = n3;
        this.c = n4;
        this.d = bl;
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public boolean c() {
        return this.d;
    }

    public static final class a
    extends Enum<a> {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        private static final /* synthetic */ int[] d;

        static {
            d = new int[]{1, 2, 3};
        }

        public static int[] a() {
            return (int[])d.clone();
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        public static final /* enum */ b c;
        public static final /* enum */ b d;
        private static /* enum */ b e;
        private static final /* synthetic */ b[] f;

        static {
            b b2;
            b b3;
            b b4;
            b b5;
            b b6;
            a = b5 = new b();
            b = b3 = new b();
            c = b6 = new b();
            d = b4 = new b();
            e = b2 = new b();
            f = new b[]{b5, b3, b6, b4, b2};
        }

        public static b valueOf(String string2) {
            return (b)Enum.valueOf(b.class, (String)string2);
        }

        public static b[] values() {
            return (b[])f.clone();
        }
    }

    public static final class c
    extends Enum<c> {
        public static final /* enum */ c a;
        public static final /* enum */ c b;
        public static final /* enum */ c c;
        private static final /* synthetic */ c[] d;

        static {
            c c2;
            c c3;
            c c4;
            a = c3 = new c();
            b = c2 = new c();
            c = c4 = new c();
            d = new c[]{c3, c2, c4};
        }

        public static c valueOf(String string2) {
            return (c)Enum.valueOf(c.class, (String)string2);
        }

        public static c[] values() {
            return (c[])d.clone();
        }
    }

    public static final class d
    extends Enum<d> {
        public static final /* enum */ d a;
        public static final /* enum */ d b;
        public static final /* enum */ d c;
        private static /* enum */ d e;
        private static final /* synthetic */ d[] f;
        public int d;

        static {
            d d2;
            d d3;
            d d4;
            a = d3 = new d(0);
            b = d2 = new d(1);
            e = new d(2);
            c = d4 = new d(3);
            d[] arrd = new d[]{d3, d2, e, d4};
            f = arrd;
        }

        private d(int n3) {
            this.d = n3;
        }

        public static d valueOf(String string2) {
            return (d)Enum.valueOf(d.class, (String)string2);
        }

        public static d[] values() {
            return (d[])f.clone();
        }
    }

    public static final class e
    extends Enum<e> {
        public static final /* enum */ e a;
        public static final /* enum */ e b;
        public static final /* enum */ e c;
        public static final /* enum */ e d;
        public static final /* enum */ e e;
        public static final /* enum */ e f;
        private static /* enum */ e g;
        private static final /* synthetic */ e[] h;

        static {
            e e2;
            e e3;
            e e4;
            e e5;
            e e6;
            e e7;
            e e8;
            a = e6 = new e();
            b = e5 = new e();
            c = e7 = new e();
            d = e2 = new e();
            e = e3 = new e();
            f = e8 = new e();
            g = e4 = new e();
            h = new e[]{e6, e5, e7, e2, e3, e8, e4};
        }

        public static e valueOf(String string2) {
            return (e)Enum.valueOf(e.class, (String)string2);
        }

        public static e[] values() {
            return (e[])h.clone();
        }
    }

}

