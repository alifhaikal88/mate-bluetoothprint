/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.widget.FrameLayout
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.reward.b;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.j;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.component.reward.view.FullInteractionStyleView;
import com.bytedance.sdk.openadsdk.core.b.e;
import com.bytedance.sdk.openadsdk.core.model.q;

public class h
extends b {
    private FullInteractionStyleView o;

    public h(a a2) {
        super(a2);
    }

    private boolean D() {
        return q.c(this.b);
    }

    public static boolean a(q q2) {
        if (q2.aW()) {
            return false;
        }
        float f2 = q2.al() FCMPL 100.0f;
        boolean bl = false;
        if (f2 != false) {
            bl = true;
        }
        return bl;
    }

    public FrameLayout C() {
        FullInteractionStyleView fullInteractionStyleView = this.o;
        if (fullInteractionStyleView != null) {
            return fullInteractionStyleView.getVideoContainer();
        }
        return null;
    }

    @Override
    public void a(FrameLayout frameLayout) {
        FullInteractionStyleView fullInteractionStyleView;
        this.o = fullInteractionStyleView = new FullInteractionStyleView((Context)this.a.V, this.k);
        fullInteractionStyleView.setDownloadListener(this.l);
        this.o.a(this.b, this.a.k, this.a.j, this.c, this.d);
        frameLayout.addView(this.o.getInteractionStyleRootView());
    }

    @Override
    public b.a d() {
        return new b.a(){

            @Override
            public void a(boolean bl) {
                if (h.this.o != null) {
                    h.this.o.setIsMute(bl);
                }
            }
        };
    }

    @Override
    public boolean e() {
        return this.D();
    }

    @Override
    public boolean f() {
        return this.D();
    }

    @Override
    public void g() {
        this.f.d(8);
        this.f.c(8);
        boolean bl = this.b.u() == 2;
        if (bl) {
            this.h.a(false);
            this.h.c(false);
            this.h.d(false);
            this.f.f(8);
            return;
        }
        this.h.a(this.b.an());
        this.h.c(this.D());
        this.h.d(this.D());
        if (this.D()) {
            this.f.f(8);
            return;
        }
        this.h.f();
        this.f.f(0);
    }

}

