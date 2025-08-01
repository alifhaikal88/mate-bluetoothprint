/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Paint
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Message
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.webkit.WebView
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.component.reward.b;

import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.component.utils.x;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.b.b;
import com.bytedance.sdk.openadsdk.common.f;
import com.bytedance.sdk.openadsdk.component.reward.a.d;
import com.bytedance.sdk.openadsdk.component.reward.a.e;
import com.bytedance.sdk.openadsdk.component.reward.a.i;
import com.bytedance.sdk.openadsdk.component.reward.a.j;
import com.bytedance.sdk.openadsdk.component.reward.a.l;
import com.bytedance.sdk.openadsdk.component.reward.a.m;
import com.bytedance.sdk.openadsdk.component.reward.b.g;
import com.bytedance.sdk.openadsdk.component.reward.b.h;
import com.bytedance.sdk.openadsdk.component.reward.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RFDownloadBarLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.c;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.widget.PlayableLoadingView;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class b
extends com.bytedance.sdk.openadsdk.component.reward.b.a {
    protected String k;
    protected com.bytedance.sdk.openadsdk.core.b.e l;
    public com.bytedance.sdk.openadsdk.core.widget.a m;
    public LinearLayout n;
    private com.bytedance.sdk.openadsdk.i.e o;

    public b(com.bytedance.sdk.openadsdk.component.reward.a.a a2) {
        super(a2);
    }

    protected static FrameLayout a(Context context) {
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        pAGFrameLayout.setId(com.bytedance.sdk.openadsdk.utils.i.k);
        pAGFrameLayout.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        pAGFrameLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        return pAGFrameLayout;
    }

    static void b(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        pAGFrameLayout.setId(com.bytedance.sdk.openadsdk.utils.i.j);
        frameLayout.addView((View)pAGFrameLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        pAGFrameLayout.addView((View)b.a(context));
        RFDownloadBarLayout rFDownloadBarLayout = new RFDownloadBarLayout(context);
        rFDownloadBarLayout.setId(com.bytedance.sdk.openadsdk.utils.i.l);
        rFDownloadBarLayout.setPadding(ad.b(context, 15.0f), 0, 0, 0);
        rFDownloadBarLayout.setBackgroundColor(s.h(context, "tt_download_bar_background_new"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ad.b(context, 90.0f));
        layoutParams.gravity = 80;
        frameLayout.addView((View)rFDownloadBarLayout, (ViewGroup.LayoutParams)layoutParams);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setId(com.bytedance.sdk.openadsdk.utils.i.m);
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setVisibility(8);
        frameLayout.addView((View)pAGLinearLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView = new SSWebView(context, true);
        sSWebView.setId(com.bytedance.sdk.openadsdk.utils.i.n);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        frameLayout.addView((View)sSWebView, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView2 = new SSWebView(context, true);
        sSWebView2.setId(com.bytedance.sdk.openadsdk.utils.i.o);
        sSWebView2.setVisibility(8);
        frameLayout.addView((View)sSWebView2, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
    }

    private void c(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setBackgroundColor(-16777216);
        frameLayout.addView((View)pAGRelativeLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
        pAGFrameLayout.setId(com.bytedance.sdk.openadsdk.utils.i.k);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, ad.b(context, 211.0f));
        layoutParams.addRule(13);
        pAGRelativeLayout.addView((View)pAGFrameLayout, (ViewGroup.LayoutParams)layoutParams);
        View view = new View(context);
        view.setVisibility(8);
        view.setId(com.bytedance.sdk.openadsdk.utils.i.p);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(2, com.bytedance.sdk.openadsdk.utils.i.k);
        pAGRelativeLayout.addView(view, (ViewGroup.LayoutParams)layoutParams2);
        RFDownloadBarLayout rFDownloadBarLayout = new RFDownloadBarLayout(context);
        rFDownloadBarLayout.setId(com.bytedance.sdk.openadsdk.utils.i.l);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(ad.b(context, 280.0f), ad.b(context, 70.0f));
        layoutParams3.addRule(2, com.bytedance.sdk.openadsdk.utils.i.k);
        layoutParams3.addRule(14);
        layoutParams3.bottomMargin = ad.b(context, 33.0f);
        pAGRelativeLayout.addView((View)rFDownloadBarLayout, (ViewGroup.LayoutParams)layoutParams3);
        View view2 = new View(context);
        view2.setId(com.bytedance.sdk.openadsdk.utils.i.aq);
        view2.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(3, com.bytedance.sdk.openadsdk.utils.i.k);
        pAGRelativeLayout.addView(view2, (ViewGroup.LayoutParams)layoutParams4);
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setLines(1);
        pAGTextView.setGravity(17);
        pAGTextView.setText(s.b(context, "tt_video_download_apk"));
        pAGTextView.setTextColor(-1);
        pAGTextView.setTextSize(2, 15.0f);
        pAGTextView.setBackgroundResource(s.d(context, "tt_reward_video_download_btn_bg"));
        pAGTextView.setId(520093705);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(ad.b(context, 260.0f), ad.b(context, 36.0f));
        layoutParams5.addRule(3, com.bytedance.sdk.openadsdk.utils.i.k);
        layoutParams5.addRule(14);
        layoutParams5.topMargin = ad.b(context, 70.0f);
        pAGRelativeLayout.addView((View)pAGTextView, (ViewGroup.LayoutParams)layoutParams5);
        SSWebView sSWebView = new SSWebView(context, true);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        sSWebView.setId(com.bytedance.sdk.openadsdk.utils.i.n);
        pAGRelativeLayout.addView((View)sSWebView, (ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
        SSWebView sSWebView2 = new SSWebView(context, true);
        sSWebView2.setVisibility(8);
        sSWebView2.setId(com.bytedance.sdk.openadsdk.utils.i.o);
        pAGRelativeLayout.addView((View)sSWebView2, (ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
    }

    private void d(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        frameLayout.addView((View)b.a(context));
        RFDownloadBarLayout rFDownloadBarLayout = new RFDownloadBarLayout(context);
        rFDownloadBarLayout.setBackgroundResource(s.d(context, "tt_reward_full_new_bar_bg"));
        rFDownloadBarLayout.setPadding(ad.b(context, 15.0f), 0, 0, 0);
        rFDownloadBarLayout.setId(com.bytedance.sdk.openadsdk.utils.i.l);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ad.b(context, 76.0f));
        layoutParams.gravity = 80;
        layoutParams.leftMargin = ad.b(context, 10.0f);
        layoutParams.rightMargin = ad.b(context, 10.0f);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.setMarginStart(layoutParams.leftMargin);
            layoutParams.setMarginEnd(layoutParams.rightMargin);
        }
        layoutParams.bottomMargin = ad.b(context, 14.0f);
        frameLayout.addView((View)rFDownloadBarLayout, (ViewGroup.LayoutParams)layoutParams);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setId(com.bytedance.sdk.openadsdk.utils.i.m);
        pAGLinearLayout.setVisibility(8);
        frameLayout.addView((View)pAGLinearLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView = new SSWebView(context, true);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        sSWebView.setId(com.bytedance.sdk.openadsdk.utils.i.n);
        frameLayout.addView((View)sSWebView, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView2 = new SSWebView(context, true);
        sSWebView2.setVisibility(8);
        sSWebView2.setId(com.bytedance.sdk.openadsdk.utils.i.o);
        frameLayout.addView((View)sSWebView2, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
    }

    private void e(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        frameLayout.addView((View)b.a(context));
        RFDownloadBarLayout rFDownloadBarLayout = new RFDownloadBarLayout(context);
        rFDownloadBarLayout.setBackgroundResource(s.d(context, "tt_reward_full_new_bar_bg"));
        rFDownloadBarLayout.setPadding(ad.b(context, 15.0f), 0, 0, 0);
        rFDownloadBarLayout.setId(com.bytedance.sdk.openadsdk.utils.i.l);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ad.b(context, 76.0f));
        layoutParams.gravity = 80;
        layoutParams.leftMargin = ad.b(context, 10.0f);
        layoutParams.rightMargin = ad.b(context, 10.0f);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.setMarginStart(layoutParams.leftMargin);
            layoutParams.setMarginEnd(layoutParams.rightMargin);
        }
        layoutParams.bottomMargin = ad.b(context, 14.0f);
        frameLayout.addView((View)rFDownloadBarLayout, (ViewGroup.LayoutParams)layoutParams);
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setId(com.bytedance.sdk.openadsdk.utils.i.m);
        pAGLinearLayout.setVisibility(8);
        frameLayout.addView((View)pAGLinearLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView = new SSWebView(context, true);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        sSWebView.setId(com.bytedance.sdk.openadsdk.utils.i.n);
        frameLayout.addView((View)sSWebView, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        SSWebView sSWebView2 = new SSWebView(context, true);
        sSWebView2.setVisibility(8);
        sSWebView2.setId(com.bytedance.sdk.openadsdk.utils.i.o);
        frameLayout.addView((View)sSWebView2, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
    }

    protected final void A() {
        if (this.a.V.isFinishing()) {
            return;
        }
        this.a.Q.m();
        String string2 = this.a.f ? "reward_endcard" : "fullscreen_endcard";
        this.a.Q.a((Boolean)this.a.V.o(), this.o, string2);
        this.a.Q.a(string2, this.a.V);
        this.a.I.a(this.o, this.a.d);
        this.a.Q.e();
    }

    protected boolean B() {
        return true;
    }

    public void a(int n2) {
        this.e.m();
        this.a(false, true, false, n2);
        if (this.a.f) {
            this.i.c(10000);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void a(Message message) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("handleMsg: ");
        stringBuilder.append(message.what);
        com.bytedance.sdk.component.utils.l.b("TTAD.RFAdType", stringBuilder.toString());
        int n2 = message.what;
        if (n2 != 1) {
            if (n2 != 300) {
                if (n2 != 400) {
                    SSWebView sSWebView;
                    if (n2 != 500) {
                        if (n2 != 600) {
                            if (n2 != 700) {
                                return;
                            }
                            int n3 = message.arg1;
                            if (this.a.F.get()) return;
                            if (n3 > 0) {
                                this.a.R.b();
                                j j2 = this.a.R;
                                StringBuilder stringBuilder2 = new StringBuilder();
                                stringBuilder2.append(n3 / 1000);
                                stringBuilder2.append("s");
                                j2.a(stringBuilder2.toString());
                                this.a.R.e(false);
                                Message message2 = Message.obtain();
                                message2.what = 700;
                                message2.arg1 = n3 - 1000;
                                com.bytedance.sdk.openadsdk.component.reward.a.a a2 = this.a;
                                a2.t = -1000 + a2.t;
                                this.j.sendMessageDelayed(message2, 1000L);
                                return;
                            }
                            this.j.removeMessages(700);
                            if (t.c(this.b) && this.a.Q.p()) {
                                this.x();
                                return;
                            }
                            this.p();
                            return;
                        }
                        this.p();
                        return;
                    }
                    if (!t.b(this.a.a)) {
                        this.a.R.c(false);
                    }
                    if ((sSWebView = this.a.Q.h()) != null && sSWebView.getWebView() != null) {
                        sSWebView.i();
                        sSWebView.getWebView().resumeTimers();
                    }
                    if (this.a.Q.h() != null) {
                        this.a.Q.a(1.0f);
                        this.a.T.a(1.0f);
                    }
                    if (this.a.V.o() || !this.a.G.b() || !this.a.C.get()) return;
                    this.a.G.m();
                    return;
                }
                this.a.G.m();
                this.a(false, true, false, 3);
                return;
            }
            this.a(b.a.b);
            this.a.G.a(true ^ this.a.G.z(), true ^ this.a.G.z());
            if (this.a.a.au() == null || this.a.a.au().a() == null) return;
            this.a.a.au().a().a(com.bytedance.sdk.openadsdk.core.g.a.a.e);
            return;
        }
        this.x();
    }

    public abstract void a(FrameLayout var1);

    public void a(RewardFullBaseLayout rewardFullBaseLayout) {
        int n2 = this.b.B();
        if (n2 == 1 && !t.k(this.b)) {
            this.c(rewardFullBaseLayout);
            return;
        }
        if (n2 == 3) {
            this.d(rewardFullBaseLayout);
            return;
        }
        if (n2 == 5) {
            this.e(rewardFullBaseLayout);
            return;
        }
        b.b(rewardFullBaseLayout);
    }

    @Override
    public void a(com.bytedance.sdk.openadsdk.core.video.c.b b2, x x2) {
        super.a(b2, x2);
        if (this.a.V.p()) {
            this.a.Q.a(false);
        }
        if (t.k(this.a.a)) {
            this.a.I.f();
        }
    }

    public void a(com.bytedance.sdk.openadsdk.i.e e2) {
        this.o = e2;
        this.c();
        if (!this.a.a.at() && this.B()) {
            this.A();
        }
        if (this.B()) {
            this.a.S.b();
        }
        if (o.c(this.a.a)) {
            this.j.sendEmptyMessageDelayed(500, 100L);
        }
        com.bytedance.sdk.openadsdk.component.reward.view.e e3 = this.a.T;
        boolean bl = this.a.k == 100.0f;
        e3.a(bl);
        this.y();
        this.g();
    }

    public void a(boolean bl, boolean bl2, boolean bl3, int n2) {
        this.a.S.a(bl, bl2, bl3, this, n2);
    }

    public a d() {
        return null;
    }

    public abstract boolean e();

    public abstract boolean f();

    public abstract void g();

    public RFEndCardBackUpLayout h() {
        return new RFEndCardBackUpLayout((Context)this.a.V);
    }

    public View i() {
        PAGFrameLayout pAGFrameLayout = new PAGFrameLayout((Context)this.a.V);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout((Context)this.a.V);
        pAGRelativeLayout.setId(520093708);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(ad.b((Context)this.a.V, 28.0f), ad.b((Context)this.a.V, 28.0f));
        layoutParams.gravity = 8388661;
        layoutParams.topMargin = ad.b((Context)this.a.V, 20.0f);
        layoutParams.rightMargin = ad.b((Context)this.a.V, 24.0f);
        pAGRelativeLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        pAGRelativeLayout.setBackgroundResource(s.d((Context)this.a.V, "tt_mute_btn_bg"));
        pAGRelativeLayout.setGravity(17);
        pAGRelativeLayout.setVisibility(8);
        pAGRelativeLayout.setContentDescription((CharSequence)s.a((Context)this.a.V, "tt_ad_close_text"));
        PAGImageView pAGImageView = new PAGImageView((Context)this.a.V);
        pAGImageView.setId(520093706);
        pAGImageView.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(ad.b((Context)this.a.V, 12.0f), ad.b((Context)this.a.V, 12.0f)));
        pAGImageView.setImageResource(s.d((Context)this.a.V, "tt_video_close_drawable"));
        pAGImageView.setContentDescription((CharSequence)s.a((Context)this.a.V, "tt_ad_close_text"));
        pAGRelativeLayout.addView((View)pAGImageView);
        PAGTextView pAGTextView = new PAGTextView((Context)this.a.V);
        pAGTextView.setId(520093757);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(ad.b((Context)this.a.V, 32.0f), ad.b((Context)this.a.V, 14.0f));
        layoutParams2.gravity = 8388691;
        layoutParams2.leftMargin = ad.b((Context)this.a.V, 16.0f);
        layoutParams2.bottomMargin = ad.b((Context)this.a.V, 100.0f);
        pAGTextView.setLayoutParams((ViewGroup.LayoutParams)layoutParams2);
        pAGTextView.setBackgroundResource(s.d((Context)this.a.V, "tt_ad_logo_new"));
        pAGTextView.setGravity(17);
        PAGImageView pAGImageView2 = new PAGImageView((Context)this.a.V);
        pAGImageView2.setId(com.bytedance.sdk.openadsdk.utils.i.bh);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(ad.b((Context)this.a.V, 32.0f), ad.b((Context)this.a.V, 14.0f));
        layoutParams3.gravity = 8388693;
        layoutParams3.rightMargin = ad.b((Context)this.a.V, 7.0f);
        layoutParams3.bottomMargin = ad.b((Context)this.a.V, 100.0f);
        pAGImageView2.setLayoutParams((ViewGroup.LayoutParams)layoutParams3);
        pAGImageView2.setPadding(ad.b((Context)this.a.V, 9.0f), 0, ad.b((Context)this.a.V, 9.0f), 0);
        pAGImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        PlayableLoadingView playableLoadingView = new PlayableLoadingView((Context)this.a.V);
        playableLoadingView.setId(com.bytedance.sdk.openadsdk.utils.i.bi);
        playableLoadingView.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        playableLoadingView.setClickable(true);
        playableLoadingView.setFocusable(true);
        TopProxyLayout topProxyLayout = new TopProxyLayout((Context)this.a.V);
        topProxyLayout.setId(com.bytedance.sdk.openadsdk.utils.i.bj);
        topProxyLayout.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -2));
        pAGFrameLayout.addView((View)pAGRelativeLayout);
        pAGFrameLayout.addView((View)pAGTextView);
        pAGFrameLayout.addView((View)pAGImageView2);
        pAGFrameLayout.addView((View)playableLoadingView);
        pAGFrameLayout.addView((View)topProxyLayout);
        return pAGFrameLayout;
    }

    public View j() {
        PAGRelativeLayout pAGRelativeLayout;
        if (this.b.B() != 5) {
            pAGRelativeLayout = new PAGRelativeLayout((Context)this.a.V);
            pAGRelativeLayout.setId(com.bytedance.sdk.openadsdk.utils.i.bg);
        } else {
            pAGRelativeLayout = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getLoadingFrameView");
        stringBuilder.append((Object)((Object)pAGRelativeLayout));
        com.bytedance.sdk.component.utils.l.b("TTAD.RFAdType", stringBuilder.toString());
        return pAGRelativeLayout;
    }

    protected int k() {
        int n2 = this.b.B();
        float f2 = 20.0f;
        float f3 = 100.0f;
        if (n2 == 1 && !t.k(this.b)) {
            f3 = 20.0f;
        }
        if (!com.bytedance.sdk.openadsdk.core.model.l.a(this.b)) {
            f2 = f3;
        }
        return ad.b(this.a.W, f2);
    }

    public void l() {
        this.a.K.a(this.a.f);
        this.a.T.b();
        this.a.T.a(this.k());
        this.a.S.a();
        if (!this.a.a.at()) {
            if (this.a.s) {
                this.m();
            }
            this.a.Q.a();
        }
        this.a.I.a();
        this.a.R.a();
        if (t.b(this.a.a)) {
            this.a.Q.h().setBackgroundColor(-16777216);
            this.a.Q.i().setBackgroundColor(-16777216);
            this.a.R.c(true);
            if (t.k(this.a.a)) {
                this.a.T.d();
                ad.a((View)this.a.Q.h(), 4);
                ad.a((View)this.a.Q.i(), 0);
            }
        }
        if (!o.c(this.a.a)) {
            if (o.b(this.a.a)) {
                return;
            }
            this.a.T.a(ad.b(this.a.W, (float)this.a.l), ad.b(this.a.W, (float)this.a.m));
            this.a.H.a();
            if (t.k(this.a.a)) {
                this.a.Q.a(true);
                this.a.Q.e();
                this.a(false, false, false, b.a.c);
                return;
            }
            if (this.a.V.q()) {
                this.a.T.b(0);
            }
        }
    }

    public void m() {
        LinearLayout linearLayout;
        this.n = linearLayout = (LinearLayout)this.a.V.findViewById(com.bytedance.sdk.openadsdk.utils.i.m);
        ad.a((View)linearLayout, 8);
        this.a.P = new f((Context)this.a.V, this.a.a, "landingpage_endcard");
        this.a.P.c().setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                b.this.a.T.j().performClick();
            }
        });
        this.n.addView(this.a.P.e(), (ViewGroup.LayoutParams)new LinearLayout.LayoutParams(-1, -1));
        this.a.Q.a(this.a.P);
    }

    public void n() {
    }

    public void o() {
        com.bytedance.sdk.openadsdk.core.widget.a a2 = this.m;
        if (a2 != null && a2.isShowing()) {
            this.m.dismiss();
        }
    }

    public void p() {
        if (this.a.s) {
            return;
        }
        this.a.R.f();
        this.a.T.f(0);
    }

    public void q() {
        this.j.removeMessages(300);
    }

    public void r() {
        if (this.a.u.get() && !this.a.s && this.a.F.getAndSet(false) && (this.a.t >= 0 || this.a.t == -1)) {
            Message message = Message.obtain();
            message.what = 700;
            message.arg1 = this.a.t;
            this.a.X.sendMessage(message);
        }
    }

    public void s() {
    }

    public void t() {
        if (this.a == null) {
            return;
        }
        if (this.a.T != null) {
            this.a.T.q();
        }
        this.a.e = false;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPause mIsActivityShow=");
        stringBuilder.append(this.a.e);
        stringBuilder.append(" mIsMute=");
        stringBuilder.append(this.a.d);
        com.bytedance.sdk.component.utils.l.b("TTAD.RFAdType", stringBuilder.toString());
        if (!this.a.v.get()) {
            this.a.G.j();
        }
        this.q();
        this.a.Q.r();
        this.a.I.m();
        if (this.a.u.get()) {
            this.a.F.set(true);
        }
    }

    public void u() {
        if (this.a == null) {
            return;
        }
        if (this.a.T != null) {
            this.a.T.p();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onStop mIsMute=");
        stringBuilder.append(this.a.d);
        stringBuilder.append(" mLast=");
        stringBuilder.append(this.a.O.a());
        stringBuilder.append(" mVolume=");
        stringBuilder.append(DeviceUtils.f());
        com.bytedance.sdk.component.utils.l.b("TTAD.RFAdType", stringBuilder.toString());
        this.a.Q.q();
        if (this.a.d) {
            this.a.V.runOnUiThread(new Runnable(){

                public void run() {
                    if (b.this.a.O.a() > 0) {
                        b.this.a.O.a(false);
                    }
                }
            });
        }
    }

    public void v() {
        if (this.a.J != null) {
            this.a.J.f();
        }
        if (this.a.T != null) {
            this.a.T.n();
        }
        this.a.G.d(this.a.f);
        if (!this.e() && !this.a.u.get()) {
            this.a.Q.x();
        }
        this.a.Q.n();
        this.a.I.e();
        this.a.T.l();
        this.a.S.c();
        this.a.K.b();
    }

    public void w() {
        if (com.bytedance.sdk.openadsdk.core.o.d().s(String.valueOf((int)this.a.o)) == 1) {
            int n2 = this.a.f ? (t.k(this.a.a) ? com.bytedance.sdk.openadsdk.core.o.d().a(String.valueOf((int)this.a.o), true) : com.bytedance.sdk.openadsdk.core.o.d().j(String.valueOf((int)this.a.o))) : (t.k(this.a.a) ? com.bytedance.sdk.openadsdk.core.o.d().a(String.valueOf((int)this.a.o), false) : com.bytedance.sdk.openadsdk.core.o.d().q(String.valueOf((int)this.a.o)));
            if (this.a.T != null && this.a.T.i()) {
                if (this.a.T != null) {
                    this.a.T.j().performClick();
                    return;
                }
            } else if ((!this.a.u.get() || t.k(this.a.a)) && n2 != -1 && (this.a.G != null && this.a.G.h() >= 1000L * (long)n2 || this.a.I != null && this.a.I.j() - this.a.I.k() >= n2) && this.a.R != null) {
                this.a.R.d();
            }
        }
    }

    public void x() {
        this.a.R.c();
        this.a.R.e(true);
    }

    public void y() {
        this.l = this.a.L.c();
    }

    public void z() {
        if (!this.f() && (this instanceof g || this instanceof h)) {
            this.a.L.b();
            return;
        }
        if (!this.i.a(this.e.i(), false)) {
            this.j.removeMessages(300);
            this.a(b.a.a);
            this.e.a(true ^ this.e.z(), 4);
        }
    }

    public static interface a {
        public void a(boolean var1);
    }

}

