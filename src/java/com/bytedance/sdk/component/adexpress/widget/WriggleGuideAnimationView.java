/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.view.View
 *  android.view.animation.Animation
 *  android.view.animation.Animation$AnimationListener
 *  android.view.animation.Interpolator
 *  android.view.animation.RotateAnimation
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.TextView
 *  com.bytedance.sdk.component.adexpress.widget.WriggleGuideView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.layout.TTHandWriggleGuide;
import com.bytedance.sdk.component.adexpress.widget.WriggleGuideView;
import com.bytedance.sdk.component.utils.t;

public class WriggleGuideAnimationView
extends LinearLayout {
    private TextView a;
    private ImageView b;
    private t c;
    private TextView d;
    private a e;
    private LinearLayout f;
    private WriggleGuideView g;
    private int h;

    public WriggleGuideAnimationView(Context context, View view, int n2) {
        super(context);
        this.h = n2;
        this.a(context, view);
    }

    private void a(Context context, View view) {
        this.setClipChildren(false);
        this.addView(view);
        if (view instanceof TTHandWriggleGuide) {
            TTHandWriggleGuide tTHandWriggleGuide = (TTHandWriggleGuide)view;
            this.f = tTHandWriggleGuide.getWriggleLayout();
            this.b = tTHandWriggleGuide.getTopImage();
            this.g = tTHandWriggleGuide.getProgressImg();
            this.a = tTHandWriggleGuide.getTopText();
            this.d = tTHandWriggleGuide.getBarText();
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor((String)"#57000000"));
        this.f.setBackground((Drawable)gradientDrawable);
    }

    public void a() {
        this.postDelayed(new Runnable(){

            public void run() {
                if (WriggleGuideAnimationView.this.b != null) {
                    final RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -35.0f, 1, 0.5f, 1, 0.5f);
                    rotateAnimation.setInterpolator((Interpolator)new b());
                    rotateAnimation.setDuration(1500L);
                    rotateAnimation.setAnimationListener(new Animation.AnimationListener(){

                        public void onAnimationEnd(Animation animation) {
                            WriggleGuideAnimationView.this.postDelayed(new Runnable(){

                                public void run() {
                                    WriggleGuideAnimationView.this.b.startAnimation((Animation)rotateAnimation);
                                }
                            }, 300L);
                        }

                        public void onAnimationRepeat(Animation animation) {
                        }

                        public void onAnimationStart(Animation animation) {
                        }

                    });
                    WriggleGuideAnimationView.this.b.startAnimation((Animation)rotateAnimation);
                }
            }

        }, 500L);
    }

    public TextView getTopTextView() {
        return this.a;
    }

    public LinearLayout getWriggleLayout() {
        return this.f;
    }

    public WriggleGuideView getWriggleProgressIv() {
        return this.g;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.isShown()) {
            if (this.c == null) {
                this.c = new t(this.getContext().getApplicationContext());
            }
            this.c.a(new t.a(){});
            this.c.b(this.h);
            this.c.a();
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t t2 = this.c;
        if (t2 != null) {
            t2.b();
        }
    }

    public void onWindowFocusChanged(boolean bl) {
        t t2 = this.c;
        if (t2 != null) {
            if (bl) {
                t2.a();
                return;
            }
            t2.b();
        }
    }

    public void setOnShakeViewListener(a a2) {
        this.e = a2;
    }

    public void setShakeText(String string) {
        this.d.setText((CharSequence)string);
    }

    public static interface a {
    }

    private static class b
    implements Interpolator {
        private b() {
        }

        public float getInterpolation(float f2) {
            if (f2 <= 0.4f) {
                return f2 * 2.5f;
            }
            if (f2 <= 0.8f) {
                return 1.86f + f2 * -2.2f;
            }
            return 0.7f + f2 * -0.7f;
        }
    }

}

