/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.layout;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.dynamic.a;
import com.bytedance.sdk.component.adexpress.widget.FlowLightView;
import com.bytedance.sdk.component.utils.s;

public class TTDynamicSplashInteractUnlock
extends RelativeLayout {
    private Context a;
    private RelativeLayout b;
    private TextView c;
    private ImageView d;
    private FlowLightView e;
    private ImageView f;

    public TTDynamicSplashInteractUnlock(Context context) {
        super(context);
        this.a = context;
        this.a();
    }

    private void a() {
        TextView textView;
        RelativeLayout relativeLayout;
        ImageView imageView;
        FlowLightView flowLightView;
        this.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-2, -2));
        this.b = relativeLayout = new RelativeLayout(this.a);
        relativeLayout.setId(a.g);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int)e.a(this.a, 247.0f), (int)e.a(this.a, 56.0f));
        layoutParams.addRule(14);
        this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.b.setBackgroundResource(s.d(this.a, "tt_splash_unlock_btn_bg"));
        this.addView((View)this.b);
        this.d = new ImageView(this.a);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int)e.a(this.a, 48.0f), (int)e.a(this.a, 48.0f));
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        layoutParams2.addRule(20);
        layoutParams2.addRule(15);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.setMarginStart((int)e.a(this.a, 4.0f));
        } else {
            layoutParams2.leftMargin = (int)e.a(this.a, 4.0f);
        }
        this.d.setImageDrawable(s.c(this.a, "tt_splash_unlock_image_go"));
        this.d.setId(a.h);
        this.b.addView((View)this.d);
        this.e = flowLightView = new FlowLightView(this.a);
        flowLightView.setId(a.i);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, (int)e.a(this.a, 24.0f));
        layoutParams3.addRule(15);
        layoutParams3.addRule(16, a.j);
        layoutParams3.addRule(17, a.h);
        layoutParams3.addRule(15);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams3.setMarginStart((int)e.a(this.a, 12.0f));
            layoutParams3.setMarginEnd((int)e.a(this.a, 12.0f));
        } else {
            layoutParams3.leftMargin = (int)e.a(this.a, 12.0f);
            layoutParams3.rightMargin = (int)e.a(this.a, 12.0f);
        }
        this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        this.b.addView((View)this.e);
        this.f = imageView = new ImageView(this.a);
        imageView.setId(a.j);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int)e.a(this.a, 48.0f), (int)e.a(this.a, 48.0f));
        layoutParams4.addRule(21);
        layoutParams4.addRule(15);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams4.setMarginStart((int)e.a(this.a, 2.0f));
            layoutParams4.setMarginEnd((int)e.a(this.a, 4.0f));
        } else {
            layoutParams4.leftMargin = (int)e.a(this.a, 2.0f);
            layoutParams4.rightMargin = (int)e.a(this.a, 4.0f);
        }
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        this.f.setImageDrawable(s.c(this.a, "tt_splash_unlock_icon_empty"));
        this.b.addView((View)this.f);
        this.c = textView = new TextView(this.a);
        textView.setId(a.k);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = (int)e.a(this.a, 12.0f);
        layoutParams5.addRule(14);
        layoutParams5.addRule(3, a.g);
        this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        this.c.setGravity(17);
        this.c.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor((String)"#99000000"));
        this.c.setTextColor(-1);
        this.addView((View)this.c);
    }

    public FlowLightView getFlowLightView() {
        return this.e;
    }

    public RelativeLayout getUnlockBtn() {
        return this.b;
    }

    public ImageView getUnlockEmpty() {
        return this.f;
    }

    public ImageView getUnlockGo() {
        return this.d;
    }

    public TextView getUnlockText() {
        return this.c;
    }
}

