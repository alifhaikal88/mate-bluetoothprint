/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.bytedance.sdk.component.b.a.b;

final class e {
    final byte[] a;
    int b;
    int c;
    boolean d;
    boolean e;
    e f;
    e g;

    e() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    e(byte[] arrby, int n2, int n3, boolean bl, boolean bl2) {
        this.a = arrby;
        this.b = n2;
        this.c = n3;
        this.d = bl;
        this.e = bl2;
    }

    final e a() {
        this.d = true;
        e e2 = new e(this.a, this.b, this.c, true, false);
        return e2;
    }

    public final e a(e e2) {
        e2.g = this;
        e2.f = this.f;
        this.f.g = e2;
        this.f = e2;
        return e2;
    }

    public final e b() {
        e e2;
        e e3 = this.f;
        e e4 = e3 != this ? e3 : null;
        e e5 = this.g;
        if (e5 != null) {
            e5.f = e3;
        }
        if ((e2 = this.f) != null) {
            e2.g = e5;
        }
        this.f = null;
        this.g = null;
        return e4;
    }
}

