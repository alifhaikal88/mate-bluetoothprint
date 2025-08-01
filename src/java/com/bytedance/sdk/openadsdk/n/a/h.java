/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.ref.WeakReference
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.n.a;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.n.a.b;
import com.bytedance.sdk.openadsdk.n.a.f;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

public class h
extends b {
    private int d = 0;

    public h(Integer n2, View view, q q2, int n3) {
        super(n2, view, q2, 2000, n3);
    }

    @Override
    public void a() {
        if (this.d != 1) {
            return;
        }
        super.a();
    }

    @Override
    protected void b(int n2) {
        if (this.i()) {
            return;
        }
        if (n2 == 6 || n2 == 5) {
            this.d = 0;
            this.h();
        }
        if (n2 == 3 || n2 == 2) {
            this.d = 2;
            this.h();
        }
        if (this.d != 1 && n2 == 0) {
            this.d = 1;
            this.a();
        }
    }

    @Override
    protected boolean c() {
        return f.a((View)this.a.get()) && this.d == 1;
    }

    @Override
    protected void d() {
        super.d();
    }

    @Override
    public int f() {
        return 200;
    }

    @Override
    public boolean l() {
        int n2 = this.d;
        boolean bl = true;
        boolean bl2 = n2 == 2 || n2 == 0;
        if (bl2) {
            this.c.set(false);
        }
        if (bl2) {
            if (super.l()) {
                return bl;
            }
            bl = false;
        }
        return bl;
    }
}

