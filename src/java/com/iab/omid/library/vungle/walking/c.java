/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.vungle.walking;

public final class c
extends Enum<c> {
    public static final /* enum */ c a;
    public static final /* enum */ c b;
    public static final /* enum */ c c;
    private static final /* synthetic */ c[] d;

    static {
        c c2;
        c c3;
        c c4;
        a = c2 = new c();
        b = c3 = new c();
        c = c4 = new c();
        d = new c[]{c2, c3, c4};
    }

    public static c valueOf(String string) {
        return (c)Enum.valueOf(c.class, (String)string);
    }

    public static c[] values() {
        return (c[])d.clone();
    }
}

