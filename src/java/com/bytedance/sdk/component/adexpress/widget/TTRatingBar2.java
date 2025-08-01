/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.PorterDuff
 *  android.graphics.PorterDuff$Mode
 *  android.graphics.drawable.Drawable
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.View$MeasureSpec
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.LinearLayout
 *  java.lang.Double
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.dynamic.c.j;
import com.bytedance.sdk.component.utils.s;

public class TTRatingBar2
extends FrameLayout {
    private static final int i = 1 + j.b("", 0.0f, true)[1] / 2;
    private static final int j = 3 + j.b("", 0.0f, true)[1] / 2;
    LinearLayout a = new LinearLayout(this.getContext());
    LinearLayout b = new LinearLayout(this.getContext());
    private float c;
    private float d;
    private Drawable e;
    private Drawable f;
    private double g;
    private float h;

    public TTRatingBar2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a.setOrientation(0);
        this.a.setGravity(8388611);
        this.b.setOrientation(0);
        this.b.setGravity(8388611);
        this.e = s.c(context, "tt_star_thick");
        this.f = s.c(context, "tt_star");
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(this.getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int)this.c, (int)this.d));
        imageView.setPadding(1, i, 1, j);
        return imageView;
    }

    public void a(double d2, int n2, int n3, int n4) {
        Context context = this.getContext();
        float f2 = n3;
        this.c = (int)e.c(context, f2);
        this.d = (int)e.c(this.getContext(), f2);
        this.g = d2;
        this.h = n4;
        this.removeAllViews();
        int n5 = 0;
        do {
            if (n5 >= 5) break;
            ImageView imageView = this.getStarImageView();
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setColorFilter(n2, PorterDuff.Mode.SRC_IN);
            imageView.setImageDrawable(this.getStarFillDrawable());
            this.b.addView((View)imageView);
            ++n5;
        } while (true);
        for (int i2 = 0; i2 < 5; ++i2) {
            ImageView imageView = this.getStarImageView();
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setImageDrawable(this.getStarEmptyDrawable());
            this.a.addView((View)imageView);
        }
        this.addView((View)this.a);
        this.addView((View)this.b);
        this.requestLayout();
    }

    public Drawable getStarEmptyDrawable() {
        return this.e;
    }

    public Drawable getStarFillDrawable() {
        return this.f;
    }

    protected void onMeasure(int n2, int n3) {
        super.onMeasure(n2, n3);
        this.a.measure(n2, n3);
        double d2 = this.g;
        float f2 = (int)d2;
        float f3 = this.c;
        double d3 = 1.0f + f2 * f3;
        double d4 = f3 - 2.0f;
        double d5 = (int)d2;
        Double.isNaN((double)d5);
        double d6 = d2 - d5;
        Double.isNaN((double)d4);
        double d7 = d4 * d6;
        Double.isNaN((double)d3);
        double d8 = d3 + d7;
        this.b.measure(View.MeasureSpec.makeMeasureSpec((int)((int)d8), (int)1073741824), View.MeasureSpec.makeMeasureSpec((int)this.a.getMeasuredHeight(), (int)1073741824));
        if (this.h > 0.0f) {
            LinearLayout linearLayout = this.a;
            linearLayout.setPadding(0, (int)((float)linearLayout.getMeasuredHeight() - this.h) / 2, 0, 0);
            this.b.setPadding(0, (int)((float)this.a.getMeasuredHeight() - this.h) / 2, 0, 0);
        }
    }
}

