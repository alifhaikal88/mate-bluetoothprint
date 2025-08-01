/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.ironsource.mediationsdk.adunit.c.c;

public final class a {
    public final a a;
    public final long b;
    public final long c;
    public final long d;

    public a(a a2, long l2, long l3, long l4) {
        this.a = a2;
        this.b = l2;
        this.c = l3;
        this.d = l4;
    }

    public final boolean a() {
        return this.a == a.a || this.a == a.b;
        {
        }
    }

    public final boolean b() {
        return this.a == a.c || this.a == a.d;
        {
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
            a = a4 = new a();
            b = a5 = new a();
            c = a3 = new a();
            d = a2 = new a();
            e = new a[]{a4, a5, a3, a2};
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])e.clone();
        }
    }

}

