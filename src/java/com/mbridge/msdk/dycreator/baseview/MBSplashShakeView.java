/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.animation.Animation
 *  android.view.animation.RotateAnimation
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Locale
 */
package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mbridge.msdk.dycreator.baseview.MBLinearLayout;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.tools.af;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.Locale;

public class MBSplashShakeView
extends MBLinearLayout {
    private final String a = "\u6d4f\u89c8\u7b2c\u4e09\u65b9\u5e94\u7528";
    private final String b = "View";
    private final String c = "\u6253\u5f00\u7b2c\u4e09\u65b9\u5e94\u7528";
    private final String d = "Open";
    private final String e = "\u4e0b\u8f7d\u7b2c\u4e09\u65b9\u5e94\u7528";
    private final String f = "Install";
    private ImageView g;
    private Animation h;

    public MBSplashShakeView(Context context) {
        super(context);
    }

    public MBSplashShakeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MBSplashShakeView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public void initView(String var1_1) {
        block15 : {
            block13 : {
                block14 : {
                    var2_2 = 1;
                    this.setOrientation(var2_2);
                    this.setGravity(var2_2);
                    var3_3 = new ImageView(this.getContext());
                    var3_3.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(af.b(this.getContext(), 80.0f), af.b(this.getContext(), 80.0f)));
                    var4_4 = Color.parseColor((String)"#60000000");
                    var5_5 = new GradientDrawable();
                    var5_5.setColor(var4_4);
                    var5_5.setCornerRadius((float)200);
                    var3_3.setBackground((Drawable)var5_5);
                    this.g = new ImageView(this.getContext());
                    var6_6 = new FrameLayout.LayoutParams(af.b(this.getContext(), 40.0f), af.b(this.getContext(), 40.0f));
                    var6_6.gravity = 17;
                    this.g.setLayoutParams((ViewGroup.LayoutParams)var6_6);
                    var7_7 = this.getResources().getIdentifier("mbridge_cm_btn_shake", "drawable", b.d().b());
                    this.g.setImageResource(var7_7);
                    var8_8 = new FrameLayout(this.getContext());
                    var8_8.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
                    var8_8.addView((View)var3_3);
                    var8_8.addView((View)this.g);
                    var9_9 = new TextView(this.getContext());
                    var10_10 = new LinearLayout.LayoutParams(-2, -2);
                    var10_10.topMargin = af.b(this.getContext(), 10.0f);
                    var9_9.setLayoutParams((ViewGroup.LayoutParams)var10_10);
                    var9_9.setGravity(17);
                    var9_9.setText((CharSequence)"Shake your phone");
                    var9_9.setTextSize(16.0f);
                    var9_9.setTextColor(-1);
                    if (TextUtils.isEmpty((CharSequence)var1_1)) break block13;
                    var1_1.hashCode();
                    switch (var1_1.hashCode()) {
                        case 1681333335: {
                            if (!var1_1.equals((Object)"\u6d4f\u89c8\u7b2c\u4e09\u65b9\u5e94\u7528")) break;
                            var14_11 = 5;
                            ** break;
                        }
                        case 1383132195: {
                            if (!var1_1.equals((Object)"\u6253\u5f00\u7b2c\u4e09\u65b9\u5e94\u7528")) break;
                            var14_11 = 4;
                            ** break;
                        }
                        case 855294846: {
                            if (!var1_1.equals((Object)"\u4e0b\u8f7d\u7b2c\u4e09\u65b9\u5e94\u7528")) break;
                            var14_11 = 3;
                            ** break;
                        }
                        case 2666181: {
                            if (!var1_1.equals((Object)"View")) break;
                            var14_11 = 2;
                            ** break;
                        }
                        case 2464362: {
                            if (!var1_1.equals((Object)"Open")) break;
                            var14_11 = 1;
                            ** break;
                        }
                        case -672744069: {
                            if (var1_1.equals((Object)"Install")) break block14;
                        }
                    }
                    var14_11 = -1;
                    ** break;
                }
                var14_11 = 0;
lbl58: // 7 sources:
                switch (var14_11) {
                    default: {
                        var2_2 = 0;
                    }
                    case 0: 
                    case 1: 
                    case 2: 
                    case 3: 
                    case 4: 
                    case 5: 
                }
                if (var2_2 != 0) break block15;
            }
            var1_1 = this.getContext().getResources().getConfiguration().locale.getLanguage().contains((CharSequence)"zh") != false ? "\u6d4f\u89c8\u7b2c\u4e09\u65b9\u5e94\u7528" : "View";
        }
        var11_12 = new TextView(this.getContext());
        var12_13 = new LinearLayout.LayoutParams(-2, -2);
        var12_13.topMargin = af.b(this.getContext(), 5.0f);
        var11_12.setLayoutParams((ViewGroup.LayoutParams)var12_13);
        var11_12.setGravity(17);
        var11_12.setText((CharSequence)var1_1);
        var11_12.setTextSize(12.0f);
        var11_12.setTextColor(-1);
        this.addView((View)var8_8);
        this.addView((View)var9_9);
        this.addView((View)var11_12);
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.g != null) {
            RotateAnimation rotateAnimation = new RotateAnimation(-10.0f, 10.0f, 1, 0.5f, 1, 0.5f);
            this.h = rotateAnimation;
            rotateAnimation.setDuration(100L);
            this.h.setRepeatMode(2);
            this.h.setRepeatCount(-1);
            this.g.startAnimation(this.h);
        }
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}

