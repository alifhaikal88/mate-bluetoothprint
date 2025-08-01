/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.mbridge.msdk.foundation.same.e;

public abstract class a
implements Runnable {
    public static long b;
    public a c = a.a;
    public b d;

    public a() {
        b = 1L + b;
    }

    private void a(a a2) {
        this.c = a2;
        b b2 = this.d;
        if (b2 != null) {
            b2.a(a2);
        }
    }

    public abstract void a();

    public abstract void b();

    public final void d() {
        if (this.c != a.d) {
            this.a(a.d);
            this.b();
        }
    }

    public final void run() {
        try {
            if (this.c == a.a) {
                this.a(a.b);
                this.a();
                this.a(a.e);
                return;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        public static final /* enum */ a e;
        private static final /* synthetic */ a[] f;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a a6;
            a = a4 = new a();
            b = a5 = new a();
            c = a6 = new a();
            d = a2 = new a();
            e = a3 = new a();
            f = new a[]{a4, a5, a6, a2, a3};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])f.clone();
        }
    }

    public static interface b {
        public void a(a var1);
    }

}

