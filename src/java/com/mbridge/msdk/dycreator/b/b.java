/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.dycreator.b;

public final class b
extends Enum<b> {
    public static final /* enum */ b a;
    public static final /* enum */ b b;
    public static final /* enum */ b c;
    public static final /* enum */ b d;
    public static final /* enum */ b e;
    public static final /* enum */ b f;
    public static final /* enum */ b g;
    public static final /* enum */ b h;
    private static final /* synthetic */ b[] k;
    private int i;
    private String j;

    static {
        b b2;
        b b3;
        b b4;
        b b5;
        b b6;
        b b7;
        b b8;
        b b9;
        a = b9 = new b(-101, "ViewOption is null");
        b = b2 = new b(-102, "context is null");
        c = b6 = new b(-103, "file create view is null");
        d = b7 = new b(-104, "Campaign size only one");
        e = b4 = new b(-105, "campaign is null");
        f = b3 = new b(-106, "dynamic file is not exits");
        g = b8 = new b(-107, "data file or file dir is not exits ");
        h = b5 = new b(-108, "dynamic_option is not exits");
        k = new b[]{b9, b2, b6, b7, b4, b3, b8, b5};
    }

    private b(int n3, String string2) {
        this.i = n3;
        this.j = string2;
    }

    public static b valueOf(String string) {
        return (b)Enum.valueOf(b.class, (String)string);
    }

    public static b[] values() {
        return (b[])k.clone();
    }

    public final int a() {
        return this.i;
    }

    public final String b() {
        return this.j;
    }
}

