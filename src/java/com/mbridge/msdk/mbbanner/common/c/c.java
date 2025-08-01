/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  android.util.Base64
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.View$OnTouchListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.iab.omid.library.mmadbridge.adsession.AdEvents
 *  com.mbridge.msdk.a.b
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.c.f
 *  com.mbridge.msdk.click.a
 *  com.mbridge.msdk.foundation.c.a
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.db.k
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.CampaignUnit
 *  com.mbridge.msdk.foundation.entity.j
 *  com.mbridge.msdk.foundation.same.report.k
 *  com.mbridge.msdk.foundation.same.report.m
 *  com.mbridge.msdk.foundation.same.report.n
 *  com.mbridge.msdk.foundation.same.report.p
 *  com.mbridge.msdk.foundation.same.report.q
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.ae
 *  com.mbridge.msdk.foundation.tools.t
 *  com.mbridge.msdk.mbbanner.common.a.a
 *  com.mbridge.msdk.mbbanner.common.b.a
 *  com.mbridge.msdk.mbbanner.common.b.c
 *  com.mbridge.msdk.mbbanner.common.b.f
 *  com.mbridge.msdk.mbbanner.view.a
 *  com.mbridge.msdk.mbsignalcommon.b.b
 *  com.mbridge.msdk.mbsignalcommon.communication.b
 *  com.mbridge.msdk.mbsignalcommon.mraid.a
 *  com.mbridge.msdk.out.Campaign
 *  com.mbridge.msdk.out.MBBannerView
 *  com.mbridge.msdk.out.NativeListener
 *  com.mbridge.msdk.out.NativeListener$NativeTrackingListener
 *  com.mbridge.msdk.out.NativeListener$TrackingExListener
 *  com.mbridge.msdk.widget.FeedBackButton
 *  com.mbridge.msdk.widget.MBAdChoice
 *  com.safedk.android.internal.partials.MintegralNetworkBridge
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.mbridge.msdk.mbbanner.common.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.click.a.a;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.j;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.n;
import com.mbridge.msdk.foundation.same.report.p;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbanner.view.MBBannerWebView;
import com.mbridge.msdk.mbsignalcommon.communication.b;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.MBAdChoice;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public final class c {
    private float A;
    private final View.OnClickListener B = new View.OnClickListener(){

        public final void onClick(View view) {
            if (c.this.p) {
                c.c(c.this);
            }
        }
    };
    private com.mbridge.msdk.mbbanner.common.b.a C = new com.mbridge.msdk.mbbanner.common.b.a(){

        public final void a() {
            c.c(c.this);
        }

        public final void a(int n2) {
            if (n2 == 2) {
                c.d(c.this);
                return;
            }
            c.this.f();
        }

        public final void a(CampaignEx campaignEx) {
            c.this.a(campaignEx);
        }

        public final void a(String string) {
            c.c(c.this);
        }

        public final void a(boolean bl) {
            if (c.this.b != null) {
                c.this.o = bl;
                if (bl) {
                    c.this.b.c();
                    return;
                }
                c.this.b.d();
            }
        }

        /*
         * Unable to fully structure code
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        public final void a(boolean var1_1, String var2_2) {
            if (c.h(c.this) == null) return;
            if (TextUtils.isEmpty((CharSequence)var2_2)) {
                c.h(c.this).a();
                c.h(c.this).b();
                return;
            }
            var4_3 = CampaignEx.parseCampaignWithBackData((JSONObject)CampaignEx.campaignToJsonObject((CampaignEx)c.i(c.this)));
            var4_3.setClickURL(var2_2);
            if (!var1_1) ** GOTO lbl19
            var5_4 = c.j(c.this);
            if (var4_3 == null) ** GOTO lbl19
            try {
                if (!TextUtils.isEmpty((CharSequence)var2_2)) {
                    new p(com.mbridge.msdk.foundation.controller.b.d().g()).b(var4_3.getRequestId(), var4_3.getRequestIdNotice(), var4_3.getId(), var5_4, var2_2, var4_3.isBidCampaign());
                }
                ** GOTO lbl19
            }
            catch (Exception var6_5) {
                try {
                    var6_5.printStackTrace();
lbl19: // 4 sources:
                    c.this.a(var4_3);
                    return;
                }
                catch (Exception var3_6) {
                    aa.d((String)"BannerShowManager", (String)var3_6.getMessage());
                }
            }
        }

        public final void b(int n2) {
            if (n2 == 1) {
                c.this.d();
                c.this.a("", 1);
                return;
            }
            c.this.c();
        }
    };
    private com.mbridge.msdk.mbsignalcommon.b.b D = new com.mbridge.msdk.mbsignalcommon.b.b(){

        public final void a(WebView webView) {
            c.this.c();
        }

        public final void a(WebView webView, int n2, String string, String string2) {
            c.this.a(string);
            c.this.a(string, 2);
        }

        public final void a(WebView webView, String string) {
            c.this.l = true;
            aa.d((String)"BannerCallJS", (String)"fireOnSignalCommunication");
            com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(webView);
            c.this.n = true;
            if (c.this.d != null && !c.this.d.isHasMBTplMark()) {
                c.this.d();
                c.this.a("", 1);
            }
        }
    };
    com.mbridge.msdk.click.a a;
    private com.mbridge.msdk.mbbanner.common.b.c b;
    private boolean c;
    private CampaignEx d;
    private final MBBannerView e;
    private ImageView f;
    private MBBannerWebView g;
    private ImageView h;
    private ImageView i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private final String q;
    private final String r;
    private List<CampaignEx> s;
    private int t;
    private final long u = 15000L;
    private com.mbridge.msdk.mbbanner.common.bridge.a v;
    private AdSession w;
    private final Handler x = new Handler(Looper.getMainLooper()){

        public final void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            try {
                if (c.this.w != null) {
                    AdEvents.createAdEvents((AdSession)c.this.w).impressionOccurred();
                    c.this.w.finish();
                    c.this.w = null;
                    return;
                }
            }
            catch (Throwable throwable) {
                aa.a((String)"BannerShowManager", (String)throwable.getMessage());
            }
        }
    };
    private final com.mbridge.msdk.foundation.same.e.a y = new com.mbridge.msdk.foundation.same.e.a(){

        @Override
        public final void a() {
            c.this.a("banner render failed because render is timeout");
        }

        @Override
        public final void b() {
        }
    };
    private float z;

    public c(MBBannerView mBBannerView, com.mbridge.msdk.mbbanner.common.b.c c2, String string, String string2, boolean bl, f f2) {
        this.c = bl;
        this.e = mBBannerView;
        this.q = string2;
        this.r = string;
        this.b = new com.mbridge.msdk.mbbanner.common.b.f(c2, f2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(CampaignEx campaignEx, Context context, String string) {
        if (campaignEx == null) return;
        List list = campaignEx.getPv_urls();
        if (list == null) return;
        try {
            if (list.size() <= 0) return;
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                com.mbridge.msdk.click.a.a((Context)context, (CampaignEx)campaignEx, (String)string, (String)((String)iterator.next()), (boolean)false, (boolean)true);
            }
            return;
        }
        catch (Throwable throwable) {
            aa.d((String)"BannerShowManager", (String)throwable.getMessage());
        }
    }

    private void a(String string) {
        if (this.d != null && !this.e()) {
            this.x.removeCallbacks((Runnable)this.y);
            com.mbridge.msdk.mbbanner.common.b.c c2 = this.b;
            if (c2 != null) {
                c2.a(string);
            }
            q.b((Context)com.mbridge.msdk.foundation.controller.b.d().g(), (CampaignEx)this.d, (String)this.q, (String)string);
        }
    }

    private void a(String string, int n2) {
        if (this.d != null) {
            com.mbridge.msdk.mbbanner.common.d.a.a(com.mbridge.msdk.mbbanner.common.a.a.a().c(this.d.getId()).b(this.q).e(this.d.getRequestId()).d(this.d.getRequestIdNotice()).g(string).a(n2).a(this.d.isBidCampaign()), this.q);
        }
    }

    /*
     * Exception decompiling
     */
    private String b(CampaignEx var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl66 : ALOAD : trying to set 1 previously set to 0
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

    private void b(CampaignEx campaignEx, Context context, String string) {
        if (campaignEx != null) {
            try {
                if (!TextUtils.isEmpty((CharSequence)campaignEx.getOnlyImpressionURL())) {
                    com.mbridge.msdk.click.a.a((Context)context, (CampaignEx)campaignEx, (String)string, (String)campaignEx.getOnlyImpressionURL(), (boolean)false, (boolean)true, (int)a.h);
                    return;
                }
            }
            catch (Throwable throwable) {
                aa.d((String)"BannerShowManager", (String)throwable.getMessage());
            }
        }
    }

    private boolean b() {
        String string = this.b(this.d);
        if (!TextUtils.isEmpty((CharSequence)string)) {
            if (this.e != null) {
                com.mbridge.msdk.mbbanner.common.bridge.a a2;
                ImageView imageView;
                if (this.g == null) {
                    try {
                        MBBannerWebView mBBannerWebView;
                        this.g = mBBannerWebView = new MBBannerWebView(com.mbridge.msdk.foundation.controller.b.d().g());
                        mBBannerWebView.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
                        this.g.setWebViewClient((WebViewClient)new com.mbridge.msdk.mbbanner.view.a(this.q, this.s, this.C));
                    }
                    catch (Throwable throwable) {
                        this.a("banner show failed because WebView is not available and try to show default", 1);
                        return false;
                    }
                }
                if ((imageView = this.f) != null) {
                    imageView.setVisibility(8);
                }
                if (this.g.getVisibility() != 0) {
                    this.g.setVisibility(0);
                }
                if (this.g.getParent() == null) {
                    this.e.addView((View)this.g);
                }
                this.d(this.d.isMraid());
                if (this.d.isMraid()) {
                    this.g();
                }
                this.d.setCampaignUnitId(this.q);
                com.mbridge.msdk.foundation.c.b.a().a(this.q, this.d);
                this.f();
                this.v = a2 = new com.mbridge.msdk.mbbanner.common.bridge.a(this.e.getContext(), this.r, this.q);
                a2.a(this.s);
                this.v.a(this.C);
                this.v.a(this.t);
                this.g.setWebViewListener((com.mbridge.msdk.mbsignalcommon.windvane.d)this.D);
                this.g.setObject((Object)this.v);
                if (!string.startsWith("file")) {
                    if (this.d.isActiveOm()) {
                        string = com.mbridge.msdk.a.b.c((String)string);
                    }
                    String string2 = string;
                    MintegralNetworkBridge.webviewLoadDataWithBaseURL((WebView)this.g, (String)this.d.getBannerUrl(), (String)string2, (String)"text/html", (String)"utf-8", null);
                    return true;
                }
                MintegralNetworkBridge.webviewLoadUrl((WebView)this.g, (String)string);
                return true;
            }
            this.a("banner render failed because banner view is null", 2);
            this.a("banner show failed because banner view is exception");
            return true;
        }
        return false;
    }

    private void c() {
        if (this.e != null) {
            String string;
            MBBannerWebView mBBannerWebView = this.g;
            if (mBBannerWebView != null && mBBannerWebView.getParent() != null) {
                this.e.removeView((View)this.g);
            }
            if (this.f == null) {
                ImageView imageView;
                this.f = imageView = new ImageView(com.mbridge.msdk.foundation.controller.b.d().g());
                imageView.setOnTouchListener(new View.OnTouchListener(){

                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        c.this.z = motionEvent.getRawX();
                        c.this.A = motionEvent.getRawY();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(c.this.z);
                        stringBuilder.append("  ");
                        stringBuilder.append(c.this.A);
                        aa.d((String)"BannerShowManager", (String)stringBuilder.toString());
                        return false;
                    }
                });
                this.f.setOnClickListener(new View.OnClickListener(){

                    public final void onClick(View view) {
                        CampaignEx campaignEx = BannerUtils.managerCampaignEX(b.a((float)c.this.z, (float)c.this.A), c.this.d);
                        c.this.a(campaignEx);
                    }
                });
            }
            if (!TextUtils.isEmpty((CharSequence)(string = this.d.getImageUrl()))) {
                com.mbridge.msdk.foundation.same.c.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).a(string, new com.mbridge.msdk.foundation.same.c.c(){

                    @Override
                    public final void onFailedLoad(String string, String string2) {
                        c.this.a("banner show failed because banner default view is exception");
                    }

                    @Override
                    public final void onSuccessLoad(Bitmap bitmap, String string) {
                        if (c.this.f != null) {
                            c.this.f.setImageBitmap(bitmap);
                        }
                        c.this.l = true;
                        c.n(c.this);
                        c.this.f();
                        c.this.g();
                        if (!c.this.p) {
                            c.this.d();
                        }
                    }
                });
                return;
            }
            this.a("banner show failed because campain is exception");
            return;
        }
        this.a("banner show failed because banner view is exception");
    }

    private void c(final CampaignEx campaignEx, final Context context, String string) {
        if (!TextUtils.isEmpty((CharSequence)campaignEx.getImpressionURL())) {
            new Thread(new Runnable(){

                public final void run() {
                    try {
                        k.a((g)h.a((Context)context)).b(campaignEx.getId());
                        return;
                    }
                    catch (Exception exception) {
                        aa.d((String)"BannerShowManager", (String)exception.getMessage());
                        return;
                    }
                }
            }).start();
            com.mbridge.msdk.click.a.a((Context)context, (CampaignEx)campaignEx, (String)string, (String)campaignEx.getImpressionURL(), (boolean)false, (boolean)true, (int)a.g);
        }
        if (!TextUtils.isEmpty((CharSequence)string) && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().p() != null) {
            m.a().a("2000141", campaignEx, (Map)new HashMap());
            com.mbridge.msdk.click.a.a((Context)context, (CampaignEx)campaignEx, (String)string, (String[])campaignEx.getNativeVideoTracking().p(), (boolean)false, (boolean)false);
        }
    }

    static /* synthetic */ void c(c c2) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        MBBannerWebView mBBannerWebView = c2.g;
        if (mBBannerWebView != null && mBBannerWebView.getParent() != null) {
            c2.e.removeView((View)c2.g);
        }
        if ((imageView2 = c2.f) != null && imageView2.getParent() != null) {
            c2.f.setVisibility(8);
            c2.e.removeView((View)c2.f);
        }
        if ((imageView = c2.h) != null && imageView.getParent() != null) {
            c2.e.removeView((View)c2.h);
            c2.h.setVisibility(8);
        }
        if ((imageView3 = c2.i) != null && imageView3.getParent() != null) {
            c2.e.removeView((View)c2.i);
            c2.i.setVisibility(8);
        }
        com.mbridge.msdk.mbbanner.common.a.a a2 = com.mbridge.msdk.mbbanner.common.a.a.a().b(c2.q).e(c2.d.getRequestId()).d(c2.d.getRequestIdNotice()).c(c2.d.getId());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(c2.d.getCreativeId());
        stringBuilder.append("");
        com.mbridge.msdk.mbbanner.common.a.a a3 = a2.f(stringBuilder.toString()).a(c2.d.isBidCampaign());
        String string = c2.q;
        if (a3 != null) {
            a3.a("2000069");
            if (com.mbridge.msdk.foundation.same.report.k.a().c()) {
                com.mbridge.msdk.foundation.same.report.k.a().a(a3.b());
            } else {
                n.a((String)a3.b(), (Context)com.mbridge.msdk.foundation.controller.b.d().g(), (String)string);
            }
        }
        BannerUtils.inserCloseId(c2.q, c2.s);
        com.mbridge.msdk.mbbanner.common.b.c c3 = c2.b;
        if (c3 != null) {
            c3.e();
        }
    }

    /*
     * Exception decompiling
     */
    private void d() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl631 : ALOAD_0 : trying to set 1 previously set to 0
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

    static /* synthetic */ void d(c c2) {
        ImageView imageView;
        if (c2.c && (imageView = c2.h) != null && imageView.getVisibility() == 0) {
            c2.h.setVisibility(8);
            c2.h.setOnClickListener(null);
            if (c2.e != null && c2.h.getParent() != null) {
                c2.e.removeView((View)c2.h);
            }
        }
    }

    private void d(boolean bl) {
        if (this.e != null) {
            FeedBackButton feedBackButton = com.mbridge.msdk.foundation.c.b.a().b(this.q);
            if (com.mbridge.msdk.foundation.c.b.a().b() && bl && feedBackButton != null) {
                ViewGroup viewGroup = (ViewGroup)feedBackButton.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView((View)feedBackButton);
                }
                feedBackButton.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams)feedBackButton.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new RelativeLayout.LayoutParams(com.mbridge.msdk.foundation.c.b.a, com.mbridge.msdk.foundation.c.b.b);
                }
                layoutParams.addRule(12);
                feedBackButton.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
                this.e.addView((View)feedBackButton);
            }
            com.mbridge.msdk.foundation.c.b.a().a(this.q, new com.mbridge.msdk.foundation.c.a(){

                public final void a() {
                    String string;
                    c.this.e.onPause();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                            jSONObject.put("status", 1);
                        }
                        string = jSONObject.toString();
                    }
                    catch (Throwable throwable) {
                        aa.b((String)"BannerShowManager", (String)throwable.getMessage(), (Throwable)throwable);
                        string = "";
                    }
                    String string2 = Base64.encodeToString((byte[])string.getBytes(), (int)2);
                    com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView)c.this.g, "onFeedbackAlertStatusNotify", string2);
                }

                public final void a(String string) {
                    String string2;
                    c.this.e.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                            jSONObject.put("status", 2);
                        }
                        string2 = jSONObject.toString();
                    }
                    catch (Throwable throwable) {
                        aa.b((String)"BannerShowManager", (String)throwable.getMessage(), (Throwable)throwable);
                        string2 = "";
                    }
                    String string3 = Base64.encodeToString((byte[])string2.getBytes(), (int)2);
                    com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView)c.this.g, "onFeedbackAlertStatusNotify", string3);
                }

                public final void b() {
                    String string;
                    c.this.e.onResume();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                            jSONObject.put("status", 2);
                        }
                        string = jSONObject.toString();
                    }
                    catch (Throwable throwable) {
                        aa.b((String)"BannerShowManager", (String)throwable.getMessage(), (Throwable)throwable);
                        string = "";
                    }
                    String string2 = Base64.encodeToString((byte[])string.getBytes(), (int)2);
                    com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView)c.this.g, "onFeedbackAlertStatusNotify", string2);
                }
            });
            this.d.setCampaignUnitId(this.q);
            com.mbridge.msdk.foundation.c.b.a().a(this.q, this.d);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e() {
        c c2 = this;
        synchronized (c2) {
            boolean bl = this.d.isReport();
            if (!bl) {
                this.d.setReport(true);
            }
            return bl;
        }
    }

    private void f() {
        ImageView imageView;
        if (this.c && (imageView = this.h) != null) {
            if (imageView.getVisibility() != 0) {
                this.h.setVisibility(0);
                this.h.setOnClickListener(this.B);
            }
            if (this.h.getParent() == null && this.e != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 12.0f), af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 12.0f));
                layoutParams.addRule(11);
                layoutParams.addRule(10);
                this.e.addView((View)this.h, (ViewGroup.LayoutParams)layoutParams);
            }
        }
    }

    private void g() {
        if (this.e == null) {
            return;
        }
        CampaignEx campaignEx = this.d;
        if (campaignEx != null) {
            int n2;
            int n3 = campaignEx.getPrivacyButtonTemplateVisibility();
            if (n3 != (n2 = 1)) {
                n2 = 0;
            }
            if (n2 == 0) {
                return;
            }
        }
        MBAdChoice mBAdChoice = new MBAdChoice(com.mbridge.msdk.foundation.controller.b.d().g());
        mBAdChoice.setCampaign((Campaign)this.d);
        mBAdChoice.setFeedbackDialogEventListener(new com.mbridge.msdk.foundation.c.a(){

            public final void a() {
                String string;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                        jSONObject.put("status", 1);
                    }
                    string = jSONObject.toString();
                }
                catch (Throwable throwable) {
                    aa.b((String)"BannerShowManager", (String)throwable.getMessage(), (Throwable)throwable);
                    string = "";
                }
                String string2 = Base64.encodeToString((byte[])string.getBytes(), (int)2);
                com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView)c.this.g, "onFeedbackAlertStatusNotify", string2);
            }

            public final void a(String string) {
                String string2;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                        jSONObject.put("status", 1);
                    }
                    string2 = jSONObject.toString();
                }
                catch (Throwable throwable) {
                    aa.b((String)"BannerShowManager", (String)throwable.getMessage(), (Throwable)throwable);
                    string2 = "";
                }
                String string3 = Base64.encodeToString((byte[])string2.getBytes(), (int)2);
                com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView)c.this.g, "onFeedbackAlertStatusNotify", string3);
            }

            public final void b() {
                String string;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                        jSONObject.put("status", 2);
                    }
                    string = jSONObject.toString();
                }
                catch (Throwable throwable) {
                    aa.b((String)"BannerShowManager", (String)throwable.getMessage(), (Throwable)throwable);
                    string = "";
                }
                String string2 = Base64.encodeToString((byte[])string.getBytes(), (int)2);
                com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView)c.this.g, "onFeedbackAlertStatusNotify", string2);
            }
        });
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 6.0f), af.b(com.mbridge.msdk.foundation.controller.b.d().g(), 6.0f));
        layoutParams.addRule(11);
        layoutParams.addRule(12);
        this.e.addView((View)mBAdChoice, (ViewGroup.LayoutParams)layoutParams);
    }

    static /* synthetic */ String j(c c2) {
        return c2.q;
    }

    static /* synthetic */ void n(c c2) {
        if (c2.f != null) {
            MBBannerWebView mBBannerWebView = c2.g;
            if (mBBannerWebView != null) {
                mBBannerWebView.setVisibility(8);
            }
            if (c2.f.getVisibility() != 0) {
                c2.f.setVisibility(0);
            }
            if (c2.e != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(10);
                c2.f.setScaleType(ImageView.ScaleType.FIT_XY);
                if (c2.f.getParent() == null) {
                    c2.e.addView((View)c2.f, (ViewGroup.LayoutParams)layoutParams);
                }
                c2.d(true);
            }
        }
    }

    public final void a() {
        ImageView imageView;
        MBBannerView mBBannerView;
        MBBannerWebView mBBannerWebView;
        ImageView imageView2;
        com.mbridge.msdk.mbbanner.common.bridge.a a2;
        MBBannerWebView mBBannerWebView2;
        AdSession adSession = this.w;
        if (adSession != null) {
            adSession.finish();
            this.w = null;
        }
        if (this.b != null) {
            this.b = null;
        }
        if ((mBBannerWebView = this.g) != null) {
            mBBannerWebView.setWebViewListener(null);
        }
        if (this.D != null) {
            this.D = null;
        }
        if ((imageView = this.h) != null) {
            imageView.setOnClickListener(null);
        }
        if ((imageView2 = this.f) != null) {
            imageView2.setOnClickListener(null);
        }
        if ((mBBannerView = this.e) != null) {
            mBBannerView.removeAllViews();
        }
        if ((mBBannerWebView2 = this.g) != null) {
            mBBannerWebView2.release();
        }
        if ((a2 = this.v) != null) {
            a2.a();
        }
        if (this.C != null) {
            this.C = null;
        }
        com.mbridge.msdk.foundation.c.b.a().c(this.q);
    }

    public final void a(int n2, int n3, int n4, int n5) {
        if (n2 == n4 && n3 == n5) {
            return;
        }
        MBBannerWebView mBBannerWebView = this.g;
        aa.d((String)"BannerCallJS", (String)"fireOnBannerViewSizeChange");
        try {
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a((WebView)mBBannerWebView, (float)n2, (float)n3);
            return;
        }
        catch (Throwable throwable) {
            aa.b((String)"BannerCallJS", (String)"fireOnBannerViewSizeChange", (Throwable)throwable);
            return;
        }
    }

    public final void a(CampaignEx campaignEx) {
        com.mbridge.msdk.mbbanner.common.b.c c2;
        if (!this.p) {
            return;
        }
        if (this.a == null) {
            this.a = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.b.d().g(), this.q);
        }
        this.a.a((NativeListener.NativeTrackingListener)new NativeListener.TrackingExListener(){

            public final void onDismissLoading(Campaign campaign) {
            }

            public final void onDownloadFinish(Campaign campaign) {
            }

            public final void onDownloadProgress(int n2) {
            }

            public final void onDownloadStart(Campaign campaign) {
            }

            public final void onFinishRedirection(Campaign campaign, String string) {
                ae.b((Campaign)campaign, (ViewGroup)c.this.e);
            }

            public final boolean onInterceptDefaultLoadingDialog() {
                return false;
            }

            public final void onLeaveApp() {
                if (c.this.b != null) {
                    c.this.b.b();
                }
            }

            public final void onRedirectionFailed(Campaign campaign, String string) {
                ae.b((Campaign)campaign, (ViewGroup)c.this.e);
            }

            public final void onShowLoading(Campaign campaign) {
            }

            public final void onStartRedirection(Campaign campaign, String string) {
                ae.a((Campaign)campaign, (ViewGroup)c.this.e);
            }
        });
        campaignEx.setCampaignUnitId(this.q);
        this.a.a(campaignEx);
        if (!this.d.isReportClick()) {
            this.d.setReportClick(true);
            Context context = com.mbridge.msdk.foundation.controller.b.d().g();
            if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().l() != null) {
                m.a().a("2000142", campaignEx, (Map)new HashMap());
                com.mbridge.msdk.click.a.a((Context)context, (CampaignEx)campaignEx, (String)campaignEx.getCampaignUnitId(), (String[])campaignEx.getNativeVideoTracking().l(), (boolean)false, (boolean)false);
            }
        }
        if ((c2 = this.b) != null) {
            c2.a();
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public final void a(CampaignUnit var1_1) {
        if (var1_1 == null) ** GOTO lbl-1000
        this.s = var8_2 = var1_1.getAds();
        if (var8_2 != null && var8_2.size() > 0) {
            var2_3 = (CampaignEx)this.s.get(0);
        } else lbl-1000: // 2 sources:
        {
            var2_3 = null;
        }
        this.d = var2_3;
        if (var2_3 == null) {
            this.a("banner show failed because campain is exception");
            return;
        }
        this.x.removeCallbacks((Runnable)this.y);
        if (this.c && this.h == null) {
            this.h = var7_4 = new ImageView(com.mbridge.msdk.foundation.controller.b.d().g());
            var7_4.setBackgroundResource(t.a((Context)com.mbridge.msdk.foundation.controller.b.d().g(), (String)"mbridge_banner_close", (String)"drawable"));
            this.h.setVisibility(8);
            this.h.setContentDescription((CharSequence)"closeButton");
        }
        this.l = false;
        this.m = false;
        this.p = false;
        if (!TextUtils.isEmpty((CharSequence)this.d.getBannerHtml()) || !TextUtils.isEmpty((CharSequence)this.d.getBannerUrl())) {
            var3_5 = com.mbridge.msdk.mbbanner.common.a.a.a().c(this.d.getId()).e(this.d.getRequestId()).d(this.d.getRequestIdNotice()).b(this.q).a(this.d.isBidCampaign());
            var4_6 = this.q;
            if (var3_5 != null) {
                var3_5.a("2000067");
                if (com.mbridge.msdk.foundation.same.report.k.a().c()) {
                    com.mbridge.msdk.foundation.same.report.k.a().a(var3_5.b());
                } else {
                    n.a((String)var3_5.b(), (Context)com.mbridge.msdk.foundation.controller.b.d().g(), (String)var4_6);
                }
            }
        }
        this.x.postDelayed((Runnable)this.y, 15000L);
        if (this.b() != false) return;
        if (!TextUtils.isEmpty((CharSequence)this.d.getBannerHtml()) || !TextUtils.isEmpty((CharSequence)this.d.getBannerUrl())) {
            this.a("banner render failed because res load failed", 2);
        }
        this.c();
    }

    public final void a(boolean bl) {
        this.c = bl;
    }

    public final void a(boolean bl, int n2) {
        block3 : {
            block2 : {
                this.t = n2;
                if (n2 != 0) break block2;
                f f2 = d.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), this.q);
                if (f2 == null) break block3;
                bl = f2.d() == 1;
            }
            this.c = bl;
        }
    }

    public final void b(boolean bl) {
        this.j = bl;
        this.d();
        if (!bl) {
            String string;
            CampaignEx campaignEx = this.d;
            String string2 = this.q;
            if (campaignEx != null && !TextUtils.isEmpty((CharSequence)(string = com.mbridge.msdk.mbsignalcommon.mraid.c.a(campaignEx.getId())))) {
                new p(com.mbridge.msdk.foundation.controller.b.d().g()).a(campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), campaignEx.getId(), string2, string, campaignEx.isBidCampaign());
                com.mbridge.msdk.mbsignalcommon.mraid.c.b(campaignEx.getId());
            }
        }
    }

    public final void c(boolean bl) {
        this.k = bl;
        this.d();
    }

}

