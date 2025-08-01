/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  com.bytedance.sdk.component.adexpress.c.e
 *  com.bytedance.sdk.component.utils.s
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.layout;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.dynamic.a;
import com.bytedance.sdk.component.utils.s;

public class TTDynamicSplashSlideUp5
extends RelativeLayout {
    private Context a;

    public TTDynamicSplashSlideUp5(Context context) {
        super(context);
        this.a = context;
        this.a();
    }

    private void a() {
        this.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        this.setGravity(15);
        this.setClipChildren(false);
        this.setClipToPadding(false);
        RelativeLayout relativeLayout = new RelativeLayout(this.a);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int)e.a((Context)this.a, (float)255.0f), -1);
        layoutParams.addRule(13);
        relativeLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        relativeLayout.setPadding((int)e.a((Context)this.a, (float)60.0f), 0, 0, 0);
        relativeLayout.setClipChildren(false);
        relativeLayout.setClipToPadding(false);
        this.addView((View)relativeLayout);
        ImageView imageView = new ImageView(this.a);
        imageView.setId(a.n);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int)e.a((Context)this.a, (float)80.0f), (int)e.a((Context)this.a, (float)80.0f));
        layoutParams2.addRule(9);
        layoutParams2.addRule(12);
        layoutParams2.bottomMargin = -((int)e.a((Context)this.a, (float)40.0f));
        imageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        imageView.setAlpha(0);
        imageView.setBackgroundResource(s.d((Context)this.a, (String)"tt_splash_slide_up_circle"));
        relativeLayout.addView((View)imageView);
        ImageView imageView2 = new ImageView(this.a);
        imageView2.setId(a.p);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int)e.a((Context)this.a, (float)16.0f), (int)e.a((Context)this.a, (float)0.0f));
        layoutParams3.addRule(9);
        layoutParams3.addRule(12);
        layoutParams3.leftMargin = (int)e.a((Context)this.a, (float)36.0f);
        imageView2.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        imageView2.setBackgroundResource(s.d((Context)this.a, (String)"tt_splash_slide_up_bg"));
        relativeLayout.addView((View)imageView2);
        ImageView imageView3 = new ImageView(this.a);
        imageView3.setId(a.o);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int)e.a((Context)this.a, (float)160.0f), (int)e.a((Context)this.a, (float)120.0f));
        layoutParams4.addRule(12);
        layoutParams4.leftMargin = (int)e.a((Context)this.a, (float)35.0f);
        layoutParams4.bottomMargin = -((int)e.a((Context)this.a, (float)40.0f));
        imageView3.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        imageView3.setAlpha(0);
        imageView3.setBackgroundResource(s.d((Context)this.a, (String)"tt_splash_slide_up_finger"));
        relativeLayout.addView((View)imageView3);
        TextView textView = new TextView(this.a);
        textView.setId(a.s);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, (int)e.a((Context)this.a, (float)20.0f));
        layoutParams5.addRule(12);
        layoutParams5.bottomMargin = -((int)e.a((Context)this.a, (float)95.0f));
        textView.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        textView.setTextColor(-1);
        textView.setTextSize(14.0f);
        textView.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor((String)"#99000000"));
        textView.setGravity(1);
        this.addView((View)textView);
    }
}

