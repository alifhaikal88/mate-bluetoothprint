/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.b.c;
import com.bytedance.sdk.component.adexpress.b.d;
import com.bytedance.sdk.component.adexpress.b.n;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.r;
import com.bytedance.sdk.openadsdk.core.nativeexpress.FullRewardExpressBackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.l;
import com.bytedance.sdk.openadsdk.core.nativeexpress.p;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ad;

public class FullRewardExpressView
extends NativeExpressView {
    public static float a = 100.0f;
    l b;
    FullRewardExpressBackupView c;

    public FullRewardExpressView(a a2, AdSlot adSlot, String string) {
        super((Context)a2.V, a2.a, adSlot, string, a2.d);
    }

    private void c(n n2) {
        if (n2 == null) {
            return;
        }
        double d2 = n2.f();
        double d3 = n2.g();
        double d4 = n2.h();
        double d5 = n2.i();
        int n3 = ad.b(this.g, (float)d2);
        int n4 = ad.b(this.g, (float)d3);
        int n5 = ad.b(this.g, (float)d4);
        int n6 = ad.b(this.g, (float)d5);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("vW x vH =");
        stringBuilder.append(d4);
        stringBuilder.append("x");
        stringBuilder.append(d5);
        com.bytedance.sdk.component.utils.l.b("ExpressView", stringBuilder.toString());
        if (d5 != 0.0) {
            if (d4 == 0.0) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)this.k.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(n5, n6);
            }
            layoutParams.width = n5;
            layoutParams.height = n6;
            layoutParams.topMargin = n4;
            layoutParams.leftMargin = n3;
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
            }
            this.k.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        }
    }

    private void h() {
        this.setBackupListener(new c(){

            @Override
            public boolean a(ViewGroup viewGroup, int n2) {
                try {
                    ((NativeExpressView)viewGroup).m();
                    FullRewardExpressView.this.c = new FullRewardExpressBackupView(viewGroup.getContext());
                    FullRewardExpressView.this.c.a(FullRewardExpressView.this.j, (NativeExpressView)viewGroup);
                    return true;
                }
                catch (Exception exception) {
                    return false;
                }
            }
        });
    }

    @Override
    public void a() {
        com.bytedance.sdk.component.utils.l.b("TTAD.FRExpressView", "onSkipVideo");
        l l2 = this.b;
        if (l2 != null) {
            l2.a();
        }
    }

    @Override
    public void a(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onChangeVideoState,stateType:");
        stringBuilder.append(n2);
        com.bytedance.sdk.component.utils.l.b("TTAD.FRExpressView", stringBuilder.toString());
        l l2 = this.b;
        if (l2 != null) {
            l2.a(n2);
        }
    }

    @Override
    public void a(View view, int n2, com.bytedance.sdk.component.adexpress.c c2) {
        if (n2 != -1 && c2 != null && n2 == 3) {
            this.e();
            return;
        }
        super.a(view, n2, c2);
    }

    @Override
    public void a(d<? extends View> d2, n n2) {
        p p2;
        if (this.j != null && this.j.bd()) {
            super.a(d2, n2);
            return;
        }
        if (d2 instanceof p && (p2 = (p)((Object)d2)).q() != null) {
            p2.q().a(this);
        }
        if (n2 != null && n2.c()) {
            this.b(n2);
        }
        super.a(d2, n2);
    }

    @Override
    public void a(boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onMuteVideo,mute:");
        stringBuilder.append(bl);
        com.bytedance.sdk.component.utils.l.b("TTAD.FRExpressView", stringBuilder.toString());
        l l2 = this.b;
        if (l2 != null) {
            l2.a(bl);
        }
        this.setSoundMute(bl);
    }

    @Override
    protected boolean a(n n2) {
        if (this.j instanceof r && ((r)this.j).bw() && n2.c() && n2.b() == 1) {
            return false;
        }
        return super.a(n2);
    }

    @Override
    public void b() {
        l l2 = this.b;
        if (l2 != null) {
            l2.b();
        }
    }

    @Override
    public void b(int n2) {
        l l2 = this.b;
        if (l2 != null) {
            l2.b(n2);
        }
    }

    public void b(final n n2) {
        if (n2 == null) {
            return;
        }
        aa.a(new Runnable(){

            public void run() {
                FullRewardExpressView.this.c(n2);
            }
        });
    }

    @Override
    public long c() {
        l l2 = this.b;
        if (l2 != null) {
            return l2.c();
        }
        return 0L;
    }

    @Override
    public int d() {
        l l2 = this.b;
        if (l2 != null) {
            return l2.d();
        }
        return 0;
    }

    @Override
    public void e() {
        l l2 = this.b;
        if (l2 != null) {
            l2.e();
        }
    }

    @Override
    protected void g() {
        this.m = true;
        this.k = new FrameLayout(this.g);
        this.addView((View)this.k, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        super.g();
        SSWebView sSWebView = this.getWebView();
        if (sSWebView != null) {
            sSWebView.setBackgroundColor(0);
        }
        this.h();
    }

    public View getBackupContainerBackgroundView() {
        if (this.n()) {
            return this.c.getBackupContainerBackgroundView();
        }
        return null;
    }

    public FrameLayout getVideoFrameLayout() {
        if (this.n()) {
            return this.c.getVideoContainer();
        }
        return this.k;
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setExpressVideoListenerProxy(l l2) {
        this.b = l2;
    }

}

