/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.View$MeasureSpec
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 */
package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;

public class RatioImageView
extends PAGImageView {
    private float a;

    public RatioImageView(Context context) {
        this(context, null);
    }

    public RatioImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        int n4 = View.MeasureSpec.getMode((int)n2);
        int n5 = View.MeasureSpec.getSize((int)n2);
        int n6 = View.MeasureSpec.getMode((int)n3);
        int n7 = View.MeasureSpec.getSize((int)n3);
        int n8 = this.getLayoutParams().width;
        int n9 = this.getLayoutParams().height;
        float f2 = this.a;
        if (f2 > 0.0f) {
            if (n8 == -2) {
                n5 = (int)(f2 * (float)n7);
                n4 = 1073741824;
            } else if (n9 == -2) {
                n7 = (int)((float)n5 / f2);
                n6 = 1073741824;
            }
        }
        this.setMeasuredDimension(View.MeasureSpec.makeMeasureSpec((int)n5, (int)n4), View.MeasureSpec.makeMeasureSpec((int)n7, (int)n6));
    }

    public void setRatio(float f2) {
        this.a = f2;
    }
}

