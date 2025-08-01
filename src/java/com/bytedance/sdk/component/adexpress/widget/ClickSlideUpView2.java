/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.AnimatorSet
 *  android.animation.ObjectAnimator
 *  android.animation.TimeInterpolator
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.PorterDuff
 *  android.graphics.PorterDuff$Mode
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.animation.LinearInterpolator
 *  android.widget.ImageView
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.layout.TTDynamicClickSlideUp2;
import com.bytedance.sdk.component.adexpress.widget.SlideUpView;

public class ClickSlideUpView2
extends SlideUpView {
    private TextView a;
    private ImageView b;
    private ImageView c;
    private ImageView d;
    private int e;
    private AnimatorSet f = new AnimatorSet();

    public ClickSlideUpView2(Context context) {
        super(context);
        this.b(context);
    }

    private void b(Context context) {
        TTDynamicClickSlideUp2 tTDynamicClickSlideUp2 = new TTDynamicClickSlideUp2(context);
        this.addView((View)tTDynamicClickSlideUp2);
        this.b = tTDynamicClickSlideUp2.getIv1();
        this.c = tTDynamicClickSlideUp2.getIv2();
        this.d = tTDynamicClickSlideUp2.getIv3();
        this.a = tTDynamicClickSlideUp2.getTvButText();
    }

    private void d() {
        ObjectAnimator objectAnimator = ObjectAnimator.ofInt((Object)((Object)this), (String)"alphaColor", (int[])new int[]{0, 60});
        objectAnimator.setInterpolator((TimeInterpolator)new LinearInterpolator());
        objectAnimator.setDuration(2000L);
        objectAnimator.setRepeatCount(-1);
        objectAnimator.start();
    }

    @Override
    public void a() {
        this.d();
    }

    @Override
    protected void a(Context context) {
    }

    @Override
    public void b() {
        this.f.cancel();
    }

    public float getAlphaColor() {
        return this.e;
    }

    public void setAlphaColor(int n2) {
        if (n2 >= 0 && n2 <= 60) {
            int n3 = n2 + 195;
            this.d.setColorFilter(Color.rgb((int)n3, (int)n3, (int)n3), PorterDuff.Mode.SRC_IN);
            int n4 = 195 + (n2 + 20) % 60;
            this.c.setColorFilter(Color.rgb((int)n4, (int)n4, (int)n4), PorterDuff.Mode.SRC_IN);
            int n5 = 195 + (n2 + 40) % 60;
            this.b.setColorFilter(Color.rgb((int)n5, (int)n5, (int)n5), PorterDuff.Mode.SRC_IN);
        }
    }

    public void setButtonText(String string) {
        if (this.a != null && !TextUtils.isEmpty((CharSequence)string)) {
            this.a.setText((CharSequence)string);
        }
    }
}

