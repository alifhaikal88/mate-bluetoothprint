/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.mbsignalcommon.windvane;

public final class e
extends Enum<e> {
    public static final /* enum */ e a;
    public static final /* enum */ e b;
    public static final /* enum */ e c;
    public static final /* enum */ e d;
    public static final /* enum */ e e;
    public static final /* enum */ e f;
    public static final /* enum */ e g;
    public static final /* enum */ e h;
    public static final /* enum */ e i;
    private static final /* synthetic */ e[] l;
    private String j;
    private String k;

    static {
        e e2;
        e e3;
        e e4;
        e e5;
        e e6;
        e e7;
        e e8;
        e e9;
        e e10;
        a = e3 = new e("js", "application/x-javascript");
        b = e9 = new e("css", "text/css");
        c = e4 = new e("jpg", "image/jpeg");
        d = e6 = new e("jpep", "image/jpeg");
        e = e10 = new e("png", "image/png");
        f = e7 = new e("webp", "image/webp");
        g = e2 = new e("gif", "image/gif");
        h = e8 = new e("htm", "text/html");
        i = e5 = new e("html", "text/html");
        l = new e[]{e3, e9, e4, e6, e10, e7, e2, e8, e5};
    }

    private e(String string2, String string3) {
        this.j = string2;
        this.k = string3;
    }

    public static e valueOf(String string) {
        return (e)Enum.valueOf(e.class, (String)string);
    }

    public static e[] values() {
        return (e[])l.clone();
    }

    public final String a() {
        return this.j;
    }

    public final String b() {
        return this.k;
    }
}

