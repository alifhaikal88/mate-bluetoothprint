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
 *  com.bytedance.sdk.component.adexpress.c.e
 *  com.bytedance.sdk.component.utils.s
 *  java.lang.String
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

public class TTDynamicClickSlideUp
extends LinearLayout {
    LinearLayout a;
    private Context b;
    private TextView c;

    public TTDynamicClickSlideUp(Context context) {
        super(context);
        this.b = context;
        this.a();
    }

    private void a() {
        LinearLayout linearLayout;
        this.setClipChildren(false);
        this.setGravity(81);
        this.setOrientation(1);
        this.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -1));
        this.a = linearLayout = new LinearLayout(this.b);
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams((int)e.a((Context)this.b, (float)46.0f), (int)e.a((Context)this.b, (float)32.0f)));
        this.a.setGravity(17);
        this.a.setOrientation(1);
        this.a.setBackgroundResource(s.d((Context)this.b, (String)"tt_interact_round_rect_stroke"));
        this.addView((View)this.a);
        ImageView imageView = new ImageView(this.b);
        imageView.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
        imageView.setBackgroundResource(s.d((Context)this.b, (String)"tt_splash_slide_up_10"));
        this.a.addView((View)imageView);
        View view = new View(this.b);
        view.setLayoutParams(new ViewGroup.LayoutParams(0, (int)e.a((Context)this.b, (float)4.0f)));
        this.addView(view);
        this.c = new TextView(this.b);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        this.c.setLayoutParams((ViewGroup.LayoutParams)marginLayoutParams);
        this.c.setGravity(1);
        this.c.setTextColor(-1);
        this.c.setTextSize(14.0f);
        this.addView((View)this.c);
    }

    public LinearLayout getBgContainer() {
        return this.a;
    }

    public TextView getTvButText() {
        return this.c;
    }
}

