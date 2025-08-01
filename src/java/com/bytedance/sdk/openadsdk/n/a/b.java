/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.System
 *  java.lang.ref.WeakReference
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.bytedance.sdk.openadsdk.n.a;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.n.a.a;
import com.bytedance.sdk.openadsdk.n.a.c;
import com.bytedance.sdk.openadsdk.n.a.d;
import com.bytedance.sdk.openadsdk.n.a.e;
import com.bytedance.sdk.openadsdk.n.a.g;
import com.bytedance.sdk.openadsdk.n.a.h;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public abstract class b {
    protected WeakReference<View> a;
    protected q b;
    protected final AtomicBoolean c;
    private final AtomicLong d;
    private final AtomicBoolean e;
    private final int f;
    private final Integer g;
    private volatile boolean h;
    private final int i;

    public b(Integer n2, View view, q q2, int n3, int n4) {
        this.g = n2;
        this.f = n3;
        this.b = q2;
        this.h = false;
        this.i = n4;
        this.a(view);
        this.c = new AtomicBoolean(false);
        this.d = new AtomicLong(-1L);
        this.e = new AtomicBoolean(false);
    }

    public static b a(boolean bl, Integer n2, View view, q q2, int n3) {
        if (bl) {
            return new h(n2, view, q2, n3);
        }
        return new c(n2, view, q2, n3);
    }

    public void a() {
        if (this.c.compareAndSet(false, true)) {
            g.a(this);
        }
    }

    public void a(int n2) {
        if (n2 == 4) {
            this.a();
            return;
        }
        if (n2 == 8) {
            this.m();
            return;
        }
        if (n2 == 9) {
            this.d();
            return;
        }
        this.b(n2);
    }

    public void a(View view) {
        if (view != null) {
            view.setTag(33554433, (Object)this.k());
        }
        this.a = new WeakReference((Object)view);
    }

    public int b() {
        if (this.i()) {
            return 1;
        }
        WeakReference<View> weakReference = this.a;
        View view = weakReference != null ? (View)weakReference.get() : null;
        if (view != null) {
            if (this.h) {
                return 3;
            }
            if (!this.k().equals(view.getTag(33554433))) {
                this.j();
                e.b(this.k());
                return 3;
            }
            boolean bl = this.k().equals(view.getTag(33554433)) && this.c();
            if (bl) {
                return 1;
            }
            return 2;
        }
        return 3;
    }

    protected abstract void b(int var1);

    protected abstract boolean c();

    protected void d() {
        if (this.e.compareAndSet(false, true)) {
            d.a(this.b, this.e(), this.i);
        }
    }

    protected a e() {
        WeakReference<View> weakReference = this.a;
        if (weakReference == null) {
            return new a(-1, -1, -1.0f);
        }
        View view = (View)weakReference.get();
        if (view == null) {
            return new a(0, 0, 0.0f);
        }
        return new a(view.getWidth(), view.getHeight(), view.getAlpha());
    }

    public abstract int f();

    public void g() {
        if (this.i()) {
            return;
        }
        if (!this.c.get()) {
            this.h();
            return;
        }
        if (this.d.compareAndSet(-1L, System.currentTimeMillis())) {
            return;
        }
        if (System.currentTimeMillis() - this.d.get() >= (long)this.f) {
            this.d();
        }
    }

    public void h() {
        this.d.set(-1L);
    }

    public boolean i() {
        return this.e.get();
    }

    public void j() {
        this.h = true;
        g.b(this);
    }

    public Integer k() {
        return this.g;
    }

    public boolean l() {
        return this.c.get();
    }

    public void m() {
        this.c.set(false);
        this.h();
    }
}

