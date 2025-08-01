/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.c;

public final class f
extends Enum<f> {
    public static final /* enum */ f a;
    public static final /* enum */ f b;
    public static final /* enum */ f c;
    public static final /* enum */ f d;
    public static final /* enum */ f e;
    public static final /* enum */ f f;
    public static final /* enum */ f g;
    public static final /* enum */ f h;
    public static final /* enum */ f i;
    public static final /* enum */ f j;
    public static final /* enum */ f k;
    public static final /* enum */ f l;
    public static final /* enum */ f m;
    public static final /* enum */ f n;
    public static final /* enum */ f o;
    public static final /* enum */ f p;
    private static final /* synthetic */ f[] r;
    private final int q;

    static {
        f f2;
        f f3;
        f f4;
        f f5;
        f f6;
        f f7;
        f f8;
        f f9;
        f f10;
        f f11;
        f f12;
        f f13;
        f f14;
        f f15;
        f f16;
        f f17;
        a = f6 = new f(-1);
        b = f8 = new f(1);
        c = f15 = new f(2);
        d = f12 = new f(3);
        e = f9 = new f(100);
        f = f11 = new f(300);
        g = f16 = new f(301);
        h = f4 = new f(302);
        i = f13 = new f(303);
        j = f17 = new f(400);
        k = f2 = new f(401);
        l = f5 = new f(402);
        m = f10 = new f(405);
        n = f14 = new f(600);
        o = f3 = new f(603);
        p = f7 = new f(604);
        r = new f[]{f6, f8, f15, f12, f9, f11, f16, f4, f13, f17, f2, f5, f10, f14, f3, f7};
    }

    private f(int n3) {
        this.q = n3;
    }

    public static f valueOf(String string2) {
        return (f)Enum.valueOf(f.class, (String)string2);
    }

    public static f[] values() {
        return (f[])r.clone();
    }

    public int a() {
        return this.q;
    }
}

