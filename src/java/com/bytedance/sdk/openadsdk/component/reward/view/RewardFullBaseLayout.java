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
 */
package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;

public class RewardFullBaseLayout
extends PAGFrameLayout {
    public RewardFullBaseLayout(Context context) {
        super(context);
    }

    private void a(View view, ViewGroup viewGroup) {
        if (view != null) {
            viewGroup.addView(view, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void a(b b2) {
        b2.a(this);
        RFEndCardBackUpLayout rFEndCardBackUpLayout = b2.h();
        if (rFEndCardBackUpLayout != null) {
            this.addView((View)rFEndCardBackUpLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        }
        this.a(b2.i(), (ViewGroup)this);
        this.a(b2.j(), (ViewGroup)this);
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

