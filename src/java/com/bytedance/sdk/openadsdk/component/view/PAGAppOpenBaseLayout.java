/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.widget.TextView
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 */
package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.component.view.ButtonFlash;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenTopBarView;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.DSPAdChoice;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;

public class PAGAppOpenBaseLayout
extends PAGRelativeLayout {
    PAGImageView a;
    PAGFrameLayout b;
    PAGImageView c;
    PAGTextView d;
    ButtonFlash e;
    PAGLinearLayout f;
    TTRoundRectImageView g;
    PAGTextView h;
    final PAGAppOpenTopBarView i;
    TTRoundRectImageView j;
    PAGTextView k;
    PAGTextView l;
    DSPAdChoice m;

    public PAGAppOpenBaseLayout(Context context) {
        super(context);
        this.i = new PAGAppOpenTopBarView(context);
    }

    public PAGTextView getAdLogo() {
        return this.d;
    }

    public TTRoundRectImageView getAppIcon() {
        return this.g;
    }

    public PAGTextView getAppName() {
        return this.h;
    }

    public PAGImageView getBackImage() {
        return this.a;
    }

    public ButtonFlash getClickButton() {
        return this.e;
    }

    public PAGTextView getContent() {
        return this.l;
    }

    public DSPAdChoice getDspAdChoice() {
        return this.m;
    }

    public TTRoundRectImageView getIconOnlyView() {
        return this.j;
    }

    public PAGImageView getImageView() {
        return this.c;
    }

    public PAGTextView getTitle() {
        return this.k;
    }

    public TextView getTopDisLike() {
        PAGAppOpenTopBarView pAGAppOpenTopBarView = this.i;
        if (pAGAppOpenTopBarView != null) {
            return pAGAppOpenTopBarView.getTopDislike();
        }
        return null;
    }

    public TextView getTopSkip() {
        PAGAppOpenTopBarView pAGAppOpenTopBarView = this.i;
        if (pAGAppOpenTopBarView != null) {
            return pAGAppOpenTopBarView.getTopSkip();
        }
        return null;
    }

    public PAGLinearLayout getUserInfo() {
        return this.f;
    }

    public PAGFrameLayout getVideoContainer() {
        return this.b;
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

