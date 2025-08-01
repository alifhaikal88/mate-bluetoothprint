/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.AnimatorSet
 *  android.animation.ObjectAnimator
 *  android.animation.TimeInterpolator
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.animation.AccelerateDecelerateInterpolator
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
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
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.widget.RingProgressView;
import com.bytedance.sdk.component.utils.s;

public class CircleLongPressView
extends FrameLayout {
    private Context a;
    private ImageView b;
    private ImageView c;
    private TextView d;
    private RingProgressView e;
    private AnimatorSet f = new AnimatorSet();

    public CircleLongPressView(Context context) {
        super(context);
        this.a = context;
        this.e();
        this.f();
    }

    private void e() {
        ImageView imageView;
        TextView textView;
        ImageView imageView2;
        FrameLayout frameLayout = new FrameLayout(this.a);
        this.e = new RingProgressView(this.a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int)e.a(this.a, 95.0f), (int)e.a(this.a, 95.0f));
        layoutParams.gravity = 17;
        frameLayout.addView((View)this.e, (ViewGroup.LayoutParams)layoutParams);
        this.b = imageView = new ImageView(this.a);
        imageView.setImageResource(s.d(this.a, "tt_interact_circle"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int)e.a(this.a, 75.0f), (int)e.a(this.a, 75.0f));
        layoutParams2.gravity = 17;
        frameLayout.addView((View)this.b, (ViewGroup.LayoutParams)layoutParams2);
        this.c = imageView2 = new ImageView(this.a);
        imageView2.setImageResource(s.d(this.a, "tt_interact_oval"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int)e.a(this.a, 63.0f), (int)e.a(this.a, 63.0f));
        layoutParams3.gravity = 17;
        frameLayout.addView((View)this.c, (ViewGroup.LayoutParams)layoutParams3);
        this.addView((View)frameLayout);
        this.d = textView = new TextView(this.a);
        textView.setTextColor(-1);
        this.d.setMaxLines(1);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 81;
        this.addView((View)this.d, (ViewGroup.LayoutParams)layoutParams4);
    }

    private void f() {
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)this.c, (String)"scaleX", (float[])new float[]{1.0f, 0.9f});
        objectAnimator.setRepeatCount(-1);
        objectAnimator.setInterpolator((TimeInterpolator)new AccelerateDecelerateInterpolator());
        objectAnimator.setRepeatMode(2);
        ObjectAnimator objectAnimator2 = ObjectAnimator.ofFloat((Object)this.c, (String)"scaleY", (float[])new float[]{1.0f, 0.9f});
        objectAnimator2.setRepeatCount(-1);
        objectAnimator2.setRepeatMode(2);
        objectAnimator2.setInterpolator((TimeInterpolator)new AccelerateDecelerateInterpolator());
        this.f.setDuration(800L);
        this.f.playTogether(new Animator[]{objectAnimator, objectAnimator2});
    }

    public void a() {
        this.f.start();
    }

    public void b() {
        this.f.cancel();
    }

    public void c() {
        this.e.a();
    }

    public void d() {
        this.e.b();
        this.e.c();
    }

    public void setGuideText(String string) {
        this.d.setText((CharSequence)string);
    }
}

