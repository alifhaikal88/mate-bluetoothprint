/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.graphics.Bitmap
 *  android.graphics.Color
 *  android.graphics.Typeface
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.webkit.WebChromeClient
 *  android.webkit.WebResourceRequest
 *  android.webkit.WebResourceResponse
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  android.widget.TextView
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.b.j;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserDownloadButton;
import com.bytedance.sdk.openadsdk.common.LandingPageBrowserNewBottomBar;
import com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout;
import com.bytedance.sdk.openadsdk.common.PangleViewStub;
import com.bytedance.sdk.openadsdk.common.g;
import com.bytedance.sdk.openadsdk.core.b.a;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.p;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.widget.CornerIV;
import com.bytedance.sdk.openadsdk.core.widget.ShadowImageView;
import com.bytedance.sdk.openadsdk.core.widget.ShadowTextView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.core.widget.a.d;
import com.bytedance.sdk.openadsdk.core.widget.a.e;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

public class TTVideoLandingPageLink2Activity
extends TTVideoLandingPageActivity
implements com.bytedance.sdk.openadsdk.g.d {
    private LandingPageLoadingLayout P;
    private View Q;
    private View R;
    private boolean S;
    private TextView T;
    private TextView U;
    private long V;
    private boolean W = false;
    private boolean X;
    private g Y;
    private LinearLayout Z;

    static /* synthetic */ boolean b(TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity, boolean bl) {
        tTVideoLandingPageLink2Activity.S = bl;
        return bl;
    }

    static /* synthetic */ View i(TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity) {
        return tTVideoLandingPageLink2Activity.R;
    }

    static /* synthetic */ boolean j(TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity) {
        return tTVideoLandingPageLink2Activity.W;
    }

    private void l() {
        c.a(this.o, "landingpage_split_screen", "click_video", null);
    }

    private void m() {
        LandingPageLoadingLayout landingPageLoadingLayout = this.P;
        if (landingPageLoadingLayout != null) {
            landingPageLoadingLayout.b();
        }
    }

    @Override
    protected View a() {
        int n2;
        int n3;
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout((Context)this);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setBackgroundColor(-1);
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout((Context)this);
        pAGLinearLayout.addView((View)pAGFrameLayout, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, ad.b((Context)this, 220.0f)));
        PAGFrameLayout pAGFrameLayout2 = new PAGFrameLayout((Context)this);
        pAGFrameLayout2.setId(i.H);
        pAGFrameLayout.addView((View)pAGFrameLayout2, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout((Context)this);
        pAGLinearLayout2.setOrientation(0);
        pAGLinearLayout2.setPadding(0, ad.b((Context)this, 20.0f), 0, 0);
        pAGFrameLayout.addView((View)pAGLinearLayout2, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -2));
        View view = new View((Context)this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        pAGLinearLayout2.addView(view, (ViewGroup.LayoutParams)layoutParams);
        ShadowTextView shadowTextView = new ShadowTextView((Context)this);
        shadowTextView.setId(520093713);
        shadowTextView.setGravity(17);
        shadowTextView.setText(s.b((Context)this, "tt_reward_feedback"));
        shadowTextView.setTextColor(-1);
        shadowTextView.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, ad.b((Context)this, 28.0f));
        layoutParams2.rightMargin = n3 = ad.b((Context)this, 16.0f);
        layoutParams2.leftMargin = n3;
        pAGLinearLayout2.addView((View)shadowTextView, (ViewGroup.LayoutParams)layoutParams2);
        ShadowImageView shadowImageView = new ShadowImageView((Context)this);
        shadowImageView.setId(i.I);
        shadowImageView.setPadding(ad.b((Context)this, 7.0f), ad.b((Context)this, 7.0f), ad.b((Context)this, 7.0f), ad.b((Context)this, 7.0f));
        shadowImageView.setImageResource(s.d((Context)this, "tt_video_close_drawable"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(ad.b((Context)this, 28.0f), ad.b((Context)this, 28.0f));
        layoutParams3.rightMargin = ad.b((Context)this, 12.0f);
        pAGLinearLayout2.addView((View)shadowImageView, (ViewGroup.LayoutParams)layoutParams3);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout((Context)this);
        pAGRelativeLayout.setVisibility(8);
        pAGRelativeLayout.setId(i.J);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = ad.b((Context)this, 10.0f);
        pAGLinearLayout.addView((View)pAGRelativeLayout, (ViewGroup.LayoutParams)layoutParams4);
        CornerIV cornerIV = new CornerIV((Context)this);
        cornerIV.setId(i.K);
        cornerIV.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        cornerIV.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(ad.b((Context)this, 44.0f), ad.b((Context)this, 44.0f));
        layoutParams5.addRule(9);
        layoutParams5.leftMargin = ad.b((Context)this, 5.0f);
        pAGRelativeLayout.addView((View)cornerIV, (ViewGroup.LayoutParams)layoutParams5);
        PAGTextView pAGTextView = new PAGTextView((Context)this);
        pAGTextView.setId(i.L);
        pAGTextView.setBackgroundResource(s.d((Context)this, "tt_circle_solid_mian"));
        pAGTextView.setGravity(17);
        pAGTextView.setTextColor(-1);
        pAGTextView.setTextSize(2, 19.0f);
        pAGTextView.setTypeface(Typeface.DEFAULT_BOLD);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(ad.b((Context)this, 44.0f), ad.b((Context)this, 44.0f));
        layoutParams6.addRule(9);
        layoutParams6.leftMargin = ad.b((Context)this, 5.0f);
        pAGRelativeLayout.addView((View)pAGTextView, (ViewGroup.LayoutParams)layoutParams6);
        PAGTextView pAGTextView2 = new PAGTextView((Context)this);
        pAGTextView2.setId(i.M);
        pAGTextView2.setMaxLines(1);
        pAGTextView2.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView2.setTextColor(Color.parseColor((String)"#e5000000"));
        pAGTextView2.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(15);
        layoutParams7.leftMargin = ad.b((Context)this, 5.0f);
        layoutParams7.rightMargin = ad.b((Context)this, 80.0f);
        layoutParams7.addRule(1, i.L);
        pAGRelativeLayout.addView((View)pAGTextView2, (ViewGroup.LayoutParams)layoutParams7);
        PAGTextView pAGTextView3 = new PAGTextView((Context)this);
        pAGTextView3.setId(i.N);
        pAGTextView3.setClickable(true);
        pAGTextView3.setMaxLines(1);
        pAGTextView3.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView3.setFocusable(true);
        pAGTextView3.setGravity(17);
        pAGTextView3.setText(s.b((Context)this, "tt_video_mobile_go_detail"));
        pAGTextView3.setTextColor(-1);
        pAGTextView3.setTextSize(2, 14.0f);
        pAGTextView3.setPadding(ad.b((Context)this, 2.0f), ad.b((Context)this, 2.0f), ad.b((Context)this, 2.0f), ad.b((Context)this, 2.0f));
        pAGTextView3.setBackgroundResource(s.d((Context)this, "tt_ad_cover_btn_begin_bg"));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(ad.b((Context)this, 90.0f), ad.b((Context)this, 36.0f));
        layoutParams8.addRule(11);
        layoutParams8.addRule(15);
        layoutParams8.rightMargin = ad.b((Context)this, 5.0f);
        pAGRelativeLayout.addView((View)pAGTextView3, (ViewGroup.LayoutParams)layoutParams8);
        PAGFrameLayout pAGFrameLayout3 = new PAGFrameLayout((Context)this);
        pAGLinearLayout.addView((View)pAGFrameLayout3, (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -1));
        SSWebView sSWebView = new SSWebView((Context)this);
        sSWebView.setId(i.O);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams9.topMargin = ad.b((Context)this, 2.0f);
        pAGFrameLayout3.addView((View)sSWebView, (ViewGroup.LayoutParams)layoutParams9);
        PAGRelativeLayout pAGRelativeLayout2 = new PAGRelativeLayout((Context)this);
        pAGRelativeLayout2.setId(i.P);
        pAGRelativeLayout2.setBackgroundColor(Color.parseColor((String)"#F8F8F8"));
        pAGFrameLayout3.addView((View)pAGRelativeLayout2, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        LandingPageLoadingLayout landingPageLoadingLayout = new LandingPageLoadingLayout((Context)this);
        landingPageLoadingLayout.setId(i.Q);
        pAGRelativeLayout2.addView((View)landingPageLoadingLayout, (ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        PAGLinearLayout pAGLinearLayout3 = new PAGLinearLayout((Context)this);
        pAGLinearLayout3.setId(i.G);
        pAGLinearLayout3.setOrientation(1);
        pAGLinearLayout3.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams10.addRule(13);
        pAGRelativeLayout2.addView((View)pAGLinearLayout3, (ViewGroup.LayoutParams)layoutParams10);
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView((Context)this);
        tTRoundRectImageView.setId(i.R);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(ad.b((Context)this, 80.0f), ad.b((Context)this, 80.0f));
        layoutParams11.gravity = 17;
        pAGLinearLayout3.addView((View)tTRoundRectImageView, (ViewGroup.LayoutParams)layoutParams11);
        PAGTextView pAGTextView4 = new PAGTextView((Context)this);
        pAGTextView4.setId(i.S);
        pAGTextView4.setTextColor(Color.parseColor((String)"#161823"));
        pAGTextView4.setTextSize(0, (float)ad.b((Context)this, 24.0f));
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams12.gravity = 17;
        layoutParams12.topMargin = ad.b((Context)this, 12.0f);
        pAGLinearLayout3.addView((View)pAGTextView4, (ViewGroup.LayoutParams)layoutParams12);
        PAGTextView pAGTextView5 = new PAGTextView((Context)this);
        pAGTextView5.setId(i.T);
        pAGTextView5.setTextColor(Color.parseColor((String)"#80161823"));
        pAGTextView5.setTextSize(0, (float)ad.b((Context)this, 16.0f));
        if (Build.VERSION.SDK_INT >= 17) {
            pAGTextView5.setTextAlignment(4);
        }
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams13.gravity = 17;
        layoutParams13.rightMargin = n2 = ad.b((Context)this, 60.0f);
        layoutParams13.leftMargin = n2;
        layoutParams13.topMargin = ad.b((Context)this, 8.0f);
        pAGLinearLayout3.addView((View)pAGTextView5, (ViewGroup.LayoutParams)layoutParams13);
        PAGTextView pAGTextView6 = new PAGTextView((Context)this);
        pAGTextView6.setId(i.U);
        pAGTextView6.setGravity(17);
        pAGTextView6.setTextColor(-1);
        pAGTextView6.setText(s.b((Context)this, "tt_video_mobile_go_detail"));
        pAGTextView6.setBackgroundResource(s.d((Context)this, "tt_reward_video_download_btn_bg"));
        LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(ad.b((Context)this, 255.0f), ad.b((Context)this, 44.0f));
        layoutParams14.gravity = 17;
        layoutParams14.topMargin = ad.b((Context)this, 32.0f);
        pAGLinearLayout3.addView((View)pAGTextView6, (ViewGroup.LayoutParams)layoutParams14);
        PAGTextView pAGTextView7 = new PAGTextView((Context)this);
        pAGTextView7.setId(i.V);
        pAGTextView7.setBackgroundResource(s.d((Context)this, "tt_ad_logo_new"));
        RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(ad.b((Context)this, 32.0f), ad.b((Context)this, 14.0f));
        layoutParams15.addRule(12);
        layoutParams15.leftMargin = ad.b((Context)this, 16.0f);
        layoutParams15.bottomMargin = ad.b((Context)this, 20.0f);
        pAGRelativeLayout2.addView((View)pAGTextView7, (ViewGroup.LayoutParams)layoutParams15);
        PangleViewStub pangleViewStub = new PangleViewStub((Context)this, new PangleViewStub.a(){

            @Override
            public View a(Context context) {
                return new LandingPageBrowserDownloadButton(context);
            }
        });
        pangleViewStub.setId(i.W);
        FrameLayout.LayoutParams layoutParams16 = new FrameLayout.LayoutParams(-1, ad.b((Context)this, 48.0f));
        layoutParams16.gravity = 81;
        pAGFrameLayout3.addView((View)pangleViewStub, (ViewGroup.LayoutParams)layoutParams16);
        PangleViewStub pangleViewStub2 = new PangleViewStub((Context)this, new PangleViewStub.a(){

            @Override
            public View a(Context context) {
                return new LandingPageBrowserNewBottomBar(context);
            }
        });
        pangleViewStub2.setId(i.X);
        FrameLayout.LayoutParams layoutParams17 = new FrameLayout.LayoutParams(-1, ad.b((Context)this, 44.0f));
        layoutParams17.gravity = 80;
        pAGFrameLayout3.addView((View)pangleViewStub2, (ViewGroup.LayoutParams)layoutParams17);
        return pAGLinearLayout;
    }

    @Override
    protected void c() {
        boolean bl;
        LandingPageLoadingLayout landingPageLoadingLayout;
        super.c();
        TextView textView = (TextView)this.findViewById(520093713);
        if (textView != null) {
            textView.setText((CharSequence)s.a(o.a(), "tt_reward_feedback"));
            textView.setOnClickListener(new View.OnClickListener(){

                public void onClick(View view) {
                    TTDelegateActivity.a(TTVideoLandingPageLink2Activity.this.o, "");
                }
            });
        }
        this.T = (TextView)this.findViewById(520093714);
        this.P = (LandingPageLoadingLayout)this.findViewById(i.Q);
        this.Q = this.findViewById(i.P);
        this.R = this.findViewById(i.G);
        TextView textView2 = (TextView)this.findViewById(i.S);
        TextView textView3 = (TextView)this.findViewById(i.T);
        TTRoundRectImageView tTRoundRectImageView = (TTRoundRectImageView)this.findViewById(i.R);
        this.U = (TextView)this.findViewById(i.U);
        if (this.o.N() != null && !TextUtils.isEmpty((CharSequence)this.o.N().a())) {
            com.bytedance.sdk.openadsdk.k.c.a().a(this.o.N(), (ImageView)tTRoundRectImageView, this.o);
        }
        textView2.setText((CharSequence)this.o.L());
        textView3.setText((CharSequence)this.o.W());
        ((TextView)this.findViewById(i.V)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                TTWebsiteActivity.a(TTVideoLandingPageLink2Activity.this.e, TTVideoLandingPageLink2Activity.this.o, TTVideoLandingPageLink2Activity.this.D);
            }
        });
        this.X = bl = o.d().v();
        if (bl) {
            g g2;
            LinearLayout linearLayout;
            ((PangleViewStub)this.findViewById(i.X)).setVisibility(0);
            this.Z = linearLayout = (LinearLayout)this.findViewById(i.ah);
            linearLayout.setVisibility(8);
            this.Y = g2 = new g((Context)this, this.Z, this.a, this.o, "landingpage_split_screen");
            if (this.a.getWebView() != null) {
                this.a.getWebView().setOnTouchListener(new View.OnTouchListener(){
                    float a = 0.0f;

                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() == 0) {
                            this.a = motionEvent.getY();
                        }
                        if (TTVideoLandingPageLink2Activity.this.K != null) {
                            TTVideoLandingPageLink2Activity.this.K.a(motionEvent.getActionMasked());
                        }
                        if (motionEvent.getAction() == 2) {
                            float f2;
                            float f3 = motionEvent.getY();
                            if (f3 - (f2 = this.a) > 8.0f) {
                                if (TTVideoLandingPageLink2Activity.this.Y != null) {
                                    TTVideoLandingPageLink2Activity.this.Y.a();
                                }
                                return false;
                            }
                            if (f3 - f2 < -8.0f && TTVideoLandingPageLink2Activity.this.Y != null) {
                                TTVideoLandingPageLink2Activity.this.Y.b();
                            }
                        }
                        return false;
                    }
                });
            }
        } else if (this.a.getWebView() != null) {
            this.a.getWebView().setOnTouchListener(new View.OnTouchListener(){

                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (TTVideoLandingPageLink2Activity.this.K != null) {
                        TTVideoLandingPageLink2Activity.this.K.a(motionEvent.getActionMasked());
                    }
                    return false;
                }
            });
        }
        if ((landingPageLoadingLayout = this.P) != null) {
            landingPageLoadingLayout.a(this.o, this.D);
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    protected void d() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.bytedance.sdk.openadsdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    protected boolean e() {
        return this.l == 5 || this.l == 15 || this.l == 50;
        {
        }
    }

    @Override
    public void i() {
        TextView textView;
        super.i();
        if (this.o != null) {
            this.o.e(true);
        }
        if ((textView = this.U) != null) {
            textView.setText((CharSequence)this.b());
            this.U.setClickable(true);
            this.U.setOnClickListener((View.OnClickListener)this.O);
            this.U.setOnTouchListener((View.OnTouchListener)this.O);
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        LandingPageLoadingLayout landingPageLoadingLayout = this.P;
        if (landingPageLoadingLayout != null) {
            landingPageLoadingLayout.a();
        }
    }

    @Override
    protected void onCreate(Bundle bundle) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_TTVideoLandingPageLink2Activity_onCreate_7a0a98250c173bfbbcc06a8f50f27d69(bundle);
    }

    @Override
    protected void onDestroy() {
        this.m();
        if (!this.S && this.K != null && this.a != null && this.P.getVisibility() == 8) {
            this.K.a(this.a);
        }
        super.onDestroy();
    }

    protected void safedk_TTVideoLandingPageLink2Activity_onCreate_7a0a98250c173bfbbcc06a8f50f27d69(Bundle bundle) {
        super.onCreate(bundle);
        if (l.e() && this.o != null && this.a != null) {
            this.X = o.d().v();
            SSWebView sSWebView = this.a;
            e e2 = new e(this.e, this.i, this.g, this.K, true){

                @Override
                public void onLoadResource(WebView webView, String string2) {
                    super.onLoadResource(webView, string2);
                    CreativeInfoManager.onResourceLoaded((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string2);
                }

                @Override
                public void onPageFinished(WebView webView, String string2) {
                    Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    CreativeInfoManager.onWebViewPageFinished((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (String)string2);
                    this.safedk_TTVideoLandingPageLink2Activity$1_onPageFinished_bc496d52b96cac02d8371603d45dfbce(webView, string2);
                }

                @Override
                public void onPageStarted(WebView webView, String string2, Bitmap bitmap) {
                    super.onPageStarted(webView, string2, bitmap);
                    TTVideoLandingPageLink2Activity.this.V = System.currentTimeMillis();
                }

                public void safedk_TTVideoLandingPageLink2Activity$1_onPageFinished_bc496d52b96cac02d8371603d45dfbce(WebView webView, String string2) {
                    super.onPageFinished(webView, string2);
                    try {
                        if (TTVideoLandingPageLink2Activity.this.Q != null && !TTVideoLandingPageLink2Activity.this.S) {
                            TTVideoLandingPageLink2Activity.this.Q.setVisibility(8);
                        }
                        if (TTVideoLandingPageLink2Activity.this.Z != null) {
                            TTVideoLandingPageLink2Activity.this.Z.setVisibility(0);
                        }
                        TTVideoLandingPageLink2Activity.this.W = true;
                        TTVideoLandingPageLink2Activity.this.m();
                        c.a(TTVideoLandingPageLink2Activity.this.o, TTVideoLandingPageLink2Activity.this.D, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.V, true);
                    }
                    catch (Throwable throwable) {}
                }

                @Override
                public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                    return CreativeInfoManager.onWebViewResponseWithHeaders((String)"com.bytedance.sdk.openadsdk", (WebView)webView, (WebResourceRequest)webResourceRequest, (WebResourceResponse)super.shouldInterceptRequest(webView, webResourceRequest));
                }

                @Override
                public WebResourceResponse shouldInterceptRequest(WebView webView, String string2) {
                    return CreativeInfoManager.onWebViewResponse((String)"com.bytedance.sdk.openadsdk", (String)string2, (WebResourceResponse)super.shouldInterceptRequest(webView, string2));
                }
            };
            sSWebView.setWebViewClient(e2);
            this.a.setWebChromeClient(new d(this.i, this.K){

                @Override
                public void onProgressChanged(WebView webView, int n2) {
                    super.onProgressChanged(webView, n2);
                    if (TTVideoLandingPageLink2Activity.this.X && TTVideoLandingPageLink2Activity.this.Y != null && n2 == 100) {
                        TTVideoLandingPageLink2Activity.this.Y.a(webView);
                    }
                    if (TTVideoLandingPageLink2Activity.this.P != null) {
                        TTVideoLandingPageLink2Activity.this.P.a(n2);
                    }
                }
            });
            TextView textView = (TextView)this.findViewById(i.bt);
            if (textView != null && this.o.i() != null) {
                textView.setText((CharSequence)this.o.i().c());
            }
            long l2 = 10000L;
            if (this.o != null && this.o.i() != null) {
                l2 = 1000L * this.o.i().a();
            }
            l.c().postDelayed(new Runnable(){

                /*
                 * Exception decompiling
                 */
                public void run() {
                    // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                    // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
                    // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
                    // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
                    // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
                    // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
                    // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                    // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                    // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                    // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                    // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                    // org.benf.cfr.reader.entities.g.p(Method.java:396)
                    // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                    // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                    // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
            }, l2);
            return;
        }
        this.finish();
    }

}

