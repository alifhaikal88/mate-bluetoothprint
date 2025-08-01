/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 *  com.bytedance.sdk.component.adexpress.c.e
 *  com.bytedance.sdk.component.adexpress.layout.a
 *  com.bytedance.sdk.component.utils.s
 *  java.lang.CharSequence
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.layout;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.layout.a;
import com.bytedance.sdk.component.utils.s;

public class TTHandShake
extends LinearLayout
implements a {
    private Context a;
    private LinearLayout b;
    private ImageView c;
    private TextView d;
    private TextView e;

    public TTHandShake(Context context) {
        super(context);
        this.a = context;
        this.a();
    }

    private void a() {
        ImageView imageView;
        this.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
        this.setOrientation(1);
        this.b = new LinearLayout(this.a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int)e.a((Context)this.a, (float)110.0f), (int)e.a((Context)this.a, (float)110.0f));
        this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        layoutParams.gravity = 17;
        this.b.setGravity(17);
        this.b.setOrientation(1);
        this.addView((View)this.b);
        this.c = imageView = new ImageView(this.a);
        imageView.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams((int)e.a((Context)this.a, (float)60.0f), (int)e.a((Context)this.a, (float)60.0f)));
        this.c.setImageDrawable(s.c((Context)this.a, (String)"tt_splash_rock"));
        this.b.addView((View)this.c);
        this.d = new TextView(this.a);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        this.d.setSingleLine(true);
        this.d.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.d.setTextColor(-1);
        this.d.setText((CharSequence)"Shake it");
        this.d.setTextSize(14.0f);
        this.d.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor((String)"#99000000"));
        this.b.addView((View)this.d);
        this.e = new TextView(this.a);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        layoutParams3.gravity = 17;
        layoutParams3.topMargin = (int)e.a((Context)this.a, (float)12.0f);
        this.e.setTextColor(-1);
        this.e.setText((CharSequence)"Go to details page or third-party application");
        this.e.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor((String)"#99000000"));
        this.addView((View)this.e);
    }

    public LinearLayout getHandContainer() {
        return this.b;
    }

    public ImageView getRockImg() {
        return this.c;
    }

    public TextView getRockText() {
        return this.e;
    }

    public TextView getRockTopText() {
        return this.d;
    }
}

