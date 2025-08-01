/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.graphics.drawable.GradientDrawable$Orientation
 *  android.graphics.drawable.LayerDrawable
 *  android.graphics.drawable.ScaleDrawable
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.animation.AlphaAnimation
 *  android.view.animation.Animation
 *  android.view.animation.Animation$AnimationListener
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.ProgressBar
 *  android.widget.TextView
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Locale
 */
package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.t;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MBridgeSegmentsProgressBar
extends LinearLayout {
    private final String a = "MBridgeSegmentsProgressBar";
    private int b;
    private int c = 1;
    private int d = 20;
    private int e = 10;
    private int f = 1;
    private int g = -1711276033;
    private int h = -1;
    private List<ProgressBar> i = new ArrayList();
    private TextView j;
    private String k;
    private boolean l = false;

    public MBridgeSegmentsProgressBar(Context context) {
        super(context);
    }

    public MBridgeSegmentsProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MBridgeSegmentsProgressBar(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    public MBridgeSegmentsProgressBar(Context context, AttributeSet attributeSet, int n2, int n3) {
        super(context, attributeSet, n2, n3);
    }

    private StringBuilder a(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        try {
            String string = this.k;
            Object[] arrobject = new Object[]{n2, this.b};
            stringBuilder.append(String.format((String)string, (Object[])arrobject));
            return stringBuilder;
        }
        catch (Throwable throwable) {
            stringBuilder.append(this.b);
            stringBuilder.append("videos, the");
            stringBuilder.append(n2);
            stringBuilder.append(" is playing.");
            aa.d("MBridgeSegmentsProgressBar", throwable.getMessage());
            return stringBuilder;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void a() {
        block16 : {
            try {
                this.l = this.getContext().getResources().getConfiguration().locale.getLanguage().contains((CharSequence)"zh");
            }
            catch (Throwable var1_1) {
                aa.d("MBridgeSegmentsProgressBar", var1_1.getMessage());
            }
            if (this.c == 1) {
                this.setOrientation(1);
                if (TextUtils.isEmpty((CharSequence)this.k)) {
                    var19_2 = this.l != false ? "\u6b63\u5728\u64ad\u653e\u7b2c%s\u4e2a\uff0c\u5171%s\u4e2a\u89c6\u9891" : "The %s is playing, %s videos.";
                    this.k = var19_2;
                }
            }
            if (this.c == 2) {
                this.setOrientation(0);
                if (TextUtils.isEmpty((CharSequence)this.k)) {
                    var18_3 = this.l != false ? "\u5e7f\u544a %s/%s" : "ADS %s/%s";
                    this.k = var18_3;
                }
            }
            this.i.clear();
            this.removeAllViews();
            this.setBackground((Drawable)this.c());
            this.j = var3_4 = new TextView(this.getContext());
            var3_4.setTextColor(-1);
            this.j.setTextSize(12.0f);
            var4_5 = new LinearLayout.LayoutParams(-2, -2);
            this.j.setLayoutParams((ViewGroup.LayoutParams)var4_5);
            if (this.c == 1) {
                var4_5.gravity = 5;
                var16_6 = this.j;
                var17_7 = this.d;
                var16_6.setPadding(var17_7 / 2, 15, var17_7 / 2, 5);
            }
            if (this.c != 2) break block16;
            this.j.setGravity(16);
            var14_8 = this.j;
            var15_9 = this.d;
            var14_8.setPadding(var15_9 / 2, 0, var15_9 / 2, 0);
        }
        try {
            var12_10 = t.a(this.getContext(), "mbridge_reward_video_icon", "drawable");
            if (var12_10 != 0 && (var13_11 = this.getContext().getResources().getDrawable(var12_10)) != null) {
                var13_11.setBounds(0, 0, var13_11.getMinimumWidth(), var13_11.getMinimumHeight());
                this.j.setCompoundDrawables(var13_11, null, null, null);
                this.j.setCompoundDrawablePadding(5);
            }
            ** GOTO lbl46
        }
        catch (Throwable var5_12) {
            aa.d("MBridgeSegmentsProgressBar", var5_12.getMessage());
lbl46: // 2 sources:
            this.j.setText((CharSequence)this.a(this.f));
            var6_13 = new LinearLayout(this.getContext());
            var6_13.setOrientation(0);
            var7_14 = new LinearLayout.LayoutParams(-1, 25);
            var6_13.setLayoutParams((ViewGroup.LayoutParams)var7_14);
            for (var8_15 = 0; var8_15 < this.b; ++var8_15) {
                var9_16 = new ProgressBar(this.getContext(), null, 16842872);
                var9_16.setMax(100);
                var9_16.setProgress(0);
                var9_16.setProgressDrawable((Drawable)this.b());
                var10_17 = new LinearLayout.LayoutParams(0, 20, 1.0f);
                var10_17.leftMargin = this.d / 2;
                var10_17.rightMargin = this.d / 2;
                var9_16.setLayoutParams((ViewGroup.LayoutParams)var10_17);
                var6_13.addView((View)var9_16);
                this.i.add((Object)var9_16);
            }
            try {
                if (this.c == 1) {
                    this.setPadding(15, 10, 15, 25);
                    this.addView((View)this.j);
                    this.addView((View)var6_13);
                }
                if (this.c != 2) return;
                this.setPadding(15, 0, 15, 25);
                var7_14.gravity = 16;
                var7_14.weight = 1.0f;
                this.addView((View)var6_13);
                this.addView((View)this.j);
                return;
            }
            catch (Throwable var2_18) {
                aa.d("MBridgeSegmentsProgressBar", var2_18.getMessage());
            }
        }
    }

    private LayerDrawable b() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius((float)this.e);
        gradientDrawable.setColor(this.g);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius((float)this.e);
        gradientDrawable2.setColor(this.h);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, new ScaleDrawable((Drawable)gradientDrawable2, 3, 1.0f, -1.0f)});
        layerDrawable.setId(0, 16908288);
        layerDrawable.setId(1, 16908301);
        return layerDrawable;
    }

    private GradientDrawable c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setDither(true);
        gradientDrawable.setColors(new int[]{0, 1291845632});
        return gradientDrawable;
    }

    public void dismiss() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(1000L);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener(){

            public void onAnimationEnd(Animation animation) {
                MBridgeSegmentsProgressBar.this.setVisibility(8);
            }

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }
        });
        this.startAnimation((Animation)alphaAnimation);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void init(int n2, int n3) {
        this.b = n2;
        this.c = n3;
        this.a();
    }

    public void init(int n2, int n3, int n4, int n5) {
        this.b = n2;
        this.c = n3;
        this.h = n4;
        this.g = n5;
        this.a();
    }

    public void init(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.b = n2;
        this.c = n3;
        this.h = n4;
        this.g = n5;
        this.d = n6;
        this.e = n7;
        this.a();
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setIndicatorText(String string) {
        this.k = string;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void setProgress(int n2, int n3) {
        block5 : {
            if (this.i.size() == 0) {
                return;
            }
            if (n3 >= this.i.size()) break block5;
            ((ProgressBar)this.i.get(n3)).setProgress(n2);
        }
        int n4 = n3 + 1;
        if (n4 <= this.f) return;
        this.f = n4;
        TextView textView = this.j;
        if (textView == null) return;
        try {
            textView.setText((CharSequence)this.a(n4));
            return;
        }
        catch (Throwable throwable) {
            aa.d("MBridgeSegmentsProgressBar", throwable.getMessage());
        }
    }

}

