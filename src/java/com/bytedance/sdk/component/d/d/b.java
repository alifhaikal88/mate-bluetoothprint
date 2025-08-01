/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.d.c.c
 *  com.bytedance.sdk.component.d.c.c.a
 *  com.bytedance.sdk.component.d.d.e
 *  com.bytedance.sdk.component.d.d.h
 *  com.bytedance.sdk.component.d.d.i
 *  com.bytedance.sdk.component.d.d.k
 *  com.bytedance.sdk.component.d.d.m
 *  com.bytedance.sdk.component.d.f
 *  com.bytedance.sdk.component.d.u
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.component.d.d;

import com.bytedance.sdk.component.d.c.c;
import com.bytedance.sdk.component.d.c.c.a;
import com.bytedance.sdk.component.d.d.e;
import com.bytedance.sdk.component.d.d.h;
import com.bytedance.sdk.component.d.d.i;
import com.bytedance.sdk.component.d.d.k;
import com.bytedance.sdk.component.d.d.m;
import com.bytedance.sdk.component.d.f;
import com.bytedance.sdk.component.d.u;

public class b
implements i {
    private byte[] a;
    private f b;

    public b(byte[] arrby, f f2) {
        this.a = arrby;
        this.b = f2;
    }

    public String a() {
        return "image_type";
    }

    public void a(c c2) {
        Object object;
        u u2 = c2.k();
        c2.a(this.a.length);
        int n2 = 1.a[u2.ordinal()];
        if (n2 != 1) {
            if (n2 != 3) {
                if (a.a((byte[])this.a)) {
                    object = new e(this.a, this.b);
                } else {
                    byte[] arrby = this.a;
                    object = new m((Object)arrby, this.b, a.b((byte[])arrby));
                }
            } else {
                object = a.a((byte[])this.a) ? new e(this.a, this.b) : (this.b == null ? new k() : new h(1001, "not image format", null));
            }
        } else {
            byte[] arrby = this.a;
            object = new m((Object)arrby, this.b, a.b((byte[])arrby));
        }
        c2.a((i)object);
    }

}

