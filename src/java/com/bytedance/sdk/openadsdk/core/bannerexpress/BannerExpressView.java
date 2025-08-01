/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Animator
 *  android.animation.Animator$AnimatorListener
 *  android.animation.AnimatorSet
 *  android.animation.AnimatorSet$Builder
 *  android.animation.ObjectAnimator
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.c;

public class BannerExpressView
extends PAGFrameLayout {
    protected final Context a;
    protected NativeExpressView b;
    protected NativeExpressView c;
    protected q d;
    protected AdSlot e;
    protected PAGBannerAdWrapperListener f;
    protected int g;
    protected boolean h;
    protected String i = "banner_ad";

    public BannerExpressView(Context context, q q2, AdSlot adSlot) {
        super(context);
        this.a = context;
        this.d = q2;
        this.e = adSlot;
        this.a();
        AdSlot adSlot2 = this.e;
        if (adSlot2 != null) {
            this.a(adSlot2.getExpressViewAcceptedWidth(), this.e.getExpressViewAcceptedHeight());
        }
    }

    private ObjectAnimator a(NativeExpressView nativeExpressView) {
        int n2 = this.getWidth();
        float[] arrf = new float[]{0.0f, -n2};
        return ObjectAnimator.ofFloat((Object)nativeExpressView, (String)"translationX", (float[])arrf);
    }

    private ObjectAnimator b(NativeExpressView nativeExpressView) {
        int n2 = this.getWidth();
        float[] arrf = new float[]{n2, 0.0f};
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat((Object)nativeExpressView, (String)"translationX", (float[])arrf);
        objectAnimator.addListener(new Animator.AnimatorListener(){

            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                BannerExpressView.this.h = false;
                BannerExpressView.this.g();
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }
        });
        return objectAnimator;
    }

    private void g() {
        NativeExpressView nativeExpressView = this.b;
        this.b = this.c;
        this.c = nativeExpressView;
        if (nativeExpressView != null) {
            this.removeView((View)nativeExpressView);
            this.c.l();
            this.c = null;
        }
    }

    protected void a() {
        NativeExpressView nativeExpressView;
        this.b = nativeExpressView = new NativeExpressView(this.a, this.d, this.e, this.i);
        this.addView((View)nativeExpressView, new ViewGroup.LayoutParams(-1, -1));
    }

    protected void a(float f2, float f3) {
        int n2 = ad.b(this.a, f2);
        int n3 = ad.b(this.a, f3);
        ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(n2, n3);
        }
        layoutParams.width = n2;
        layoutParams.height = n3;
        this.setLayoutParams(layoutParams);
    }

    public void a(q q2, AdSlot adSlot) {
        NativeExpressView nativeExpressView;
        this.c = nativeExpressView = new NativeExpressView(this.a, q2, adSlot, this.i);
        nativeExpressView.setExpressInteractionListener(new PAGBannerAdWrapperListener(){

            @Override
            public void onAdClicked(View view, int n2) {
                if (BannerExpressView.this.f != null) {
                    BannerExpressView.this.f.onAdClicked((View)BannerExpressView.this, n2);
                }
            }

            @Override
            public void onAdDismissed() {
            }

            @Override
            public void onAdShow(View view, int n2) {
            }

            @Override
            public void onRenderFail(View view, String string, int n2) {
            }

            @Override
            public void onRenderSuccess(View view, float f2, float f3) {
                BannerExpressView.this.a(f2, f3);
                if (BannerExpressView.this.c != null) {
                    BannerExpressView.this.c.setSoundMute(true);
                }
                BannerExpressView.this.e();
            }
        });
        ad.a((View)this.c, 8);
        this.addView((View)this.c, new ViewGroup.LayoutParams(-1, -1));
    }

    public void b() {
        NativeExpressView nativeExpressView = this.b;
        if (nativeExpressView != null) {
            nativeExpressView.j();
        }
    }

    public void c() {
        if (this.b != null) {
            h.b().d(this.b.getClosedListenerKey());
            this.removeView((View)this.b);
            this.b.l();
            this.b = null;
        }
        if (this.c != null) {
            h.b().d(this.c.getClosedListenerKey());
            this.removeView((View)this.c);
            this.c.l();
            this.c = null;
        }
        h.b().u();
    }

    public void d() {
        NativeExpressView nativeExpressView = this.c;
        if (nativeExpressView != null) {
            nativeExpressView.j();
        }
    }

    protected void e() {
        try {
            if (!this.h && this.c != null) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play((Animator)this.a(this.b)).with((Animator)this.b(this.c));
                animatorSet.setDuration((long)this.g).start();
                ad.a((View)this.c, 0);
                this.h = true;
                return;
            }
        }
        catch (Throwable throwable) {
            l.e("BannerExpressView", throwable.getMessage());
        }
    }

    public boolean f() {
        return this.c != null;
    }

    public NativeExpressView getCurView() {
        return this.b;
    }

    public NativeExpressView getNextView() {
        return this.c;
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b == null) {
            this.a();
        }
        c.a((ViewGroup)this, this.d);
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setDuration(int n2) {
        this.g = n2;
    }

    public void setExpressInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.f = pAGBannerAdWrapperListener;
        NativeExpressView nativeExpressView = this.b;
        if (nativeExpressView != null) {
            nativeExpressView.setExpressInteractionListener(new PAGBannerAdWrapperListener(){

                @Override
                public void onAdClicked(View view, int n2) {
                    if (BannerExpressView.this.f != null) {
                        BannerExpressView.this.f.onAdClicked((View)BannerExpressView.this, n2);
                    }
                }

                @Override
                public void onAdDismissed() {
                }

                @Override
                public void onAdShow(View view, int n2) {
                }

                @Override
                public void onRenderFail(View view, String string, int n2) {
                    if (BannerExpressView.this.f != null) {
                        BannerExpressView.this.f.onRenderFail((View)BannerExpressView.this, string, n2);
                    }
                }

                @Override
                public void onRenderSuccess(View view, float f2, float f3) {
                    if (BannerExpressView.this.b != null) {
                        BannerExpressView.this.b.setSoundMute(true);
                    }
                    BannerExpressView.this.a(f2, f3);
                    if (BannerExpressView.this.f != null) {
                        BannerExpressView.this.f.onRenderSuccess((View)BannerExpressView.this, f2, f3);
                    }
                }
            });
        }
    }

}

