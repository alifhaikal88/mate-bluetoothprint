/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.net.http.SslError
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.Message
 *  android.text.TextUtils
 *  android.util.Base64
 *  android.util.DisplayMetrics
 *  android.view.Display
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.WindowManager
 *  android.webkit.DownloadListener
 *  android.webkit.SslErrorHandler
 *  android.webkit.WebView
 *  android.widget.ImageView
 *  android.widget.ProgressBar
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.mbridge.msdk.activity.MBBaseActivity
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.f
 *  com.mbridge.msdk.click.a
 *  com.mbridge.msdk.click.b
 *  com.mbridge.msdk.foundation.c.a
 *  com.mbridge.msdk.foundation.controller.c
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.db.k
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.n
 *  com.mbridge.msdk.foundation.same.a.d
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.foundation.same.report.m
 *  com.mbridge.msdk.foundation.same.report.n
 *  com.mbridge.msdk.foundation.same.report.p
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.ak
 *  com.mbridge.msdk.foundation.tools.t
 *  com.mbridge.msdk.foundation.tools.w
 *  com.mbridge.msdk.foundation.webview.BrowserView
 *  com.mbridge.msdk.foundation.webview.BrowserView$MBDownloadListener
 *  com.mbridge.msdk.interstitial.c.a
 *  com.mbridge.msdk.interstitial.c.a$c
 *  com.mbridge.msdk.mbsignalcommon.b.b
 *  com.mbridge.msdk.mbsignalcommon.mraid.a
 *  com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView
 *  com.mbridge.msdk.out.Campaign
 *  com.mbridge.msdk.out.NativeListener
 *  com.mbridge.msdk.out.NativeListener$NativeTrackingListener
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.internal.partials.MintegralNetworkBridge
 *  com.safedk.android.utils.Logger
 *  java.io.File
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.mbridge.msdk.interstitial.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.mbridge.msdk.activity.MBBaseActivity;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.click.a.a;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.n;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.interstitial.c.a;
import com.mbridge.msdk.mbsignalcommon.mraid.b;
import com.mbridge.msdk.mbsignalcommon.mraid.c;
import com.mbridge.msdk.mbsignalcommon.mraid.d;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class MBInterstitialActivity
extends MBBaseActivity
implements b {
    public static final String INTENT_CAMAPIGN = "campaign";
    public static final String INTENT_UNIT_ID = "unitId";
    public static final long WATI_JS_INVOKE = 2000L;
    public static final long WEB_LOAD_TIME = 15000L;
    Runnable a = new Runnable(){

        public final void run() {
            if (MBInterstitialActivity.this.d) {
                return;
            }
            MBInterstitialActivity.this.c = true;
            if (MBInterstitialActivity.this.h != null) {
                MBInterstitialActivity.this.h.a("load page timeout");
                if (MBInterstitialActivity.this.f != null) {
                    MBInterstitialActivity.this.f.setVisibility(8);
                    MBInterstitialActivity.this.f.setWebViewListener(null);
                    m.a().a(MBInterstitialActivity.this.e);
                    MBInterstitialActivity.this.f.release();
                }
                MBInterstitialActivity.this.hideLoading();
            }
        }
    };
    Runnable b = new Runnable(){

        public final void run() {
            if (MBInterstitialActivity.this.mIsMBPage) {
                return;
            }
            if (MBInterstitialActivity.this.e != null && MBInterstitialActivity.this.e.isMraid()) {
                MBInterstitialActivity.h(MBInterstitialActivity.this);
            }
            com.mbridge.msdk.interstitial.b.a.a().a(MBInterstitialActivity.this.e, MBInterstitialActivity.this.mUnitid);
            if (MBInterstitialActivity.this.c) {
                return;
            }
            MBInterstitialActivity.this.d = true;
            MBInterstitialActivity.this.hideLoading();
            MBInterstitialActivity.this.showWebView();
        }
    };
    private boolean c = false;
    private boolean d = false;
    private CampaignEx e;
    private WindVaneWebView f;
    private ImageView g;
    private a.c h;
    private boolean i;
    private d j;
    private long k;
    private boolean l;
    private boolean m;
    public boolean mIsMBPage = false;
    public ProgressBar mProgressBar;
    public String mUnitid;
    private Handler n = new Handler(){

        public final void handleMessage(Message message) {
        }
    };
    private com.mbridge.msdk.click.a o;

    private void a() {
        CampaignEx campaignEx;
        CampaignEx campaignEx2;
        Intent intent = this.getIntent();
        if (intent != null) {
            this.mUnitid = intent.getStringExtra(INTENT_UNIT_ID);
            this.e = (CampaignEx)intent.getSerializableExtra(INTENT_CAMAPIGN);
        }
        if ((campaignEx = this.e) != null && campaignEx.isMraid()) {
            d d2;
            this.j = d2 = new d((Context)this);
            d2.c();
            this.j.a(new d.b(){

                @Override
                public final void a(double d2) {
                    com.mbridge.msdk.mbsignalcommon.mraid.a.a().a((WebView)MBInterstitialActivity.this.f, d2);
                }
            });
        }
        if ((campaignEx2 = this.e) != null) {
            com.mbridge.msdk.click.b.a((Context)this, (int)campaignEx2.getMaitve(), (String)this.e.getMaitve_src());
        }
    }

    static /* synthetic */ void a(MBInterstitialActivity mBInterstitialActivity, int n2, String string) {
        CampaignEx campaignEx = mBInterstitialActivity.e;
        if (campaignEx != null && campaignEx.isMraid()) {
            com.mbridge.msdk.foundation.entity.n n3 = new com.mbridge.msdk.foundation.entity.n();
            n3.m(mBInterstitialActivity.e.getRequestId());
            n3.o(mBInterstitialActivity.e.getRequestIdNotice());
            n3.q(mBInterstitialActivity.e.getId());
            n3.e(n2);
            n3.t(String.valueOf((long)(System.currentTimeMillis() - mBInterstitialActivity.k)));
            n3.f("");
            n3.s(string);
            n3.h("5");
            int n4 = mBInterstitialActivity.e.isMraid() ? com.mbridge.msdk.foundation.entity.n.a : com.mbridge.msdk.foundation.entity.n.b;
            n3.b(n4);
            n.b((com.mbridge.msdk.foundation.entity.n)n3, (String)mBInterstitialActivity.mUnitid, (CampaignEx)mBInterstitialActivity.e);
        }
    }

    private void b() {
        try {
            if (com.mbridge.msdk.interstitial.c.a.e != null && !TextUtils.isEmpty((CharSequence)this.mUnitid) && com.mbridge.msdk.interstitial.c.a.e.containsKey((Object)this.mUnitid)) {
                this.h = (a.c)com.mbridge.msdk.interstitial.c.a.e.get((Object)this.mUnitid);
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void c() {
        p p2 = new p(this.getApplicationContext());
        CampaignEx campaignEx = this.e;
        if (campaignEx != null) {
            p2.a(campaignEx.getRequestId(), this.e.getRequestIdNotice(), this.e.getId(), this.mUnitid, c.a(this.e.getId()), this.e.isBidCampaign());
            c.b(this.e.getId());
            this.l = true;
        }
    }

    static /* synthetic */ void e(MBInterstitialActivity mBInterstitialActivity) {
        CampaignEx campaignEx = mBInterstitialActivity.e;
        if (campaignEx != null && campaignEx.isMraid()) {
            int n2 = mBInterstitialActivity.getResources().getConfiguration().orientation;
            String string = n2 != 0 ? (n2 != 1 ? (n2 != 2 ? "UNDEFINED" : "landscape") : "portrait") : "undefined";
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("orientation", (Object)string);
                jSONObject.put("locked", (Object)"true");
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            float f2 = w.l((Context)mBInterstitialActivity);
            float f3 = w.m((Context)mBInterstitialActivity);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            mBInterstitialActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            float f4 = displayMetrics.widthPixels;
            float f5 = displayMetrics.heightPixels;
            HashMap hashMap = new HashMap();
            hashMap.put((Object)"placementType", (Object)"Interstitial");
            hashMap.put((Object)"state", (Object)"default");
            hashMap.put((Object)"viewable", (Object)"true");
            hashMap.put((Object)"currentAppOrientation", (Object)jSONObject);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().b((WebView)mBInterstitialActivity.f, f2, f3);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().c((WebView)mBInterstitialActivity.f, f4, f5);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a((WebView)mBInterstitialActivity.f, (Map)hashMap);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a((WebView)mBInterstitialActivity.f, mBInterstitialActivity.j.a());
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a((WebView)mBInterstitialActivity.f);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static /* synthetic */ void h(MBInterstitialActivity mBInterstitialActivity) {
        com.mbridge.msdk.foundation.controller.b.d().a((Context)mBInterstitialActivity);
        if (!TextUtils.isEmpty((CharSequence)mBInterstitialActivity.e.getImpressionURL())) {
            Context context = com.mbridge.msdk.foundation.controller.b.d().g();
            CampaignEx campaignEx = mBInterstitialActivity.e;
            com.mbridge.msdk.click.a.a((Context)context, (CampaignEx)campaignEx, (String)mBInterstitialActivity.mUnitid, (String)campaignEx.getImpressionURL(), (boolean)false, (boolean)true, (int)a.g);
        }
        if (!TextUtils.isEmpty((CharSequence)mBInterstitialActivity.e.getOnlyImpressionURL())) {
            Context context = com.mbridge.msdk.foundation.controller.b.d().g();
            CampaignEx campaignEx = mBInterstitialActivity.e;
            com.mbridge.msdk.click.a.a((Context)context, (CampaignEx)campaignEx, (String)mBInterstitialActivity.mUnitid, (String)campaignEx.getOnlyImpressionURL(), (boolean)false, (boolean)true, (int)a.h);
        }
        com.mbridge.msdk.foundation.same.a.d.a((String)mBInterstitialActivity.mUnitid, (CampaignEx)mBInterstitialActivity.e, (String)"interstitial");
        Runnable runnable = new Runnable(){

            public final void run() {
                k.a((g)h.a((Context)MBInterstitialActivity.this)).b(MBInterstitialActivity.this.e.getId());
            }
        };
        com.mbridge.msdk.foundation.controller.c.a();
        com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
        CampaignEx campaignEx = mBInterstitialActivity.e;
        if (campaignEx == null) return;
        List list = campaignEx.getPv_urls();
        if (list == null) return;
        try {
            if (list.size() <= 0) return;
            for (String string : list) {
                com.mbridge.msdk.click.a.a((Context)com.mbridge.msdk.foundation.controller.b.d().g(), (CampaignEx)mBInterstitialActivity.e, (String)mBInterstitialActivity.mUnitid, (String)string, (boolean)false, (boolean)true);
            }
            return;
        }
        catch (Throwable throwable) {
            aa.a((String)"MBInterstitialActivity", (String)throwable.getMessage());
        }
    }

    static /* synthetic */ void j(MBInterstitialActivity mBInterstitialActivity) {
        try {
            com.mbridge.msdk.foundation.entity.n n2 = new com.mbridge.msdk.foundation.entity.n();
            n2.m(mBInterstitialActivity.e.getRequestId());
            n2.o(mBInterstitialActivity.e.getRequestIdNotice());
            n2.q(mBInterstitialActivity.e.getId());
            int n3 = mBInterstitialActivity.e.isMraid() ? com.mbridge.msdk.foundation.entity.n.a : com.mbridge.msdk.foundation.entity.n.b;
            n2.b(n3);
            n.a((com.mbridge.msdk.foundation.entity.n)n2, (Context)mBInterstitialActivity.getApplicationContext(), (String)mBInterstitialActivity.mUnitid);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    static /* synthetic */ void k(MBInterstitialActivity mBInterstitialActivity) {
        CampaignEx campaignEx = mBInterstitialActivity.e;
        if (campaignEx != null && campaignEx.isMraid()) {
            mBInterstitialActivity.f.post(new Runnable(){

                public final void run() {
                    com.mbridge.msdk.mbsignalcommon.mraid.a.a().a((WebView)MBInterstitialActivity.this.f, (float)MBInterstitialActivity.this.f.getLeft(), (float)MBInterstitialActivity.this.f.getTop(), (float)MBInterstitialActivity.this.f.getWidth(), (float)MBInterstitialActivity.this.f.getHeight());
                    com.mbridge.msdk.mbsignalcommon.mraid.a.a().b((WebView)MBInterstitialActivity.this.f, (float)MBInterstitialActivity.this.f.getLeft(), (float)MBInterstitialActivity.this.f.getTop(), (float)MBInterstitialActivity.this.f.getWidth(), (float)MBInterstitialActivity.this.f.getHeight());
                }
            });
        }
    }

    public void clickTracking() {
        try {
            if (this.e != null) {
                com.mbridge.msdk.click.a a2;
                if (ak.a((String)this.mUnitid)) {
                    return;
                }
                this.onIntersClick();
                this.o = a2 = new com.mbridge.msdk.click.a(this.getApplicationContext(), this.mUnitid);
                a2.a(new NativeListener.NativeTrackingListener(){

                    public final void onDismissLoading(Campaign campaign) {
                    }

                    public final void onDownloadFinish(Campaign campaign) {
                    }

                    public final void onDownloadProgress(int n2) {
                    }

                    public final void onDownloadStart(Campaign campaign) {
                    }

                    public final void onFinishRedirection(Campaign campaign, String string) {
                        try {
                            MBInterstitialActivity.this.hideLoading();
                            return;
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                            return;
                        }
                    }

                    public final boolean onInterceptDefaultLoadingDialog() {
                        return false;
                    }

                    public final void onRedirectionFailed(Campaign campaign, String string) {
                        MBInterstitialActivity.this.hideLoading();
                    }

                    public final void onShowLoading(Campaign campaign) {
                    }

                    public final void onStartRedirection(Campaign campaign, String string) {
                        try {
                            MBInterstitialActivity.this.showLoading();
                            return;
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                            return;
                        }
                    }
                });
                this.o.a(this.e);
                return;
            }
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    @Override
    public void close() {
        this.finish();
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.mintegral.msdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public void expand(String string, boolean bl) {
    }

    public void finish() {
        super.finish();
        if (!this.l) {
            this.c();
        }
        if (!this.m) {
            this.reportPlayableClosed();
        }
    }

    public f getIntersUnitSetting() {
        f f2;
        block5 : {
            block4 : {
                try {
                    if (!TextUtils.isEmpty((CharSequence)this.mUnitid)) break block4;
                    return null;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }
            String string = com.mbridge.msdk.foundation.controller.b.d().h();
            f2 = com.mbridge.msdk.c.d.a().e(string, this.mUnitid);
            if (f2 != null) break block5;
            f2 = f.f((String)this.mUnitid);
        }
        return f2;
    }

    @Override
    public CampaignEx getMraidCampaign() {
        return this.e;
    }

    public void goneWebView() {
        try {
            this.runOnUiThread(new Runnable(){

                public final void run() {
                    if (MBInterstitialActivity.this.f != null) {
                        MBInterstitialActivity.this.f.setVisibility(8);
                    }
                }
            });
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public void hideLoading() {
        try {
            this.runOnUiThread(new Runnable(){

                public final void run() {
                    if (MBInterstitialActivity.this.mProgressBar != null) {
                        MBInterstitialActivity.this.mProgressBar.setVisibility(8);
                    }
                }
            });
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public void initView() {
        this.f = (WindVaneWebView)this.findViewById(t.a((Context)this.getApplicationContext(), (String)"mbridge_interstitial_wv", (String)"id"));
        this.mProgressBar = (ProgressBar)this.findViewById(t.a((Context)this.getApplicationContext(), (String)"mbridge_interstitial_pb", (String)"id"));
        this.g = (ImageView)this.findViewById(t.a((Context)this.getApplicationContext(), (String)"mbridge_interstitial_iv_close", (String)"id"));
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"Mintegral|SafeDK: Execution> Lcom/mbridge/msdk/interstitial/view/MBInterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_MBInterstitialActivity_onCreate_06b7fb81e66b13305be598688de21e78(bundle);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void onDestroy() {
        super.onDestroy();
        try {
            d d2;
            com.mbridge.msdk.click.a a2;
            a.c c2 = this.h;
            if (c2 != null) {
                c2.b();
            }
            if ((a2 = this.o) != null) {
                a2.a(false);
                this.o.a(null);
                this.o.a();
            }
            if ((d2 = this.j) != null) {
                d2.d();
            }
            if (!this.l) {
                this.c();
            }
            if (com.mbridge.msdk.interstitial.c.a.e != null && !TextUtils.isEmpty((CharSequence)this.mUnitid)) {
                com.mbridge.msdk.interstitial.c.a.e.remove((Object)this.mUnitid);
            }
            this.h = null;
            com.mbridge.msdk.foundation.c.b.a().c(this.mUnitid);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void onIntersClick() {
        a.c c2 = this.h;
        if (c2 == null) return;
        try {
            c2.c();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    protected void onPause() {
        super.onPause();
        CampaignEx campaignEx = this.e;
        if (campaignEx != null && campaignEx.isMraid()) {
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().b((WebView)this.f, "false");
        }
    }

    protected void onResume() {
        super.onResume();
        CampaignEx campaignEx = this.e;
        if (campaignEx != null && campaignEx.isMraid()) {
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().b((WebView)this.f, "true");
        }
    }

    @Override
    public void open(String string) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            this.e.setClickURL(string);
            CampaignEx campaignEx = this.getMraidCampaign();
            if (campaignEx != null) {
                new p(this.getApplicationContext()).b(campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), campaignEx.getId(), this.mUnitid, string, campaignEx.isBidCampaign());
            }
        }
        this.clickTracking();
    }

    public void reportPlayableClosed() {
        if (this.e != null) {
            int n2 = w.r((Context)com.mbridge.msdk.foundation.controller.b.d().g());
            com.mbridge.msdk.foundation.entity.n n3 = new com.mbridge.msdk.foundation.entity.n("2000061", this.e.getId(), this.e.getRequestId(), this.e.getRequestIdNotice(), this.mUnitid, n2);
            int n4 = this.e.isMraid() ? com.mbridge.msdk.foundation.entity.n.a : com.mbridge.msdk.foundation.entity.n.b;
            n3.b(n4);
            n.b((com.mbridge.msdk.foundation.entity.n)n3, (Context)com.mbridge.msdk.foundation.controller.b.d().g(), (String)this.mUnitid);
            this.m = true;
            HashMap hashMap = new HashMap();
            hashMap.put((Object)"type", (Object)"2");
            m.a().c(this.e.getCurrentLRid(), "2000152", (Map)hashMap);
            m.a().a("2000134", this.e, (Map)new HashMap());
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    protected void safedk_MBInterstitialActivity_onCreate_06b7fb81e66b13305be598688de21e78(Bundle var1_1) {
        super.onCreate(var1_1);
        var3_2 = t.a((Context)this.getApplicationContext(), (String)"mbridge_interstitial_activity", (String)"layout");
        if (var3_2 == -1) ** GOTO lbl49
        this.setContentView(var3_2);
        this.initView();
        this.a();
        this.g.setOnClickListener(new View.OnClickListener(){

            public final void onClick(View view) {
                MBInterstitialActivity.this.finish();
            }
        });
        if (this.f != null && this.e != null) {
            var16_3 = new BrowserView.MBDownloadListener(this.e);
            var16_3.setTitle(this.e.getAppName());
            this.f.setCampaignId(this.e.getId());
            this.f.setDownloadListener((DownloadListener)var16_3);
        }
        this.b();
        {
            catch (Exception var2_12) {
                var2_12.printStackTrace();
                return;
            }
        }
        try {
            var5_4 = this.e;
            if (var5_4 != null && (!TextUtils.isEmpty((CharSequence)var5_4.getHtmlUrl()) || this.e.isMraid())) {
                var6_5 = new StringBuilder();
                var6_5.append("url:");
                var6_5.append(this.e.getHtmlUrl());
                aa.b((String)"MBInterstitialActivity", (String)var6_5.toString());
                this.goneWebView();
                this.f.setWebViewListener((com.mbridge.msdk.mbsignalcommon.windvane.d)new com.mbridge.msdk.mbsignalcommon.b.b(){

                    public final void a(WebView webView, int n2) {
                    }

                    public final void a(WebView webView, int n2, String string, String string2) {
                        try {
                            MBInterstitialActivity.this.i = true;
                            if (MBInterstitialActivity.this.h != null) {
                                MBInterstitialActivity.this.h.a(string);
                            }
                            MBInterstitialActivity.a(MBInterstitialActivity.this, 3, string);
                            return;
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                            return;
                        }
                    }

                    public final void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                        MBInterstitialActivity.this.i = true;
                    }

                    public final void a(WebView webView, String string) {
                        block6 : {
                            try {
                                if (!MBInterstitialActivity.this.i) {
                                    MBInterstitialActivity.a(MBInterstitialActivity.this, 1, "");
                                    if (MBInterstitialActivity.this.a != null && MBInterstitialActivity.this.n != null) {
                                        MBInterstitialActivity.this.n.removeCallbacks(MBInterstitialActivity.this.a);
                                    }
                                    if (MBInterstitialActivity.this.h != null) {
                                        MBInterstitialActivity.this.h.a();
                                    }
                                    if (!MBInterstitialActivity.this.mIsMBPage) {
                                        MBInterstitialActivity.this.n.postDelayed(MBInterstitialActivity.this.b, 2000L);
                                    }
                                    MBInterstitialActivity.e(MBInterstitialActivity.this);
                                    return;
                                }
                            }
                            catch (Exception exception) {
                                exception.printStackTrace();
                                if (MBInterstitialActivity.this.h == null) break block6;
                                MBInterstitialActivity.this.h.a("load page failed");
                            }
                        }
                    }

                    public final void a(WebView webView, String string, Bitmap bitmap) {
                    }

                    public final void b(WebView webView, int n2) {
                    }

                    public final boolean b(WebView webView, String string) {
                        return true;
                    }

                    public final void c(WebView webView, int n2) {
                    }
                });
                var9_6 = this.e.getHtmlUrl();
                if (this.e.isMraid() && (var10_7 = new File(this.e.getMraid())).exists() && var10_7.isFile() && var10_7.canRead()) {
                    var12_8 = new StringBuilder();
                    var12_8.append("file:////");
                    var12_8.append(this.e.getMraid());
                    var9_6 = var12_8.toString();
                }
                this.k = System.currentTimeMillis();
                MintegralNetworkBridge.webviewLoadUrl((WebView)this.f, (String)var9_6);
                this.n.postDelayed(this.a, 15000L);
            } else {
                var15_9 = this.h;
                if (var15_9 != null) {
                    var15_9.a("htmlurl is null");
                }
            }
            ** GOTO lbl44
        }
        catch (Exception var4_10) {
            var4_10.printStackTrace();
lbl44: // 3 sources:
            com.mbridge.msdk.foundation.controller.b.d().a((Context)this);
            com.mbridge.msdk.foundation.c.b.a().a(this.mUnitid, (Context)this, null, null, new com.mbridge.msdk.foundation.c.a(){

                public final void a() {
                    String string;
                    MBInterstitialActivity.this.onPause();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                            jSONObject.put("status", 1);
                        }
                        string = jSONObject.toString();
                    }
                    catch (Throwable throwable) {
                        aa.b((String)"MBInterstitialActivity", (String)throwable.getMessage(), (Throwable)throwable);
                        string = "";
                    }
                    String string2 = Base64.encodeToString((byte[])string.getBytes(), (int)2);
                    com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView)MBInterstitialActivity.this.f, "onFeedbackAlertStatusNotify", string2);
                }

                public final void a(String string) {
                    String string2;
                    MBInterstitialActivity.this.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                            jSONObject.put("status", 2);
                        }
                        string2 = jSONObject.toString();
                    }
                    catch (Throwable throwable) {
                        aa.b((String)"MBInterstitialActivity", (String)throwable.getMessage(), (Throwable)throwable);
                        string2 = "";
                    }
                    String string3 = Base64.encodeToString((byte[])string2.getBytes(), (int)2);
                    com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView)MBInterstitialActivity.this.f, "onFeedbackAlertStatusNotify", string3);
                }

                public final void b() {
                    String string;
                    MBInterstitialActivity.this.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                            jSONObject.put("status", 2);
                        }
                        string = jSONObject.toString();
                    }
                    catch (Throwable throwable) {
                        aa.b((String)"MBInterstitialActivity", (String)throwable.getMessage(), (Throwable)throwable);
                        string = "";
                    }
                    String string2 = Base64.encodeToString((byte[])string.getBytes(), (int)2);
                    com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView)MBInterstitialActivity.this.f, "onFeedbackAlertStatusNotify", string2);
                }
            });
            this.e.setCampaignUnitId(this.mUnitid);
            com.mbridge.msdk.foundation.c.b.a().a(this.mUnitid, this.e);
            return;
lbl49: // 1 sources:
            this.a();
            this.b();
            var17_11 = this.h;
            if (var17_11 != null) {
                var17_11.a("not found resource");
            }
            this.finish();
            return;
        }
    }

    public void setTopControllerPadding(int n2, int n3, int n4, int n5, int n6) {
        int n7 = af.b((Context)this, 10.0f);
        if (n3 <= 0) {
            n3 = n7;
        }
        if (n4 <= 0) {
            n4 = n7;
        }
        if (n5 <= 0) {
            n5 = n7;
        }
        if (n6 <= 0) {
            n6 = n7;
        }
        if (this.g != null) {
            int n8 = af.b((Context)this, 25.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(n8, n8);
            layoutParams.addRule(11);
            layoutParams.setMargins(n3, n5, n4, n6);
            this.g.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        }
    }

    public void showLoading() {
        try {
            this.runOnUiThread(new Runnable(){

                public final void run() {
                    if (MBInterstitialActivity.this.mProgressBar != null) {
                        MBInterstitialActivity.this.mProgressBar.setVisibility(0);
                    }
                }
            });
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public void showWebView() {
        this.runOnUiThread(new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public final void run() {
                try {
                    if (MBInterstitialActivity.this.f == null) return;
                    if (MBInterstitialActivity.this.e == null) {
                        return;
                    }
                    MBInterstitialActivity.this.f.setVisibility(0);
                    if (MBInterstitialActivity.this.e.isMraid()) {
                        MBInterstitialActivity.j(MBInterstitialActivity.this);
                    }
                    MBInterstitialActivity.k(MBInterstitialActivity.this);
                    HashMap hashMap = new HashMap();
                    boolean bl = TextUtils.isEmpty((CharSequence)MBInterstitialActivity.this.e.getMof_template_url());
                    if (!bl) {
                        hashMap.put((Object)"type", (Object)"1");
                    } else {
                        hashMap.put((Object)"type", (Object)"2");
                    }
                    m.a().a("2000133", MBInterstitialActivity.this.e, (Map)hashMap);
                    return;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        });
    }

    @Override
    public void unload() {
        this.close();
    }

    @Override
    public void useCustomClose(boolean bl) {
        if (bl) {
            this.g.setImageDrawable((Drawable)new ColorDrawable(0));
            return;
        }
        this.g.setImageResource(t.a((Context)this.getApplicationContext(), (String)"mbridge_interstitial_close", (String)"drawable"));
    }

}

