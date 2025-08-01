/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.Paint
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  java.lang.String
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.component.reward.b;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.e;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.widget.PlayableLoadingView;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;
import java.util.concurrent.atomic.AtomicBoolean;

public class c
extends b {
    public c(a a2) {
        super(a2);
    }

    public static void a(q q2, FrameLayout frameLayout) {
        if (o.b(q2)) {
            c.c(frameLayout);
            return;
        }
        if (o.c(q2)) {
            c.d(frameLayout);
            return;
        }
        c.b(frameLayout);
    }

    public static boolean a(q q2) {
        return o.b(q2) || o.c(q2);
        {
        }
    }

    private static SSWebView b(Context context) {
        SSWebView sSWebView = new SSWebView(context);
        sSWebView.setId(i.t);
        sSWebView.setLayerType(2, null);
        sSWebView.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        return sSWebView;
    }

    private static LinearLayout c(Context context) {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setId(i.u);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setVisibility(8);
        pAGLinearLayout.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        return pAGLinearLayout;
    }

    static void c(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setOrientation(1);
        frameLayout.addView((View)pAGLinearLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        pAGFrameLayout.setId(i.E);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        pAGLinearLayout.addView((View)pAGFrameLayout, (ViewGroup.LayoutParams)layoutParams);
        PAGFrameLayout pAGFrameLayout2 = new PAGFrameLayout(context);
        pAGFrameLayout2.setId(i.j);
        pAGFrameLayout.addView((View)pAGFrameLayout2, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        pAGFrameLayout2.addView((View)c.a(context));
        PAGFrameLayout pAGFrameLayout3 = new PAGFrameLayout(context);
        pAGFrameLayout3.setId(i.q);
        pAGFrameLayout3.setVisibility(8);
        pAGFrameLayout3.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        pAGFrameLayout2.addView((View)pAGFrameLayout3, (ViewGroup.LayoutParams)layoutParams2);
        PAGImageView pAGImageView = new PAGImageView(context);
        pAGImageView.setId(i.r);
        pAGImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        pAGFrameLayout3.addView((View)pAGImageView, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.a.b(pAGFrameLayout);
        PAGFrameLayout pAGFrameLayout4 = new PAGFrameLayout(context);
        pAGFrameLayout4.setId(i.s);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 0.0f;
        pAGLinearLayout.addView((View)pAGFrameLayout4, (ViewGroup.LayoutParams)layoutParams3);
        pAGFrameLayout4.addView((View)c.b(context));
        LinearLayout linearLayout = c.c(context);
        linearLayout.setBackgroundColor(Color.parseColor((String)"#70161823"));
        pAGFrameLayout4.addView((View)linearLayout);
        linearLayout.addView((View)c.d(context));
        com.bytedance.sdk.openadsdk.component.reward.view.a.a(pAGFrameLayout4);
    }

    private static ImageView d(Context context) {
        PAGImageView pAGImageView = new PAGImageView(context);
        pAGImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        pAGImageView.setImageResource(s.d(context, "tt_up_slide"));
        pAGImageView.setId(i.v);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ad.b(context, 18.0f), ad.b(context, 16.0f));
        layoutParams.gravity = 17;
        layoutParams.topMargin = ad.b(context, 45.0f);
        pAGImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        return pAGImageView;
    }

    static void d(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        pAGFrameLayout.setId(i.s);
        frameLayout.addView((View)pAGFrameLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        pAGFrameLayout.addView((View)c.b(context));
        LinearLayout linearLayout = c.c(context);
        linearLayout.setBackgroundColor(Color.parseColor((String)"#99161823"));
        pAGFrameLayout.addView((View)linearLayout);
        linearLayout.addView((View)c.d(context));
        com.bytedance.sdk.openadsdk.component.reward.view.a.a(pAGFrameLayout);
        PAGFrameLayout pAGFrameLayout2 = new PAGFrameLayout(context);
        pAGFrameLayout2.setId(i.E);
        frameLayout.addView((View)pAGFrameLayout2, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        PAGFrameLayout pAGFrameLayout3 = new PAGFrameLayout(context);
        pAGFrameLayout3.setId(i.j);
        pAGFrameLayout2.addView((View)pAGFrameLayout3, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        pAGFrameLayout3.addView((View)c.a(context));
        PAGFrameLayout pAGFrameLayout4 = new PAGFrameLayout(context);
        pAGFrameLayout4.setId(i.q);
        pAGFrameLayout4.setVisibility(8);
        pAGFrameLayout4.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        pAGFrameLayout3.addView((View)pAGFrameLayout4, (ViewGroup.LayoutParams)layoutParams);
        PAGImageView pAGImageView = new PAGImageView(context);
        pAGImageView.setId(i.r);
        pAGImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        pAGFrameLayout4.addView((View)pAGImageView, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.a.b(pAGFrameLayout2);
        PlayableLoadingView playableLoadingView = new PlayableLoadingView(context);
        playableLoadingView.setId(i.F);
        playableLoadingView.setClickable(true);
        playableLoadingView.setFocusable(true);
        frameLayout.addView((View)playableLoadingView, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
    }

    @Override
    public void a(FrameLayout frameLayout) {
    }

    @Override
    public void a(RewardFullBaseLayout rewardFullBaseLayout) {
        c.a(this.b, rewardFullBaseLayout);
    }

    @Override
    public boolean e() {
        return true;
    }

    @Override
    public boolean f() {
        if (o.b(this.a.a)) {
            return true;
        }
        return true ^ o.c(this.a.a);
    }

    @Override
    public void g() {
    }

    @Override
    public RFEndCardBackUpLayout h() {
        return null;
    }

    @Override
    public int k() {
        return 16;
    }

    @Override
    public void n() {
        if (o.b(this.a.a) && this.a.T != null && this.a.T.o != null) {
            if (this.a.T.o.c()) {
                this.a.T.c(0);
                this.a.A.set(true);
            } else {
                this.a.B.set(true);
                this.a(true, false, true, 80);
            }
        }
        if (o.c(this.a.a)) {
            this.a(true, false, true, 70);
        }
    }
}

