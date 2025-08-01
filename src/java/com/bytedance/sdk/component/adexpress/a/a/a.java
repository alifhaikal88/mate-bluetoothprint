/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.d.n
 *  java.lang.Object
 */
package com.bytedance.sdk.component.adexpress.a.a;

import com.bytedance.sdk.component.adexpress.a.a.b;
import com.bytedance.sdk.component.adexpress.a.a.c;
import com.bytedance.sdk.component.adexpress.a.a.d;
import com.bytedance.sdk.component.d.n;

public class a {
    private static a e = new a();
    private volatile b a;
    private volatile d b;
    private volatile c c;
    private volatile n d;

    private a() {
    }

    public static a a() {
        return e;
    }

    public void a(b b2) {
        this.a = b2;
    }

    public void a(c c2) {
        this.c = c2;
    }

    public void a(d d2) {
        this.b = d2;
    }

    public void a(n n2) {
        this.d = n2;
    }

    public b b() {
        return this.a;
    }

    public c c() {
        return this.c;
    }

    public d d() {
        return this.b;
    }

    public n e() {
        return this.d;
    }
}

