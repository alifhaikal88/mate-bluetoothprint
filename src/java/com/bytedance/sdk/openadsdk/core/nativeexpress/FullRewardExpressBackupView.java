/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.c;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.model.m;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.ad;

public class FullRewardExpressBackupView
extends BackupView {
    private FrameLayout a;
    private NativeExpressView m;
    private FrameLayout n;

    public FullRewardExpressBackupView(Context context) {
        super(context);
        this.b = context;
    }

    private void b() {
        this.g = ad.b(this.b, (float)this.m.getExpectExpressWidth());
        this.h = ad.b(this.b, (float)this.m.getExpectExpressWidth());
        ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.g, this.h);
        }
        layoutParams.width = this.g;
        layoutParams.height = this.h;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams)layoutParams).gravity = 17;
        }
        this.setLayoutParams(layoutParams);
        this.c.B();
        this.c();
    }

    private void c() {
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(this.b);
        this.a = pAGFrameLayout;
        this.addView((View)pAGFrameLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        PAGFrameLayout pAGFrameLayout2 = new PAGFrameLayout(this.b);
        this.n = pAGFrameLayout2;
        this.a.addView((View)pAGFrameLayout2, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        this.n.removeAllViews();
    }

    @Override
    protected void a(View view, int n2, m m2) {
        NativeExpressView nativeExpressView = this.m;
        if (nativeExpressView != null) {
            nativeExpressView.a(view, n2, m2);
        }
    }

    public void a(q q2, NativeExpressView nativeExpressView) {
        l.b("FullRewardExpressBackupView", "show backup view");
        if (q2 == null) {
            return;
        }
        this.setBackgroundColor(-1);
        this.c = q2;
        this.m = nativeExpressView;
        this.f = q2.aS() == 7 ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.b();
        this.m.addView((View)this, new ViewGroup.LayoutParams(-2, -2));
    }

    public View getBackupContainerBackgroundView() {
        return this.a;
    }

    public FrameLayout getVideoContainer() {
        return this.n;
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

