/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.b.a;

import com.bytedance.sdk.component.b.a.i;

public class m {
    public i c;
    public String d;
    public byte[] e;
    public a f;

    public m() {
    }

    public m(i i2, String string, a a2) {
        this.c = i2;
        this.d = string;
        this.f = a2;
    }

    public m(i i2, byte[] arrby, a a2) {
        this.c = i2;
        this.e = arrby;
        this.f = a2;
    }

    public static m a(i i2, String string) {
        return new m(i2, string, a.a);
    }

    public static m a(i i2, byte[] arrby) {
        return new m(i2, arrby, a.b);
    }

    public String a() {
        return this.d;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        private static final /* synthetic */ a[] c;

        static {
            a a2;
            a a3;
            a = a3 = new a();
            b = a2 = new a();
            c = new a[]{a3, a2};
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])c.clone();
        }
    }

}

