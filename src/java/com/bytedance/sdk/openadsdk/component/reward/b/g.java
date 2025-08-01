/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.Color
 *  android.graphics.drawable.Drawable
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.component.reward.b;

import android.app.Activity;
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
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.j;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.component.reward.b.c;
import com.bytedance.sdk.openadsdk.component.reward.view.RatioImageView;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.b.e;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.f.d;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class g
extends b {
    private String A = "fullscreen_interstitial_ad";
    private boolean o;
    private final int p = this.b.ad();
    private View q;
    private RatioImageView r;
    private TTRoundRectImageView s;
    private PAGTextView t;
    private PAGTextView u;
    private PAGTextView v;
    private TTRatingBar2 w;
    private PAGTextView x;
    private PAGTextView y;
    private PAGRelativeLayout z;

    public g(a a2) {
        super(a2);
        boolean bl = this.a.j == 2;
        this.o = bl;
    }

    private void C() {
        boolean bl = this.a.j == 2;
        this.o = bl;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("initFullImageView: ");
        stringBuilder.append(this.o);
        stringBuilder.append(", ");
        stringBuilder.append(this.p);
        l.b("TTAD.RFTI", stringBuilder.toString());
        if (this.o) {
            int n2 = this.p;
            if (n2 != 3) {
                if (n2 != 33) {
                    this.I();
                    return;
                }
                this.G();
                return;
            }
            this.E();
            return;
        }
        int n3 = this.p;
        if (n3 != 3) {
            if (n3 != 33) {
                this.H();
                return;
            }
            this.F();
            return;
        }
        this.D();
    }

    private void D() {
        this.q = this.c((Context)this.a.V);
        this.J();
    }

    private void E() {
        final TTBaseVideoActivity tTBaseVideoActivity = this.a.V;
        this.q = this.b((Context)tTBaseVideoActivity);
        this.a((View)this.r);
        this.a((View)this.s);
        this.a((View)this.t);
        this.a((View)this.u);
        this.a((View)this.v);
        this.a((View)this.x);
        this.y.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                try {
                    TTWebsiteActivity.a((Context)tTBaseVideoActivity, g.this.b, g.this.A);
                    return;
                }
                catch (Throwable throwable) {
                    l.e("TTAD.RFTI", throwable.getMessage());
                    return;
                }
            }
        });
        this.x.post(new Runnable(){

            public void run() {
                int n2 = g.this.z.getWidth() / 2;
                if (n2 >= ad.c(com.bytedance.sdk.openadsdk.core.o.a(), 90.0f)) {
                    ViewGroup.LayoutParams layoutParams = g.this.x.getLayoutParams();
                    if (layoutParams.width > 0) {
                        layoutParams.width = Math.min((int)n2, (int)layoutParams.width);
                        g.this.x.setLayoutParams(layoutParams);
                    }
                }
            }
        });
    }

    private void F() {
        this.q = this.d((Context)this.a.V);
        this.J();
    }

    private void G() {
        this.q = this.a((Context)this.a.V, 0);
        this.J();
    }

    private void H() {
        final TTBaseVideoActivity tTBaseVideoActivity = this.a.V;
        this.q = this.e((Context)tTBaseVideoActivity);
        this.a((View)this.r);
        this.a((View)this.s);
        this.a((View)this.t);
        this.a((View)this.u);
        this.a((View)this.x);
        this.y.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                try {
                    TTWebsiteActivity.a((Context)tTBaseVideoActivity, g.this.b, g.this.A);
                    return;
                }
                catch (Throwable throwable) {
                    l.e("TTAD.RFTI", throwable.getMessage());
                    return;
                }
            }
        });
    }

    private void I() {
        this.q = this.a((Context)this.a.V, 2);
        this.J();
    }

    private void J() {
        if (this.q == null) {
            return;
        }
        final TTBaseVideoActivity tTBaseVideoActivity = this.a.V;
        this.a((View)this.r);
        this.a((View)this.s);
        this.a((View)this.t);
        this.a((View)this.u);
        this.a((View)this.v);
        this.a((View)this.w);
        this.a((View)this.x);
        this.y.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                try {
                    TTWebsiteActivity.a((Context)tTBaseVideoActivity, g.this.b, g.this.A);
                    return;
                }
                catch (Throwable throwable) {
                    l.e("TTAD.RFTI", throwable.getMessage());
                    return;
                }
            }
        });
    }

    private void K() {
        TTRatingBar2 tTRatingBar2 = this.w;
        if (tTRatingBar2 == null) {
            return;
        }
        ad.a(null, tTRatingBar2, this.b);
    }

    private void L() {
        if (this.v != null) {
            if (this.b == null) {
                return;
            }
            ad.a((TextView)this.v, this.b, (Context)this.a.V, "tt_comment_num_backup");
        }
    }

    private boolean M() {
        if (this.b == null) {
            return false;
        }
        int n2 = this.b.u();
        boolean bl = false;
        if (n2 == 2) {
            bl = true;
        }
        return bl;
    }

    private int a(float f2) {
        return ad.b((Context)this.a.V, f2);
    }

    private View a(Context context, int n2) {
        RatioImageView ratioImageView;
        PAGTextView pAGTextView;
        TTRoundRectImageView tTRoundRectImageView;
        PAGTextView pAGTextView2;
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.r = ratioImageView = new RatioImageView(context);
        ratioImageView.setId(com.bytedance.sdk.openadsdk.utils.i.au);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        this.r.setScaleType(ImageView.ScaleType.FIT_XY);
        this.r.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        PAGRelativeLayout pAGRelativeLayout2 = new PAGRelativeLayout(context);
        pAGRelativeLayout2.setId(com.bytedance.sdk.openadsdk.utils.i.av);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, this.a(70.0f));
        if (n2 == 0) {
            layoutParams2.leftMargin = this.a(20.0f);
        } else if (n2 == 2) {
            layoutParams2 = new RelativeLayout.LayoutParams(-1, this.a(100.0f));
            layoutParams2.leftMargin = this.a(25.0f);
        }
        layoutParams2.topMargin = this.a(60.0f);
        layoutParams2.addRule(1, com.bytedance.sdk.openadsdk.utils.i.au);
        pAGRelativeLayout2.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.s = tTRoundRectImageView = new TTRoundRectImageView(context);
        tTRoundRectImageView.setId(com.bytedance.sdk.openadsdk.utils.i.as);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(this.a(69.0f), this.a(69.0f));
        if (n2 == 2) {
            layoutParams3 = new RelativeLayout.LayoutParams(this.a(80.0f), this.a(80.0f));
        }
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.s.setBackgroundColor(0);
        this.s.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        if (n2 == 2) {
            layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
        }
        layoutParams4.addRule(1, com.bytedance.sdk.openadsdk.utils.i.as);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setGravity(16);
        pAGLinearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        this.t = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, this.a(27.0f));
        if (n2 == 2) {
            layoutParams5 = new LinearLayout.LayoutParams(-2, this.a(33.0f));
        }
        layoutParams5.leftMargin = this.a(14.0f);
        this.t.setEllipsize(TextUtils.TruncateAt.END);
        this.t.setGravity(16);
        this.t.setMaxWidth(this.a(176.0f));
        this.t.setSingleLine(true);
        this.t.setTextColor(Color.parseColor((String)"#ffffffff"));
        this.t.setTextSize(17.0f);
        this.t.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = this.a(14.0f);
        layoutParams6.topMargin = this.a(10.0f);
        pAGLinearLayout2.setGravity(16);
        pAGLinearLayout2.setOrientation(0);
        pAGLinearLayout2.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        this.w = new TTRatingBar2(context, null);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, this.a(14.0f));
        if (n2 == 2) {
            layoutParams7 = new LinearLayout.LayoutParams(-2, this.a(20.0f));
        }
        layoutParams7.gravity = 17;
        this.w.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        if (n2 == 2) {
            this.v = new PAGTextView(context);
            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams8.leftMargin = this.a(10.0f);
            this.v.setEllipsize(TextUtils.TruncateAt.END);
            this.v.setMaxWidth(this.a(170.0f));
            this.v.setSingleLine(true);
            this.v.setText((CharSequence)s.a(context, "tt_comment_num"));
            this.v.setTextColor(Color.parseColor((String)"#ffffffff"));
            this.v.setTextSize(15.0f);
            this.v.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
        }
        this.u = pAGTextView = new PAGTextView(context);
        pAGTextView.setId(com.bytedance.sdk.openadsdk.utils.i.aw);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams9.addRule(3, com.bytedance.sdk.openadsdk.utils.i.av);
        layoutParams9.topMargin = this.a(30.0f);
        layoutParams9.addRule(1, com.bytedance.sdk.openadsdk.utils.i.au);
        if (n2 == 0) {
            layoutParams9.leftMargin = this.a(20.0f);
            this.u.setGravity(17);
        } else if (n2 == 2) {
            layoutParams9.leftMargin = this.a(20.0f);
        }
        this.u.setTextColor(Color.parseColor((String)"#ffffff"));
        this.u.setTextSize(17.0f);
        this.u.setLayoutParams((ViewGroup.LayoutParams)layoutParams9);
        this.x = new PAGTextView(context);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, this.a(40.0f));
        layoutParams10.addRule(3, com.bytedance.sdk.openadsdk.utils.i.aw);
        layoutParams10.addRule(14);
        layoutParams10.addRule(15);
        if (n2 == 0) {
            layoutParams10.leftMargin = this.a(40.0f);
            layoutParams10.topMargin = this.a(80.0f);
            layoutParams10.rightMargin = this.a(40.0f);
        } else if (n2 == 2) {
            layoutParams10.leftMargin = this.a(25.0f);
            layoutParams10.topMargin = this.a(60.0f);
            layoutParams10.rightMargin = this.a(25.0f);
        }
        layoutParams10.addRule(1, com.bytedance.sdk.openadsdk.utils.i.au);
        this.x.setBackground(s.c(context, "tt_reward_video_download_btn_bg"));
        this.x.setGravity(17);
        this.x.setText((CharSequence)s.a(context, "tt_video_download_apk"));
        this.x.setTextColor(Color.parseColor((String)"#ffffff"));
        this.x.setTextSize(15.0f);
        this.x.setLayoutParams((ViewGroup.LayoutParams)layoutParams10);
        this.y = pAGTextView2 = new PAGTextView(context);
        pAGTextView2.setId(520093757);
        RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(this.a(32.0f), this.a(14.0f));
        layoutParams11.addRule(9);
        layoutParams11.addRule(12);
        layoutParams11.leftMargin = this.a(16.0f);
        layoutParams11.bottomMargin = this.a(20.0f);
        this.y.setBackground(s.c(context, "tt_ad_logo_new"));
        this.y.setGravity(17);
        this.y.setPadding(this.a(2.0f), 0, 0, 0);
        this.y.setLayoutParams((ViewGroup.LayoutParams)layoutParams11);
        pAGRelativeLayout.addView((View)this.r);
        pAGRelativeLayout.addView((View)pAGRelativeLayout2);
        pAGRelativeLayout2.addView((View)this.s);
        pAGRelativeLayout2.addView((View)pAGLinearLayout);
        pAGLinearLayout.addView((View)this.t);
        pAGLinearLayout.addView((View)pAGLinearLayout2);
        pAGLinearLayout2.addView((View)this.w);
        if (n2 == 2) {
            pAGLinearLayout2.addView((View)this.v);
        }
        pAGRelativeLayout.addView((View)this.u);
        pAGRelativeLayout.addView((View)this.x);
        pAGRelativeLayout.addView((View)this.y);
        return pAGRelativeLayout;
    }

    private void a(ImageView imageView) {
        n n2;
        if (this.b == null) {
            return;
        }
        List<n> list = this.b.Q();
        if (list != null && list.size() > 0 && (n2 = (n)list.get(0)) != null) {
            d.a((n)list.get(0)).a(u.b).a(com.bytedance.sdk.openadsdk.f.c.a(this.b, n2.a(), imageView));
        }
    }

    private View b(Context context) {
        TTRoundRectImageView tTRoundRectImageView;
        PAGRelativeLayout pAGRelativeLayout;
        PAGTextView pAGTextView;
        PAGTextView pAGTextView2;
        PAGRelativeLayout pAGRelativeLayout2 = new PAGRelativeLayout(context);
        pAGRelativeLayout2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.r = new RatioImageView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        this.r.setScaleType(ImageView.ScaleType.FIT_XY);
        this.r.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        pAGRelativeLayout2.addView((View)this.r);
        this.y = pAGTextView2 = new PAGTextView(context);
        pAGTextView2.setId(520093757);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(this.a(32.0f), this.a(14.0f));
        layoutParams2.addRule(2, com.bytedance.sdk.openadsdk.utils.i.ar);
        this.y.setBackground(s.c(context, "tt_ad_logo_new"));
        this.y.setPadding(this.a(2.0f), 0, 0, 0);
        this.y.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        pAGRelativeLayout2.addView((View)this.y);
        this.z = pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setId(com.bytedance.sdk.openadsdk.utils.i.ar);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, this.a(90.0f));
        layoutParams3.addRule(12);
        this.z.setBackgroundColor(Color.parseColor((String)"#E4FFFFFF"));
        this.z.setGravity(16);
        this.z.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        pAGRelativeLayout2.addView((View)this.z);
        this.s = tTRoundRectImageView = new TTRoundRectImageView(context);
        tTRoundRectImageView.setId(com.bytedance.sdk.openadsdk.utils.i.as);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(this.a(69.0f), this.a(69.0f));
        layoutParams4.addRule(9);
        layoutParams4.addRule(15);
        this.s.setBackgroundColor(0);
        this.s.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        this.z.addView((View)this.s);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams5.addRule(1, com.bytedance.sdk.openadsdk.utils.i.as);
        layoutParams5.addRule(0, com.bytedance.sdk.openadsdk.utils.i.at);
        pAGLinearLayout.setGravity(16);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        this.z.addView((View)pAGLinearLayout);
        this.t = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, this.a(27.0f));
        layoutParams6.leftMargin = this.a(14.0f);
        this.t.setEllipsize(TextUtils.TruncateAt.END);
        this.t.setGravity(16);
        this.t.setMaxWidth(this.a(153.0f));
        this.t.setSingleLine(true);
        this.t.setTextColor(Color.parseColor((String)"#ff000000"));
        this.t.setTextSize(17.0f);
        this.t.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        pAGLinearLayout.addView((View)this.t);
        this.u = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams7.leftMargin = this.a(14.0f);
        layoutParams7.topMargin = this.a(5.0f);
        this.u.setEllipsize(TextUtils.TruncateAt.END);
        this.u.setSingleLine(true);
        this.u.setTextColor(Color.parseColor((String)"#4A4A4A"));
        this.u.setTextSize(15.0f);
        this.u.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        pAGLinearLayout.addView((View)this.u);
        this.x = pAGTextView = new PAGTextView(context);
        pAGTextView.setId(com.bytedance.sdk.openadsdk.utils.i.at);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, this.a(36.0f));
        layoutParams8.addRule(11);
        layoutParams8.addRule(15);
        layoutParams8.rightMargin = this.a(15.0f);
        this.x.setMinWidth(this.a(90.0f));
        this.x.setBackground(s.c(context, "tt_download_corner_bg"));
        this.x.setGravity(17);
        this.x.setSingleLine(true);
        this.x.setText((CharSequence)s.a(context, "tt_video_download_apk"));
        this.x.setTextColor(Color.parseColor((String)"#ffffff"));
        this.x.setTextSize(17.0f);
        this.x.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
        this.z.addView((View)this.x);
        return pAGRelativeLayout2;
    }

    private View c(Context context) {
        PAGTextView pAGTextView;
        RatioImageView ratioImageView;
        LinearLayout linearLayout = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 1.0f;
        pAGRelativeLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.r = ratioImageView = new RatioImageView(context);
        ratioImageView.setId(com.bytedance.sdk.openadsdk.utils.i.au);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        this.r.setScaleType(ImageView.ScaleType.FIT_XY);
        this.r.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        this.y = pAGTextView = new PAGTextView(context);
        pAGTextView.setId(520093757);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(this.a(32.0f), this.a(14.0f));
        layoutParams4.addRule(8, com.bytedance.sdk.openadsdk.utils.i.au);
        this.y.setBackground(s.c(context, "tt_ad_logo_new"));
        this.y.setPadding(this.a(2.0f), 0, 0, 0);
        this.y.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams5.weight = 2.0f;
        pAGLinearLayout.setGravity(17);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        this.s = new TTRoundRectImageView(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(this.a(80.0f), this.a(80.0f));
        this.s.setBackgroundColor(0);
        this.s.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        pAGLinearLayout.addView((View)this.s);
        this.t = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, this.a(28.0f));
        this.t.setEllipsize(TextUtils.TruncateAt.END);
        this.t.setMaxWidth(this.a(180.0f));
        this.t.setSingleLine(true);
        this.t.setTextColor(Color.parseColor((String)"#ffffff"));
        this.t.setTextSize(20.0f);
        this.t.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        this.u = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams8.leftMargin = this.a(40.0f);
        layoutParams8.topMargin = this.a(20.0f);
        layoutParams8.rightMargin = this.a(40.0f);
        this.u.setGravity(17);
        this.u.setTextColor(Color.parseColor((String)"#ffffff"));
        this.u.setTextSize(20.0f);
        this.u.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
        this.v = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, this.a(20.0f));
        layoutParams9.topMargin = this.a(50.0f);
        this.v.setEllipsize(TextUtils.TruncateAt.END);
        this.v.setSingleLine(true);
        this.v.setText((CharSequence)s.a(context, "tt_comment_num_backup"));
        this.v.setTextColor(Color.parseColor((String)"#ff93959a"));
        this.v.setTextSize(14.0f);
        this.v.setLayoutParams((ViewGroup.LayoutParams)layoutParams9);
        this.w = new TTRatingBar2(context, null);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-2, this.a(16.0f));
        layoutParams10.gravity = 17;
        layoutParams10.topMargin = this.a(12.0f);
        this.w.setLayoutParams((ViewGroup.LayoutParams)layoutParams10);
        this.x = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-1, this.a(40.0f));
        layoutParams11.leftMargin = this.a(40.0f);
        layoutParams11.rightMargin = this.a(40.0f);
        layoutParams11.topMargin = this.a(30.0f);
        this.x.setBackground(s.c(context, "tt_reward_video_download_btn_bg"));
        this.x.setGravity(17);
        this.x.setText((CharSequence)s.a(context, "tt_video_download_apk"));
        this.x.setTextColor(Color.parseColor((String)"#ffffff"));
        this.x.setTextSize(15.0f);
        this.x.setLayoutParams((ViewGroup.LayoutParams)layoutParams11);
        linearLayout.addView((View)pAGRelativeLayout);
        pAGRelativeLayout.addView((View)this.r);
        pAGRelativeLayout.addView((View)this.y);
        linearLayout.addView((View)pAGLinearLayout);
        pAGLinearLayout.addView((View)this.t);
        pAGLinearLayout.addView((View)this.u);
        pAGLinearLayout.addView((View)this.v);
        pAGLinearLayout.addView((View)this.w);
        pAGLinearLayout.addView((View)this.x);
        return linearLayout;
    }

    public static boolean c(q q2) {
        boolean bl = q2.aW();
        boolean bl2 = false;
        if (!bl) {
            if (q.c(q2)) {
                return false;
            }
            float f2 = q2.al() FCMPL 100.0f;
            bl2 = false;
            if (f2 == false) {
                bl2 = true;
            }
        }
        return bl2;
    }

    private View d(Context context) {
        TTRoundRectImageView tTRoundRectImageView;
        PAGTextView pAGTextView;
        PAGTextView pAGTextView2;
        RatioImageView ratioImageView;
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        PAGRelativeLayout pAGRelativeLayout2 = new PAGRelativeLayout(context);
        pAGRelativeLayout2.setId(com.bytedance.sdk.openadsdk.utils.i.av);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.a(70.0f));
        layoutParams.topMargin = this.a(45.0f);
        layoutParams.leftMargin = this.a(20.0f);
        layoutParams.rightMargin = this.a(20.0f);
        pAGRelativeLayout2.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.s = tTRoundRectImageView = new TTRoundRectImageView(context);
        tTRoundRectImageView.setId(com.bytedance.sdk.openadsdk.utils.i.as);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(this.a(65.0f), this.a(65.0f));
        layoutParams2.addRule(9);
        layoutParams2.addRule(15);
        this.s.setBackgroundColor(0);
        this.s.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams3.addRule(1, com.bytedance.sdk.openadsdk.utils.i.as);
        pAGLinearLayout.setGravity(16);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        this.t = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, this.a(27.0f));
        layoutParams4.leftMargin = this.a(14.0f);
        this.t.setEllipsize(TextUtils.TruncateAt.END);
        this.t.setGravity(16);
        this.t.setMaxWidth(this.a(176.0f));
        this.t.setSingleLine(true);
        this.t.setTextColor(Color.parseColor((String)"#ffffffff"));
        this.t.setTextSize(17.0f);
        this.t.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = this.a(10.0f);
        pAGLinearLayout2.setGravity(16);
        pAGLinearLayout2.setOrientation(0);
        pAGLinearLayout2.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        this.w = new TTRatingBar2(context, null);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = this.a(14.0f);
        layoutParams6.gravity = 17;
        this.w.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        this.v = new PAGTextView(context);
        new LinearLayout.LayoutParams((int)-2, (int)-2).leftMargin = this.a(10.0f);
        this.v.setEllipsize(TextUtils.TruncateAt.END);
        this.v.setMaxWidth(this.a(170.0f));
        this.v.setSingleLine(true);
        this.v.setText((CharSequence)s.a(context, "tt_comment_num"));
        this.v.setTextColor(Color.parseColor((String)"#ffffffff"));
        this.v.setTextSize(13.0f);
        this.r = ratioImageView = new RatioImageView(context);
        ratioImageView.setId(com.bytedance.sdk.openadsdk.utils.i.au);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams7.topMargin = this.a(31.0f);
        layoutParams7.addRule(3, com.bytedance.sdk.openadsdk.utils.i.av);
        this.r.setScaleType(ImageView.ScaleType.FIT_XY);
        this.r.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        this.y = pAGTextView = new PAGTextView(context);
        pAGTextView.setId(520093757);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(this.a(32.0f), this.a(14.0f));
        layoutParams8.addRule(8, com.bytedance.sdk.openadsdk.utils.i.au);
        layoutParams8.leftMargin = this.a(5.0f);
        layoutParams8.bottomMargin = this.a(5.0f);
        this.y.setBackground(s.c(context, "tt_ad_logo_new"));
        this.y.setGravity(17);
        this.y.setPadding(this.a(2.0f), 0, 0, 0);
        this.y.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
        this.u = pAGTextView2 = new PAGTextView(context);
        pAGTextView2.setId(com.bytedance.sdk.openadsdk.utils.i.aw);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams9.addRule(3, com.bytedance.sdk.openadsdk.utils.i.au);
        layoutParams9.leftMargin = this.a(40.0f);
        layoutParams9.topMargin = this.a(20.0f);
        layoutParams9.rightMargin = this.a(40.0f);
        this.u.setGravity(17);
        this.u.setTextColor(Color.parseColor((String)"#ffffff"));
        this.u.setTextSize(17.0f);
        this.u.setLayoutParams((ViewGroup.LayoutParams)layoutParams9);
        this.x = new PAGTextView(context);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, this.a(40.0f));
        layoutParams10.addRule(3, com.bytedance.sdk.openadsdk.utils.i.aw);
        layoutParams10.addRule(13);
        layoutParams10.leftMargin = this.a(40.0f);
        layoutParams10.topMargin = this.a(35.0f);
        layoutParams10.rightMargin = this.a(40.0f);
        this.x.setBackground(s.c(context, "tt_reward_video_download_btn_bg"));
        this.x.setGravity(17);
        this.x.setText((CharSequence)s.a(context, "tt_video_download_apk"));
        this.x.setTextColor(Color.parseColor((String)"#ffffff"));
        this.x.setTextSize(15.0f);
        this.x.setLayoutParams((ViewGroup.LayoutParams)layoutParams10);
        pAGRelativeLayout.addView((View)pAGRelativeLayout2);
        pAGRelativeLayout2.addView((View)this.s);
        pAGRelativeLayout2.addView((View)pAGLinearLayout);
        pAGLinearLayout.addView((View)this.t);
        pAGLinearLayout.addView((View)pAGLinearLayout2);
        pAGLinearLayout2.addView((View)this.w);
        pAGLinearLayout2.addView((View)this.v);
        pAGRelativeLayout.addView((View)this.r);
        pAGRelativeLayout.addView((View)this.y);
        pAGRelativeLayout.addView((View)this.u);
        pAGRelativeLayout.addView((View)this.x);
        return pAGRelativeLayout;
    }

    private void d(q q2) {
        PAGTextView pAGTextView;
        PAGTextView pAGTextView2;
        if (q2 == null) {
            return;
        }
        RatioImageView ratioImageView = this.r;
        if (ratioImageView != null) {
            int n2 = this.p;
            if (n2 == 33) {
                ratioImageView.setRatio(1.0f);
            } else if (n2 == 3) {
                ratioImageView.setRatio(1.91f);
            } else {
                ratioImageView.setRatio(0.56f);
            }
            this.a(this.r);
        }
        if (this.s != null && this.b.N() != null && !TextUtils.isEmpty((CharSequence)this.b.N().a())) {
            com.bytedance.sdk.openadsdk.k.c.a().a(this.b.N().a(), this.b.N().b(), this.b.N().c(), this.s, this.b);
        }
        if ((pAGTextView = this.t) != null) {
            pAGTextView.setText((CharSequence)this.a(this.b));
        }
        if ((pAGTextView2 = this.u) != null) {
            pAGTextView2.setText((CharSequence)this.b(this.b));
        }
        this.K();
        this.L();
    }

    private View e(Context context) {
        PAGTextView pAGTextView;
        PAGRelativeLayout pAGRelativeLayout;
        PAGTextView pAGTextView2;
        TTRoundRectImageView tTRoundRectImageView;
        PAGRelativeLayout pAGRelativeLayout2 = new PAGRelativeLayout(context);
        pAGRelativeLayout2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.r = new RatioImageView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        this.r.setScaleType(ImageView.ScaleType.FIT_XY);
        this.r.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.z = pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setId(com.bytedance.sdk.openadsdk.utils.i.ar);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, this.a(100.0f));
        layoutParams2.addRule(12);
        layoutParams2.setMargins(this.a(15.0f), this.a(15.0f), this.a(15.0f), this.a(15.0f));
        this.z.setBackgroundColor(Color.parseColor((String)"#E4FFFFFF"));
        this.z.setGravity(16);
        this.z.setPadding(this.a(15.0f), 0, 0, 0);
        this.z.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        this.s = tTRoundRectImageView = new TTRoundRectImageView(context);
        tTRoundRectImageView.setId(com.bytedance.sdk.openadsdk.utils.i.as);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(this.a(69.0f), this.a(69.0f));
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.s.setBackgroundColor(0);
        this.s.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(1, com.bytedance.sdk.openadsdk.utils.i.as);
        pAGLinearLayout.setGravity(16);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams4);
        this.t = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, this.a(27.0f));
        layoutParams5.leftMargin = this.a(14.0f);
        this.t.setEllipsize(TextUtils.TruncateAt.END);
        this.t.setGravity(16);
        this.t.setMaxWidth(this.a(153.0f));
        this.t.setSingleLine(true);
        this.t.setTextColor(Color.parseColor((String)"#ff000000"));
        this.t.setTextSize(15.0f);
        this.t.setLayoutParams((ViewGroup.LayoutParams)layoutParams5);
        this.u = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = this.a(14.0f);
        this.u.setEllipsize(TextUtils.TruncateAt.END);
        this.u.setGravity(16);
        this.u.setMaxWidth(this.a(153.0f));
        this.u.setSingleLine(true);
        this.u.setTextColor(Color.parseColor((String)"#4A4A4A"));
        this.u.setTextSize(14.0f);
        this.u.setLayoutParams((ViewGroup.LayoutParams)layoutParams6);
        this.x = pAGTextView = new PAGTextView(context);
        pAGTextView.setId(com.bytedance.sdk.openadsdk.utils.i.at);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(this.a(80.0f), this.a(36.0f));
        layoutParams7.addRule(11);
        layoutParams7.addRule(15);
        layoutParams7.rightMargin = this.a(15.0f);
        this.x.setBackground(s.c(context, "tt_download_corner_bg"));
        this.x.setGravity(17);
        this.x.setText((CharSequence)s.a(context, "tt_video_download_apk"));
        this.x.setTextColor(Color.parseColor((String)"#ffffff"));
        this.x.setTextSize(15.0f);
        this.x.setLayoutParams((ViewGroup.LayoutParams)layoutParams7);
        this.y = pAGTextView2 = new PAGTextView(context);
        pAGTextView2.setId(520093757);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(this.a(32.0f), this.a(14.0f));
        layoutParams8.addRule(2, com.bytedance.sdk.openadsdk.utils.i.ar);
        layoutParams8.leftMargin = this.a(16.0f);
        layoutParams8.bottomMargin = this.a(10.0f);
        this.y.setBackground(s.c(context, "tt_ad_logo_new"));
        this.y.setGravity(17);
        this.y.setPadding(this.a(2.0f), 0, 0, 0);
        this.y.setLayoutParams((ViewGroup.LayoutParams)layoutParams8);
        pAGRelativeLayout2.addView((View)this.r);
        pAGRelativeLayout2.addView((View)this.z);
        this.z.addView((View)this.s);
        this.z.addView((View)pAGLinearLayout);
        pAGLinearLayout.addView((View)this.t);
        pAGLinearLayout.addView((View)this.u);
        this.z.addView((View)this.x);
        pAGRelativeLayout2.addView((View)this.y);
        return pAGRelativeLayout2;
    }

    private com.com.bytedance.overseas.sdk.a.c e(q q2) {
        if (q2.M() == 4) {
            return new com.com.bytedance.overseas.sdk.a.b(com.bytedance.sdk.openadsdk.core.o.a(), q2, this.A);
        }
        return null;
    }

    protected String a(q q2) {
        if (q2 == null) {
            return "";
        }
        if (q2.aa() != null && !TextUtils.isEmpty((CharSequence)q2.aa().b())) {
            return q2.aa().b();
        }
        if (!TextUtils.isEmpty((CharSequence)q2.L())) {
            return q2.L();
        }
        if (!TextUtils.isEmpty((CharSequence)q2.V())) {
            return q2.V();
        }
        return "";
    }

    protected void a(View view) {
        if (view != null && this.a.V != null) {
            com.bytedance.sdk.openadsdk.core.b.a a2;
            if (this.b == null) {
                return;
            }
            if (this.l == null) {
                TTBaseVideoActivity tTBaseVideoActivity = this.a.V;
                q q2 = this.b;
                String string2 = this.A;
                a2 = new com.bytedance.sdk.openadsdk.core.b.a((Context)tTBaseVideoActivity, q2, string2, ac.a(string2));
                a2.a(this.e(this.b));
                HashMap hashMap = new HashMap();
                if (t.k(this.b)) {
                    hashMap.put((Object)"click_scence", (Object)3);
                } else {
                    hashMap.put((Object)"click_scence", (Object)1);
                }
                a2.a((Map<String, Object>)hashMap);
            } else {
                a2 = this.l;
            }
            if (this.a.V != null) {
                a2.a(this.a.V);
            }
            view.setOnTouchListener((View.OnTouchListener)a2);
            view.setOnClickListener((View.OnClickListener)a2);
        }
    }

    @Override
    public void a(FrameLayout frameLayout) {
        this.C();
        this.d(this.b);
        frameLayout.addView(this.q);
    }

    @Override
    public void a(RewardFullBaseLayout rewardFullBaseLayout) {
        if (o.b(this.b)) {
            c.c(rewardFullBaseLayout);
            return;
        }
        if (o.c(this.b)) {
            c.d(rewardFullBaseLayout);
            return;
        }
        super.a(rewardFullBaseLayout);
    }

    protected String b(q q2) {
        if (q2 == null) {
            return "";
        }
        if (!TextUtils.isEmpty((CharSequence)q2.V())) {
            return q2.V();
        }
        if (!TextUtils.isEmpty((CharSequence)q2.W())) {
            return q2.W();
        }
        return "";
    }

    @Override
    public boolean e() {
        return this.M() || t.b(this.b);
        {
        }
    }

    @Override
    public boolean f() {
        return this.M();
    }

    @Override
    public void g() {
        this.f.d(8);
        this.f.c(8);
        this.h.c(false);
        this.h.d(false);
        boolean bl = this.b.u() == 2;
        if (bl) {
            this.h.a(false);
            this.f.f(8);
            return;
        }
        this.h.a(this.b.an());
        this.f.f(0);
        this.h.f();
    }

}

