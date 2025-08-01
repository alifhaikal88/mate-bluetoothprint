/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.widget.FrameLayout
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.reward.b;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.openadsdk.component.reward.a.g;
import com.bytedance.sdk.openadsdk.component.reward.a.j;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.widget.a;
import com.bytedance.sdk.openadsdk.i.h;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

public class i
extends b {
    public i(com.bytedance.sdk.openadsdk.component.reward.a.a a2) {
        super(a2);
    }

    public static boolean a(q q2) {
        return t.b(q2) || t.k(q2);
        {
        }
    }

    @Override
    public void a(FrameLayout frameLayout) {
    }

    @Override
    public boolean e() {
        return true;
    }

    @Override
    public boolean f() {
        return true;
    }

    @Override
    public void g() {
    }

    @Override
    public void r() {
        if (t.b(this.a.a)) {
            if (DeviceUtils.f() == 0) {
                this.a.d = true;
            }
            if (this.a.d) {
                this.a.R.b(true);
                this.a.O.a(true);
            }
        }
    }

    @Override
    public void s() {
        if (this.a.I.i() && t.k(this.a.a)) {
            this.a.I.a("return_foreground");
            if (!(this.m != null && this.m.isShowing() || this.a.I.k() < 0)) {
                this.a.I.a(0L);
            }
        }
    }

    @Override
    public void t() {
        super.t();
        if (t.k(this.a.a)) {
            this.j.removeMessages(600);
            this.a.I.a("go_background");
        }
    }

    @Override
    public void u() {
        super.u();
        if (t.k(this.a.a)) {
            this.j.removeMessages(600);
            this.a.I.a("go_background");
        }
    }
}

