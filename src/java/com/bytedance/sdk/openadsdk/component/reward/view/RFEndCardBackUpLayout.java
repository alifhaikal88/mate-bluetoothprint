/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Color
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.TextView
 *  com.bytedance.sdk.component.widget.SSWebView
 *  com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
 *  com.bytedance.sdk.openadsdk.component.reward.a.a
 *  com.bytedance.sdk.openadsdk.component.reward.a.h
 *  com.bytedance.sdk.openadsdk.core.b.e
 *  com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2
 *  com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView
 *  com.bytedance.sdk.openadsdk.utils.i
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.h;
import com.bytedance.sdk.openadsdk.core.b.e;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.c;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

public class RFEndCardBackUpLayout
extends PAGFrameLayout {
    private boolean a;
    private a b;
    private TTRoundRectImageView c;
    private TextView d;
    private TTRatingBar2 e;
    private TextView f;
    private TextView g;
    private TextView h;

    public RFEndCardBackUpLayout(Context context) {
        super(context);
        this.setVisibility(8);
        this.setId(i.ap);
    }

    static /* synthetic */ a a(RFEndCardBackUpLayout rFEndCardBackUpLayout) {
        return rFEndCardBackUpLayout.b;
    }

    private void a() {
        TTRoundRectImageView tTRoundRectImageView;
        TextView textView;
        TTRatingBar2 tTRatingBar2;
        if (this.a) {
            return;
        }
        this.a = true;
        q q2 = this.b.a;
        if (q2.at()) {
            this.b();
            return;
        }
        this.c();
        Context context = this.getContext();
        e e2 = this.b.L.e();
        this.g.setOnClickListener((View.OnClickListener)e2);
        this.g.setOnTouchListener((View.OnTouchListener)e2);
        String string = q2.X();
        if (!TextUtils.isEmpty((CharSequence)string)) {
            this.g.setText((CharSequence)string);
        }
        if ((tTRoundRectImageView = this.c) != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams)tTRoundRectImageView.getLayoutParams();
            layoutParams.setMargins(0, ad.b(context, 50.0f), 0, 0);
            this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        }
        if (this.c != null && q2.N() != null && !TextUtils.isEmpty((CharSequence)q2.N().a())) {
            com.bytedance.sdk.openadsdk.k.c.a().a(q2.N(), (ImageView)this.c, q2);
        }
        if ((tTRatingBar2 = this.e) != null) {
            ad.a(null, tTRatingBar2, q2);
        }
        if (this.d != null) {
            if (q2.aa() != null && !TextUtils.isEmpty((CharSequence)q2.aa().b())) {
                this.d.setText((CharSequence)q2.aa().b());
            } else {
                this.d.setText((CharSequence)q2.V());
            }
        }
        if ((textView = this.f) != null) {
            ad.a(textView, q2, this.getContext(), "tt_comment_num_backup");
        }
        this.h.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                try {
                    TTWebsiteActivity.a((Context)RFEndCardBackUpLayout.a((RFEndCardBackUpLayout)RFEndCardBackUpLayout.this).V, RFEndCardBackUpLayout.a((RFEndCardBackUpLayout)RFEndCardBackUpLayout.this).a, RFEndCardBackUpLayout.a((RFEndCardBackUpLayout)RFEndCardBackUpLayout.this).g);
                }
                catch (Throwable throwable) {}
            }
        });
    }

    private void b() {
        Context context = this.getContext();
        this.setBackgroundColor(-16777216);
        PAGImageView pAGImageView = new PAGImageView(context);
        pAGImageView.setId(i.h);
        pAGImageView.setVisibility(8);
        this.addView((View)pAGImageView, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView = new SSWebView(context, true);
        sSWebView.setVisibility(8);
        sSWebView.setId(i.i);
        this.addView((View)sSWebView, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
    }

    private void c() {
        int n2;
        TTRoundRectImageView tTRoundRectImageView;
        Context context = this.getContext();
        this.setBackgroundColor(-1);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setGravity(1);
        pAGLinearLayout.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        this.addView((View)pAGLinearLayout, (ViewGroup.LayoutParams)layoutParams);
        this.c = tTRoundRectImageView = new TTRoundRectImageView(context);
        tTRoundRectImageView.setBackgroundColor(0);
        pAGLinearLayout.addView((View)this.c, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(ad.b(context, 100.0f), ad.b(context, 100.0f)));
        PAGTextView pAGTextView = new PAGTextView(context);
        this.d = pAGTextView;
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setSingleLine(true);
        this.d.setMaxWidth(ad.b(context, 180.0f));
        this.d.setTextColor(Color.parseColor((String)"#ff333333"));
        this.d.setTextSize(2, 20.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, ad.b(context, 28.0f));
        layoutParams2.topMargin = ad.b(context, 16.0f);
        pAGLinearLayout.addView((View)this.d, (ViewGroup.LayoutParams)layoutParams2);
        this.e = new TTRatingBar2(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, ad.b(context, 16.0f));
        layoutParams3.topMargin = ad.b(context, 12.0f);
        pAGLinearLayout.addView((View)this.e, (ViewGroup.LayoutParams)layoutParams3);
        PAGTextView pAGTextView2 = new PAGTextView(context);
        this.f = pAGTextView2;
        pAGTextView2.setEllipsize(TextUtils.TruncateAt.END);
        this.f.setSingleLine(true);
        this.f.setTextColor(Color.parseColor((String)"#ff93959a"));
        this.f.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, ad.b(context, 20.0f));
        layoutParams4.topMargin = ad.b(context, 8.0f);
        pAGLinearLayout.addView((View)this.f, (ViewGroup.LayoutParams)layoutParams4);
        PAGTextView pAGTextView3 = new PAGTextView(context);
        this.g = pAGTextView3;
        pAGTextView3.setId(520093707);
        this.g.setGravity(17);
        this.g.setText(s.b(context, "tt_video_download_apk"));
        this.g.setTextColor(-1);
        this.g.setTextSize(2, 16.0f);
        this.g.setBackgroundResource(s.d(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, ad.b(context, 46.0f));
        layoutParams5.bottomMargin = n2 = ad.b(context, 20.0f);
        layoutParams5.rightMargin = n2;
        layoutParams5.topMargin = n2;
        layoutParams5.leftMargin = n2;
        pAGLinearLayout.addView((View)this.g, (ViewGroup.LayoutParams)layoutParams5);
        PAGTextView pAGTextView4 = new PAGTextView(context);
        this.h = pAGTextView4;
        pAGTextView4.setBackgroundResource(s.d(context, "tt_ad_logo_new"));
        this.h.setGravity(17);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(ad.b(context, 32.0f), ad.b(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.bottomMargin = ad.b(context, 16.0f);
        layoutParams6.leftMargin = ad.b(context, 20.0f);
        pAGLinearLayout.addView((View)this.h, (ViewGroup.LayoutParams)layoutParams6);
    }

    public void a(a a2) {
        this.b = a2;
        if (a2.a.at()) {
            this.a();
        }
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setVisibility(int n2) {
        super.setVisibility(n2);
        if (n2 == 0) {
            this.a();
        }
    }

}

