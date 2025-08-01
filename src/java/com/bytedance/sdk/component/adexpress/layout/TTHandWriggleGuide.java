/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.Typeface
 *  android.graphics.drawable.Drawable
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 *  com.bytedance.sdk.component.adexpress.widget.WriggleGuideView
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.layout;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.widget.WriggleGuideView;
import com.bytedance.sdk.component.utils.s;

public class TTHandWriggleGuide
extends LinearLayout {
    private Context a;
    private LinearLayout b;
    private WriggleGuideView c;
    private ImageView d;
    private TextView e;
    private TextView f;

    public TTHandWriggleGuide(Context context) {
        super(context);
        this.a = context;
        this.a();
    }

    private void a() {
        ImageView imageView;
        WriggleGuideView wriggleGuideView;
        this.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
        this.setOrientation(1);
        this.b = new LinearLayout(this.a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int)e.a(this.a, 110.0f), (int)e.a(this.a, 110.0f));
        layoutParams.gravity = 17;
        this.b.setBottom((int)e.a(this.a, 4.0f));
        this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.b.setGravity(17);
        this.b.setOrientation(1);
        this.addView((View)this.b);
        this.c = wriggleGuideView = new WriggleGuideView(this.a);
        wriggleGuideView.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams((int)e.a(this.a, 60.0f), (int)e.a(this.a, 20.0f)));
        this.b.addView((View)this.c);
        this.d = imageView = new ImageView(this.a);
        imageView.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams((int)e.a(this.a, 60.0f), (int)e.a(this.a, 60.0f)));
        this.d.setImageDrawable(s.c(this.a, "tt_splash_twist"));
        this.b.addView((View)this.d);
        this.e = new TextView(this.a);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        this.e.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.e.setSingleLine(true);
        this.e.setTextColor(-1);
        this.e.setText(s.b(this.a, "tt_splash_wriggle_top_text"));
        this.e.setTextSize(18.0f);
        this.e.setTypeface(null, 1);
        this.e.setShadowLayer(2.0f, 0.0f, 1.0f, Color.parseColor((String)"#4D000000"));
        this.addView((View)this.e);
        this.f = new TextView(this.a);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        this.f.setSingleLine(true);
        this.f.setTextColor(-1);
        this.f.setText(s.b(this.a, "tt_splash_wriggle_text"));
        this.f.setTextSize(14.0f);
        this.f.setTypeface(null, 1);
        this.f.setShadowLayer(2.0f, 0.0f, 1.0f, Color.parseColor((String)"#4D000000"));
        this.addView((View)this.f);
    }

    public TextView getBarText() {
        return this.f;
    }

    public WriggleGuideView getProgressImg() {
        return this.c;
    }

    public ImageView getTopImage() {
        return this.d;
    }

    public TextView getTopText() {
        return this.e;
    }

    public LinearLayout getWriggleLayout() {
        return this.b;
    }
}

