/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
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
 *  android.widget.ImageView$ScaleType
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar
 *  com.bytedance.sdk.openadsdk.utils.i
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Locale
 */
package com.bytedance.sdk.openadsdk.core.widget;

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
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;
import java.util.Locale;

public class PlayableLoadingView
extends PAGFrameLayout {
    private PAGProgressBar a;
    private TextView b;
    private TextView c;
    private boolean d;

    public PlayableLoadingView(Context context) {
        super(context);
        this.setVisibility(8);
    }

    private void c() {
        TextView textView;
        if (this.d) {
            return;
        }
        this.d = true;
        this.setBackgroundColor(Color.parseColor((String)"#0D1833"));
        this.setClickable(true);
        Context context = this.getContext();
        int n2 = ad.b(context, 80.0f);
        int n3 = ad.b(context, 10.0f);
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        ImageView imageView = new ImageView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(n2, ad.b(context, 53.0f));
        layoutParams2.gravity = 17;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setBackgroundResource(s.d(context, "tt_pangle_logo_white"));
        linearLayout.addView((View)imageView, (ViewGroup.LayoutParams)layoutParams2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = n3;
        layoutParams3.gravity = 17;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        linearLayout.addView((View)linearLayout2);
        this.a = new PAGProgressBar(context, null, 16842872);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(n2, ad.b(context, 3.0f));
        layoutParams4.gravity = 17;
        this.a.setProgress(1);
        this.a.setProgressDrawable(s.c(context, "tt_playable_progress_style"));
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        linearLayout2.addView((View)this.a);
        this.b = new TextView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = n3;
        this.b.setGravity(16);
        int n4 = Color.parseColor((String)"#EEEEEE");
        this.b.setTextColor(n4);
        this.b.setTextSize(12.0f);
        this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        linearLayout2.addView((View)this.b);
        int n5 = ad.b(context, 24.0f);
        int n6 = ad.b(context, 8.0f);
        this.c = textView = new TextView(context);
        textView.setId(i.bf);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = ad.b(context, 72.0f);
        layoutParams6.gravity = 17;
        this.c.setBackgroundResource(s.d(context, "tt_playable_btn_bk"));
        this.c.setClickable(true);
        this.c.setPadding(n5, n6, n5, n6);
        this.c.setMaxLines(1);
        this.c.setEllipsize(TextUtils.TruncateAt.END);
        this.c.setTextColor(n4);
        this.c.setTextSize(14.0f);
        this.c.setText((CharSequence)s.a(context, "tt_try_now"));
        this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        linearLayout.addView((View)this.c);
        this.addView((View)linearLayout);
    }

    public void a() {
        this.setVisibility(8);
    }

    public void b() {
        this.c();
        this.setVisibility(0);
    }

    public TextView getPlayView() {
        return this.c;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setProgress(int n2) {
        PAGProgressBar pAGProgressBar;
        TextView textView;
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 > 100) {
            n2 = 100;
        }
        if ((pAGProgressBar = this.a) != null) {
            pAGProgressBar.setProgress(n2);
        }
        if ((textView = this.b) != null) {
            Locale locale = Locale.getDefault();
            Object[] arrobject = new Object[]{n2};
            textView.setText((CharSequence)String.format((Locale)locale, (String)"%d%%", (Object[])arrobject));
        }
    }
}

