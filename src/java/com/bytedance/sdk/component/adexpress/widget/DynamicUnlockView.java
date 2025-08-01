/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.animation.Animation
 *  android.view.animation.Interpolator
 *  android.view.animation.LinearInterpolator
 *  android.view.animation.RotateAnimation
 *  android.widget.FrameLayout
 *  android.widget.ImageView
 *  android.widget.TextView
 *  com.bytedance.sdk.component.adexpress.layout.TTDynamicSplashInteractUnlock
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.layout.TTDynamicSplashInteractUnlock;
import com.bytedance.sdk.component.adexpress.widget.FlowLightView;

public class DynamicUnlockView
extends FrameLayout {
    private final TextView a;
    private final ImageView b;
    private final FlowLightView c;
    private final RotateAnimation d;

    public DynamicUnlockView(Context context) {
        RotateAnimation rotateAnimation;
        super(context);
        TTDynamicSplashInteractUnlock tTDynamicSplashInteractUnlock = new TTDynamicSplashInteractUnlock(context);
        this.addView((View)tTDynamicSplashInteractUnlock);
        this.a = tTDynamicSplashInteractUnlock.getUnlockText();
        this.b = tTDynamicSplashInteractUnlock.getUnlockGo();
        this.c = tTDynamicSplashInteractUnlock.getFlowLightView();
        this.d = rotateAnimation = new RotateAnimation(0.0f, 30.0f, 1, 0.65f, 1, 0.9f);
        rotateAnimation.setDuration(300L);
        rotateAnimation.setRepeatMode(2);
        rotateAnimation.setRepeatCount(1);
        rotateAnimation.setInterpolator((Interpolator)new LinearInterpolator());
    }

    private Runnable getHaloAnimation() {
        return new Runnable(){

            public void run() {
                DynamicUnlockView.this.b.startAnimation((Animation)DynamicUnlockView.this.d);
                DynamicUnlockView.this.postDelayed(new Runnable(){

                    public void run() {
                        DynamicUnlockView.this.c.a(4);
                    }
                }, 100L);
                DynamicUnlockView.this.postDelayed(new Runnable(){

                    public void run() {
                        DynamicUnlockView.this.c.a(4);
                    }
                }, 300L);
                DynamicUnlockView dynamicUnlockView = DynamicUnlockView.this;
                dynamicUnlockView.postDelayed(dynamicUnlockView.getHaloAnimation(), 1200L);
            }

        };
    }

    public void a() {
        this.postDelayed(this.getHaloAnimation(), 300L);
    }

    public void b() {
        this.d.cancel();
    }

    public void setText(String string) {
        TextView textView;
        if (TextUtils.isEmpty((CharSequence)string)) {
            string = "Slide or click to jump to the details page or third-party application";
        }
        if ((textView = this.a) != null) {
            textView.setText((CharSequence)string);
        }
    }

}

