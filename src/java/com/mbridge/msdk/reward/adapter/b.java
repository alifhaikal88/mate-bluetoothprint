/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.net.http.SslError
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  android.util.Base64
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.webkit.SslErrorHandler
 *  android.webkit.WebView
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.CampaignEx$c
 *  com.mbridge.msdk.foundation.entity.e
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.mbsignalcommon.b.a
 *  com.mbridge.msdk.mbsignalcommon.b.b
 *  com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView
 *  com.mbridge.msdk.reward.c.a
 *  com.mbridge.msdk.video.bt.a.c
 *  com.mbridge.msdk.video.bt.module.MBridgeBTContainer
 *  com.mbridge.msdk.video.bt.module.MBridgeBTLayout
 *  com.mbridge.msdk.video.bt.module.MBridgeBTRootLayout
 *  com.mbridge.msdk.video.signal.a.j
 *  com.mbridge.msdk.videocommon.a
 *  com.mbridge.msdk.videocommon.a$a
 *  com.mbridge.msdk.videocommon.d.a
 *  com.mbridge.msdk.videocommon.d.b
 *  com.mbridge.msdk.videocommon.d.c
 *  com.mbridge.msdk.videocommon.download.c
 *  com.mbridge.msdk.videocommon.download.g
 *  com.mbridge.msdk.videocommon.download.i
 *  com.safedk.android.internal.partials.MintegralNetworkBridge
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.LinkedHashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.CopyOnWriteArrayList
 *  org.json.JSONObject
 */
package com.mbridge.msdk.reward.adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.q;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.n;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.k;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.video.bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.bt.module.MBridgeBTLayout;
import com.mbridge.msdk.video.bt.module.MBridgeBTRootLayout;
import com.mbridge.msdk.videocommon.a;
import com.mbridge.msdk.videocommon.download.g;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

public final class b {
    private static ConcurrentHashMap<String, a> b;
    private final h a;
    private boolean c;
    private final String d = "local_rid";
    private final String e = "down_type";
    private volatile List<WindVaneWebView> f = new ArrayList(6);

    private b() {
        HandlerThread handlerThread = new HandlerThread("mb-reward-load-thread");
        b = new ConcurrentHashMap();
        handlerThread.start();
        this.a = new h(handlerThread.getLooper());
    }

    /*
     * Enabled aggressive block sorting
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private WindVaneWebView a(boolean bl) {
        b b2 = this;
        // MONITORENTER : b2
        // MONITOREXIT : b2
        return null;
    }

    static /* synthetic */ h a(b b2) {
        return b2.a;
    }

    public static b a() {
        return m.a;
    }

    static /* synthetic */ String a(int n2) {
        return b.b(n2);
    }

    private void a(final int n2, final CampaignEx campaignEx, String string2, String string3) {
        com.mbridge.msdk.foundation.tools.k.a(n2, string2, string3, new k.a(){

            /*
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            @Override
            public final void a(String var1_1, DownloadError var2_2) {
                var3_3 = "";
                if (var2_2 == null) ** GOTO lbl6
                try {
                    if (var2_2.getException() != null) {
                        var3_3 = var2_2.getException().getMessage();
                    }
lbl6: // 4 sources:
                    var5_4 = new com.mbridge.msdk.foundation.entity.n();
                    var6_5 = n2;
                    if (var6_5 != 0) {
                        if (var6_5 != 1) {
                            if (var6_5 == 2) {
                                var5_4.a(3);
                                var5_4.e(3);
                                var5_4.r("2000043");
                                var7_6 = campaignEx.isMraid() != false ? com.mbridge.msdk.foundation.entity.n.a : com.mbridge.msdk.foundation.entity.n.b;
                                var5_4.b(var7_6);
                                var5_4.g("1");
                            }
                        } else {
                            var5_4.a(2);
                            var5_4.e(3);
                            var5_4.r("2000045");
                        }
                    } else {
                        var5_4.a(1);
                        var5_4.e(3);
                        var5_4.r("2000045");
                    }
                    b.a(var5_4, campaignEx);
                    var5_4.q(campaignEx.getId());
                    var5_4.f(var1_1);
                    var5_4.m(campaignEx.getRequestId());
                    var5_4.n(campaignEx.getCurrentLRid());
                    var5_4.o(campaignEx.getRequestIdNotice());
                    var5_4.s(var3_3);
                    com.mbridge.msdk.foundation.same.report.m.a().a(var5_4, campaignEx);
                    return;
                }
                catch (Exception var4_7) {
                    if (MBridgeConstans.DEBUG == false) return;
                    var4_7.printStackTrace();
                    return;
                }
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            @Override
            public final void a(String string2, String string3, String string4, boolean bl) {
                block8 : {
                    if (!bl) {
                        try {
                            com.mbridge.msdk.foundation.entity.n n22 = new com.mbridge.msdk.foundation.entity.n();
                            int n3 = n2;
                            if (n3 != 0) {
                                if (n3 != 1) {
                                    if (n3 == 2) {
                                        n22.e(14);
                                        n22.r("2000043");
                                        int n4 = campaignEx.isMraid() ? com.mbridge.msdk.foundation.entity.n.a : com.mbridge.msdk.foundation.entity.n.b;
                                        n22.b(n4);
                                        n22.g("1");
                                    }
                                } else {
                                    n22.a(2);
                                    n22.e(1);
                                    n22.r("2000045");
                                }
                            } else {
                                n22.a(1);
                                n22.e(1);
                                n22.r("2000045");
                            }
                            b.a(n22, campaignEx);
                            n22.q(campaignEx.getId());
                            n22.f(string2);
                            n22.m(campaignEx.getRequestId());
                            n22.n(campaignEx.getCurrentLRid());
                            n22.o(campaignEx.getRequestIdNotice());
                            com.mbridge.msdk.foundation.same.report.m.a().a(n22, campaignEx);
                            return;
                        }
                        catch (Exception exception) {
                            if (!MBridgeConstans.DEBUG) break block8;
                            exception.printStackTrace();
                        }
                    }
                }
            }
        }, campaignEx);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static /* synthetic */ void a(com.mbridge.msdk.foundation.entity.n n2, CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.videocommon.d.a a2;
            com.mbridge.msdk.videocommon.d.c c2 = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), campaignEx.getCampaignUnitId());
            if (c2 != null) {
                n2.l(c2.l());
            }
            if ((a2 = com.mbridge.msdk.videocommon.d.b.a().b()) == null) return;
            n2.k(a2.c());
            return;
        }
        catch (Exception exception) {
            aa.d("RewardCampaignsResourceManager", exception.getMessage());
        }
    }

    static /* synthetic */ void a(b b2, int n2, CampaignEx campaignEx, String string2, String string3) {
        b2.a(n2, campaignEx, string2, string3);
    }

    static /* synthetic */ void a(b b2, final Context context, final int n2, final CampaignEx campaignEx, final String string2, final String string3, final String string4) {
        Runnable runnable = new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public final void run() {
                block7 : {
                    if (campaignEx != null) {
                        if (context == null) {
                            return;
                        }
                        try {
                            com.mbridge.msdk.foundation.entity.n n22 = new com.mbridge.msdk.foundation.entity.n();
                            n22.r("2000045");
                            Context context2 = context;
                            if (context2 != null) {
                                n22.d(w.r(context2.getApplicationContext()));
                            }
                            n22.e(n2);
                            CampaignEx campaignEx2 = campaignEx;
                            if (campaignEx2 != null) {
                                n22.q(campaignEx2.getId());
                                n22.m(campaignEx.getRequestId());
                                n22.n(campaignEx.getCurrentLRid());
                                n22.o(campaignEx.getRequestIdNotice());
                            }
                            n22.i(string2);
                            n22.s(string3);
                            n22.p(string4);
                            if (ac.a().a("r_l_b_m_t_r_i", true)) {
                                n22.a(1);
                                b.a(n22, campaignEx);
                                com.mbridge.msdk.foundation.same.report.m.a().a(n22, campaignEx);
                                return;
                            }
                            q.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g())).a(n22);
                            return;
                        }
                        catch (Exception exception) {
                            if (!MBridgeConstans.DEBUG) break block7;
                            aa.d("RewardCampaignsResourceManager", exception.getLocalizedMessage());
                        }
                    }
                }
            }
        };
        com.mbridge.msdk.foundation.same.f.b.b().execute(runnable);
    }

    /*
     * Exception decompiling
     */
    static /* synthetic */ void a(b var0, Context var1, String var2, String var3, String var4, CampaignEx var5, String var6, i var7, CopyOnWriteArrayList var8) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl23.1 : ALOAD : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:885)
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

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    static /* synthetic */ void a(b var0, boolean var1_1, WindVaneWebView var2_2, String var3_3, int var4_4, CampaignEx var5_5, CopyOnWriteArrayList var6_6, String var7_7, String var8_8, com.mbridge.msdk.videocommon.d.c var9_9, String var10_10, boolean var11_11) {
        block8 : {
            block9 : {
                try {
                    var12_12 = new HashMap();
                    var12_12.put((Object)"type", (Object)"2");
                    com.mbridge.msdk.foundation.same.report.m.a().a(var5_5);
                    com.mbridge.msdk.foundation.same.report.m.a().a("2000154", var5_5, (Map<String, String>)var12_12);
                    var15_13 = new a.a();
                    var16_14 = m.a().a(false);
                    if (var16_14 == null) {
                        var16_14 = new WindVaneWebView(com.mbridge.msdk.foundation.controller.b.d().g());
                        if (var5_5 != null) {
                            var16_14.setLocalRequestId(var5_5.getCurrentLRid());
                            var16_14.setTempTypeForMetrics(2);
                        }
                    }
                    var17_15 = var16_14;
                    var15_13.a(var17_15);
                    if (var6_6 != null && var6_6.size() > 0) {
                        var23_16 = com.mbridge.msdk.videocommon.download.c.getInstance().a(var8_8);
                        if (var23_16 == null || var23_16.size() <= 0) break block8;
                        break block9;
                    }
                    var18_21 = new com.mbridge.msdk.video.signal.a.j(null, var5_5);
                    var19_22 = var5_5.getRequestId();
lbl21: // 2 sources:
                    do {
                        var20_23 = var19_22;
                        var21_24 = var18_21;
                        var21_24.a(var4_4);
                        var21_24.a(var8_8);
                        var21_24.c(var10_10);
                        var21_24.a(var9_9);
                        var21_24.d(var1_1);
                        var22_25 = new l(var10_10, false, var2_2, var3_3, var8_8, var15_13, var5_5, var11_11, var20_23);
                        var17_15.setWebViewListener((com.mbridge.msdk.mbsignalcommon.windvane.d)var22_25);
                        var17_15.setObject((Object)var21_24);
                        MintegralNetworkBridge.webviewLoadUrl((WebView)var17_15, (String)var7_7);
                        var17_15.setRid(var20_23);
                        return;
                        break;
                    } while (true);
                }
                catch (Exception var13_26) {
                    if (MBridgeConstans.DEBUG == false) return;
                    aa.d("RewardCampaignsResourceManager", var13_26.getLocalizedMessage());
                    return;
                }
            }
            for (var24_17 = 0; var24_17 < var6_6.size(); ++var24_17) {
                var25_18 = (CampaignEx)var6_6.get(var24_17);
                for (CampaignEx var27_20 : var23_16) {
                    if (!var27_20.getId().equals((Object)var25_18.getId()) || !var27_20.getRequestId().equals((Object)var25_18.getRequestId())) continue;
                    var25_18.setReady(true);
                    var6_6.set(var24_17, (Object)var25_18);
                }
            }
        }
        var18_21 = new com.mbridge.msdk.video.signal.a.j(null, var5_5, (List)var6_6);
        var19_22 = ((CampaignEx)var6_6.get(0)).getRequestId();
        ** while (true)
    }

    private static String b(int n2) {
        Class<b> class_ = b.class;
        synchronized (b.class) {
            if (n2 != 200) {
                if (n2 != 201) {
                    if (n2 != 203) {
                        if (n2 != 205) {
                            // ** MonitorExit[var1_1] (shouldn't be in output)
                            return "unknown";
                        }
                        // ** MonitorExit[var1_1] (shouldn't be in output)
                        return "tpl";
                    }
                    // ** MonitorExit[var1_1] (shouldn't be in output)
                    return "temp";
                }
                // ** MonitorExit[var1_1] (shouldn't be in output)
                return "zip/html";
            }
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return "video";
        }
    }

    static /* synthetic */ ConcurrentHashMap b() {
        return b;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void a(final Context var1_1, final CampaignEx var2_2, final String var3_3, final String var4_4, final String var5_5, final i var6_6) {
        block11 : {
            var25_7 = this;
            // MONITORENTER : var25_7
            this.a.a(var1_1);
            if (var2_2 != null) {
                var8_8 = var2_2.getCMPTEntryUrl();
                if (var2_2.isDynamicView()) {
                    if (af.b("dyview", var8_8)) {
                        var21_9 = var2_2.getMof_tplid();
                        var22_10 = new StringBuilder();
                        var22_10.append(var21_9);
                        var22_10.append("");
                        this.a(0, var2_2, var22_10.toString(), var8_8);
                    }
                    com.mbridge.msdk.videocommon.download.i.a().b(var8_8, true);
                    var18_11 = Message.obtain();
                    var18_11.what = 105;
                    var19_12 = new Bundle();
                    var19_12.putString("unit_id", var4_4);
                    var19_12.putString(MBridgeConstans.PLACEMENT_ID, var3_3);
                    var19_12.putString("request_id", var5_5);
                    var19_12.putString("url", var8_8);
                    var18_11.setData(var19_12);
                    this.a.sendMessage(var18_11);
                    if (var6_6 != null) {
                        var6_6.a(var3_3, var4_4, var5_5, var8_8);
                    }
                    // MONITOREXIT : var25_7
                    return;
                }
            }
            if (var2_2 == null || (var9_13 = TextUtils.isEmpty((CharSequence)var2_2.getCMPTEntryUrl()))) break block11;
            var10_14 = new HashMap();
            try {
                var10_14.put((Object)"local_rid", (Object)var2_2.getCurrentLRid());
                var10_14.put((Object)"down_type", (Object)"1");
                ** GOTO lbl-1000
            }
            catch (Exception v0) {
                try lbl-1000: // 2 sources:
                {
                    var13_15 = com.mbridge.msdk.videocommon.download.g.a();
                    var14_16 = var2_2.getCMPTEntryUrl();
                    var15_17 = new g.d(){

                        /*
                         * Exception decompiling
                         */
                        @Override
                        public final void a(String var1, String var2) {
                            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl161.1 : GETSTATIC : trying to set 1 previously set to 0
                            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

                        /*
                         * Exception decompiling
                         */
                        @Override
                        public final void a(String var1, boolean var2) {
                            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl135.1 : ALOAD_0 : trying to set 1 previously set to 0
                            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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
                    };
                    var13_15.a((Map)var10_14, var14_16, (g.a)var15_17);
                    return;
                }
                catch (Exception var12_18) {
                    if (!MBridgeConstans.DEBUG) break block11;
                    aa.d("RewardCampaignsResourceManager", var12_18.getLocalizedMessage());
                }
            }
        }
        // MONITOREXIT : var25_7
    }

    public final void a(final Context context, boolean bl, int n2, boolean bl2, final int n3, final String string2, final String string3, final String string4, final CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, c c2, final i i2) {
        b b2 = this;
        synchronized (b2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append("_");
            stringBuilder.append(string4);
            String string5 = stringBuilder.toString();
            ConcurrentHashMap<String, a> concurrentHashMap = b;
            a a2 = new a(bl, bl2, n2, copyOnWriteArrayList.size(), string3, string4, n3, copyOnWriteArrayList);
            concurrentHashMap.put((Object)string5, (Object)a2);
            this.a.a(string2, string3, string4, c2);
            this.a.a(context);
            this.a.a(string5, copyOnWriteArrayList);
            h h2 = this.a;
            Runnable runnable = new Runnable(){

                /*
                 * Exception decompiling
                 */
                public final void run() {
                    // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                    // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl158.1 : ALOAD : trying to set 1 previously set to 0
                    // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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
            };
            h2.post(runnable);
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public final void a(boolean var1_1, Handler var2_2, boolean var3_3, boolean var4_4, WindVaneWebView var5_5, String var6_6, int var7_7, CampaignEx var8_8, CopyOnWriteArrayList<CampaignEx> var9_9, String var10_10, String var11_11, String var12_12, String var13_13, String var14_14, com.mbridge.msdk.videocommon.d.c var15_15, j var16_16) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [8[TRYBLOCK]], but top level block is 17[CATCHBLOCK]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    /*
     * Unable to fully structure code
     * Enabled aggressive exception aggregation
     */
    public final void a(boolean var1_1, Handler var2_2, boolean var3_3, boolean var4_4, String var5_5, String var6_6, String var7_7, String var8_8, String var9_9, int var10_10, CampaignEx var11_11, CopyOnWriteArrayList<CampaignEx> var12_12, String var13_13, String var14_14, com.mbridge.msdk.videocommon.d.c var15_15, j var16_16, boolean var17_17) {
        var49_18 = this;
        synchronized (var49_18) {
            block22 : {
                block24 : {
                    block25 : {
                        this.c = var17_17;
                        var19_19 = System.currentTimeMillis();
                        var21_20 = new StringBuilder();
                        var21_20.append(var8_8);
                        var21_20.append("_");
                        var21_20.append(var9_9);
                        var25_21 = var21_20.toString();
                        this.c = var17_17;
                        if (af.i(var9_9)) {
                            if (var16_16 != null) {
                                var16_16.a(var25_21, var7_7, var8_8, var5_5, var9_9, null);
                            }
                            return;
                        }
                        try {
                            com.mbridge.msdk.reward.c.a.a((CampaignEx)var11_11, (Context)com.mbridge.msdk.foundation.controller.b.d().g(), (String)"start preload tpl", (String)var14_14, (boolean)var4_4, (String)var5_5, (String)var6_6, (long)(System.currentTimeMillis() - var19_19));
                            ** GOTO lbl-1000
                        }
                        catch (Exception v0) {
                            block23 : {
                                block26 : {
                                    var27_22 = new HashMap();
                                    var27_22.put((Object)"type", (Object)"1");
                                    com.mbridge.msdk.foundation.same.report.m.a().a("2000154", var11_11, (Map<String, String>)var27_22);
                                    var30_23 = new a.a();
                                    var31_24 = m.a().a(true);
                                    if (var31_24 == null) {
                                        var31_24 = new WindVaneWebView(com.mbridge.msdk.foundation.controller.b.d().g());
                                        if (var11_11 != null) {
                                            var31_24.setLocalRequestId(var11_11.getCurrentLRid());
                                        }
                                        var31_24.setTempTypeForMetrics(1);
                                    }
                                    var32_25 = var31_24;
                                    var30_23.a(var32_25);
                                    var33_26 = com.mbridge.msdk.video.bt.a.c.a().b();
                                    var34_27 = com.mbridge.msdk.video.bt.a.c.a().b();
                                    var30_23.a(var34_27);
                                    if (var12_12 == null || var12_12.size() <= 0) break block26;
                                    var43_28 = com.mbridge.msdk.videocommon.download.c.getInstance().a(var8_8);
                                    if (var43_28 == null || var43_28.size() <= 0) ** GOTO lbl49
                                    var44_29 = 0;
lbl40: // 2 sources:
                                    do {
                                        if (var44_29 < var12_12.size()) {
                                            var45_30 = (CampaignEx)var12_12.get(var44_29);
                                            for (CampaignEx var47_32 : var43_28) {
                                                if (!var47_32.getId().equals((Object)var45_30.getId()) || !var47_32.getRequestId().equals((Object)var45_30.getRequestId())) continue;
                                                var45_30.setReady(true);
                                                var12_12.set(var44_29, (Object)var45_30);
                                            }
                                            break block22;
                                        }
lbl49: // 3 sources:
                                        var35_33 = new com.mbridge.msdk.video.signal.a.j(null, var11_11, var12_12);
                                        break block23;
                                        break;
                                    } while (true);
                                }
                                var35_33 = new com.mbridge.msdk.video.signal.a.j(null, var11_11);
                            }
                            var36_34 = var35_33;
                            var36_34.a(var10_10);
                            var36_34.a(var14_14);
                            var36_34.c(var34_27);
                            var36_34.d(var33_26);
                            var36_34.c(true);
                            var36_34.a(var15_15);
                            var36_34.d(var1_1);
                        }
                        try {
                            var37_35 = new b(var1_1, var2_2, null, var3_3, var4_4, var10_10, var9_9, var7_7, var8_8, var5_5, var30_23, var11_11, var12_12, var15_15, var16_16, var17_17, var19_19);
                            var32_25.setWebViewListener((com.mbridge.msdk.mbsignalcommon.windvane.d)var37_35);
                            var32_25.setObject((Object)var36_34);
                            MintegralNetworkBridge.webviewLoadUrl((WebView)var32_25, (String)var13_13);
                        }
                        catch (Exception var28_41) {}
                        try {
                            var32_25.setRid(var5_5);
                            var38_36 = new MBridgeBTRootLayout(com.mbridge.msdk.foundation.controller.b.d().g());
                            var38_36.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
                            var38_36.setInstanceId(var33_26);
                        }
                        catch (Exception var28_40) {}
                        try {
                            var38_36.setUnitId(var8_8);
                            var39_37 = new MBridgeBTLayout(com.mbridge.msdk.foundation.controller.b.d().g());
                            var39_37.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
                            var39_37.setInstanceId(var34_27);
                            var39_37.setUnitId(var8_8);
                            var39_37.setWebView((WebView)var32_25);
                            var40_38 = com.mbridge.msdk.video.bt.a.c.a().b(var8_8, var5_5);
                            var40_38.put((Object)var34_27, (Object)var39_37);
                            var40_38.put((Object)var33_26, (Object)var38_36);
                            var38_36.addView((View)var39_37, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
                            break block24;
                        }
                        catch (Exception var28_39) {
                            break block25;
                        }
                        break block25;
                        {
                            catch (Exception var28_43) {
                                // empty catch block
                            }
                        }
                    }
                    if (var16_16 != null) {
                        var16_16.a(var25_21, var7_7, var8_8, var5_5, var9_9, null, new com.mbridge.msdk.foundation.entity.e(8, var28_42.getMessage()));
                    }
                    if (MBridgeConstans.DEBUG) {
                        aa.d("RewardCampaignsResourceManager", var28_42.getLocalizedMessage());
                    }
                }
                return;
            }
            ++var44_29;
            ** continue;
        }
    }

    private static final class a {
        boolean a;
        boolean b;
        int c;
        int d;
        String e;
        String f;
        int g;
        CopyOnWriteArrayList<CampaignEx> h;
        CopyOnWriteArrayList<CampaignEx> i;

        public a(boolean bl, boolean bl2, int n2, int n3, String string2, String string3, int n4, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.a = bl;
            this.b = bl2;
            this.c = n2;
            this.d = n3;
            this.e = string2;
            this.f = string3;
            this.g = n4;
            this.h = copyOnWriteArrayList;
            this.i = new CopyOnWriteArrayList(copyOnWriteArrayList);
        }
    }

    private static final class b
    extends com.mbridge.msdk.mbsignalcommon.b.a {
        private final Handler a;
        private final Runnable b;
        private final boolean c;
        private final boolean d;
        private int e;
        private String f;
        private String g;
        private String h;
        private String i;
        private a.a j;
        private CampaignEx k;
        private CopyOnWriteArrayList<CampaignEx> l;
        private com.mbridge.msdk.videocommon.d.c m;
        private final j n;
        private boolean o;
        private boolean p;
        private boolean q;
        private int r = 0;
        private boolean s;
        private long t;

        public b(boolean bl, Handler handler, Runnable runnable, boolean bl2, boolean bl3, int n2, String string2, String string3, String string4, String string5, a.a a2, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.videocommon.d.c c2, j j2, boolean bl4, long l2) {
            this.a = handler;
            this.b = runnable;
            this.c = bl2;
            this.d = bl3;
            this.e = n2;
            this.f = string2;
            this.h = string3;
            this.g = string4;
            this.i = string5;
            this.j = a2;
            this.k = campaignEx;
            this.l = copyOnWriteArrayList;
            this.m = c2;
            this.n = j2;
            this.o = bl4;
            this.s = bl;
            this.t = l2;
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public final void a(WebView webView) {
            if (webView == null) return;
            com.mbridge.msdk.video.bt.a.c c2 = com.mbridge.msdk.video.bt.a.c.a();
            String string2 = this.g;
            String string3 = this.i;
            LinkedHashMap linkedHashMap = c2.b(string2, string3);
            if (linkedHashMap == null) return;
            try {
                if (linkedHashMap.isEmpty()) {
                    return;
                }
                for (View view : linkedHashMap.values()) {
                    if (!(view instanceof MBridgeBTContainer)) continue;
                    ((MBridgeBTContainer)view).addNativeCloseButtonWhenWebViewCrash();
                }
                return;
            }
            catch (Throwable throwable) {
                try {
                    aa.d("OperateViews", throwable.getMessage());
                    return;
                }
                catch (Throwable throwable2) {
                    aa.d("RVWindVaneWebView", throwable2.getMessage());
                }
            }
        }

        /*
         * Exception decompiling
         */
        public final void a(WebView var1, int var2) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl80.1 : NEW : trying to set 1 previously set to 0
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

        public final void a(WebView webView, int n2, String string2, String string3) {
            super.a(webView, n2, string2, string3);
            com.mbridge.msdk.videocommon.download.i i2 = com.mbridge.msdk.videocommon.download.i.a();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.g);
            stringBuilder.append("_");
            stringBuilder.append(this.i);
            stringBuilder.append("_");
            stringBuilder.append(this.f);
            i2.d(stringBuilder.toString(), false);
            if (this.n != null) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(this.g);
                stringBuilder2.append("_");
                stringBuilder2.append(this.f);
                String string4 = stringBuilder2.toString();
                a.a a2 = this.j;
                if (a2 != null) {
                    a2.a(false);
                }
                com.mbridge.msdk.foundation.entity.e e2 = new com.mbridge.msdk.foundation.entity.e(8, string2);
                this.n.a(string4, this.h, this.g, this.i, this.f, this.j, e2);
            }
        }

        /*
         * Exception decompiling
         */
        public final void a(WebView var1, String var2) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl28.1 : NEW : trying to set 1 previously set to 0
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

        /*
         * Exception decompiling
         */
        public final void a(WebView var1, String var2, String var3, int var4, int var5) {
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

        /*
         * Unable to fully structure code
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        public final void a(Object var1_1, String var2_2) {
            block14 : {
                block13 : {
                    if (var1_1 == null) return;
                    if (TextUtils.isEmpty((CharSequence)var2_2) != false) return;
                    var4_3 = new JSONObject(var2_2).optString("id");
                    com.mbridge.msdk.video.bt.a.c.a().a(var1_1, var4_3);
                    var5_4 = com.mbridge.msdk.video.bt.a.c.a().c(var4_3);
                    var6_5 = com.mbridge.msdk.video.bt.a.c.a().a(var4_3);
                    var7_6 = com.mbridge.msdk.video.bt.a.c.a().b(var4_3);
                    var8_7 = new CopyOnWriteArrayList();
                    var8_7.add((Object)var6_5);
                    var10_8 = (com.mbridge.msdk.mbsignalcommon.windvane.a)var1_1;
                    if (var10_8.a instanceof WindVaneWebView == false) return;
                    var11_9 = var10_8.a;
                    var12_10 = m.a();
                    var13_11 = this.s;
                    var14_12 = this.r;
                    var15_13 = var14_12 == 0 ? 3 : 6;
                    if (var11_9 == null) break block13;
                    if (var6_5 == null || var7_6 == null) ** GOTO lbl43
                    try {
                        if (var6_5.getRewardTemplateMode() != null && !TextUtils.isEmpty((CharSequence)var5_4)) {
                            if (TextUtils.isEmpty((CharSequence)var6_5.getRewardTemplateMode().e())) {
                                var23_14 = new JSONObject();
                                try {
                                    var23_14.put("id", (Object)var4_3);
                                    var26_15 = new JSONObject();
                                    var26_15.put("result", 1);
                                    var26_15.put("error", (Object)"data is null");
                                    var23_14.put("data", (Object)var26_15);
                                    com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView)var11_9, "onSubPlayTemplateViewLoad", Base64.encodeToString((byte[])var23_14.toString().getBytes(), (int)2));
                                }
                                catch (Exception var24_16) {
                                    if (!MBridgeConstans.DEBUG) break block13;
                                    aa.d("RewardCampaignsResourceManager", var24_16.getLocalizedMessage());
                                }
                                break block13;
                            }
                            if (!TextUtils.isEmpty((CharSequence)var6_5.getRewardTemplateMode().e()) && var6_5.getRewardTemplateMode().e().contains((CharSequence)"cmpt=1")) {
                                aa.a("RewardCampaignsResourceManager", "getTeamplateUrl contains cmpt=1");
                            } else {
                                var30_17 = new Handler(Looper.getMainLooper());
                                var31_18 = new Runnable(){

                                    public final void run() {
                                        b.a(b.this, var13_11, var11_9, var6_5.getRewardTemplateMode().e(), 0, var6_5, var8_7, com.mbridge.msdk.videocommon.download.g.a().b(var6_5.getRewardTemplateMode().e()), var5_4, var7_6, var4_3, b.this.c);
                                    }
                                };
                                var30_17.postDelayed(var31_18, (long)(var15_13 * 1000));
                            }
                            break block13;
                        }
lbl43: // 3 sources:
                        var16_19 = new JSONObject();
                        try {
                            var16_19.put("id", (Object)var4_3);
                            var19_20 = new JSONObject();
                            var19_20.put("result", 2);
                            var19_20.put("error", (Object)"data is null");
                            var16_19.put("data", (Object)var19_20);
                            com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView)var11_9, "onSubPlayTemplateViewLoad", Base64.encodeToString((byte[])var16_19.toString().getBytes(), (int)2));
                        }
                        catch (Exception var17_21) {
                            if (!MBridgeConstans.DEBUG) break block13;
                            aa.d("RewardCampaignsResourceManager", var17_21.getLocalizedMessage());
                        }
                    }
                    catch (Throwable var3_22) {
                        break block14;
                    }
                }
                try {
                    this.r = 1 + this.r;
                    return;
                }
                catch (Throwable var3_23) {
                    // empty catch block
                }
            }
            aa.d("RVWindVaneWebView", var3_24.getMessage());
        }
    }

    public static interface c {
        public void a(String var1, String var2, String var3, CopyOnWriteArrayList<CampaignEx> var4);

        public void a(String var1, String var2, String var3, CopyOnWriteArrayList<CampaignEx> var4, com.mbridge.msdk.foundation.entity.e var5);
    }

    private static final class d
    implements g.b {
        private boolean a = false;
        private int b;
        private final String c;
        private final String d;
        private final String e;
        private CampaignEx f;
        private i g;
        private Handler h;
        private CopyOnWriteArrayList<CampaignEx> i;
        private final long j;

        public d(int n2, String string2, String string3, String string4, CampaignEx campaignEx, i i2, Handler handler, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.b = n2;
            this.c = string2;
            this.d = string3;
            this.e = string4;
            this.f = campaignEx;
            this.g = i2;
            this.h = handler;
            this.i = copyOnWriteArrayList;
            this.j = System.currentTimeMillis();
        }

        private void a(final int n2, final long l2, final String string2, final String string3) {
            Runnable runnable = new Runnable(){

                public final void run() {
                    if (d.this.f == null) {
                        return;
                    }
                    try {
                        int n22 = n2;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(l2);
                        stringBuilder.append("");
                        com.mbridge.msdk.foundation.entity.n n3 = new com.mbridge.msdk.foundation.entity.n("2000043", n22, stringBuilder.toString(), string2, d.this.f.getId(), d.this.d, string3, "2");
                        n3.m(d.this.f.getRequestId());
                        n3.n(d.this.f.getCurrentLRid());
                        n3.o(d.this.f.getRequestIdNotice());
                        n3.q(d.this.f.getId());
                        n3.c(d.this.f.getAdSpaceT());
                        if (d.this.f.getAdType() == 287) {
                            n3.h("3");
                        } else if (d.this.f.getAdType() == 94) {
                            n3.h("1");
                        }
                        b.a(n3, d.this.f);
                        n.a(n3, d.this.d, d.this.f);
                        return;
                    }
                    catch (Exception exception) {
                        if (MBridgeConstans.DEBUG) {
                            aa.d("RewardCampaignsResourceManager", exception.getLocalizedMessage());
                        }
                        return;
                    }
                }
            };
            com.mbridge.msdk.foundation.same.f.b.b().execute(runnable);
        }

        /*
         * Exception decompiling
         */
        @Override
        public final void a(String var1, String var2) {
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

        @Override
        public final void a(String string2, boolean bl) {
            com.mbridge.msdk.videocommon.download.i.a().b(string2, true);
            int n2 = this.b;
            if (n2 != 313) {
                if (n2 != 497) {
                    if (n2 != 859) {
                        return;
                    }
                    Message message = Message.obtain();
                    message.what = 105;
                    Bundle bundle = new Bundle();
                    bundle.putString("unit_id", this.d);
                    bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                    bundle.putString("request_id", this.e);
                    message.setData(bundle);
                    this.h.sendMessage(message);
                    i i2 = this.g;
                    if (i2 != null) {
                        i2.a(this.c, this.d, this.e, string2);
                        return;
                    }
                } else {
                    Message message = Message.obtain();
                    message.what = 101;
                    Bundle bundle = new Bundle();
                    bundle.putString("unit_id", this.d);
                    bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                    bundle.putString("request_id", this.e);
                    bundle.putString("url", string2);
                    message.setData(bundle);
                    this.h.sendMessage(message);
                    if (this.a) {
                        this.a(20, System.currentTimeMillis() - this.j, string2, "");
                        return;
                    }
                }
            } else {
                Message message = Message.obtain();
                message.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString("unit_id", this.d);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
                bundle.putString("request_id", this.e);
                bundle.putString("url", string2);
                message.setData(bundle);
                this.h.sendMessage(message);
            }
        }

        public final void a(boolean bl) {
            this.a = bl;
        }

    }

    private static final class e
    implements com.mbridge.msdk.foundation.same.c.c {
        private Handler a;
        private int b;
        private String c;
        private String d;
        private String e;
        private CampaignEx f;

        public e(Handler handler, int n2, String string2, String string3, String string4, CampaignEx campaignEx) {
            this.a = handler;
            this.b = n2;
            this.d = string2;
            this.c = string3;
            this.e = string4;
            this.f = campaignEx;
        }

        @Override
        public final void onFailedLoad(final String string2, String string3) {
            Message message = Message.obtain();
            int n2 = this.b == 0 ? 202 : 204;
            message.what = n2;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
            bundle.putString("request_id", this.e);
            message.setData(bundle);
            this.a.sendMessage(message);
            Runnable runnable = new Runnable(){

                public final void run() {
                    block3 : {
                        if (e.this.f != null) {
                            try {
                                q q2 = q.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
                                aa.a("RewardCampaignsResourceManager", "campaign is null");
                                com.mbridge.msdk.foundation.entity.n n2 = new com.mbridge.msdk.foundation.entity.n();
                                n2.r("2000044");
                                n2.d(w.r(com.mbridge.msdk.foundation.controller.b.d().g()));
                                n2.q(e.this.f.getId());
                                n2.d(e.this.f.getImageUrl());
                                n2.m(e.this.f.getRequestId());
                                n2.o(e.this.f.getRequestIdNotice());
                                n2.p(e.this.c);
                                n2.s(string2);
                                q2.a(n2);
                                return;
                            }
                            catch (Exception exception) {
                                if (!MBridgeConstans.DEBUG) break block3;
                                aa.d("RewardCampaignsResourceManager", exception.getLocalizedMessage());
                            }
                        }
                    }
                }
            };
            com.mbridge.msdk.foundation.controller.c.a();
            com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
        }

        @Override
        public final void onSuccessLoad(Bitmap bitmap, String string2) {
            com.mbridge.msdk.videocommon.download.i.a().c(string2, true);
            Message message = Message.obtain();
            int n2 = this.b == 0 ? 102 : 104;
            message.what = n2;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
            bundle.putString("request_id", this.e);
            message.setData(bundle);
            this.a.sendMessage(message);
        }

    }

    private static final class f
    implements com.mbridge.msdk.videocommon.listener.a {
        private Handler a;
        private final String b;
        private final String c;
        private final String d;

        public f(Handler handler, String string2, String string3, String string4) {
            this.a = handler;
            this.c = string2;
            this.b = string3;
            this.d = string4;
        }

        @Override
        public final void a(String string2) {
            com.mbridge.msdk.videocommon.download.i.a().a(string2, true);
            Message message = Message.obtain();
            message.what = 100;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
            bundle.putString("request_id", this.d);
            bundle.putString("url", string2);
            message.setData(bundle);
            this.a.sendMessage(message);
        }

        @Override
        public final void a(String string2, String string3) {
            com.mbridge.msdk.videocommon.download.i.a().a(string3, false);
            Message message = Message.obtain();
            message.what = 200;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.c);
            bundle.putString("request_id", this.d);
            bundle.putString("url", string3);
            bundle.putString("message", string2);
            message.setData(bundle);
            this.a.sendMessage(message);
        }
    }

    private static final class g
    implements g.d {
        private boolean a = false;
        private Context b;
        private String c;
        private String d;
        private String e;
        private CampaignEx f;
        private int g;
        private Handler h;
        private i i;
        private CopyOnWriteArrayList<CampaignEx> j;
        private long k;

        public g(Context context, String string2, String string3, String string4, CampaignEx campaignEx, int n2, Handler handler, i i2, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.b = context;
            this.d = string2;
            this.c = string3;
            this.e = string4;
            this.f = campaignEx;
            this.g = n2;
            this.h = handler;
            this.i = i2;
            this.j = copyOnWriteArrayList;
            this.k = System.currentTimeMillis();
        }

        private void a(final int n2, final long l2, final String string2, final String string3) {
            Runnable runnable = new Runnable(){

                public final void run() {
                    if (g.this.f == null) {
                        return;
                    }
                    try {
                        int n22 = n2;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(l2);
                        stringBuilder.append("");
                        com.mbridge.msdk.foundation.entity.n n3 = new com.mbridge.msdk.foundation.entity.n("2000043", n22, stringBuilder.toString(), string2, g.this.f.getId(), g.this.c, string3, "1");
                        n3.m(g.this.f.getRequestId());
                        n3.n(g.this.f.getCurrentLRid());
                        n3.o(g.this.f.getRequestIdNotice());
                        n3.q(g.this.f.getId());
                        n3.c(g.this.f.getAdSpaceT());
                        if (g.this.f.getAdType() == 287) {
                            n3.h("3");
                        } else if (g.this.f.getAdType() == 94) {
                            n3.h("1");
                        }
                        b.a(n3, g.this.f);
                        n.a(n3, g.this.c, g.this.f);
                        return;
                    }
                    catch (Exception exception) {
                        if (MBridgeConstans.DEBUG) {
                            aa.d("RewardCampaignsResourceManager", exception.getLocalizedMessage());
                        }
                        return;
                    }
                }
            };
            com.mbridge.msdk.foundation.same.f.b.b().execute(runnable);
        }

        private void a(final int n2, final String string2, final String string3) {
            Runnable runnable = new Runnable(){

                public final void run() {
                    block7 : {
                        if (g.this.f != null) {
                            if (g.this.b == null) {
                                return;
                            }
                            try {
                                com.mbridge.msdk.foundation.entity.n n22 = new com.mbridge.msdk.foundation.entity.n();
                                n22.r("2000045");
                                if (g.this.b != null) {
                                    n22.d(w.r(g.this.b.getApplicationContext()));
                                }
                                n22.e(n2);
                                if (g.this.f != null) {
                                    n22.q(g.this.f.getId());
                                    n22.m(g.this.f.getRequestId());
                                    n22.n(g.this.f.getCurrentLRid());
                                    n22.o(g.this.f.getRequestIdNotice());
                                }
                                n22.i(string2);
                                n22.s(string3);
                                n22.p(g.this.c);
                                if (ac.a().a("r_l_b_m_t_r_i", true)) {
                                    n22.a(2);
                                    b.a(n22, g.this.f);
                                    com.mbridge.msdk.foundation.same.report.m.a().a(n22, g.this.f);
                                    return;
                                }
                                q.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g())).a(n22);
                                return;
                            }
                            catch (Exception exception) {
                                if (!MBridgeConstans.DEBUG) break block7;
                                aa.d("RewardCampaignsResourceManager", exception.getLocalizedMessage());
                            }
                        }
                    }
                }
            };
            com.mbridge.msdk.foundation.same.f.b.b().execute(runnable);
        }

        /*
         * Exception decompiling
         */
        @Override
        public final void a(String var1, String var2) {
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

        @Override
        public final void a(String string2, boolean bl) {
            com.mbridge.msdk.videocommon.download.i.a().b(string2, true);
            long l2 = System.currentTimeMillis() - this.k;
            int n2 = this.g;
            if (n2 != 313) {
                if (n2 != 497) {
                    if (n2 != 859) {
                        return;
                    }
                    Message message = Message.obtain();
                    message.what = 103;
                    Bundle bundle = new Bundle();
                    bundle.putString("unit_id", this.c);
                    bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                    bundle.putString("request_id", this.e);
                    message.setData(bundle);
                    this.h.sendMessage(message);
                    i i2 = this.i;
                    if (i2 != null) {
                        i2.a(this.d, this.c, this.e, string2);
                    }
                    if (!bl) {
                        this.a(1, string2, "");
                        return;
                    }
                } else {
                    Message message = Message.obtain();
                    message.what = 101;
                    Bundle bundle = new Bundle();
                    bundle.putString("unit_id", this.c);
                    bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                    bundle.putString("request_id", this.e);
                    bundle.putString("url", string2);
                    message.setData(bundle);
                    this.h.sendMessage(message);
                    if (this.a) {
                        this.a(14, l2, string2, "");
                        return;
                    }
                }
            } else {
                Message message = Message.obtain();
                message.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString("unit_id", this.c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.d);
                bundle.putString("request_id", this.e);
                bundle.putString("url", string2);
                message.setData(bundle);
                this.h.sendMessage(message);
            }
        }

        public final void a(boolean bl) {
            this.a = bl;
        }

    }

    private static final class h
    extends Handler {
        private Context a;
        private ConcurrentHashMap<String, c> b = new ConcurrentHashMap();
        private ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> c = new ConcurrentHashMap();

        public h(Looper looper) {
            super(looper);
        }

        public final void a(Context context) {
            this.a = context;
        }

        public final void a(String string2, String string3, String string4, c c2) {
            ConcurrentHashMap<String, c> concurrentHashMap = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append("_");
            stringBuilder.append(string4);
            concurrentHashMap.put((Object)stringBuilder.toString(), (Object)c2);
        }

        public final void a(String string2, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.c.put((Object)string2, copyOnWriteArrayList);
        }

        /*
         * Exception decompiling
         */
        public final void handleMessage(Message var1) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl646 : ALOAD : trying to set 1 previously set to 0
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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
    }

    public static interface i {
        public void a(String var1, String var2, String var3, String var4);

        public void a(String var1, String var2, String var3, String var4, com.mbridge.msdk.foundation.entity.e var5);
    }

    public static interface j {
        public void a(String var1, String var2, String var3, String var4, String var5, a.a var6);

        public void a(String var1, String var2, String var3, String var4, String var5, a.a var6, com.mbridge.msdk.foundation.entity.e var7);
    }

    private static final class k
    extends com.mbridge.msdk.mbsignalcommon.b.b {
        private Handler a;
        private Runnable b;
        private final boolean c;
        private final boolean d;
        private String e;
        private final j f;
        private final WindVaneWebView g;
        private final String h;
        private final String i;
        private final String j;
        private final a.a k;
        private final CampaignEx l;
        private CopyOnWriteArrayList<CampaignEx> m;
        private long n;
        private boolean o;
        private boolean p;
        private final Runnable q;
        private final Runnable r;

        public k(Handler handler, Runnable runnable, boolean bl, final boolean bl2, final String string2, final j j2, WindVaneWebView windVaneWebView, final String string3, final String string4, final String string5, final a.a a2, final CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, final long l2) {
            Runnable runnable2;
            Runnable runnable3;
            this.a = handler;
            this.b = runnable;
            this.c = bl;
            this.d = bl2;
            this.e = string2;
            this.f = j2;
            this.g = windVaneWebView;
            this.h = string3;
            this.i = string5;
            this.j = string4;
            this.k = a2;
            this.l = campaignEx;
            this.m = copyOnWriteArrayList;
            this.n = l2;
            this.r = runnable2 = new Runnable(){

                /*
                 * Exception decompiling
                 */
                public final void run() {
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
            };
            this.q = runnable3 = new Runnable(){

                /*
                 * Exception decompiling
                 */
                public final void run() {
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
            };
            if (handler != null) {
                handler.postDelayed(runnable2, 5000L);
            }
        }

        /*
         * Exception decompiling
         */
        public final void a(WebView var1, int var2) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl110.1 : NEW : trying to set 1 previously set to 0
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

        /*
         * Exception decompiling
         */
        public final void a(WebView var1, int var2, String var3, String var4) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl78.1 : ALOAD_0 : trying to set 1 previously set to 0
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

        /*
         * Exception decompiling
         */
        public final void a(WebView var1, SslErrorHandler var2, SslError var3) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl86.1 : ALOAD_0 : trying to set 1 previously set to 0
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

        /*
         * Exception decompiling
         */
        public final void a(WebView var1, String var2) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl41.1 : ALOAD_2 : trying to set 1 previously set to 0
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    }

    private static final class l
    extends com.mbridge.msdk.mbsignalcommon.b.b {
        private String a;
        private final boolean b;
        private final WindVaneWebView c;
        private final String d;
        private final String e;
        private final a.a f;
        private final CampaignEx g;
        private boolean h;
        private String i;
        private boolean j;
        private boolean k;

        public l(String string2, boolean bl, WindVaneWebView windVaneWebView, String string3, String string4, a.a a2, CampaignEx campaignEx, boolean bl2, String string5) {
            this.b = bl;
            this.c = windVaneWebView;
            this.d = string3;
            this.e = string4;
            this.f = a2;
            this.g = campaignEx;
            this.a = string2;
            this.h = bl2;
            this.i = string5;
        }

        public final void a(WebView webView, int n2) {
            try {
                HashMap hashMap = new HashMap();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(n2);
                stringBuilder.append("");
                hashMap.put((Object)"result", (Object)stringBuilder.toString());
                hashMap.put((Object)"type", (Object)"2");
                com.mbridge.msdk.foundation.same.report.m.a().a("2000155", this.g, (Map<String, String>)hashMap);
            }
            catch (Throwable throwable) {
                aa.d("WindVaneWebView", throwable.getMessage());
            }
            if (!this.k) {
                block16 : {
                    if (this.c != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", (Object)this.a);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("result", n2);
                            jSONObject2.put("error", (Object)"");
                            jSONObject.put("data", (Object)jSONObject2);
                            com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView)this.c, "onSubPlayTemplateViewLoad", Base64.encodeToString((byte[])jSONObject.toString().getBytes(), (int)2));
                        }
                        catch (Exception exception) {
                            if (!MBridgeConstans.DEBUG) break block16;
                            aa.d("WindVaneWebView", exception.getLocalizedMessage());
                        }
                    }
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.e);
                stringBuilder.append("_");
                stringBuilder.append(this.g.getId());
                stringBuilder.append("_");
                stringBuilder.append(this.g.getRequestId());
                stringBuilder.append("_");
                stringBuilder.append(this.d);
                String string2 = stringBuilder.toString();
                if (n2 == 1) {
                    com.mbridge.msdk.videocommon.download.i i2 = com.mbridge.msdk.videocommon.download.i.a();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(this.e);
                    stringBuilder2.append("_");
                    stringBuilder2.append(this.i);
                    stringBuilder2.append("_");
                    stringBuilder2.append(this.d);
                    i2.d(stringBuilder2.toString(), true);
                    a.a a2 = this.f;
                    if (a2 != null) {
                        a2.a(true);
                    }
                    if (this.b) {
                        if (this.g.isBidCampaign()) {
                            com.mbridge.msdk.videocommon.a.a((String)string2, (a.a)this.f, (boolean)false, (boolean)this.h);
                        } else {
                            com.mbridge.msdk.videocommon.a.a((String)string2, (a.a)this.f, (boolean)false, (boolean)this.h);
                        }
                    } else if (this.g.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a((String)string2, (a.a)this.f, (boolean)false, (boolean)this.h);
                    } else {
                        com.mbridge.msdk.videocommon.a.a((String)string2, (a.a)this.f, (boolean)false, (boolean)this.h);
                    }
                } else {
                    com.mbridge.msdk.videocommon.download.i i3 = com.mbridge.msdk.videocommon.download.i.a();
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(this.e);
                    stringBuilder3.append("_");
                    stringBuilder3.append(this.i);
                    stringBuilder3.append("_");
                    stringBuilder3.append(this.d);
                    i3.d(stringBuilder3.toString(), false);
                    a.a a3 = this.f;
                    if (a3 != null) {
                        a3.a(false);
                    }
                }
                this.k = true;
            }
        }

        public final void a(WebView webView, int n2, String string2, String string3) {
            block4 : {
                com.mbridge.msdk.videocommon.download.i i2 = com.mbridge.msdk.videocommon.download.i.a();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.e);
                stringBuilder.append("_");
                stringBuilder.append(this.i);
                stringBuilder.append("_");
                stringBuilder.append(this.d);
                i2.d(stringBuilder.toString(), false);
                a.a a2 = this.f;
                if (a2 != null) {
                    a2.a(false);
                }
                if (this.c != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", (Object)this.a);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 2);
                        jSONObject2.put("error", (Object)string2);
                        jSONObject.put("data", (Object)jSONObject2);
                        com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView)this.c, "onSubPlayTemplateViewLoad", Base64.encodeToString((byte[])jSONObject.toString().getBytes(), (int)2));
                        return;
                    }
                    catch (Exception exception) {
                        if (!MBridgeConstans.DEBUG) break block4;
                        aa.d("WindVaneWebView", exception.getLocalizedMessage());
                    }
                }
            }
        }

        public final void a(WebView webView, String string2) {
            if (!this.j) {
                if (!string2.contains((CharSequence)"wfr=1")) {
                    block12 : {
                        if (this.c != null) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("id", (Object)this.a);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("result", 1);
                                jSONObject2.put("error", (Object)"");
                                jSONObject.put("data", (Object)jSONObject2);
                                com.mbridge.msdk.mbsignalcommon.windvane.g.a().a((WebView)this.c, "componentReact", Base64.encodeToString((byte[])jSONObject.toString().getBytes(), (int)2));
                            }
                            catch (Exception exception) {
                                if (!MBridgeConstans.DEBUG) break block12;
                                aa.d("WindVaneWebView", exception.getLocalizedMessage());
                            }
                        }
                    }
                    com.mbridge.msdk.videocommon.download.i i2 = com.mbridge.msdk.videocommon.download.i.a();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.e);
                    stringBuilder.append("_");
                    stringBuilder.append(this.i);
                    stringBuilder.append("_");
                    stringBuilder.append(this.d);
                    i2.d(stringBuilder.toString(), true);
                    a.a a2 = this.f;
                    if (a2 != null) {
                        a2.a(true);
                    }
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(this.e);
                    stringBuilder2.append("_");
                    stringBuilder2.append(this.g.getId());
                    stringBuilder2.append("_");
                    stringBuilder2.append(this.g.getRequestId());
                    stringBuilder2.append("_");
                    stringBuilder2.append(this.d);
                    String string3 = stringBuilder2.toString();
                    if (this.b) {
                        if (this.g.isBidCampaign()) {
                            com.mbridge.msdk.videocommon.a.a((int)287, (String)this.g.getRequestIdNotice(), (a.a)this.f);
                        } else {
                            com.mbridge.msdk.videocommon.a.a((String)string3, (a.a)this.f, (boolean)false, (boolean)this.h);
                        }
                    } else if (this.g.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a((int)94, (String)this.g.getRequestIdNotice(), (a.a)this.f);
                    } else {
                        com.mbridge.msdk.videocommon.a.a((String)string3, (a.a)this.f, (boolean)false, (boolean)this.h);
                    }
                }
                com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(webView);
                this.j = true;
            }
        }
    }

    private static final class m {
        private static final b a = new b();
    }

}

