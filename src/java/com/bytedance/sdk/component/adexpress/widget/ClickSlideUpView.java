/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.AnimatorSet
 *  android.animation.ObjectAnimator
 *  android.animation.TimeInterpolator
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.animation.CycleInterpolator
 *  android.widget.LinearLayout
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.layout.TTDynamicClickSlideUp;
import com.bytedance.sdk.component.adexpress.widget.SlideUpView;

public class ClickSlideUpView
extends SlideUpView {
    private TextView a;
    private TTDynamicClickSlideUp b;
    private AnimatorSet c = new AnimatorSet();

    public ClickSlideUpView(Context context) {
        super(context);
        this.b(context);
    }

    private void b(Context context) {
        this.b = new TTDynamicClickSlideUp(context);
        this.setClipChildren(false);
        this.addView((View)this.b);
        this.a = this.b.getTvButText();
    }

    private void d() {
        LinearLayout linearLayout = this.b.getBgContainer();
        float[] arrf = new float[]{0.0f, e.a(this.getContext(), -3.0f)};
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)linearLayout, (String)"translationY", (float[])arrf);
        objectAnimator.setInterpolator((TimeInterpolator)new CycleInterpolator(1.0f));
        objectAnimator.setDuration(1000L);
        objectAnimator.setRepeatCount(-1);
        ObjectAnimator objectAnimator2 = ObjectAnimator.ofFloat((Object)this.b.getBgContainer(), (String)"alpha", (float[])new float[]{1.0f, 0.8f});
        objectAnimator2.setDuration(1000L);
        objectAnimator2.setInterpolator((TimeInterpolator)new CycleInterpolator(1.0f));
        objectAnimator2.setRepeatCount(-1);
        this.c.playTogether(new Animator[]{objectAnimator, objectAnimator2});
        this.c.setDuration(1000L);
        this.c.start();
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
        this.c.cancel();
    }

    public void setButtonText(String string) {
        if (this.a != null && !TextUtils.isEmpty((CharSequence)string)) {
            this.a.setText((CharSequence)string);
        }
    }

    @Override
    public void setSlideText(String string) {
        if (this.b.getTvButText() != null) {
            if (TextUtils.isEmpty((CharSequence)string)) {
                this.b.getTvButText().setText((CharSequence)"");
                return;
            }
            this.b.getTvButText().setText((CharSequence)string);
        }
    }
}

