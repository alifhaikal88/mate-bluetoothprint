/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.animation.AlphaAnimation
 *  android.view.animation.Animation
 *  android.view.animation.Animation$AnimationListener
 *  android.view.animation.AnimationSet
 *  android.view.animation.RotateAnimation
 *  android.view.animation.ScaleAnimation
 *  android.widget.LinearLayout
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Locale
 */
package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeDyImageView;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.c.c;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.t;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.Locale;

public class MBridgeBaitClickView
extends RelativeLayout {
    public static final int ANIMATION_TYPE_DOUBLE_CLICK = 4;
    public static final int ANIMATION_TYPE_FAST_SCALE = 1;
    public static final int ANIMATION_TYPE_ROTATE = 5;
    public static final int ANIMATION_TYPE_SLOW_SCALE = 2;
    public static final int ANIMATION_TYPE_SLOW_SCALE_WITH_PAUSE = 3;
    private MBridgeDyImageView a;
    private MBridgeDyImageView b;
    private TextView c;
    private String d = "";
    private String e = "";
    private String f = "Click now for details";
    private int g = 1;
    private int h = 1342177280;
    private Animation i;
    private Animation j;
    private Animation k;
    private Animation l;

    public MBridgeBaitClickView(Context context) {
        super(context);
    }

    public MBridgeBaitClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MBridgeBaitClickView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    public MBridgeBaitClickView(Context context, AttributeSet attributeSet, int n2, int n3) {
        super(context, attributeSet, n2, n3);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public void init() {
        this.setBackgroundColor(this.h);
        {
            catch (Throwable var1_16) {
                aa.d("MBridgeAnimationClickView", var1_16.getMessage());
                return;
            }
        }
        try {
            var16_1 = this.getContext().getResources().getConfiguration().locale.getLanguage().contains((CharSequence)"zh") != false ? "\u70b9\u51fb\u67e5\u770b\u8be6\u60c5" : "Click now for details";
            this.f = var16_1;
            ** GOTO lbl13
        }
        catch (Throwable var2_2) {
            aa.d("MBridgeAnimationClickView", var2_2.getMessage());
lbl13: // 2 sources:
            var3_3 = new RelativeLayout(this.getContext());
            var3_3.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-2, -2));
            var4_4 = af.b(this.getContext(), 55.0f);
            var5_5 = af.b(this.getContext(), 33.0f);
            this.b = new MBridgeDyImageView(this.getContext());
            var6_6 = new RelativeLayout.LayoutParams(var4_4, var4_4);
            var6_6.setMargins(var5_5, var5_5, 0, 0);
            this.b.setLayoutParams((ViewGroup.LayoutParams)var6_6);
            var7_7 = t.a(this.getContext(), "mbridge_icon_click_circle", "drawable");
            if (TextUtils.isEmpty((CharSequence)this.e)) {
                this.b.setImageResource(var7_7);
            } else {
                com.mbridge.msdk.foundation.same.c.b.a(b.d().g()).a(this.d, new c(){

                    @Override
                    public void onFailedLoad(String string2, String string3) {
                        MBridgeBaitClickView.this.b.setImageResource(var7_7);
                    }

                    @Override
                    public void onSuccessLoad(Bitmap bitmap, String string2) {
                        if (!bitmap.isRecycled()) {
                            MBridgeBaitClickView.this.b.setImageBitmap(bitmap);
                        }
                    }
                });
            }
            var8_8 = af.b(this.getContext(), 108.0f);
            var9_9 = af.b(this.getContext(), 35.0f);
            var10_10 = af.b(this.getContext(), 43.0f);
            this.a = new MBridgeDyImageView(this.getContext());
            var11_11 = new RelativeLayout.LayoutParams(var8_8, var8_8);
            var11_11.setMargins(var9_9, var10_10, 0, 0);
            this.a.setLayoutParams((ViewGroup.LayoutParams)var11_11);
            var12_12 = t.a(this.getContext(), "mbridge_icon_click_hand", "drawable");
            if (TextUtils.isEmpty((CharSequence)this.d)) {
                this.a.setImageResource(var12_12);
            } else {
                com.mbridge.msdk.foundation.same.c.b.a(b.d().g()).a(this.d, new c(){

                    @Override
                    public void onFailedLoad(String string2, String string3) {
                        MBridgeBaitClickView.this.a.setImageResource(var12_12);
                    }

                    @Override
                    public void onSuccessLoad(Bitmap bitmap, String string2) {
                        if (!bitmap.isRecycled()) {
                            MBridgeBaitClickView.this.a.setImageBitmap(bitmap);
                        }
                    }
                });
            }
            var3_3.addView((View)this.b);
            var3_3.addView((View)this.a);
            var13_13 = new LinearLayout(this.getContext());
            var14_14 = new RelativeLayout.LayoutParams(-2, -2);
            var14_14.addRule(13);
            var13_13.setLayoutParams((ViewGroup.LayoutParams)var14_14);
            var13_13.setOrientation(1);
            var13_13.setGravity(1);
            var13_13.addView((View)var3_3);
            this.c = new TextView(this.getContext());
            var15_15 = new RelativeLayout.LayoutParams(-2, -2);
            this.c.setLayoutParams((ViewGroup.LayoutParams)var15_15);
            this.c.setText((CharSequence)this.f);
            this.c.setTextColor(-1);
            this.c.setGravity(14);
            var13_13.addView((View)this.c);
            this.addView((View)var13_13);
            return;
        }
    }

    public void init(int n2) {
        this.g = n2;
        this.init();
    }

    public void init(int n2, int n3) {
        this.h = n2;
        this.g = n3;
        this.init();
    }

    public void init(int n2, int n3, String string2, String string3, String string4) {
        this.h = n2;
        this.g = n3;
        this.d = string2;
        this.e = string3;
        this.f = string4;
        this.init();
    }

    protected void onDetachedFromWindow() {
        Animation animation;
        Animation animation2;
        Animation animation3;
        super.onDetachedFromWindow();
        this.clearAnimation();
        Animation animation4 = this.i;
        if (animation4 != null) {
            animation4.cancel();
        }
        if ((animation3 = this.j) != null) {
            animation3.cancel();
        }
        if ((animation2 = this.k) != null) {
            animation2.cancel();
        }
        if ((animation = this.l) != null) {
            animation.cancel();
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void startAnimation() {
        int n2 = this.g;
        if (n2 != 2) {
            if (n2 != 3) {
                if (n2 != 4) {
                    if (n2 != 5) {
                        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
                        this.i = scaleAnimation;
                        scaleAnimation.setDuration(200L);
                        this.i.setRepeatCount(-1);
                        this.i.setRepeatMode(2);
                        MBridgeDyImageView mBridgeDyImageView = this.a;
                        if (mBridgeDyImageView != null) {
                            mBridgeDyImageView.startAnimation(this.i);
                        }
                        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.0f, 1.2f, 0.0f, 1.2f, 1, 0.5f, 1, 0.5f);
                        this.j = scaleAnimation2;
                        scaleAnimation2.setDuration(400L);
                        this.j.setRepeatCount(-1);
                        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.3f);
                        this.k = alphaAnimation;
                        alphaAnimation.setDuration(400L);
                        this.k.setRepeatCount(-1);
                        AnimationSet animationSet = new AnimationSet(true);
                        animationSet.addAnimation(this.j);
                        animationSet.addAnimation(this.k);
                        MBridgeDyImageView mBridgeDyImageView2 = this.b;
                        if (mBridgeDyImageView2 != null) {
                            mBridgeDyImageView2.startAnimation((Animation)animationSet);
                            return;
                        }
                    } else {
                        MBridgeDyImageView mBridgeDyImageView;
                        RotateAnimation rotateAnimation = new RotateAnimation(-10.0f, 30.0f, 1, 0.5f, 1, 0.5f);
                        this.l = rotateAnimation;
                        rotateAnimation.setDuration(300L);
                        this.l.setRepeatMode(2);
                        this.l.setRepeatCount(-1);
                        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.2f, 0.0f, 1.2f, 1, 0.5f, 1, 0.5f);
                        this.j = scaleAnimation;
                        scaleAnimation.setDuration(600L);
                        this.j.setRepeatCount(-1);
                        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                        this.k = alphaAnimation;
                        alphaAnimation.setDuration(600L);
                        this.k.setRepeatCount(-1);
                        AnimationSet animationSet = new AnimationSet(true);
                        animationSet.addAnimation(this.j);
                        animationSet.addAnimation(this.k);
                        MBridgeDyImageView mBridgeDyImageView3 = this.a;
                        if (mBridgeDyImageView3 != null) {
                            mBridgeDyImageView3.startAnimation(this.l);
                        }
                        if ((mBridgeDyImageView = this.b) != null) {
                            mBridgeDyImageView.startAnimation((Animation)animationSet);
                            return;
                        }
                    }
                } else {
                    this.b.setVisibility(4);
                    ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
                    this.i = scaleAnimation;
                    scaleAnimation.setDuration(200L);
                    this.i.setRepeatCount(1);
                    this.i.setAnimationListener(new Animation.AnimationListener(){

                        public void onAnimationEnd(Animation animation) {
                            MBridgeBaitClickView.this.postDelayed(new Runnable(){

                                public void run() {
                                    if (MBridgeBaitClickView.this.a != null) {
                                        MBridgeBaitClickView.this.a.startAnimation(MBridgeBaitClickView.this.i);
                                    }
                                }
                            }, 1000L);
                        }

                        public void onAnimationRepeat(Animation animation) {
                        }

                        public void onAnimationStart(Animation animation) {
                        }

                    });
                    MBridgeDyImageView mBridgeDyImageView = this.a;
                    if (mBridgeDyImageView != null) {
                        mBridgeDyImageView.startAnimation(this.i);
                        return;
                    }
                }
            } else {
                MBridgeDyImageView mBridgeDyImageView = this.b;
                if (mBridgeDyImageView != null) {
                    mBridgeDyImageView.setVisibility(4);
                }
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
                this.i = scaleAnimation;
                scaleAnimation.setDuration(500L);
                this.i.setRepeatCount(1);
                this.i.setRepeatMode(2);
                ScaleAnimation scaleAnimation3 = new ScaleAnimation(0.0f, 1.5f, 0.0f, 1.5f, 1, 0.5f, 1, 0.5f);
                this.j = scaleAnimation3;
                scaleAnimation3.setDuration(1000L);
                this.j.setRepeatCount(0);
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                this.k = alphaAnimation;
                alphaAnimation.setDuration(1000L);
                this.k.setRepeatCount(0);
                final AnimationSet animationSet = new AnimationSet(true);
                animationSet.addAnimation(this.j);
                animationSet.addAnimation(this.k);
                this.j.setAnimationListener(new Animation.AnimationListener(){

                    public void onAnimationEnd(Animation animation) {
                        if (MBridgeBaitClickView.this.b != null) {
                            MBridgeBaitClickView.this.b.setVisibility(4);
                        }
                    }

                    public void onAnimationRepeat(Animation animation) {
                    }

                    public void onAnimationStart(Animation animation) {
                        if (MBridgeBaitClickView.this.b != null) {
                            MBridgeBaitClickView.this.b.setVisibility(0);
                        }
                    }
                });
                this.i.setAnimationListener(new Animation.AnimationListener(){

                    public void onAnimationEnd(Animation animation) {
                        MBridgeBaitClickView.this.postDelayed(new Runnable(){

                            public void run() {
                                if (MBridgeBaitClickView.this.a != null) {
                                    MBridgeBaitClickView.this.a.startAnimation(MBridgeBaitClickView.this.i);
                                }
                            }
                        }, 1000L);
                    }

                    public void onAnimationRepeat(Animation animation) {
                    }

                    public void onAnimationStart(Animation animation) {
                        MBridgeBaitClickView.this.postDelayed(new Runnable(){

                            public void run() {
                                if (MBridgeBaitClickView.this.b != null) {
                                    MBridgeBaitClickView.this.b.startAnimation((Animation)animationSet);
                                }
                            }
                        }, 550L);
                    }

                });
                MBridgeDyImageView mBridgeDyImageView4 = this.a;
                if (mBridgeDyImageView4 != null) {
                    mBridgeDyImageView4.startAnimation(this.i);
                    return;
                }
            }
        } else {
            this.b.setVisibility(4);
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.7f, 1.0f, 0.7f, 1, 0.5f, 1, 0.5f);
            this.i = scaleAnimation;
            scaleAnimation.setDuration(500L);
            this.i.setRepeatCount(-1);
            this.i.setRepeatMode(2);
            MBridgeDyImageView mBridgeDyImageView = this.a;
            if (mBridgeDyImageView != null) {
                mBridgeDyImageView.startAnimation(this.i);
            }
        }
    }

}

