/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.a;

public final class f
extends Enum<f> {
    public static final /* enum */ f a = new f(-1);
    public static final /* enum */ f b = new f(1);
    public static final /* enum */ f c = new f(2);
    public static final /* enum */ f d = new f(3);
    public static final /* enum */ f e = new f(100);
    public static final /* enum */ f f = new f(300);
    public static final /* enum */ f g = new f(301);
    public static final /* enum */ f h = new f(302);
    public static final /* enum */ f i = new f(303);
    public static final /* enum */ f j = new f(400);
    public static final /* enum */ f k = new f(401);
    public static final /* enum */ f l = new f(402);
    public static final /* enum */ f m = new f(405);
    public static final /* enum */ f n = new f(600);
    public static final /* enum */ f o = new f(603);
    public static final /* enum */ f p = new f(604);
    private static final /* synthetic */ f[] r;
    private final int q;

    static {
        f[] arrf = new f[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p};
        r = arrf;
    }

    private f(int n3) {
        this.q = n3;
    }

    public static f valueOf(String string) {
        return (f)Enum.valueOf(f.class, (String)string);
    }

    public static f[] values() {
        return (f[])r.clone();
    }

    public int a() {
        return this.q;
    }
}

