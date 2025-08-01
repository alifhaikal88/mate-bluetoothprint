/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewGroup$MarginLayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 */
package com.bytedance.sdk.component.adexpress.layout;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.utils.s;

public class TTDynamicClickSlideUp2
extends LinearLayout {
    ImageView a;
    ImageView b;
    ImageView c;
    TextView d;
    private Context e;

    public TTDynamicClickSlideUp2(Context context) {
        super(context);
        this.e = context;
        this.a();
    }

    private void a() {
        this.setGravity(81);
        this.setOrientation(1);
        this.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(this.e);
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, (int)e.a(this.e, 100.0f)));
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        this.addView((View)linearLayout);
        FrameLayout frameLayout = new FrameLayout(this.e);
        frameLayout.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -2));
        this.a = new ImageView(this.e);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int)e.a(this.e, 19.0f), (int)e.a(this.e, 15.0f));
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        layoutParams.gravity = 1;
        this.a.setScaleType(ImageView.ScaleType.FIT_XY);
        this.a.setImageDrawable(s.c(this.e, "tt_white_slide_up"));
        frameLayout.addView((View)this.a);
        this.b = new ImageView(this.e);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int)e.a(this.e, 19.0f), (int)e.a(this.e, 15.0f));
        this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = (int)e.a(this.e, 7.0f);
        this.b.setScaleType(ImageView.ScaleType.FIT_XY);
        this.b.setImageDrawable(s.c(this.e, "tt_white_slide_up"));
        frameLayout.addView((View)this.b);
        this.c = new ImageView(this.e);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int)e.a(this.e, 19.0f), (int)e.a(this.e, 15.0f));
        this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        layoutParams3.gravity = 1;
        layoutParams3.topMargin = (int)e.a(this.e, 14.0f);
        this.c.setScaleType(ImageView.ScaleType.FIT_XY);
        this.c.setImageDrawable(s.c(this.e, "tt_white_slide_up"));
        frameLayout.addView((View)this.c);
        linearLayout.addView((View)frameLayout);
        View view = new View(this.e);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 1.0f;
        view.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        linearLayout.addView(view);
        this.d = new TextView(this.e);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.bottomMargin = (int)e.a(this.e, 5.0f);
        this.d.setLayoutParams((ViewGroup.LayoutParams)marginLayoutParams);
        this.d.setGravity(1);
        this.d.setTextColor(-1);
        this.d.setTextSize(14.0f);
        linearLayout.addView((View)this.d);
    }

    public ImageView getIv1() {
        return this.a;
    }

    public ImageView getIv2() {
        return this.b;
    }

    public ImageView getIv3() {
        return this.c;
    }

    public TextView getTvButText() {
        return this.d;
    }
}

