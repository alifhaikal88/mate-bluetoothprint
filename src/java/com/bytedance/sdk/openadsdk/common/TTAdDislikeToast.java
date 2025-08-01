/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.TextView
 *  com.bytedance.sdk.component.utils.s
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ad;

public class TTAdDislikeToast
extends PAGFrameLayout {
    private static String c;
    private static String d;
    private static String e;
    private final Handler a = new Handler(Looper.getMainLooper());
    private TextView b;

    public TTAdDislikeToast(Context context) {
        this(context, null);
    }

    public TTAdDislikeToast(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTAdDislikeToast(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
        this.setVisibility(8);
        this.setClickable(false);
        this.setFocusable(false);
        this.a(context);
    }

    public static void a() {
        Context context = o.a();
        d = s.a((Context)context, (String)"tt_txt_skip");
        c = s.a((Context)context, (String)"tt_feedback_submit_text");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(s.a((Context)context, (String)"tt_feedback_thank_text"));
        stringBuilder.append("\n");
        stringBuilder.append(s.a((Context)context, (String)"tt_feedback_experience_text"));
        e = stringBuilder.toString();
    }

    private void a(Context context) {
        TextView textView;
        this.b = textView = new TextView(context);
        textView.setClickable(false);
        this.b.setFocusable(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        int n2 = ad.b((Context)o.a(), (float)20.0f);
        int n3 = ad.b((Context)o.a(), (float)12.0f);
        this.b.setPadding(n2, n3, n2, n3);
        this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.b.setTextColor(-1);
        this.b.setTextSize(16.0f);
        this.b.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor((String)"#CC000000"));
        gradientDrawable.setCornerRadius((float)ad.b((Context)o.a(), (float)6.0f));
        this.b.setBackgroundDrawable((Drawable)gradientDrawable);
        this.addView((View)this.b);
    }

    public static String getDislikeSendTip() {
        if (e == null) {
            Context context = o.a();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(s.a((Context)context, (String)"tt_feedback_thank_text"));
            stringBuilder.append("\n");
            stringBuilder.append(s.a((Context)context, (String)"tt_feedback_experience_text"));
            e = stringBuilder.toString();
        }
        return e;
    }

    public static String getDislikeTip() {
        if (c == null) {
            c = s.a((Context)o.a(), (String)"tt_feedback_submit_text");
        }
        return c;
    }

    public static String getSkipText() {
        if (d == null) {
            d = s.a((Context)o.a(), (String)"tt_txt_skip");
        }
        return d;
    }

    public void a(final String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        this.a.removeCallbacksAndMessages(null);
        this.a.post(new Runnable(){

            public void run() {
                if (TTAdDislikeToast.this.b != null) {
                    TTAdDislikeToast.this.b.setText((CharSequence)String.valueOf((Object)string));
                }
                TTAdDislikeToast.this.setVisibility(0);
            }
        });
        this.a.postDelayed(new Runnable(){

            public void run() {
                TTAdDislikeToast.this.setVisibility(8);
            }
        }, 2000L);
    }

    public void b() {
        this.setVisibility(8);
        this.a.removeCallbacksAndMessages(null);
    }

    public void c() {
        this.setVisibility(8);
        this.a.removeCallbacksAndMessages(null);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

}

