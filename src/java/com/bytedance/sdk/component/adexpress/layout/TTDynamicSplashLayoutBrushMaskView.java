/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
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
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.dynamic.a;
import com.bytedance.sdk.component.adexpress.widget.BrushMaskView;
import com.bytedance.sdk.component.utils.s;

public class TTDynamicSplashLayoutBrushMaskView
extends RelativeLayout {
    private Context a;
    private BrushMaskView b;
    private RelativeLayout c;
    private ImageView d;
    private TextView e;
    private FrameLayout f;
    private ImageView g;

    public TTDynamicSplashLayoutBrushMaskView(Context context) {
        super(context);
        this.a = context;
        this.a();
    }

    private void a() {
        ImageView imageView;
        FrameLayout frameLayout;
        BrushMaskView brushMaskView;
        this.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-2, -2));
        this.f = frameLayout = new FrameLayout(this.a);
        frameLayout.setId(a.l);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int)e.a(this.a, 300.0f), (int)e.a(this.a, 60.0f));
        layoutParams.addRule(14);
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.f.setBackgroundResource(s.d(this.a, "tt_interact_round_rect"));
        this.addView((View)this.f);
        this.b = brushMaskView = new BrushMaskView(this.a);
        brushMaskView.setId(a.m);
        this.b.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        this.f.addView((View)this.b);
        this.d = new ImageView(this.a);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int)e.a(this.a, 150.0f), (int)e.a(this.a, 30.0f));
        layoutParams2.leftMargin = (int)e.a(this.a, 40.0f);
        layoutParams2.topMargin = (int)e.a(this.a, 30.0f);
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.d.setBackgroundResource(s.d(this.a, "tt_interact_round_rect"));
        this.f.addView((View)this.d);
        RelativeLayout relativeLayout = new RelativeLayout(this.a);
        relativeLayout.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        this.f.addView((View)relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        relativeLayout.addView((View)linearLayout);
        TextView textView = new TextView(this.a);
        textView.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
        textView.setText(s.b(this.a, "tt_splash_brush_mask_title"));
        textView.setTextColor(-1);
        textView.setTextSize(20.0f);
        linearLayout.addView((View)textView);
        this.e = new TextView(this.a);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = (int)e.a(this.a, 5.0f);
        layoutParams3.leftMargin = (int)e.a(this.a, 20.0f);
        layoutParams3.rightMargin = (int)e.a(this.a, 20.0f);
        this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        this.e.setText(s.b(this.a, "tt_splash_brush_mask_hint"));
        this.e.setTextColor(-1);
        this.e.setTextSize(14.0f);
        linearLayout.addView((View)this.e);
        this.c = new RelativeLayout(this.a);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = (int)e.a(this.a, 40.0f);
        layoutParams4.rightMargin = (int)e.a(this.a, 30.0f);
        this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        this.g = imageView = new ImageView(this.a);
        imageView.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-2, -2));
        this.g.setImageDrawable(s.c(this.a, "tt_splash_hand3"));
        this.c.addView((View)this.g);
        this.addView((View)this.c);
    }

    public RelativeLayout getBrushHandRelativeLayout() {
        return this.c;
    }

    public BrushMaskView getBrushMaskView() {
        return this.b;
    }

    public TextView getBrushView() {
        return this.e;
    }

    public ImageView getFirstStepImage() {
        return this.d;
    }

    public ImageView getImageHand() {
        return this.g;
    }

    public FrameLayout getSplashBrushFl() {
        return this.f;
    }
}

