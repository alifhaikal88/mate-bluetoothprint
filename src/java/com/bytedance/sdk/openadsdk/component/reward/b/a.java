/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.widget.FrameLayout
 *  java.lang.Object
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.component.reward.b;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.component.reward.a.j;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.component.reward.a.m;
import com.bytedance.sdk.openadsdk.component.reward.b.g;
import com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.component.reward.view.e;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.video.c.b;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import java.util.concurrent.atomic.AtomicBoolean;

public class a {
    protected com.bytedance.sdk.openadsdk.component.reward.a.a a;
    protected q b;
    protected int c;
    protected int d;
    protected final l e;
    protected final e f;
    protected final m g;
    protected final j h;
    protected b i;
    protected x j;

    public a(com.bytedance.sdk.openadsdk.component.reward.a.a a2) {
        this.a = a2;
        this.b = a2.a;
        this.c = a2.l;
        this.d = a2.m;
        this.e = a2.G;
        this.f = a2.T;
        this.g = a2.Q;
        this.h = a2.R;
    }

    public void a(b b2, x x2) {
        this.i = b2;
        this.j = x2;
    }

    public void a(boolean bl) {
        if (this.a.u.get()) {
            return;
        }
        q q2 = this.b;
        if (q2 != null && q2.bd()) {
            this.h.c(false);
            this.h.a(true);
            this.a.T.c(8);
            this.a.T.d(8);
            return;
        }
        if (!bl) {
            this.h.c(false);
            this.h.a(false);
            this.h.d(false);
            this.a.T.f(8);
        } else {
            this.h.a(this.a.a.an());
            if (t.k(this.a.a) || this.a()) {
                this.h.c(true);
            }
            if (!(this.a() || this instanceof g && this.a.V.p())) {
                this.h.f();
                this.a.T.f(0);
            } else {
                this.h.d(true);
            }
        }
        if (bl) {
            if (!(this.a.f || this.a.k == FullRewardExpressView.a && this.a())) {
                this.a.T.c(8);
                this.a.T.d(8);
                return;
            }
            this.a.T.c(0);
            this.a.T.d(0);
            return;
        }
        this.a.T.c(4);
        this.a.T.d(8);
    }

    public boolean a() {
        return this.a.a.at() || this.a.a.ad() == 15 || this.a.a.ad() == 5 || this.a.a.ad() == 50;
        {
        }
    }

    public boolean b() {
        if (o.b(this.a.a) && this.a.D.get()) {
            FrameLayout frameLayout = this.a.T.f();
            frameLayout.setVisibility(4);
            frameLayout.setVisibility(0);
            return false;
        }
        boolean bl = this.a.u.get();
        boolean bl2 = false;
        if (!bl) {
            boolean bl3 = this.a.v.get();
            bl2 = false;
            if (!bl3) {
                boolean bl4 = t.k(this.a.a);
                bl2 = false;
                if (!bl4) {
                    bl2 = true;
                }
            }
        }
        return bl2;
    }

    protected void c() {
        if (t.b(this.a.a) && DeviceUtils.f() == 0) {
            this.a.d = true;
        }
        this.a.R.b(this.a.d);
    }
}

