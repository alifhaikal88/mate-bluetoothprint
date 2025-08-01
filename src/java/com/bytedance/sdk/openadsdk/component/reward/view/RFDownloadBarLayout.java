/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.animation.Keyframe
 *  android.animation.ObjectAnimator
 *  android.animation.PropertyValuesHolder
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.Color
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnLayoutChangeListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  com.bytedance.sdk.component.d.i
 *  com.bytedance.sdk.component.d.j
 *  com.bytedance.sdk.component.d.k
 *  com.bytedance.sdk.component.d.o
 *  com.bytedance.sdk.component.d.u
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.s
 *  com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
 *  com.bytedance.sdk.openadsdk.component.reward.a.a
 *  com.bytedance.sdk.openadsdk.component.reward.a.h
 *  com.bytedance.sdk.openadsdk.component.reward.a.l
 *  com.bytedance.sdk.openadsdk.core.b.c
 *  com.bytedance.sdk.openadsdk.core.b.e
 *  com.bytedance.sdk.openadsdk.core.b.g
 *  com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout
 *  com.bytedance.sdk.openadsdk.core.customview.PAGTextView
 *  com.bytedance.sdk.openadsdk.core.g.d
 *  com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2
 *  com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView
 *  com.bytedance.sdk.openadsdk.core.widget.c
 *  com.bytedance.sdk.openadsdk.core.widget.c$a
 *  com.bytedance.sdk.openadsdk.k.c
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  com.bytedance.sdk.openadsdk.utils.i
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.component.reward.view;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.j;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.o;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.a.h;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.core.b.e;
import com.bytedance.sdk.openadsdk.core.b.g;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.c;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.core.widget.c;
import com.bytedance.sdk.openadsdk.f.b;
import com.bytedance.sdk.openadsdk.f.d;
import com.bytedance.sdk.openadsdk.utils.ad;
import org.json.JSONObject;

public class RFDownloadBarLayout
extends PAGRelativeLayout {
    private TTRatingBar2 a;
    private TextView b;
    private TextView c;
    private TTRoundRectImageView d;
    private TextView e;
    private boolean f;
    private a g;
    private TextView h;

    public RFDownloadBarLayout(Context context) {
        super(context);
        this.setVisibility(8);
    }

    private static TTRatingBar2 a(Context context, int n2) {
        TTRatingBar2 tTRatingBar2 = new TTRatingBar2(context);
        tTRatingBar2.setId(com.bytedance.sdk.openadsdk.utils.i.e);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, ad.b((Context)context, (float)14.0f));
        layoutParams.gravity = n2;
        tTRatingBar2.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        return tTRatingBar2;
    }

    private static TTRoundRectImageView a(Context context) {
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(context);
        tTRoundRectImageView.setBackgroundColor(0);
        tTRoundRectImageView.setId(com.bytedance.sdk.openadsdk.utils.i.b);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ad.b((Context)context, (float)69.0f), ad.b((Context)context, (float)69.0f));
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.addRule(20);
        }
        layoutParams.addRule(9);
        layoutParams.addRule(15);
        tTRoundRectImageView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        return tTRoundRectImageView;
    }

    private void a(final int n2, final String string, final String string2) {
        com.bytedance.sdk.component.g.h h2 = new com.bytedance.sdk.component.g.h("load_vast_icon_fail"){

            public void run() {
                JSONObject jSONObject;
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", n2);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(n2);
                    stringBuilder.append(":");
                    stringBuilder.append(string);
                    jSONObject.put("description", (Object)stringBuilder.toString());
                    jSONObject.put("url", (Object)string2);
                }
                catch (Throwable throwable) {}
                com.bytedance.sdk.openadsdk.b.c.b(RFDownloadBarLayout.c((RFDownloadBarLayout)RFDownloadBarLayout.this).a, RFDownloadBarLayout.c((RFDownloadBarLayout)RFDownloadBarLayout.this).g, "load_vast_icon_fail", jSONObject);
            }
        };
        com.bytedance.sdk.openadsdk.b.c.a(h2);
    }

    private static TextView b(Context context) {
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setGravity(16);
        pAGTextView.setSingleLine(true);
        pAGTextView.setTextColor(-1);
        pAGTextView.setTextSize(2, 17.0f);
        pAGTextView.setId(com.bytedance.sdk.openadsdk.utils.i.c);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, ad.b((Context)context, (float)27.0f));
        layoutParams.leftMargin = ad.b((Context)context, (float)14.0f);
        pAGTextView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        return pAGTextView;
    }

    private static TextView c(Context context) {
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setSingleLine(true);
        pAGTextView.setTextColor(-1);
        pAGTextView.setTextSize(2, 13.0f);
        pAGTextView.setId(com.bytedance.sdk.openadsdk.utils.i.d);
        pAGTextView.setMaxWidth(ad.b((Context)context, (float)72.0f));
        pAGTextView.setText(s.b((Context)context, (String)"tt_comment_num"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = ad.b((Context)context, (float)10.0f);
        pAGTextView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        return pAGTextView;
    }

    static /* synthetic */ a c(RFDownloadBarLayout rFDownloadBarLayout) {
        return rFDownloadBarLayout.g;
    }

    private void c() {
        TextView textView;
        TTRatingBar2 tTRatingBar2;
        TextView textView2;
        this.f = true;
        Context context = this.getContext();
        int n2 = this.g.a.B();
        if (n2 != 1) {
            if (n2 != 3) {
                if (n2 != 5) {
                    this.h();
                } else {
                    this.f();
                }
            } else {
                this.g();
            }
        } else {
            this.e();
        }
        this.d();
        if (this.c == null) {
            this.c = (TextView)this.g.V.findViewById(520093705);
        }
        final q q2 = this.g.a;
        TextView textView3 = this.c;
        if (textView3 != null) {
            textView3.addOnLayoutChangeListener(new View.OnLayoutChangeListener(){

                public void onLayoutChange(View view, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
                    int n10 = ((ViewGroup)RFDownloadBarLayout.this.c.getParent()).getWidth();
                    if (n10 > 0) {
                        RFDownloadBarLayout.this.c.setMaxWidth((int)(0.45f * (float)n10));
                    }
                }
            });
            if (q2.at()) {
                if (q2.au() != null && TextUtils.isEmpty((CharSequence)q2.au().f())) {
                    ad.a((View)this.c, (int)8);
                }
            } else {
                TextView textView4 = this.c;
                String string = q2.B() == 3 ? this.getButtonTextForNewStyleBar() : q2.X();
                textView4.setText((CharSequence)string);
            }
        }
        if (this.d != null && q2.N() != null && !TextUtils.isEmpty((CharSequence)q2.N().a())) {
            final String string = q2.N().a();
            if (q2.at()) {
                d.a(q2.N()).a(u.b).a(new b<Bitmap>(q2, q2.N().a(), new o<Bitmap>(){

                    public void a(int n2, String string2, Throwable throwable) {
                        RFDownloadBarLayout.this.a(n2, string2, string);
                    }

                    public void a(k<Bitmap> k2) {
                        if (k2 != null && k2.b() != null) {
                            if (RFDownloadBarLayout.this.d != null) {
                                RFDownloadBarLayout.this.d.setImageBitmap((Bitmap)k2.b());
                            }
                            com.bytedance.sdk.openadsdk.b.c.b(q2, RFDownloadBarLayout.c((RFDownloadBarLayout)RFDownloadBarLayout.this).g, "load_vast_icon_success", null);
                        }
                    }
                }));
                if (q2.au() != null && q2.au().b() != null) {
                    q2.au().b().b(0L);
                }
            } else {
                com.bytedance.sdk.openadsdk.k.c.a().a(q2.N(), (ImageView)this.d, q2);
            }
        }
        if (this.e != null) {
            if (this.g.j == 1 && q2.aa() != null && !TextUtils.isEmpty((CharSequence)q2.aa().b())) {
                this.e.setText((CharSequence)q2.aa().b());
            } else {
                this.e.setText((CharSequence)q2.V());
            }
        }
        if ((textView2 = this.b) != null) {
            ad.a((TextView)textView2, (q)q2, (Context)this.g.W, (String)"tt_comment_num");
        }
        if (this.g.j == 1) {
            TextView textView5 = this.e;
            if (textView5 != null) {
                textView5.setMaxWidth(ad.b((Context)context, (float)153.0f));
            }
        } else {
            TextView textView6 = this.e;
            if (textView6 != null) {
                textView6.setMaxWidth(ad.b((Context)context, (float)404.0f));
            }
        }
        if ((tTRatingBar2 = this.a) != null) {
            ad.a(null, (TTRatingBar2)tTRatingBar2, (q)q2);
        }
        if (q2.at() && (textView = this.h) != null) {
            textView.setText((CharSequence)q2.W());
        }
        if (this.g.j == 2 && q2.B() == 1) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams)this.c.getLayoutParams();
            layoutParams.height = ad.b((Context)this.g.W, (float)55.0f);
            layoutParams.topMargin = ad.b((Context)this.g.W, (float)20.0f);
            this.c.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams)this.getLayoutParams();
            layoutParams2.bottomMargin = ad.b((Context)this.g.W, (float)12.0f);
            this.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        }
        this.b();
    }

    private static TextView d(Context context) {
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setGravity(17);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setLines(1);
        pAGTextView.setTextColor(-1);
        pAGTextView.setTextSize(2, 14.0f);
        pAGTextView.setBackgroundResource(s.d((Context)context, (String)"tt_reward_video_download_btn_bg"));
        pAGTextView.setId(520093705);
        pAGTextView.setPadding(ad.b((Context)context, (float)10.0f), 0, ad.b((Context)context, (float)10.0f), 0);
        pAGTextView.setText(s.b((Context)context, (String)"tt_video_mobile_go_detail"));
        return pAGTextView;
    }

    private void d() {
    }

    private void e() {
        TTRatingBar2 tTRatingBar2;
        TextView textView;
        TextView textView2;
        TTRoundRectImageView tTRoundRectImageView;
        Context context = this.getContext();
        this.d = tTRoundRectImageView = RFDownloadBarLayout.a(context);
        this.addView((View)tTRoundRectImageView);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(1, com.bytedance.sdk.openadsdk.utils.i.b);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.addRule(17, com.bytedance.sdk.openadsdk.utils.i.b);
        }
        this.addView((View)pAGLinearLayout, (ViewGroup.LayoutParams)layoutParams);
        this.e = textView = RFDownloadBarLayout.b(context);
        textView.setMaxWidth(ad.b((Context)context, (float)176.0f));
        pAGLinearLayout.addView((View)this.e);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        pAGLinearLayout2.setGravity(16);
        pAGLinearLayout2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = ad.b((Context)context, (float)14.0f);
        layoutParams2.topMargin = ad.b((Context)context, (float)10.0f);
        pAGLinearLayout.addView((View)pAGLinearLayout2, (ViewGroup.LayoutParams)layoutParams2);
        this.a = tTRatingBar2 = RFDownloadBarLayout.a(context, 17);
        pAGLinearLayout2.addView((View)tTRatingBar2);
        this.b = textView2 = RFDownloadBarLayout.c(context);
        pAGLinearLayout2.addView((View)textView2);
    }

    private void f() {
        int n2;
        TTRoundRectImageView tTRoundRectImageView;
        TextView textView;
        Context context = this.getContext();
        this.d = tTRoundRectImageView = RFDownloadBarLayout.a(context);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams)tTRoundRectImageView.getLayoutParams();
        layoutParams.height = n2 = ad.b((Context)context, (float)52.0f);
        layoutParams.width = n2;
        this.addView((View)this.d);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setGravity(17);
        pAGLinearLayout.setId(com.bytedance.sdk.openadsdk.utils.i.f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(ad.b((Context)context, (float)100.0f), ad.b((Context)context, (float)45.0f));
        layoutParams2.addRule(11);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.addRule(21);
        }
        layoutParams2.addRule(15);
        layoutParams2.rightMargin = ad.b((Context)context, (float)15.0f);
        this.addView((View)pAGLinearLayout, (ViewGroup.LayoutParams)layoutParams2);
        this.c = RFDownloadBarLayout.d(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, ad.b((Context)context, (float)41.0f));
        layoutParams3.bottomMargin = ad.b((Context)context, (float)3.0f);
        pAGLinearLayout.addView((View)this.c, (ViewGroup.LayoutParams)layoutParams3);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        pAGLinearLayout2.setGravity(16);
        pAGLinearLayout2.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(0, com.bytedance.sdk.openadsdk.utils.i.f);
        layoutParams4.addRule(1, com.bytedance.sdk.openadsdk.utils.i.b);
        this.addView((View)pAGLinearLayout2, (ViewGroup.LayoutParams)layoutParams4);
        this.e = textView = RFDownloadBarLayout.b(context);
        textView.setTextColor(Color.parseColor((String)"#222222"));
        this.e.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams)this.e.getLayoutParams();
        layoutParams5.width = -1;
        layoutParams5.height = ad.b((Context)context, (float)22.0f);
        layoutParams5.leftMargin = ad.b((Context)context, (float)10.0f);
        pAGLinearLayout2.addView((View)this.e);
        PAGTextView pAGTextView = new PAGTextView(context);
        this.h = pAGTextView;
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.h.setSingleLine(true);
        this.h.setTextColor(Color.parseColor((String)"#4A4A4A"));
        this.h.setTextSize(2, 14.0f);
        this.h.setId(com.bytedance.sdk.openadsdk.utils.i.g);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, ad.b((Context)context, (float)16.0f));
        layoutParams6.leftMargin = ad.b((Context)context, (float)10.0f);
        layoutParams6.topMargin = ad.b((Context)context, (float)5.0f);
        pAGLinearLayout2.addView((View)this.h, (ViewGroup.LayoutParams)layoutParams6);
    }

    private void g() {
        TextView textView;
        TTRatingBar2 tTRatingBar2;
        int n2;
        TextView textView2;
        TTRoundRectImageView tTRoundRectImageView;
        Context context = this.getContext();
        this.d = tTRoundRectImageView = RFDownloadBarLayout.a(context);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams)tTRoundRectImageView.getLayoutParams();
        layoutParams.height = n2 = ad.b((Context)context, (float)52.0f);
        layoutParams.width = n2;
        this.addView((View)this.d);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setId(com.bytedance.sdk.openadsdk.utils.i.f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(ad.b((Context)context, (float)76.0f), ad.b((Context)context, (float)45.0f));
        layoutParams2.addRule(11);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.addRule(21);
        }
        layoutParams2.addRule(15);
        layoutParams2.rightMargin = ad.b((Context)context, (float)15.0f);
        int[] arrn = new int[]{Color.parseColor((String)"#0070FF")};
        com.bytedance.sdk.openadsdk.core.widget.c.a((View)pAGLinearLayout, (c.a)new c.a().a(arrn[0]).b(Color.parseColor((String)"#80000000")).a(arrn).c(ad.b((Context)context, (float)17.0f)).d(0).e(ad.b((Context)context, (float)3.0f)));
        this.addView((View)pAGLinearLayout, (ViewGroup.LayoutParams)layoutParams2);
        this.c = RFDownloadBarLayout.d(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams3.bottomMargin = ad.b((Context)context, (float)3.0f);
        pAGLinearLayout.addView((View)this.c, (ViewGroup.LayoutParams)layoutParams3);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        pAGLinearLayout2.setGravity(16);
        pAGLinearLayout2.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams4.addRule(16, com.bytedance.sdk.openadsdk.utils.i.f);
        }
        layoutParams4.addRule(0, com.bytedance.sdk.openadsdk.utils.i.f);
        layoutParams4.addRule(1, com.bytedance.sdk.openadsdk.utils.i.b);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams4.addRule(17, com.bytedance.sdk.openadsdk.utils.i.b);
        }
        this.addView((View)pAGLinearLayout2, (ViewGroup.LayoutParams)layoutParams4);
        this.e = textView = RFDownloadBarLayout.b(context);
        textView.setTextColor(Color.parseColor((String)"#222222"));
        this.e.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams)this.e.getLayoutParams();
        layoutParams5.width = -1;
        layoutParams5.height = ad.b((Context)context, (float)22.0f);
        layoutParams5.leftMargin = ad.b((Context)context, (float)10.0f);
        pAGLinearLayout2.addView((View)this.e);
        PAGLinearLayout pAGLinearLayout3 = new PAGLinearLayout(context);
        pAGLinearLayout3.setGravity(16);
        pAGLinearLayout3.setOrientation(0);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = ad.b((Context)context, (float)14.0f);
        layoutParams6.topMargin = ad.b((Context)context, (float)5.0f);
        pAGLinearLayout2.addView((View)pAGLinearLayout3, (ViewGroup.LayoutParams)layoutParams6);
        this.a = tTRatingBar2 = RFDownloadBarLayout.a(context, -1);
        ((LinearLayout.LayoutParams)tTRatingBar2.getLayoutParams()).height = ad.b((Context)context, (float)12.0f);
        pAGLinearLayout3.addView((View)this.a);
        this.b = textView2 = RFDownloadBarLayout.c(context);
        textView2.setTextColor(Color.parseColor((String)"#4A4A4A"));
        this.b.setTextSize(2, 14.0f);
        this.b.setMaxWidth(ad.b((Context)context, (float)83.0f));
        ((LinearLayout.LayoutParams)this.b.getLayoutParams()).height = ad.b((Context)context, (float)20.0f);
        pAGLinearLayout3.addView((View)this.b);
    }

    private String getCnOrEnBtnText() {
        if (this.g.a.M() != 4) {
            return "View";
        }
        return "Install";
    }

    private void h() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TTRatingBar2 tTRatingBar2;
        TTRoundRectImageView tTRoundRectImageView;
        Context context = this.getContext();
        this.d = tTRoundRectImageView = RFDownloadBarLayout.a(context);
        this.addView((View)tTRoundRectImageView);
        this.c = textView3 = RFDownloadBarLayout.d(context);
        textView3.setBackgroundResource(s.d((Context)context, (String)"tt_download_corner_bg"));
        this.c.setMaxWidth(ad.b((Context)context, (float)105.0f));
        this.c.setText(s.b((Context)context, (String)"tt_video_download_apk"));
        this.c.setTextSize(2, 17.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, ad.b((Context)context, (float)36.0f));
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.addRule(21);
        }
        layoutParams.addRule(11);
        layoutParams.addRule(15);
        layoutParams.rightMargin = ad.b((Context)context, (float)15.0f);
        this.addView((View)this.c, (ViewGroup.LayoutParams)layoutParams);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setGravity(16);
        pAGLinearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams2.addRule(0, this.c.getId());
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.addRule(16, this.c.getId());
        }
        layoutParams2.addRule(1, this.d.getId());
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.addRule(17, this.d.getId());
        }
        this.addView((View)pAGLinearLayout, (ViewGroup.LayoutParams)layoutParams2);
        this.e = textView = RFDownloadBarLayout.b(context);
        textView.setTextColor(-16777216);
        pAGLinearLayout.addView((View)this.e);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = ad.b((Context)context, (float)14.0f);
        layoutParams3.topMargin = ad.b((Context)context, (float)5.0f);
        pAGLinearLayout.addView((View)pAGLinearLayout2, (ViewGroup.LayoutParams)layoutParams3);
        pAGLinearLayout2.setGravity(16);
        pAGLinearLayout2.setOrientation(0);
        this.a = tTRatingBar2 = RFDownloadBarLayout.a(context, 17);
        pAGLinearLayout2.addView((View)tTRatingBar2);
        this.b = textView2 = RFDownloadBarLayout.c(context);
        textView2.setTextColor(Color.parseColor((String)"#4A4A4A"));
        this.b.setTextSize(2, 11.0f);
        pAGLinearLayout2.addView((View)this.b);
    }

    public void a() {
        Keyframe keyframe = Keyframe.ofFloat((float)0.0f, (float)0.0f);
        Keyframe keyframe2 = Keyframe.ofFloat((float)0.65f, (float)1.0f);
        Keyframe keyframe3 = Keyframe.ofFloat((float)0.765f, (float)0.9f);
        Keyframe keyframe4 = Keyframe.ofFloat((float)0.88f, (float)1.0f);
        Keyframe keyframe5 = Keyframe.ofFloat((float)0.95f, (float)0.95f);
        Keyframe keyframe6 = Keyframe.ofFloat((float)1.0f, (float)1.0f);
        ObjectAnimator objectAnimator = ObjectAnimator.ofPropertyValuesHolder((Object)((Object)this), (PropertyValuesHolder[])new PropertyValuesHolder[]{PropertyValuesHolder.ofKeyframe((String)"scaleX", (Keyframe[])new Keyframe[]{keyframe, keyframe2, keyframe3, keyframe4, keyframe5, keyframe6}), PropertyValuesHolder.ofKeyframe((String)"scaleY", (Keyframe[])new Keyframe[]{keyframe, keyframe2, keyframe3, keyframe4, keyframe5, keyframe6})});
        objectAnimator.setDuration(1000L);
        objectAnimator.start();
    }

    public void a(a a2) {
        this.g = a2;
        if (a2.a.B() == 1) {
            this.c();
        }
    }

    public void b() {
        e e2 = this.g.L.e();
        final View.OnClickListener onClickListener = this.g.L.d();
        final q q2 = this.g.a;
        if (q2.C() == null) {
            return;
        }
        if (q2.B() != 5 && this.c != null) {
            if (q2.C().e) {
                this.c.setOnClickListener((View.OnClickListener)e2);
                this.c.setOnTouchListener((View.OnTouchListener)e2);
            } else {
                this.c.setOnClickListener(onClickListener);
            }
        }
        if (q2.B() == 1) {
            if (q2.C().a) {
                ad.a((View)this, (View.OnClickListener)e2, (String)"TTBaseVideoActivity#mRlDownloadBar");
                ad.a((View)this, (View.OnTouchListener)e2, (String)"TTBaseVideoActivity#mRlDownloadBar");
                this.e.setOnClickListener((View.OnClickListener)e2);
                this.e.setOnTouchListener((View.OnTouchListener)e2);
                this.b.setOnClickListener((View.OnClickListener)e2);
                this.b.setOnTouchListener((View.OnTouchListener)e2);
                this.a.setOnClickListener((View.OnClickListener)e2);
                this.a.setOnTouchListener((View.OnTouchListener)e2);
                this.d.setOnClickListener((View.OnClickListener)e2);
                this.d.setOnTouchListener((View.OnTouchListener)e2);
                return;
            }
            ad.a((View)this, (View.OnClickListener)onClickListener, (String)"TTBaseVideoActivity#mRlDownloadBar");
            this.e.setOnClickListener(onClickListener);
            this.b.setOnClickListener(onClickListener);
            this.a.setOnClickListener(onClickListener);
            this.d.setOnClickListener(onClickListener);
            return;
        }
        if (q2.B() == 5) {
            if (q2.C().e) {
                TextView textView;
                TTRoundRectImageView tTRoundRectImageView;
                TextView textView2;
                g g2 = new g("VAST_ACTION_BUTTON", q2.au(), (com.bytedance.sdk.openadsdk.core.b.c)e2){

                    public void a() {
                    }
                };
                g g3 = new g("VAST_ICON", q2.au(), (com.bytedance.sdk.openadsdk.core.b.c)e2){

                    public void a() {
                    }
                };
                TextView textView3 = this.c;
                if (textView3 != null) {
                    textView3.setOnClickListener((View.OnClickListener)g2);
                    this.c.setOnTouchListener((View.OnTouchListener)g2);
                }
                if ((tTRoundRectImageView = this.d) != null) {
                    tTRoundRectImageView.setOnClickListener((View.OnClickListener)g3);
                    this.d.setOnTouchListener((View.OnTouchListener)g3);
                }
                if ((textView2 = this.e) != null && !TextUtils.isEmpty((CharSequence)textView2.getText())) {
                    this.e.setOnClickListener((View.OnClickListener)g2);
                    this.e.setOnTouchListener((View.OnTouchListener)g2);
                }
                if ((textView = this.h) != null && !TextUtils.isEmpty((CharSequence)textView.getText())) {
                    this.h.setOnClickListener((View.OnClickListener)g2);
                    this.h.setOnTouchListener((View.OnTouchListener)g2);
                    return;
                }
            } else {
                TextView textView;
                TextView textView4;
                TTRoundRectImageView tTRoundRectImageView;
                View.OnClickListener onClickListener2 = new View.OnClickListener(){

                    public void onClick(View view) {
                        View.OnClickListener onClickListener2 = onClickListener;
                        if (onClickListener2 != null) {
                            onClickListener2.onClick(view);
                        }
                        if (view != null && "VAST_ICON".equals(view.getTag(570425345))) {
                            if (q2.au() != null && q2.au().b() != null) {
                                q2.au().b().a(RFDownloadBarLayout.c((RFDownloadBarLayout)RFDownloadBarLayout.this).G.g());
                                return;
                            }
                        } else if (q2.au() != null) {
                            q2.au().a().g(RFDownloadBarLayout.c((RFDownloadBarLayout)RFDownloadBarLayout.this).G.g());
                        }
                    }
                };
                TextView textView5 = this.c;
                if (textView5 != null) {
                    textView5.setOnClickListener(onClickListener2);
                }
                if ((textView4 = this.e) != null && !TextUtils.isEmpty((CharSequence)textView4.getText())) {
                    this.e.setOnClickListener(onClickListener2);
                }
                if ((textView = this.h) != null && !TextUtils.isEmpty((CharSequence)textView.getText())) {
                    this.h.setOnClickListener(onClickListener2);
                }
                if ((tTRoundRectImageView = this.d) != null) {
                    tTRoundRectImageView.setTag(570425345, (Object)"VAST_ICON");
                    this.d.setOnClickListener(onClickListener);
                    return;
                }
            }
        } else {
            if (q2.C().c) {
                ad.a((View)this, (View.OnClickListener)e2, (String)"TTBaseVideoActivity#mRlDownloadBar");
                ad.a((View)this, (View.OnTouchListener)e2, (String)"TTBaseVideoActivity#mRlDownloadBar");
                return;
            }
            ad.a((View)this, (View.OnClickListener)onClickListener, (String)"TTBaseVideoActivity#mRlDownloadBar");
        }
    }

    /*
     * Exception decompiling
     */
    protected String getButtonTextForNewStyleBar() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl18 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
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
        if (n2 == 0 && !this.f) {
            this.c();
        }
    }

}

