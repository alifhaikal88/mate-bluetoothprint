/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.ref.WeakReference
 */
package com.bytedance.sdk.openadsdk.n.a;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.n.a.b;
import com.bytedance.sdk.openadsdk.n.a.f;
import java.lang.ref.WeakReference;

public class c
extends b {
    private int d = -1;

    public c(Integer n2, View view, q q2, int n3) {
        super(n2, view, q2, 1000, n3);
        this.b(view);
    }

    private void b(View view) {
        if (view != null) {
            int n2 = view.getWidth();
            int n3 = view.getHeight();
            if (n2 > 0 && n3 > 0) {
                int n4 = n2 * n3 >= 242500 ? 1 : 0;
                this.d = n4;
            }
        }
    }

    @Override
    protected void b(int n2) {
    }

    @Override
    protected boolean c() {
        if (this.a != null && this.a.get() != null) {
            View view = (View)this.a.get();
            if (this.d == -1) {
                this.b(view);
            }
            int n2 = this.d;
            boolean bl = false;
            if (n2 == 1) {
                bl = true;
            }
            return f.a(view, bl);
        }
        return false;
    }

    @Override
    protected void d() {
        super.d();
    }

    @Override
    public int f() {
        return 100;
    }
}

