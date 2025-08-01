/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.Animator$AnimatorListener
 *  android.animation.AnimatorListenerAdapter
 *  android.animation.ObjectAnimator
 *  android.animation.ValueAnimator
 *  android.animation.ValueAnimator$AnimatorUpdateListener
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  com.bytedance.sdk.component.adexpress.c.e
 *  com.bytedance.sdk.component.adexpress.layout.TTDynamicSplashLayoutBrushMaskView
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.s
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.layout.TTDynamicSplashLayoutBrushMaskView;
import com.bytedance.sdk.component.adexpress.widget.BrushMaskView;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;

public class DynamicBrushMaskView
extends FrameLayout {
    private RelativeLayout a;
    private BrushMaskView b;
    private TextView c;
    private Context d;
    private ObjectAnimator e;
    private ImageView f;
    private ImageView g;
    private FrameLayout h;
    private volatile boolean i;
    private volatile boolean j = false;

    public DynamicBrushMaskView(Context context) {
        super(context);
        this.d = context;
        TTDynamicSplashLayoutBrushMaskView tTDynamicSplashLayoutBrushMaskView = new TTDynamicSplashLayoutBrushMaskView(context);
        this.addView((View)tTDynamicSplashLayoutBrushMaskView);
        this.a(tTDynamicSplashLayoutBrushMaskView);
    }

    private void a(TTDynamicSplashLayoutBrushMaskView tTDynamicSplashLayoutBrushMaskView) {
        this.b = tTDynamicSplashLayoutBrushMaskView.getBrushMaskView();
        this.a = tTDynamicSplashLayoutBrushMaskView.getBrushHandRelativeLayout();
        this.f = tTDynamicSplashLayoutBrushMaskView.getFirstStepImage();
        this.h = tTDynamicSplashLayoutBrushMaskView.getSplashBrushFl();
        this.g = tTDynamicSplashLayoutBrushMaskView.getImageHand();
        this.h.setClipChildren(false);
        this.c = tTDynamicSplashLayoutBrushMaskView.getBrushView();
        if (this.b != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                this.b.setWatermark(s.d((Context)this.d, (String)"tt_splash_brush_bg"));
            }
            this.b.post(new Runnable(){

                public void run() {
                    try {
                        if (DynamicBrushMaskView.this.e == null || !DynamicBrushMaskView.this.e.isStarted()) {
                            DynamicBrushMaskView.this.d();
                            return;
                        }
                    }
                    catch (Exception exception) {
                        l.b((String)"DynamicBrushMaskView", (String)exception.getMessage());
                    }
                }
            });
        }
    }

    private void d() {
        if (this.b != null) {
            ObjectAnimator objectAnimator;
            int n2;
            this.i = false;
            int n3 = e.a((Context)this.d);
            int n4 = n3 * 336 / 375;
            int n5 = n4 * 80 / 336;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(n4, n5);
            this.h.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            float f2 = (float)(3 * this.b.getHeight()) / 5.0f;
            float f3 = (float)this.b.getWidth() / 6.0f;
            float f4 = (float)this.b.getHeight() / 2.0f;
            float f5 = n4;
            final float f6 = f5 - f5 / 3.0f;
            this.b.setEraserSize(f2);
            float f7 = e.a((Context)this.getContext(), (float)15.0f);
            final FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int)f6, n5 / 2);
            layoutParams2.topMargin = n2 = n5 / 4;
            float f8 = f5 / 6.0f;
            layoutParams2.leftMargin = (int)f8;
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams2.setMarginStart(layoutParams2.leftMargin);
                layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            }
            this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
            int n6 = n3 * 58 / 375;
            int n7 = n6 * 76 / 58;
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(500, 500);
            this.g.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(n6, n7);
            layoutParams4.topMargin = (int)(f7 + (float)n2);
            layoutParams4.leftMargin = (int)(f8 - f7 * 1.5f);
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams4.setMarginStart(layoutParams4.leftMargin);
                layoutParams4.setMarginEnd(layoutParams4.rightMargin);
            }
            this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
            this.b.a(f3, f4);
            this.e = objectAnimator = ObjectAnimator.ofFloat((Object)this.a, (String)"translationX", (float[])new float[]{0.0f, f6});
            objectAnimator.setDuration(1000L);
            this.e.setRepeatMode(1);
            this.e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(){

                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float f2 = valueAnimator.getAnimatedFraction();
                    if (DynamicBrushMaskView.this.f != null) {
                        layoutParams2.width = (int)(f2 * f6);
                        DynamicBrushMaskView.this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
                    }
                }
            });
            this.e.addListener((Animator.AnimatorListener)new AnimatorListenerAdapter(){

                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (DynamicBrushMaskView.this.b != null) {
                        if (DynamicBrushMaskView.this.f != null) {
                            layoutParams2.width = 0;
                            DynamicBrushMaskView.this.f.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
                        }
                        if (!DynamicBrushMaskView.this.i) {
                            DynamicBrushMaskView.this.j = true;
                            DynamicBrushMaskView.this.b.postDelayed(new Runnable(){

                                public void run() {
                                    DynamicBrushMaskView.this.j = false;
                                    if (!DynamicBrushMaskView.this.i) {
                                        DynamicBrushMaskView.this.e.start();
                                    }
                                }
                            }, 100L);
                        }
                    }
                }

            });
            ObjectAnimator objectAnimator2 = this.e;
            if (!(objectAnimator2 == null || objectAnimator2.isStarted() || this.e.isRunning() || this.j)) {
                this.e.start();
            }
        }
    }

    public void a() {
    }

    public void b() {
        if (!this.i) {
            BrushMaskView brushMaskView;
            this.i = true;
            ObjectAnimator objectAnimator = this.e;
            if (objectAnimator != null) {
                objectAnimator.cancel();
                RelativeLayout relativeLayout = this.a;
                if (relativeLayout != null) {
                    relativeLayout.clearAnimation();
                    this.a.setVisibility(4);
                }
                this.b.a();
            }
            if ((brushMaskView = this.b) != null) {
                brushMaskView.setEraserSize(brushMaskView.getHeight());
                BrushMaskView brushMaskView2 = this.b;
                brushMaskView2.a(0.0f, (float)brushMaskView2.getHeight() / 2.0f);
                this.b.b();
            }
        }
    }

    public void c() {
        this.clearAnimation();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onWindowFocusChanged(boolean bl) {
        super.onWindowFocusChanged(bl);
        if (!bl) return;
        try {
            RelativeLayout relativeLayout;
            BrushMaskView brushMaskView;
            ObjectAnimator objectAnimator = this.e;
            if (objectAnimator != null) {
                if (objectAnimator.isStarted()) return;
                if (this.e.isRunning()) return;
                if (this.j) return;
            }
            if ((brushMaskView = this.b) != null) {
                brushMaskView.a();
            }
            if ((relativeLayout = this.a) != null) {
                relativeLayout.setVisibility(0);
            }
            this.d();
            return;
        }
        catch (Exception exception) {
            l.e((String)"DynamicBrushMaskView", (String)exception.getMessage());
        }
    }

    public void setBrushText(String string) {
        if (this.c != null && !TextUtils.isEmpty((CharSequence)string)) {
            this.c.setText((CharSequence)string);
        }
    }

}

