/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.AnimationDrawable
 *  android.graphics.drawable.Drawable
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.utils.s;

public class SlideUp3DView
extends FrameLayout {
    private Context a;
    private ImageView b;
    private TextView c;
    private TextView d;
    private AnimationDrawable e;

    public SlideUp3DView(Context context) {
        super(context);
        this.a = context;
        this.a();
    }

    private void a(int n2, String string) {
        this.e.addFrame(s.c(this.a, string), n2);
    }

    private void d() {
        this.e = new AnimationDrawable();
        this.a(100, "tt_slide_up_1");
        this.a(100, "tt_slide_up_2");
        this.a(100, "tt_slide_up_3");
        this.a(100, "tt_slide_up_4");
        this.a(100, "tt_slide_up_5");
        this.a(100, "tt_slide_up_6");
        this.a(100, "tt_slide_up_7");
        this.a(100, "tt_slide_up_8");
        this.a(100, "tt_slide_up_9");
        this.a(100, "tt_slide_up_10");
        this.a(120, "tt_slide_up_11");
        this.a(120, "tt_slide_up_12");
        this.a(120, "tt_slide_up_13");
        this.a(120, "tt_slide_up_14");
        this.a(120, "tt_slide_up_15");
        this.e.setOneShot(false);
    }

    public void a() {
        this.b = new ImageView(this.a);
        this.d = new TextView(this.a);
        this.c = new TextView(this.a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int)e.a(this.a, 200.0f), (int)e.a(this.a, 200.0f));
        layoutParams.gravity = 49;
        layoutParams.bottomMargin = (int)e.a(this.a, 70.0f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = (int)e.a(this.a, 25.0f);
        this.d.setText(s.b(this.a, "tt_slide_up_3d"));
        this.d.setTextColor(-1);
        this.d.setTextSize(24.0f);
        this.d.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor((String)"#59000000"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        this.c.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor((String)"#59000000"));
        this.c.setTextColor(-1);
        this.c.setTextSize(14.0f);
        this.addView((View)this.b, (ViewGroup.LayoutParams)layoutParams);
        if (!d.b()) {
            this.addView((View)this.d, (ViewGroup.LayoutParams)layoutParams2);
        }
        this.addView((View)this.c, (ViewGroup.LayoutParams)layoutParams3);
    }

    public void b() {
        if (this.e == null) {
            this.d();
        }
        this.b.setImageDrawable((Drawable)this.e);
        this.e.start();
    }

    public void c() {
        AnimationDrawable animationDrawable = this.e;
        if (animationDrawable != null) {
            animationDrawable.stop();
            this.e = null;
        }
    }

    public void setGuideText(String string) {
        this.c.setText((CharSequence)string);
    }
}

