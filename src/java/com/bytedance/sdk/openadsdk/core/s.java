/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.apiImpl.b.b
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.openadsdk.apiImpl.b.b;
import com.bytedance.sdk.openadsdk.core.model.a;
import com.bytedance.sdk.openadsdk.core.model.q;

public class s {
    private static s a;
    private a b;
    private q c;
    private com.bytedance.sdk.openadsdk.apiImpl.d.a d;
    private b e;
    private com.bytedance.sdk.openadsdk.apiImpl.c.b f;

    private s() {
    }

    public static s a() {
        if (a == null) {
            a = new s();
        }
        return a;
    }

    public void a(b b2) {
        this.e = b2;
    }

    public void a(com.bytedance.sdk.openadsdk.apiImpl.c.b b2) {
        this.f = b2;
    }

    public void a(com.bytedance.sdk.openadsdk.apiImpl.d.a a2) {
        this.d = a2;
    }

    public void a(a a2) {
        this.b = a2;
    }

    public void a(q q2) {
        this.c = q2;
    }

    public q b() {
        return this.c;
    }

    public com.bytedance.sdk.openadsdk.apiImpl.d.a c() {
        return this.d;
    }

    public b d() {
        return this.e;
    }

    public com.bytedance.sdk.openadsdk.apiImpl.c.b e() {
        return this.f;
    }

    public void f() {
        this.c = null;
        this.b = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public a g() {
        return this.b;
    }
}

