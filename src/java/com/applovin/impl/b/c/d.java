/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ScrollView
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$dimen
 */
package com.applovin.impl.b.c;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import com.applovin.sdk.R;

public class d
extends FrameLayout {
    public d(Context context) {
        super(context);
    }

    protected void a() {
        int n2 = this.getResources().getDimensionPixelSize(R.dimen.applovin_sdk_consentFlowGdprControlsViewHeight);
        ViewGroup.LayoutParams layoutParams = this.getControlsView().getLayoutParams();
        layoutParams.height = n2;
        this.getControlsView().setLayoutParams(layoutParams);
        ScrollView scrollView = this.getScrollView();
        if (scrollView == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams)scrollView.getLayoutParams();
        layoutParams2.setMargins(layoutParams2.leftMargin, layoutParams2.topMargin, layoutParams2.rightMargin, n2);
    }

    protected ViewGroup getControlsView() {
        return null;
    }

    protected ScrollView getScrollView() {
        return null;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

