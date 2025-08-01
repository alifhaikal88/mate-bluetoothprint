/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewGroup$MarginLayoutParams
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 */
package com.bytedance.sdk.component.adexpress.layout;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.utils.s;

public class TTDynamicHandShake
extends LinearLayout {
    TextView a;
    private Context b;

    public TTDynamicHandShake(Context context) {
        super(context);
        this.b = context;
        this.a();
    }

    private void a() {
        this.setGravity(17);
        this.setOrientation(0);
        this.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
        this.setBackgroundResource(s.d(this.b, "tt_splash_unlock_btn_bg"));
        this.setPadding((int)e.a(this.b, 38.0f), (int)e.a(this.b, 20.0f), (int)e.a(this.b, 38.0f), (int)e.a(this.b, 20.0f));
        ImageView imageView = new ImageView(this.b);
        imageView.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
        imageView.setBackgroundResource(s.d(this.b, "tt_splash_shake_hand"));
        this.addView((View)imageView);
        this.a = new TextView(this.b);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.leftMargin = (int)e.a(this.b, 8.0f);
        this.a.setLayoutParams((ViewGroup.LayoutParams)marginLayoutParams);
        this.a.setTextColor(-1);
        this.a.setTextSize(17.0f);
        this.addView((View)this.a);
    }

    public TextView getTvButText() {
        return this.a;
    }
}

