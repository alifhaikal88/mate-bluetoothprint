/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.graphics.drawable.GradientDrawable$Orientation
 *  android.graphics.drawable.LayerDrawable
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnAttachStateChangeListener
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.animation.AlphaAnimation
 *  android.view.animation.Animation
 *  android.view.animation.Animation$AnimationListener
 *  android.view.animation.AnimationSet
 *  android.view.animation.TranslateAnimation
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener
 *  com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewParameters
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 *  java.util.Random
 */
package com.mbridge.msdk.dycreator.baseview.rewardpopview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewParameters;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.MBGradientAndShadowTextView;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

public class MBAcquireRewardPopView
extends RelativeLayout {
    private final String a = "MBAcquireRewardPopView";
    private AcquireRewardPopViewParameters b;
    private AnimationSet c;
    private float d = 0.0f;
    private float e = 0.0f;
    private float f = 0.0f;
    private float g = 0.0f;
    private int h;
    private boolean i;
    private boolean j;
    private TextView k;
    private final View.OnClickListener l = new View.OnClickListener(){

        public void onClick(View view) {
            MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
            mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.m);
            String string = (String)view.getTag();
            if (TextUtils.isEmpty((CharSequence)string)) {
                return;
            }
            boolean bl = MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).rightAnswerList.contains((Object)string);
            MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
            View view2 = bl ? MBAcquireRewardPopView.e(mBAcquireRewardPopView2) : MBAcquireRewardPopView.f(mBAcquireRewardPopView2);
            View view3 = MBAcquireRewardPopView.this.getChildAt(0);
            if (view3 != null) {
                MBAcquireRewardPopView.a(MBAcquireRewardPopView.this, view3, view2);
            }
            if (MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).behaviourListener != null) {
                if (bl) {
                    MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).reduceTime);
                } else {
                    MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).behaviourListener.onReceivedFail("Clicked wrong answer");
                }
            }
            MBAcquireRewardPopView mBAcquireRewardPopView3 = MBAcquireRewardPopView.this;
            mBAcquireRewardPopView3.postDelayed(mBAcquireRewardPopView3.n, 2000L);
        }
    };
    private Runnable m = new Runnable(){

        public void run() {
            if (MBAcquireRewardPopView.this.h <= 0) {
                if (MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).behaviourListener != null) {
                    MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).behaviourListener.onReceivedFail("Auto dismissed");
                }
                MBAcquireRewardPopView.this.i = false;
                MBAcquireRewardPopView.this.setVisibility(8);
                MBAcquireRewardPopView.this.removeAllViews();
                return;
            }
            MBAcquireRewardPopView.i(MBAcquireRewardPopView.this);
            MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
            mBAcquireRewardPopView.postDelayed(mBAcquireRewardPopView.m, 1000L);
        }
    };
    private Runnable n = new Runnable(){

        public void run() {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setAnimationListener(new Animation.AnimationListener(){

                public void onAnimationEnd(Animation animation) {
                    MBAcquireRewardPopView.this.i = false;
                    MBAcquireRewardPopView.this.setVisibility(8);
                    MBAcquireRewardPopView.this.removeAllViews();
                }

                public void onAnimationRepeat(Animation animation) {
                }

                public void onAnimationStart(Animation animation) {
                }
            });
            MBAcquireRewardPopView.this.startAnimation((Animation)alphaAnimation);
        }

    };
    private View.OnTouchListener o = new View.OnTouchListener(){

        public boolean onTouch(View view, MotionEvent motionEvent) {
            int n2 = motionEvent.getAction();
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 != 2) {
                        return false;
                    }
                    MBAcquireRewardPopView.this.f = motionEvent.getX();
                    MBAcquireRewardPopView.this.g = motionEvent.getY();
                    return false;
                }
                if (MBAcquireRewardPopView.this.f > MBAcquireRewardPopView.this.d) {
                    if (Math.abs((float)(MBAcquireRewardPopView.this.f - MBAcquireRewardPopView.this.d)) > 50.0f && Math.abs((float)(MBAcquireRewardPopView.this.g - MBAcquireRewardPopView.this.e)) < 100.0f) {
                        if (MBAcquireRewardPopView.this.j) {
                            return false;
                        }
                        MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                        mBAcquireRewardPopView.removeCallbacks(mBAcquireRewardPopView.m);
                        MBAcquireRewardPopView.this.j = true;
                        View view2 = MBAcquireRewardPopView.e(MBAcquireRewardPopView.this);
                        View view3 = MBAcquireRewardPopView.this.getChildAt(0);
                        if (view3 != null) {
                            MBAcquireRewardPopView.a(MBAcquireRewardPopView.this, view3, view2);
                        }
                        if (MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).behaviourListener != null) {
                            MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).behaviourListener.onReceivedSuccess(MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).reduceTime);
                        }
                        MBAcquireRewardPopView mBAcquireRewardPopView2 = MBAcquireRewardPopView.this;
                        mBAcquireRewardPopView2.postDelayed(mBAcquireRewardPopView2.n, 2000L);
                        return false;
                    }
                    MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.d, MBAcquireRewardPopView.this.e);
                    return false;
                }
                MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.d, MBAcquireRewardPopView.this.e);
                return false;
            }
            MBAcquireRewardPopView.this.d = motionEvent.getX();
            MBAcquireRewardPopView.this.e = motionEvent.getY();
            return false;
        }
    };
    private final View.OnClickListener p = new View.OnClickListener(){

        public void onClick(View view) {
            if (MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).behaviourListener != null) {
                MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).behaviourListener.onOutOfContentClicked(MBAcquireRewardPopView.this.d, MBAcquireRewardPopView.this.e);
            }
        }
    };
    private final View.OnClickListener q = new View.OnClickListener(){

        public void onClick(View view) {
            if (MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).behaviourListener != null) {
                MBAcquireRewardPopView.d((MBAcquireRewardPopView)MBAcquireRewardPopView.this).behaviourListener.onReceivedFail("Close view clicked");
            }
            MBAcquireRewardPopView.this.i = false;
            MBAcquireRewardPopView.this.setVisibility(8);
            MBAcquireRewardPopView.this.removeAllViews();
        }
    };

    public MBAcquireRewardPopView(Context context) {
        super(context);
    }

    public MBAcquireRewardPopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MBAcquireRewardPopView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    public MBAcquireRewardPopView(Context context, AttributeSet attributeSet, int n2, int n3) {
        super(context, attributeSet, n2, n3);
    }

    private GradientDrawable a(int[] arrn, GradientDrawable.Orientation orientation) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(arrn);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(orientation);
        gradientDrawable.setShape(0);
        return gradientDrawable;
    }

    private View a(ArrayList<String> arrayList) {
        LinearLayout linearLayout = new LinearLayout(this.getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(af.b(this.getContext(), 290.0f), -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.setClickable(true);
        int n2 = this.b.viewBackLayerTopColor;
        int n3 = this.b.viewBackLayerBottomColor;
        int n4 = this.b.viewForegroundTopColor;
        int n5 = this.b.viewForegroundBottomColor;
        GradientDrawable gradientDrawable = this.a(new int[]{n2, n3}, GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setCornerRadius((float)af.b(this.getContext(), 12.0f));
        GradientDrawable gradientDrawable2 = this.a(new int[]{n4, n5}, GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable2.setCornerRadius((float)af.b(this.getContext(), 12.0f));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
        layerDrawable.setLayerInset(1, 5, 5, 5, 5);
        linearLayout.setBackground((Drawable)layerDrawable);
        ImageView imageView = new ImageView(this.getContext());
        int n6 = af.b(this.getContext(), 20.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(n6, n6);
        layoutParams2.gravity = 8388613;
        layoutParams2.setMargins(0, 13, 13, 0);
        imageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        imageView.setImageResource(this.getResources().getIdentifier("mbridge_reward_popview_close", "drawable", b.d().b()));
        imageView.setOnClickListener(this.q);
        linearLayout.addView((View)imageView);
        TextView textView = new TextView(this.getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        int n7 = af.b(this.getContext(), 18.0f);
        layoutParams3.setMargins(n7, 5, n7, af.b(this.getContext(), 12.0f));
        textView.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        textView.setText((CharSequence)this.b.title);
        textView.setTextColor(this.b.titleTextColor);
        textView.setTextSize(18.0f);
        textView.setGravity(17);
        linearLayout.addView((View)textView);
        if (arrayList != null && arrayList.size() > 1) {
            int n8 = af.b(this.getContext(), 8.0f);
            int n9 = af.b(this.getContext(), 24.0f);
            int n10 = af.b(this.getContext(), 30.0f);
            int n11 = af.b(this.getContext(), 12.0f);
            int n12 = af.b(this.getContext(), 40.0f);
            for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                String string = (String)arrayList.get(i2);
                boolean bl = this.b.rightAnswerList.contains((Object)string);
                TextView textView2 = new TextView(this.getContext());
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams4.gravity = 1;
                layoutParams4.setMargins(n10, n11, n10, 0);
                textView2.setPadding(n9, n8, n9, n8);
                textView2.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
                textView2.setText((CharSequence)arrayList.get(i2));
                textView2.setSingleLine(true);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setTag(arrayList.get(i2));
                textView2.setTextSize(17.0f);
                textView2.setGravity(17);
                AcquireRewardPopViewParameters acquireRewardPopViewParameters = this.b;
                int n13 = bl ? acquireRewardPopViewParameters.buttonTextLightColor : acquireRewardPopViewParameters.buttonTextDarkColor;
                textView2.setTextColor(n13);
                AcquireRewardPopViewParameters acquireRewardPopViewParameters2 = this.b;
                int n14 = bl ? acquireRewardPopViewParameters2.buttonBackgroundLightColor : acquireRewardPopViewParameters2.buttonBackgroundDarkColor;
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setColor(n14);
                gradientDrawable3.setShape(0);
                gradientDrawable3.setCornerRadius((float)n12);
                textView2.setBackground((Drawable)gradientDrawable3);
                textView2.setOnClickListener(this.l);
                linearLayout.addView((View)textView2);
            }
        }
        this.k = new TextView(this.getContext());
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        int n15 = af.b(this.getContext(), 16.0f);
        int n16 = af.b(this.getContext(), 18.0f);
        layoutParams5.setMargins(n16, n15, n16, n15);
        layoutParams5.gravity = 1;
        this.k.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        TextView textView3 = this.k;
        String string = this.b.tips;
        Object[] arrobject = new Object[]{this.b.reduceTime};
        textView3.setText((CharSequence)String.format((String)string, (Object[])arrobject));
        this.k.setTextColor(this.b.tipTextColor);
        this.k.setGravity(17);
        this.k.setTextSize(12.0f);
        linearLayout.addView((View)this.k);
        return linearLayout;
    }

    static /* synthetic */ void a(MBAcquireRewardPopView mBAcquireRewardPopView, final View view) {
        AnimationSet animationSet;
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, 0.8f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(1000L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(1000L);
        mBAcquireRewardPopView.c = animationSet = new AnimationSet(true);
        animationSet.addAnimation((Animation)translateAnimation);
        mBAcquireRewardPopView.c.addAnimation((Animation)alphaAnimation);
        final AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(1000L);
        alphaAnimation2.setAnimationListener(new Animation.AnimationListener(){

            public void onAnimationEnd(Animation animation) {
                view.startAnimation((Animation)MBAcquireRewardPopView.this.c);
            }

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }
        });
        mBAcquireRewardPopView.c.setAnimationListener(new Animation.AnimationListener(){

            public void onAnimationEnd(Animation animation) {
                view.startAnimation((Animation)alphaAnimation2);
            }

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }
        });
        view.startAnimation((Animation)mBAcquireRewardPopView.c);
    }

    static /* synthetic */ void a(MBAcquireRewardPopView mBAcquireRewardPopView, View view, View view2) {
        mBAcquireRewardPopView.removeView(view);
        mBAcquireRewardPopView.addView(view2);
    }

    static /* synthetic */ AcquireRewardPopViewParameters d(MBAcquireRewardPopView mBAcquireRewardPopView) {
        return mBAcquireRewardPopView.b;
    }

    static /* synthetic */ View e(MBAcquireRewardPopView mBAcquireRewardPopView) {
        LinearLayout linearLayout = new LinearLayout(mBAcquireRewardPopView.getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        linearLayout.setOrientation(1);
        MBGradientAndShadowTextView.GradientAndShadowParameters gradientAndShadowParameters = new MBGradientAndShadowTextView.GradientAndShadowParameters();
        gradientAndShadowParameters.gradientStartColor = mBAcquireRewardPopView.b.successTitleGradientStartColor;
        gradientAndShadowParameters.gradientEndColor = mBAcquireRewardPopView.b.successTitleGradientEndColor;
        gradientAndShadowParameters.shadowColor = mBAcquireRewardPopView.b.successTitleShadowColor;
        MBGradientAndShadowTextView mBGradientAndShadowTextView = new MBGradientAndShadowTextView(mBAcquireRewardPopView.getContext(), gradientAndShadowParameters);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, 0, af.b(mBAcquireRewardPopView.getContext(), 12.0f));
        layoutParams2.gravity = 1;
        mBGradientAndShadowTextView.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        String string = mBAcquireRewardPopView.b.viewType == 1 ? mBAcquireRewardPopView.b.successTitle : (mBAcquireRewardPopView.b.viewType == 2 ? mBAcquireRewardPopView.b.slideSuccessTitle : "");
        mBGradientAndShadowTextView.setGravity(17);
        mBGradientAndShadowTextView.setText((CharSequence)String.format((String)" %s ", (Object[])new Object[]{string}));
        linearLayout.addView((View)mBGradientAndShadowTextView);
        GradientDrawable gradientDrawable = mBAcquireRewardPopView.a(new int[]{16626264, -1860022, -1860022, 15968336}, GradientDrawable.Orientation.LEFT_RIGHT);
        TextView textView = new TextView(mBAcquireRewardPopView.getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        textView.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        textView.setTextColor(mBAcquireRewardPopView.b.successTipTextColor);
        String string2 = mBAcquireRewardPopView.b.successTip;
        Object[] arrobject = new Object[]{mBAcquireRewardPopView.b.reduceTime};
        textView.setText((CharSequence)String.format((String)string2, (Object[])arrobject));
        int n2 = af.b(mBAcquireRewardPopView.getContext(), 6.0f);
        int n3 = af.b(mBAcquireRewardPopView.getContext(), 32.0f);
        textView.setPadding(n3, n2, n3, n2);
        textView.setBackground((Drawable)gradientDrawable);
        linearLayout.addView((View)textView);
        return linearLayout;
    }

    static /* synthetic */ View f(MBAcquireRewardPopView mBAcquireRewardPopView) {
        LinearLayout linearLayout = new LinearLayout(mBAcquireRewardPopView.getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        linearLayout.setOrientation(1);
        MBGradientAndShadowTextView.GradientAndShadowParameters gradientAndShadowParameters = new MBGradientAndShadowTextView.GradientAndShadowParameters();
        gradientAndShadowParameters.gradientStartColor = mBAcquireRewardPopView.b.failTitleGradientStartColor;
        gradientAndShadowParameters.gradientEndColor = mBAcquireRewardPopView.b.failTitleGradientEndColor;
        gradientAndShadowParameters.shadowColor = mBAcquireRewardPopView.b.failTitleShadowColor;
        MBGradientAndShadowTextView mBGradientAndShadowTextView = new MBGradientAndShadowTextView(mBAcquireRewardPopView.getContext(), gradientAndShadowParameters);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, 0, af.b(mBAcquireRewardPopView.getContext(), 12.0f));
        layoutParams2.gravity = 1;
        mBGradientAndShadowTextView.setGravity(17);
        mBGradientAndShadowTextView.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        Object[] arrobject = new Object[]{mBAcquireRewardPopView.b.failTitle};
        mBGradientAndShadowTextView.setText((CharSequence)String.format((String)" %s ", (Object[])arrobject));
        linearLayout.addView((View)mBGradientAndShadowTextView);
        GradientDrawable gradientDrawable = mBAcquireRewardPopView.a(new int[]{11573888, -5203328, -5203328, 11573888}, GradientDrawable.Orientation.LEFT_RIGHT);
        TextView textView = new TextView(mBAcquireRewardPopView.getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        textView.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        textView.setTextSize(12.0f);
        textView.setGravity(17);
        textView.setTextColor(mBAcquireRewardPopView.b.failTipTextColor);
        textView.setText((CharSequence)String.format((String)mBAcquireRewardPopView.b.failTip, (Object[])new Object[]{""}));
        int n2 = af.b(mBAcquireRewardPopView.getContext(), 6.0f);
        int n3 = af.b(mBAcquireRewardPopView.getContext(), 32.0f);
        textView.setPadding(n3, n2, n3, n2);
        textView.setBackground((Drawable)gradientDrawable);
        linearLayout.addView((View)textView);
        return linearLayout;
    }

    static /* synthetic */ int i(MBAcquireRewardPopView mBAcquireRewardPopView) {
        int n2 = mBAcquireRewardPopView.h;
        mBAcquireRewardPopView.h = n2 - 1;
        return n2;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void init(AcquireRewardPopViewParameters acquireRewardPopViewParameters) {
        if (acquireRewardPopViewParameters == null) {
            aa.d((String)"MBAcquireRewardPopView", (String)"Must generate parameters.");
            return;
        }
        this.b = acquireRewardPopViewParameters;
        int n2 = acquireRewardPopViewParameters.viewType;
        View view = null;
        if (n2 == 1) {
            ArrayList arrayList = new ArrayList();
            AcquireRewardPopViewParameters acquireRewardPopViewParameters2 = this.b;
            if (acquireRewardPopViewParameters2 != null) {
                if (acquireRewardPopViewParameters2.rightAnswerList != null) {
                    arrayList.addAll((Collection)this.b.rightAnswerList);
                }
                if (this.b.wrongAnswerList != null) {
                    int n3 = new Random().nextInt(this.b.wrongAnswerList.size());
                    if (n3 > this.b.wrongAnswerList.size() - 1) {
                        n3 = 0;
                    }
                    arrayList.add(this.b.wrongAnswerList.get(n3));
                }
            }
            view = this.a((ArrayList<String>)arrayList);
            if (this.b.canClickMaskArea) {
                this.setOnClickListener(this.p);
            }
        }
        if (this.b.viewType == 2) {
            int n4 = af.b(this.getContext(), 290.0f);
            view = new LinearLayout(this.getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(n4, -2);
            layoutParams.addRule(13);
            view.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            view.setOrientation(1);
            MBGradientAndShadowTextView.GradientAndShadowParameters gradientAndShadowParameters = new MBGradientAndShadowTextView.GradientAndShadowParameters();
            gradientAndShadowParameters.gradientStartColor = this.b.successTitleGradientStartColor;
            gradientAndShadowParameters.gradientEndColor = this.b.successTitleGradientEndColor;
            gradientAndShadowParameters.shadowColor = this.b.successTitleShadowColor;
            gradientAndShadowParameters.textSize = 30;
            MBGradientAndShadowTextView mBGradientAndShadowTextView = new MBGradientAndShadowTextView(this.getContext(), gradientAndShadowParameters);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMargins(0, 0, 0, af.b(this.getContext(), 12.0f));
            layoutParams2.gravity = 1;
            mBGradientAndShadowTextView.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
            Object[] arrobject = new Object[]{this.b.slideTitle};
            mBGradientAndShadowTextView.setText((CharSequence)String.format((String)" %s ", (Object[])arrobject));
            mBGradientAndShadowTextView.setGravity(17);
            view.addView((View)mBGradientAndShadowTextView);
            GradientDrawable gradientDrawable = this.a(new int[]{16626264, -1860022, -1860022, 15968336}, GradientDrawable.Orientation.LEFT_RIGHT);
            this.k = new TextView(this.getContext());
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 1;
            layoutParams3.setMargins(0, 0, 0, af.b(this.getContext(), 25.0f));
            this.k.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
            this.k.setTextSize(12.0f);
            this.k.setGravity(17);
            this.k.setTextColor(this.b.successTipTextColor);
            TextView textView = this.k;
            String string = this.b.slideTip;
            Object[] arrobject2 = new Object[]{this.b.reduceTime};
            textView.setText((CharSequence)String.format((String)string, (Object[])arrobject2));
            int n5 = af.b(this.getContext(), 6.0f);
            int n6 = af.b(this.getContext(), 32.0f);
            this.k.setPadding(n6, n5, n6, n5);
            this.k.setBackground((Drawable)gradientDrawable);
            view.addView((View)this.k);
            ImageView imageView = new ImageView(this.getContext());
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.gravity = 1;
            imageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
            imageView.setBackgroundResource(this.getResources().getIdentifier("mbridge_slide_rightarrow", "drawable", b.d().b()));
            view.addView((View)imageView);
            ImageView imageView2 = new ImageView(this.getContext());
            imageView2.setLayoutParams((ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-2, -2));
            imageView2.setBackgroundResource(this.getResources().getIdentifier("mbridge_slide_hand", "drawable", b.d().b()));
            view.addView((View)imageView2);
            imageView2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(){

                public void onViewAttachedToWindow(View view) {
                    MBAcquireRewardPopView.a(MBAcquireRewardPopView.this, view);
                }

                public void onViewDetachedFromWindow(View view) {
                    if (MBAcquireRewardPopView.this.c != null) {
                        MBAcquireRewardPopView.this.c.cancel();
                    }
                }
            });
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(){

                public void onViewAttachedToWindow(View view) {
                    MBAcquireRewardPopView.this.setLongClickable(true);
                    MBAcquireRewardPopView mBAcquireRewardPopView = MBAcquireRewardPopView.this;
                    mBAcquireRewardPopView.setOnTouchListener(mBAcquireRewardPopView.o);
                }

                public void onViewDetachedFromWindow(View view) {
                }
            });
        }
        if (view != null) {
            this.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
            this.setBackgroundColor(this.b.containerBackgroundColor);
            this.addView(view);
            if (this.b.autoDismissTime > 0) {
                this.h = this.b.autoDismissTime;
                this.post(this.m);
                this.i = true;
            }
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.removeCallbacks(this.m);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void onPause() {
        if (this.i && this.h > 0) {
            this.removeCallbacks(this.m);
        }
    }

    public void onResume() {
        if (this.i && this.h > 0) {
            this.post(this.m);
        }
    }

    public void onStop() {
        if (this.i && this.h > 0) {
            this.removeCallbacks(this.m);
        }
    }

    public void onTimeLessThanReduce(int n2) {
        this.b.reduceTime = n2;
        TextView textView = this.k;
        if (textView != null) {
            String string = this.b.tips;
            Object[] arrobject = new Object[]{this.b.reduceTime};
            textView.setText((CharSequence)String.format((String)string, (Object[])arrobject));
        }
    }

}

