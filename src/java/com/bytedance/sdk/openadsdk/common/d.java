/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.Animator$AnimatorListener
 *  android.animation.AnimatorListenerAdapter
 *  android.animation.AnimatorSet
 *  android.animation.AnimatorSet$Builder
 *  android.animation.ObjectAnimator
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 *  com.bytedance.sdk.openadsdk.common.e
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Locale
 */
package com.bytedance.sdk.openadsdk.common;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.common.e;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.p;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.k.c;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.Locale;

public class d
extends e {
    AnimatorSet a;
    private TextView h;
    private TextView i;
    private PAGProgressBar j;
    private TextView k;
    private FrameLayout l;
    private int m = 0;

    public d(Context context, String string, String[] arrstring, n n2, p p2) {
        super(context, string, arrstring, n2, p2);
    }

    private ObjectAnimator a(TextView textView) {
        int n2 = this.l.getHeight();
        float[] arrf = new float[]{0.0f, -n2};
        return ObjectAnimator.ofFloat((Object)textView, (String)"translationY", (float[])arrf);
    }

    private ObjectAnimator b(final TextView textView) {
        int n2 = this.l.getHeight();
        float[] arrf = new float[]{n2 + ad.b(this.f, 10.0f), 0.0f};
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)textView, (String)"translationY", (float[])arrf);
        objectAnimator.addListener((Animator.AnimatorListener)new AnimatorListenerAdapter(){

            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (d.this.d != null && d.this.d.length >= 2 && d.this.l != null) {
                    d.this.b(2000);
                    d.this.g();
                }
            }

            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                TextView textView2 = textView;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
            }
        });
        return objectAnimator;
    }

    private void b(int n2) {
        FrameLayout frameLayout = this.l;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            this.l.postDelayed(new Runnable(){

                public void run() {
                    if (d.this.a == null) {
                        AnimatorSet animatorSet = d.this.a = new AnimatorSet();
                        d d2 = d.this;
                        AnimatorSet.Builder builder = animatorSet.play((Animator)d2.a(d2.h));
                        d d3 = d.this;
                        builder.with((Animator)d3.b(d3.i));
                        d.this.a.setDuration(500L);
                    }
                    d.this.a.start();
                }
            }, (long)n2);
        }
    }

    private View f() {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(this.f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        pAGLinearLayout.setGravity(17);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        int n2 = ad.b(this.f, 68.0f);
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(this.f);
        pAGLinearLayout.addView((View)tTRoundRectImageView, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(n2, n2));
        PAGTextView pAGTextView = new PAGTextView(this.f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(ad.b(this.f, 170.0f), -2);
        layoutParams2.topMargin = ad.b(this.f, 8.0f);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setGravity(17);
        pAGTextView.setMaxWidth(ad.b(this.f, 150.0f));
        pAGTextView.setMaxLines(2);
        pAGTextView.setTextColor(Color.parseColor((String)"#222222"));
        pAGTextView.setTextSize(18.0f);
        pAGLinearLayout.addView((View)pAGTextView, (ViewGroup.LayoutParams)layoutParams2);
        this.l = new PAGFrameLayout(this.f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.width = ad.b(this.f, 244.0f);
        layoutParams3.height = ad.b(this.f, 24.0f);
        layoutParams3.topMargin = ad.b(this.f, 16.0f);
        pAGLinearLayout.addView((View)this.l, (ViewGroup.LayoutParams)layoutParams3);
        this.h = new PAGTextView(this.f);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -1);
        this.h.setEllipsize(TextUtils.TruncateAt.END);
        this.h.setVisibility(4);
        layoutParams4.gravity = 17;
        int n3 = s.d(this.f, "tt_landingpage_loading_text_rect");
        this.h.setBackgroundResource(n3);
        this.h.setGravity(17);
        this.h.setMaxLines(1);
        int n4 = ad.b(this.f, 12.0f);
        int n5 = ad.b(this.f, 4.0f);
        this.h.setPadding(n4, n5, n4, n5);
        int n6 = Color.parseColor((String)"#1A73E8");
        this.h.setTextColor(n6);
        this.h.setTextSize(12.0f);
        this.l.addView((View)this.h, (ViewGroup.LayoutParams)layoutParams4);
        this.i = new PAGTextView(this.f);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -1);
        this.i.setEllipsize(TextUtils.TruncateAt.END);
        layoutParams5.gravity = 17;
        this.i.setBackgroundResource(n3);
        this.i.setGravity(17);
        this.i.setMaxLines(1);
        this.i.setPadding(n4, n5, n4, n5);
        this.i.setTextColor(n6);
        this.i.setTextSize(12.0f);
        this.l.addView((View)this.i, (ViewGroup.LayoutParams)layoutParams5);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(this.f);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        int n7 = ad.b(this.f, 21.0f);
        int n8 = ad.b(this.f, 43.0f);
        layoutParams6.topMargin = n7;
        pAGLinearLayout2.setOrientation(0);
        pAGLinearLayout2.setPadding(n8, 0, 0, 0);
        pAGLinearLayout.addView((View)pAGLinearLayout2, (ViewGroup.LayoutParams)layoutParams6);
        this.j = new PAGProgressBar(this.f, null, 16973855);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(ad.b(this.f, 160.0f), n4);
        layoutParams7.gravity = 16;
        this.j.setMax(100);
        this.j.setProgress(1);
        this.j.setProgressDrawable(s.c(this.f, "tt_full_reward_loading_progress_style"));
        pAGLinearLayout2.addView((View)this.j, (ViewGroup.LayoutParams)layoutParams7);
        this.k = new PAGTextView(this.f);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(ad.b(this.f, 35.0f), -2);
        this.k.setMaxLines(1);
        layoutParams8.leftMargin = ad.b(this.f, 8.0f);
        this.k.setTextColor(Color.parseColor((String)"#161823"));
        this.k.setTextSize(14.0f);
        pAGLinearLayout2.addView((View)this.k, (ViewGroup.LayoutParams)layoutParams8);
        if (!TextUtils.isEmpty((CharSequence)this.c)) {
            pAGTextView.setText((CharSequence)this.c);
        } else {
            pAGTextView.setVisibility(8);
        }
        if (this.b != null && !TextUtils.isEmpty((CharSequence)this.b.a())) {
            c.a().a(this.b, (ImageView)tTRoundRectImageView, null);
            return pAGLinearLayout;
        }
        tTRoundRectImageView.setVisibility(8);
        return pAGLinearLayout;
    }

    private void g() {
        TextView textView;
        if (this.d == null) {
            return;
        }
        if (this.m >= this.d.length) {
            this.m = 0;
        }
        if ((textView = this.h) != null) {
            if (textView.getVisibility() != 0) {
                this.h.setVisibility(0);
            }
            this.h.setText((CharSequence)this.d[this.m]);
            this.h.setY(0.0f);
        }
        if (this.i != null) {
            int n2 = 1 + this.m;
            int n3 = n2 >= this.d.length ? 0 : n2;
            this.i.setText((CharSequence)this.d[n3]);
            this.i.setVisibility(4);
        }
        this.m = 1 + this.m;
    }

    protected void a() {
        if (this.f == null) {
            return;
        }
        this.e = this.f();
        if (this.d != null && this.d.length > 0) {
            TextView textView = this.i;
            if (textView != null) {
                textView.setText((CharSequence)this.d[0]);
                return;
            }
        } else {
            FrameLayout frameLayout = this.l;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }
    }

    public void a(int n2) {
        TextView textView;
        PAGProgressBar pAGProgressBar = this.j;
        if (pAGProgressBar != null) {
            pAGProgressBar.setProgress(n2);
        }
        if ((textView = this.k) != null) {
            Locale locale = Locale.getDefault();
            Object[] arrobject = new Object[]{n2};
            textView.setText((CharSequence)String.format((Locale)locale, (String)"%d%%", (Object[])arrobject));
        }
    }

    public void b() {
        this.b(0);
    }

    public void c() {
        AnimatorSet animatorSet = this.a;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void d() {
        super.d();
    }

}

