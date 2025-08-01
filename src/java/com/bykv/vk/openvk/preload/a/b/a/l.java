/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.d.a
 *  com.bykv.vk.openvk.preload.a.d.c
 *  java.io.IOException
 *  java.lang.Object
 */
package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.b.k;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.a.j;
import com.bykv.vk.openvk.preload.a.m;
import com.bykv.vk.openvk.preload.a.q;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;

public final class l<T>
extends t<T> {
    final f a;
    private final q<T> b;
    private final j<T> c;
    private final com.bykv.vk.openvk.preload.a.c.a<T> d;
    private final u e;
    private final l<T> f = new a(0);
    private t<T> g;

    public l(q<T> q2, j<T> j2, f f2, com.bykv.vk.openvk.preload.a.c.a<T> a2) {
        this.b = q2;
        this.c = j2;
        this.a = f2;
        this.d = a2;
        this.e = null;
    }

    private t<T> b() {
        t<T> t2 = this.g;
        if (t2 != null) {
            return t2;
        }
        t<T> t3 = this.a.a(this.e, this.d);
        this.g = t3;
        return t3;
    }

    @Override
    public final T a(com.bykv.vk.openvk.preload.a.d.a a2) throws IOException {
        if (this.c == null) {
            return this.b().a(a2);
        }
        if (k.a(a2) instanceof m) {
            return null;
        }
        return this.c.a();
    }

    @Override
    public final void a(c c2, T t2) throws IOException {
        q<T> q2 = this.b;
        if (q2 == null) {
            this.b().a(c2, t2);
            return;
        }
        if (t2 == null) {
            c2.e();
            return;
        }
        k.a(q2.a(), c2);
    }

    final class a {
        private a() {
        }

        /* synthetic */ a(byte by) {
            this();
        }
    }

}

