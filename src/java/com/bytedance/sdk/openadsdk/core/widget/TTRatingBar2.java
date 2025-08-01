/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.View$MeasureSpec
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.LinearLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  java.lang.Double
 */
package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.utils.ad;

public class TTRatingBar2
extends PAGFrameLayout {
    private static int f = -1;
    private static int g;
    private static int h;
    private static int i;
    private float a;
    private float b;
    private Drawable c;
    private Drawable d;
    private double e;
    private LinearLayout j;
    private LinearLayout k;

    public TTRatingBar2(Context context) {
        super(context);
        this.a();
    }

    public TTRatingBar2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a();
    }

    private void a() {
        Context context = this.getContext();
        this.j = new LinearLayout(context);
        this.k = new LinearLayout(context);
        this.j.setOrientation(0);
        this.j.setGravity(8388611);
        this.k.setOrientation(0);
        this.k.setGravity(8388611);
        if (f < 0) {
            int n2;
            f = n2 = (int)ad.a(context, 1.0f, false);
            h = n2;
            i = (int)ad.a(context, 3.0f, false);
        }
        this.c = s.c(context, "tt_star_thick");
        this.d = s.c(context, "tt_star");
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(this.getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int)this.a, (int)this.b));
        imageView.setPadding(f, g, h, i);
        return imageView;
    }

    public void a(double d2, int n2, int n3) {
        Context context = this.getContext();
        float f2 = n3;
        this.a = (int)ad.a(context, f2, false);
        this.b = (int)ad.a(this.getContext(), f2, false);
        this.e = d2;
        this.j.removeAllViews();
        this.k.removeAllViews();
        this.removeAllViews();
        int n4 = 0;
        do {
            if (n4 >= 5) break;
            ImageView imageView = this.getStarImageView();
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setColorFilter(n2);
            imageView.setImageDrawable(this.getStarFillDrawable());
            this.k.addView((View)imageView);
            ++n4;
        } while (true);
        for (int i2 = 0; i2 < 5; ++i2) {
            ImageView imageView = this.getStarImageView();
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setImageDrawable(this.getStarEmptyDrawable());
            this.j.addView((View)imageView);
        }
        this.addView((View)this.j);
        this.addView((View)this.k);
        this.requestLayout();
    }

    public Drawable getStarEmptyDrawable() {
        return this.c;
    }

    public Drawable getStarFillDrawable() {
        return this.d;
    }

    protected void onMeasure(int n2, int n3) {
        super.onMeasure(n2, n3);
        this.j.measure(n2, n3);
        double d2 = this.e;
        float f2 = (int)d2;
        float f3 = this.a;
        float f4 = f2 * f3;
        int n4 = f;
        double d3 = f4 + (float)n4;
        double d4 = f3 - (float)(n4 + h);
        double d5 = (int)d2;
        Double.isNaN((double)d5);
        double d6 = d2 - d5;
        Double.isNaN((double)d4);
        double d7 = d4 * d6;
        Double.isNaN((double)d3);
        double d8 = d3 + d7;
        this.k.measure(View.MeasureSpec.makeMeasureSpec((int)((int)d8), (int)1073741824), View.MeasureSpec.makeMeasureSpec((int)this.j.getMeasuredHeight(), (int)1073741824));
    }
}

