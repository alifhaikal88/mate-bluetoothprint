/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.bykv.vk.openvk.preload.a;

public abstract class s
extends Enum<s> {
    public static final /* enum */ s a;
    public static final /* enum */ s b;
    private static final /* synthetic */ s[] c;

    static {
        s s2;
        s s3;
        a = s2 = new s(){};
        b = s3 = new s(){};
        c = new s[]{s2, s3};
    }

    private s() {
    }

    /* synthetic */ s(String string2, int n2, byte by) {
        this();
    }

    public static s valueOf(String string2) {
        return (s)Enum.valueOf(s.class, (String)string2);
    }

    public static s[] values() {
        return (s[])c.clone();
    }

}

