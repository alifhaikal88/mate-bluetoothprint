/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.widget.FrameLayout
 *  com.bytedance.sdk.openadsdk.component.reward.b.b
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.component.reward.a;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.core.model.q;
import java.util.concurrent.atomic.AtomicBoolean;

public class c {
    private final a a;
    private TTAdDislikeDialog b;
    private TTAdDislikeToast c;

    public c(a a2) {
        this.a = a2;
    }

    static /* synthetic */ a a(c c2) {
        return c2.a;
    }

    private void b(final b b2) {
        if (this.b == null) {
            TTAdDislikeDialog tTAdDislikeDialog;
            this.b = tTAdDislikeDialog = new TTAdDislikeDialog((Context)this.a.V, this.a.a);
            tTAdDislikeDialog.setCallback(new TTAdDislikeDialog.a(){

                @Override
                public void a(int n2, FilterWord filterWord) {
                    if (!c.a((c)c.this).w.get() && filterWord != null && !filterWord.hasSecondOptions()) {
                        c.a((c)c.this).w.set(true);
                        c.this.c();
                    }
                }

                @Override
                public void a(View view) {
                    c.a((c)c.this).v.set(true);
                    b2.q();
                    if (c.a((c)c.this).G.b()) {
                        c.a((c)c.this).G.o();
                    }
                }

                @Override
                public void b(View view) {
                    c.a((c)c.this).v.set(false);
                    c.a((c)c.this).G.a(b2);
                    if (c.a((c)c.this).G.d()) {
                        c.a((c)c.this).G.n();
                    }
                }

                @Override
                public void c(View view) {
                }
            });
            ((FrameLayout)this.a.V.findViewById(16908290)).addView((View)this.b);
        }
        if (this.c == null) {
            this.c = new TTAdDislikeToast((Context)this.a.V);
            ((FrameLayout)this.a.V.findViewById(16908290)).addView((View)this.c);
        }
    }

    private void c() {
        this.c.a(TTAdDislikeToast.getDislikeSendTip());
    }

    public void a() {
        TTAdDislikeToast tTAdDislikeToast = this.c;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.b();
        }
    }

    public void a(b b2) {
        if (this.a.V.isFinishing()) {
            return;
        }
        if (this.a.w.get()) {
            this.c.a(TTAdDislikeToast.getDislikeTip());
            return;
        }
        this.b(b2);
        this.b.a();
    }

    public void b() {
        TTAdDislikeToast tTAdDislikeToast = this.c;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.c();
        }
    }

}

