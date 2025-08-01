/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  android.webkit.WebView
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.CampaignEx$c
 *  com.mbridge.msdk.foundation.entity.CampaignEx$c$a
 *  com.mbridge.msdk.foundation.entity.c
 *  com.mbridge.msdk.foundation.entity.e
 *  com.mbridge.msdk.foundation.entity.g
 *  com.mbridge.msdk.foundation.same.a.d
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.mbsignalcommon.b.a
 *  com.mbridge.msdk.mbsignalcommon.b.b
 *  com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView
 *  com.mbridge.msdk.reward.c.a
 *  com.mbridge.msdk.reward.player.MBRewardVideoActivity
 *  com.mbridge.msdk.video.bt.a.c
 *  com.mbridge.msdk.video.bt.module.b.h
 *  com.mbridge.msdk.video.signal.a.j
 *  com.mbridge.msdk.videocommon.a
 *  com.mbridge.msdk.videocommon.a$a
 *  com.mbridge.msdk.videocommon.a.a
 *  com.mbridge.msdk.videocommon.d.c
 *  com.mbridge.msdk.videocommon.download.c
 *  com.mbridge.msdk.videocommon.download.g
 *  com.mbridge.msdk.videocommon.download.i
 *  com.mbridge.msdk.videocommon.download.n
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.internal.partials.MintegralNetworkBridge
 *  com.safedk.android.utils.Logger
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
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.CopyOnWriteArrayList
 */
package com.mbridge.msdk.reward.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.reward.adapter.RewardUnitCacheManager;
import com.mbridge.msdk.reward.adapter.b;
import com.mbridge.msdk.reward.player.MBRewardVideoActivity;
import com.mbridge.msdk.videocommon.a;
import com.mbridge.msdk.videocommon.download.g;
import com.mbridge.msdk.videocommon.download.i;
import com.mbridge.msdk.videocommon.download.n;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public final class c {
    private String A = "";
    private int B;
    private int C;
    private int D;
    private CampaignUnit E;
    private CopyOnWriteArrayList<CampaignEx> F;
    private boolean G = false;
    private long H = 0L;
    private String I;
    private d J;
    private boolean K = false;
    private boolean L = false;
    private Handler M = new Handler(Looper.getMainLooper()){

        /*
         * Exception decompiling
         */
        public final void handleMessage(Message var1) {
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
    };
    private boolean N = false;
    private long O = 0L;
    private String P = "";
    private List<CampaignEx> Q;
    private List<CampaignEx> R;
    public String a = "";
    public String b = "";
    public String c = "";
    public Object d = new Object();
    boolean e = false;
    volatile boolean f = false;
    volatile boolean g = false;
    volatile boolean h = false;
    volatile boolean i = false;
    volatile boolean j = false;
    public volatile boolean k = false;
    private Context l;
    private String m;
    private String n;
    private int o;
    private int p;
    private int q;
    private boolean r;
    private String s;
    private com.mbridge.msdk.video.bt.module.b.h t;
    private volatile com.mbridge.msdk.reward.adapter.a u;
    private com.mbridge.msdk.videocommon.d.c v;
    private CopyOnWriteArrayList<CampaignEx> w = new CopyOnWriteArrayList();
    private int x = 2;
    private boolean y;
    private boolean z;

    public c(Context context, String string2, String string3) {
        try {
            this.l = context.getApplicationContext();
            this.m = string3;
            this.n = string2;
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Exception decompiling
     */
    private CopyOnWriteArrayList<CampaignEx> a(CampaignUnit var1) {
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

    private void a(int n2, String string2, int n3) {
        if (this.M != null) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                this.M.sendEmptyMessage(4);
                return;
            }
            Message message = Message.obtain();
            message.what = 4;
            message.obj = string2;
            message.arg1 = n2;
            message.arg2 = n3;
            if (string2.contains((CharSequence)"exception")) {
                this.M.sendMessageAtFrontOfQueue(message);
                return;
            }
            this.M.sendMessage(message);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(final CampaignEx campaignEx) {
        Object object;
        final boolean bl = true ^ TextUtils.isEmpty((CharSequence)campaignEx.getCMPTEntryUrl());
        final int n2 = campaignEx.getNscpt();
        this.f = false;
        this.g = false;
        Object object2 = object = this.d;
        synchronized (object2) {
            if (this.h) {
                this.h = false;
            }
        }
        this.j = false;
        this.i = false;
        if (this.z && campaignEx != null) {
            com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).a(campaignEx.getBidToken(), campaignEx.getCampaignUnitId(), campaignEx.getEncryptPrice());
        }
        com.mbridge.msdk.reward.adapter.b b2 = b.m.a();
        Context context = this.l;
        boolean bl2 = this.z;
        int n3 = this.y ? 287 : 94;
        b2.a(context, bl, n2, bl2, n3, this.n, this.m, campaignEx.getRequestId(), this.F, new b.c(){

            /*
             * Exception decompiling
             */
            @Override
            public final void a(String var1, String var2, String var3, CopyOnWriteArrayList<CampaignEx> var4) {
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
             * Exception decompiling
             */
            @Override
            public final void a(String var1, String var2, String var3, CopyOnWriteArrayList<CampaignEx> var4, com.mbridge.msdk.foundation.entity.e var5) {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl63.1 : ALOAD_0 : trying to set 1 previously set to 0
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

        }, new b.i(){

            @Override
            public final void a(String string2, String string3, String string4, String string5) {
            }

            @Override
            public final void a(String string2, final String string3, final String string4, String string5, final com.mbridge.msdk.foundation.entity.e e2) {
                if (!bl && c.this.u != null && c.this.M != null) {
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains((Object)1)) {
                        aa.b("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                        return;
                    }
                    if (c.this.a(campaignEx, false, e2, 2)) {
                        return;
                    }
                    c.this.M.post(new Runnable(){

                        public final void run() {
                            c.a(c.this, string3, c.this.Q, c.this.z);
                            if (c.this.M != null) {
                                c.this.M.removeMessages(5);
                            }
                            if (!c.this.j && c.this.u != null) {
                                c.this.j = true;
                                if (c.this.Q != null && c.this.Q.size() > 0) {
                                    e2.b("errorCode: 3202 errorMessage: temp resource download failed");
                                    com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)c.this.Q.get(0)), (Context)c.this.l, (com.mbridge.msdk.foundation.entity.e)e2, (String)c.this.m, (boolean)c.this.z, (String)string4, (String)campaignEx.getRequestIdNotice());
                                }
                                c.this.u.a((List<CampaignEx>)c.this.Q, e2.d());
                            }
                        }
                    });
                    return;
                }
                if (n2 == 1) {
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                        if (campaignEx.getRsIgnoreCheckRule().contains((Object)3)) {
                            aa.b("RewardMVVideoAdapter", "tpl download fail but hit ignoreCheckRule");
                            return;
                        }
                        if (campaignEx.getCMPTEntryUrl().equals((Object)campaignEx.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains((Object)2)) {
                            aa.b("RewardMVVideoAdapter", "endcard download fail but hit ignoreCheckRule at 3203");
                            return;
                        }
                    }
                    if (c.this.a(campaignEx, false, e2, 2)) {
                        return;
                    }
                    if (c.this.u != null && c.this.M != null) {
                        c.this.M.post(new Runnable(){

                            public final void run() {
                                c.a(c.this, string3, c.this.Q, c.this.z);
                                if (c.this.M != null) {
                                    c.this.M.removeMessages(5);
                                }
                                if (!c.this.j && c.this.u != null) {
                                    c.this.j = true;
                                    if (c.this.Q != null && c.this.Q.size() > 0) {
                                        e2.b("errorCode: 3203 errorMessage: tpl temp resource download failed");
                                        com.mbridge.msdk.reward.c.a.a((CampaignEx)((CampaignEx)c.this.Q.get(0)), (Context)c.this.l, (com.mbridge.msdk.foundation.entity.e)e2, (String)c.this.m, (boolean)c.this.z, (String)string4, (String)campaignEx.getRequestIdNotice());
                                    }
                                    c.this.u.a((List<CampaignEx>)c.this.Q, e2.d());
                                }
                            }
                        });
                    }
                }
            }

        });
        if (bl) {
            b.m.a().a(this.l, campaignEx, this.n, this.m, campaignEx.getRequestId(), new b.i(){

                /*
                 * Exception decompiling
                 */
                @Override
                public final void a(String var1, String var2, String var3, String var4) {
                    // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                    // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl42.1 : ALOAD_0 : trying to set 1 previously set to 0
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
                public final void a(String var1, String var2, String var3, String var4, com.mbridge.msdk.foundation.entity.e var5) {
                    // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                    // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl134.1 : ALOAD_0 : trying to set 1 previously set to 0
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

            });
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(CampaignUnit campaignUnit, String string2) {
        block8 : {
            if (campaignUnit == null) {
                return;
            }
            ArrayList<CampaignEx> arrayList = campaignUnit.getAds();
            if (arrayList != null) {
                if (arrayList.size() == 0) {
                    return;
                }
                try {
                    CampaignEx campaignEx;
                    int n2;
                    int n3;
                    HashMap hashMap = new HashMap();
                    if (!TextUtils.isEmpty((CharSequence)string2)) {
                        hashMap.put((Object)"reason", (Object)string2);
                    }
                    if ((campaignEx = (CampaignEx)arrayList.get(0)) != null && campaignEx.getRewardTemplateMode() != null && (n2 = !TextUtils.isEmpty((CharSequence)campaignEx.getMof_template_url()) ? af.l(campaignEx.getMof_template_url()) : af.l(campaignEx.getRewardTemplateMode().e())) != 0) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(n2);
                        stringBuilder.append("");
                        hashMap.put((Object)"dyview", (Object)stringBuilder.toString());
                    }
                    if ((n3 = arrayList.size()) > 1) {
                        m.a().b("m_campaign_filtered", this.c, (Map<String, String>)hashMap);
                        return;
                    }
                    m.a().a("m_campaign_filtered", this.c, (Map<String, String>)hashMap);
                    return;
                }
                catch (Exception exception) {
                    if (!MBridgeConstans.DEBUG) break block8;
                    exception.printStackTrace();
                }
            }
        }
    }

    private void a(final CampaignUnit campaignUnit, List<CampaignEx> list) {
        Runnable runnable = new Runnable(){

            public final void run() {
                k.a(h.a(c.this.l)).b();
                CampaignUnit campaignUnit2 = campaignUnit;
                if (campaignUnit2 != null && campaignUnit2.getAds() != null && campaignUnit.getAds().size() > 0) {
                    c.a(c.this, campaignUnit.getAds());
                }
            }
        };
        com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
    }

    static /* synthetic */ void a(c c2, CampaignUnit campaignUnit) {
        c2.E = campaignUnit;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = c2.a(campaignUnit);
        new com.mbridge.msdk.reward.a.a(c2.m, c2.y).a((List<CampaignEx>)copyOnWriteArrayList, c2.I, c2);
        c2.a(copyOnWriteArrayList, true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static /* synthetic */ void a(c c2, WindVaneWebView windVaneWebView, String string2, CampaignEx campaignEx, List list, String string3, String string4, com.mbridge.msdk.videocommon.d.c c3, String string5) {
        try {
            a.a a2 = new a.a();
            WindVaneWebView windVaneWebView2 = new WindVaneWebView(com.mbridge.msdk.foundation.controller.b.d().g());
            a2.a(windVaneWebView2);
            com.mbridge.msdk.video.signal.a.j j2 = list != null && list.size() > 0 ? new com.mbridge.msdk.video.signal.a.j(null, campaignEx, list) : new com.mbridge.msdk.video.signal.a.j(null, campaignEx);
            com.mbridge.msdk.video.signal.a.j j3 = j2;
            j3.a(c2.x);
            j3.a(string4);
            j3.a(c3);
            j3.d(c2.G);
            c c4 = c2.new c(windVaneWebView, string4, campaignEx, (List<CampaignEx>)list, string3, string4, c3, c2.x, c2);
            f f2 = new f(windVaneWebView, string2, string4, a2, campaignEx, c2, c4, c2.M);
            windVaneWebView2.setWebViewListener((com.mbridge.msdk.mbsignalcommon.windvane.d)((Object)f2));
            windVaneWebView2.setObject((Object)j3);
            MintegralNetworkBridge.webviewLoadUrl((WebView)windVaneWebView2, (String)string3);
            c2.M.postDelayed((Runnable)c4, 5000L);
            return;
        }
        catch (Throwable throwable) {
            aa.a("RewardMVVideoAdapter", throwable.getMessage());
            return;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                exception.printStackTrace();
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static /* synthetic */ void a(c c2, String string2, CampaignEx campaignEx, String string3, String string4, com.mbridge.msdk.videocommon.d.c c3) {
        try {
            a.a a2 = new a.a();
            WindVaneWebView windVaneWebView = new WindVaneWebView(com.mbridge.msdk.foundation.controller.b.d().g());
            a2.a(windVaneWebView);
            String string5 = com.mbridge.msdk.video.bt.a.c.a().b();
            a2.a(string5);
            CampaignUnit campaignUnit = c2.E;
            com.mbridge.msdk.video.signal.a.j j2 = campaignUnit != null && campaignUnit.getAds() != null && c2.E.getAds().size() > 0 ? new com.mbridge.msdk.video.signal.a.j(null, campaignEx, c2.E.getAds()) : new com.mbridge.msdk.video.signal.a.j(null, campaignEx);
            com.mbridge.msdk.video.signal.a.j j3 = j2;
            j3.a(c2.x);
            j3.a(string4);
            j3.c(string5);
            j3.a(c3);
            j3.d(c2.G);
            b b2 = c2.new b(string4, campaignEx, string3, string4, c3, c2.x, c2);
            a a3 = new a(string2, string4, a2, campaignEx, c2, b2, c2.M);
            windVaneWebView.setWebViewListener((com.mbridge.msdk.mbsignalcommon.windvane.d)((Object)a3));
            windVaneWebView.setObject((Object)j3);
            MintegralNetworkBridge.webviewLoadUrl((WebView)windVaneWebView, (String)string3);
            c2.M.postDelayed((Runnable)b2, 5000L);
            return;
        }
        catch (Throwable throwable) {
            aa.a("RewardMVVideoAdapter", throwable.getMessage());
            return;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                exception.printStackTrace();
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static /* synthetic */ void a(c c2, String string2, String string3) {
        Iterator iterator;
        block13 : {
            try {
                if (c2.w == null || TextUtils.isEmpty((CharSequence)string3)) {
                    if (c2.u == null) return;
                    Handler handler = c2.M;
                    if (handler != null) {
                        handler.removeMessages(5);
                    }
                    c2.a(string2, 1);
                    c2.u.a((List<CampaignEx>)c2.w, string2);
                    return;
                }
                iterator = c2.w.iterator();
                break block13;
            }
            catch (Throwable throwable) {
                aa.b("RewardMVVideoAdapter", throwable.getMessage(), throwable);
                try {
                    if (c2.u == null) return;
                    Handler handler = c2.M;
                    if (handler != null) {
                        handler.removeMessages(5);
                    }
                    c2.a(string2, 1);
                    return;
                }
                catch (Throwable throwable2) {
                    aa.b("RewardMVVideoAdapter", throwable2.getMessage(), throwable2);
                }
            }
            return;
        }
        while (iterator.hasNext()) {
            String string4;
            CampaignEx campaignEx = (CampaignEx)iterator.next();
            if (campaignEx == null) continue;
            String string5 = campaignEx.getVideoUrlEncode();
            if (!TextUtils.isEmpty((CharSequence)string5) && string3.equals((Object)string5)) {
                c2.w.remove((Object)campaignEx);
                c2.b(campaignEx);
                break;
            }
            String string6 = campaignEx.getendcard_url();
            if (!TextUtils.isEmpty((CharSequence)string6) && string3.equals((Object)string6)) {
                c2.w.remove((Object)campaignEx);
                c2.b(campaignEx);
                break;
            }
            CampaignEx.c c3 = campaignEx.getRewardTemplateMode();
            if (c3 == null) continue;
            List list = c3.f();
            if (list != null) {
                for (CampaignEx.c.a a2 : list) {
                    if (a2 == null || a2.b == null || !a2.b.contains((Object)string3)) continue;
                    c2.w.remove((Object)campaignEx);
                    c2.b(campaignEx);
                    break;
                }
            }
            if (TextUtils.isEmpty((CharSequence)(string4 = c3.e())) || !string3.equals((Object)string4)) continue;
            c2.w.remove((Object)campaignEx);
            c2.b(campaignEx);
            break;
        }
        if (c2.u == null) return;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = c2.w;
        if (copyOnWriteArrayList == null) return;
        if (copyOnWriteArrayList.size() != 0) return;
        Handler handler = c2.M;
        if (handler != null) {
            handler.removeMessages(5);
        }
        c2.a(string2, 1);
        c2.u.a((List<CampaignEx>)c2.w, string2);
    }

    static /* synthetic */ void a(c c2, String string2, List list, List list2, boolean bl) {
        com.mbridge.msdk.foundation.db.f.a(h.a(com.mbridge.msdk.foundation.controller.b.d().g())).a(string2, (List<CampaignEx>)list, (List<CampaignEx>)list2, bl);
        if (list2 != null && list2.size() > 0) {
            for (CampaignEx campaignEx : list2) {
                if (campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty((CharSequence)campaignEx.getRewardTemplateMode().e())) continue;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append("_");
                stringBuilder.append(campaignEx.getId());
                stringBuilder.append("_");
                stringBuilder.append(campaignEx.getRequestId());
                stringBuilder.append("_");
                stringBuilder.append(campaignEx.getRewardTemplateMode().e());
                com.mbridge.msdk.videocommon.a.b((String)stringBuilder.toString());
                com.mbridge.msdk.videocommon.a.b((int)campaignEx.getAdType(), (CampaignEx)campaignEx);
            }
        }
        if (bl) {
            c2.a(string2, (List<CampaignEx>)list, (List<CampaignEx>)list2);
        }
        if (list != null && list.size() > 0) {
            try {
                CampaignEx campaignEx = (CampaignEx)list.get(0);
                new com.mbridge.msdk.reward.a.a(string2, c2.y).a(campaignEx.getLocalRequestId(), campaignEx.getRequestId(), 1, campaignEx.getEcppv());
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    static /* synthetic */ void a(c c2, String string2, List list, boolean bl) {
        if (!TextUtils.isEmpty((CharSequence)string2) && list != null && list.size() > 0) {
            com.mbridge.msdk.foundation.db.f.a(h.a(com.mbridge.msdk.foundation.controller.b.d().g())).a(string2, (List<CampaignEx>)list, bl);
        }
    }

    static /* synthetic */ void a(c c2, List list) {
        if (c2.l != null && list != null) {
            if (list.size() == 0) {
                return;
            }
            k k2 = k.a(h.a(c2.l));
            for (int i2 = 0; i2 < list.size(); ++i2) {
                CampaignEx campaignEx = (CampaignEx)list.get(i2);
                if (campaignEx == null || k2 == null || k2.a(campaignEx.getId())) continue;
                com.mbridge.msdk.foundation.entity.g g2 = new com.mbridge.msdk.foundation.entity.g();
                g2.a(campaignEx.getId());
                g2.a(campaignEx.getFca());
                g2.b(campaignEx.getFcb());
                g2.d(0);
                g2.c(0);
                g2.a(System.currentTimeMillis());
                k2.a(g2);
            }
        }
    }

    private void a(String string2, int n2) {
        if (this.M != null) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                this.M.sendEmptyMessage(4);
                return;
            }
            Message message = Message.obtain();
            message.what = 4;
            message.obj = string2;
            message.arg2 = n2;
            if (string2.contains((CharSequence)"exception")) {
                this.M.sendMessageAtFrontOfQueue(message);
                return;
            }
            this.M.sendMessage(message);
        }
    }

    private void a(String string2, String string3, List<CampaignEx> list) {
        if (com.mbridge.msdk.videocommon.a.a.a() != null) {
            com.mbridge.msdk.videocommon.a.a.a().a(string2, string3, list);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(String string2, List<CampaignEx> list, List<CampaignEx> list2) {
        String string3;
        String string4;
        String string5;
        int n2;
        block11 : {
            block10 : {
                string4 = "";
                if (list != null) {
                    try {
                        CampaignEx campaignEx;
                        if (list.size() <= 0 || (campaignEx = (CampaignEx)list.get(0)) == null) break block10;
                        String string6 = campaignEx.getRequestId();
                        n2 = campaignEx.getVcn();
                        string5 = campaignEx.getBidToken();
                        String string7 = campaignEx.getLocalRequestId();
                        string3 = string6;
                        string4 = string7;
                        break block11;
                    }
                    catch (Exception exception) {
                        if (MBridgeConstans.DEBUG) {
                            exception.printStackTrace();
                        }
                        return;
                    }
                }
            }
            n2 = 1;
            string5 = string3 = string4;
        }
        if (com.mbridge.msdk.videocommon.a.a.a() != null) {
            com.mbridge.msdk.videocommon.a.a.a().b(string2, string4);
            com.mbridge.msdk.videocommon.a.a.a().b(string2);
        }
        if (com.mbridge.msdk.videocommon.a.a.a() != null) {
            com.mbridge.msdk.videocommon.a.a.a().b(string2, n2);
        }
        if (list != null && list.size() > 0) {
            com.mbridge.msdk.reward.b.a.a(string3, string5);
            for (CampaignEx campaignEx : list) {
                if (campaignEx == null) continue;
                com.mbridge.msdk.foundation.same.a.d.a((String)campaignEx.getCampaignUnitId(), (String)campaignEx.getRequestId(), (String)campaignEx.getId(), (long)campaignEx.getPlct(), (long)campaignEx.getPlctb(), (long)campaignEx.getTimestamp());
            }
        }
        if (list2 != null && list2.size() > 0) {
            for (CampaignEx campaignEx : list2) {
                if (campaignEx == null) continue;
                com.mbridge.msdk.foundation.same.a.d.b((String)campaignEx.getCampaignUnitId(), (String)campaignEx.getRequestId());
            }
        }
        com.mbridge.msdk.foundation.same.a.d.b((String)string2);
        com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).a();
    }

    /*
     * Exception decompiling
     */
    private void a(String var1, boolean var2, Map<String, String> var3) {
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

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void b(CampaignEx campaignEx) {
        com.mbridge.msdk.videocommon.a.a a2 = com.mbridge.msdk.videocommon.a.a.a();
        if (a2 == null) return;
        try {
            a2.a(campaignEx);
            return;
        }
        catch (Throwable throwable) {
            aa.b("RewardMVVideoAdapter", throwable.getMessage(), throwable);
        }
    }

    private void b(String string2) {
        if (ak.b(string2)) {
            com.mbridge.msdk.reward.b.a.f = string2;
        }
    }

    private void b(String string2, boolean bl, Map<String, String> map) {
        e e2 = new e(string2, map);
        com.mbridge.msdk.foundation.same.f.b.g().execute((Runnable)e2);
        if (this.M != null) {
            d d2;
            this.J = d2 = new d(string2, map);
            this.M.postDelayed((Runnable)d2, 90000L);
            return;
        }
        this.a(string2, bl, map);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void b(List<CampaignEx> var1_1) {
        if (var1_1 == null) ** GOTO lbl5
        try {
            if (var1_1.size() > 0) {
                this.o += var1_1.size();
            }
lbl5: // 4 sources:
            if ((var3_2 = this.v) == null || this.o > var3_2.v()) {
                this.o = 0;
            }
            if (ak.b(this.m) == false) return;
            com.mbridge.msdk.reward.b.a.a(this.m, this.o);
            return;
        }
        catch (Exception var2_3) {
            var2_3.printStackTrace();
        }
    }

    private boolean c(CampaignEx campaignEx) {
        block4 : {
            if (campaignEx != null) {
                try {
                    int n2 = campaignEx.getPlayable_ads_without_video();
                    if (n2 == 2) {
                        return true;
                    }
                }
                catch (Throwable throwable) {
                    if (!MBridgeConstans.DEBUG) break block4;
                    throwable.printStackTrace();
                }
            }
        }
        return false;
    }

    static /* synthetic */ List e(c c2) {
        return c2.R;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void e() {
        block5 : {
            block4 : {
                var1_1 = com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).b(this.m, this.b);
                if (var1_1 == null) return;
                var2_2 = var1_1.size();
                var3_3 = com.mbridge.msdk.foundation.same.a.d.c((String)this.m);
                if (var2_2 == 0) {
                    return;
                }
                var4_4 = "";
                if (var2_2 != 1) ** GOTO lbl14
                try {
                    if (var1_1.get(0) == null) break block4;
                    var4_4 = ((com.mbridge.msdk.foundation.entity.c)var1_1.get(0)).c();
                    var6_5 = ((com.mbridge.msdk.foundation.entity.c)var1_1.get(0)).b();
                    break block5;
lbl14: // 1 sources:
                    if (TextUtils.isEmpty((CharSequence)var3_3)) break block4;
                    for (com.mbridge.msdk.foundation.entity.c var9_7 : var1_1) {
                        if (var9_7 == null || !var3_3.equals((Object)var9_7.a())) continue;
                        var4_4 = var9_7.c();
                        var6_5 = var9_7.b();
                        break block5;
                    }
                    break block4;
                }
                catch (Exception var5_8) {
                    aa.a("RewardMVVideoAdapter", var5_8.getMessage());
                }
                return;
            }
            var6_5 = var4_4;
        }
        if (TextUtils.isEmpty((CharSequence)var4_4) != false) return;
        if (var4_4.equals((Object)this.b) == false) return;
        com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).a(var3_3, this.m);
        com.mbridge.msdk.foundation.same.a.d.a((String)this.m, (String)this.b, (String)var6_5);
        com.mbridge.msdk.foundation.same.a.d.b((String)this.m);
    }

    private void f() {
        Handler handler = this.M;
        if (handler != null) {
            handler.sendEmptyMessage(3);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g() {
        block4 : {
            if (com.mbridge.msdk.videocommon.a.a.a() != null) {
                try {
                    com.mbridge.msdk.c.c c2 = com.mbridge.msdk.c.d.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
                    if (c2 == null) {
                        c2 = com.mbridge.msdk.c.d.a().b();
                    }
                    long l2 = 1000L * c2.Q();
                    com.mbridge.msdk.videocommon.a.a.a().a(l2, this.m);
                    return;
                }
                catch (Exception exception) {
                    if (!MBridgeConstans.DEBUG) break block4;
                    exception.printStackTrace();
                }
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int h() {
        try {
            int n2 = ak.b(this.m) ? com.mbridge.msdk.reward.b.a.a(this.m) : 0;
            com.mbridge.msdk.videocommon.d.c c2 = this.v;
            if (c2 == null) return 0;
            {
                int n3 = c2.v();
                if (n2 <= n3) return n2;
                return 0;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return 0;
    }

    private void i() {
        try {
            if (ak.b(this.m)) {
                com.mbridge.msdk.reward.b.a.a(this.m, 0);
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private String j() {
        try {
            if (ak.b(com.mbridge.msdk.reward.b.a.f)) {
                String string2 = com.mbridge.msdk.reward.b.a.f;
                return string2;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return "";
    }

    static /* synthetic */ CopyOnWriteArrayList j(c c2) {
        return c2.w;
    }

    private void k() {
        block3 : {
            try {
                if (com.mbridge.msdk.foundation.same.a.d.a != null && com.mbridge.msdk.foundation.same.a.d.a.size() > 0) {
                    com.mbridge.msdk.foundation.same.a.d.a.clear();
                    return;
                }
            }
            catch (Exception exception) {
                if (!MBridgeConstans.DEBUG) break block3;
                exception.printStackTrace();
            }
        }
    }

    private void l() {
        try {
            j.a(h.a(this.l)).a(this.m);
            return;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                exception.printStackTrace();
            }
            return;
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.mintegral.msdk");
        context.startActivity(intent);
    }

    public final String a() {
        return this.m;
    }

    public final String a(boolean bl) {
        if (bl) {
            CampaignEx campaignEx;
            CopyOnWriteArrayList copyOnWriteArrayList;
            if (TextUtils.isEmpty((CharSequence)this.b) && (copyOnWriteArrayList = com.mbridge.msdk.videocommon.download.c.getInstance().a(this.m)) != null && copyOnWriteArrayList.size() > 0 && (campaignEx = (CampaignEx)copyOnWriteArrayList.get(0)) != null) {
                this.b = campaignEx.getRequestId();
            }
            return this.b;
        }
        return this.a;
    }

    public final void a(int n2) {
        this.x = n2;
    }

    public final void a(int n2, int n3, int n4) {
        this.B = n2;
        this.C = n3;
        this.D = n4;
    }

    public final void a(int n2, int n3, boolean bl) {
        this.a(n2, n3, bl, "", this.G, (Map<String, String>)new HashMap());
    }

    /*
     * Exception decompiling
     */
    public final void a(int var1, int var2, boolean var3, String var4, boolean var5, Map<String, String> var6) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl92 : ILOAD : trying to set 1 previously set to 0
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

    public final void a(com.mbridge.msdk.reward.adapter.a a2) {
        this.u = a2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(com.mbridge.msdk.video.bt.module.b.h h2, String string2, String string3, int n2, String string4) {
        try {
            this.t = h2;
            if (this.l != null && !ak.a(this.m)) {
                boolean bl;
                Intent intent = new Intent(this.l, MBRewardVideoActivity.class);
                intent.addFlags(268435456);
                intent.putExtra(MBRewardVideoActivity.INTENT_UNITID, this.m);
                intent.putExtra(MBridgeConstans.PLACEMENT_ID, this.n);
                intent.putExtra(MBRewardVideoActivity.INTENT_REWARD, string2);
                intent.putExtra(MBRewardVideoActivity.INTENT_MUTE, n2);
                intent.putExtra(MBRewardVideoActivity.INTENT_ISIV, this.y);
                intent.putExtra(MBRewardVideoActivity.INTENT_ISBID, this.z);
                intent.putExtra(MBRewardVideoActivity.INTENT_EXTRADATA, string4);
                CopyOnWriteArrayList copyOnWriteArrayList = com.mbridge.msdk.videocommon.download.c.getInstance().a(this.m);
                if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                    CampaignEx campaignEx = (CampaignEx)copyOnWriteArrayList.get(0);
                    if (campaignEx != null) {
                        this.b = campaignEx.getRequestId();
                        com.mbridge.msdk.reward.b.a.g = campaignEx.getCurrentLRid();
                    }
                    bl = false;
                    if (campaignEx != null) {
                        boolean bl2 = TextUtils.isEmpty((CharSequence)campaignEx.getCMPTEntryUrl());
                        bl = false;
                        if (!bl2) {
                            bl = true;
                        }
                    }
                    this.e();
                } else {
                    com.mbridge.msdk.video.bt.module.b.h h3 = this.t;
                    bl = false;
                    if (h3 != null) {
                        h3.a("load failed");
                        return;
                    }
                }
                intent.putExtra(MBRewardVideoActivity.INTENT_ISBIG_OFFER, bl);
                if (this.y) {
                    intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_MODETYPE, this.B);
                    intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_VALUETYPE, this.C);
                    intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_VALUE, this.D);
                }
                if (!TextUtils.isEmpty((CharSequence)string3)) {
                    intent.putExtra(MBRewardVideoActivity.INTENT_USERID, string3);
                }
                RewardUnitCacheManager.getInstance().add(this.n, this.m, this.v);
                c.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.l, intent);
                return;
            }
            com.mbridge.msdk.video.bt.module.b.h h4 = this.t;
            if (h4 != null) {
                h4.a("context or unitid is null");
            }
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            com.mbridge.msdk.video.bt.module.b.h h5 = this.t;
            if (h5 != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("show failed, exception is ");
                stringBuilder.append(exception.getMessage());
                h5.a(stringBuilder.toString());
            }
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(com.mbridge.msdk.videocommon.d.c c2) {
        this.v = c2;
        if (c2 == null) return;
        try {
            if (1000 * c2.E() == com.mbridge.msdk.foundation.same.a.n) return;
            com.mbridge.msdk.foundation.same.a.n = 1000 * this.v.E();
            return;
        }
        catch (Throwable throwable) {
            aa.b("RewardMVVideoAdapter", throwable.getMessage(), throwable);
        }
    }

    public final void a(String string2) {
        this.A = string2;
    }

    public final void a(List<CampaignEx> list) {
        this.R = list;
    }

    public final void a(Map<String, String> map) {
        if (map != null) {
            if (map.size() == 0) {
                return;
            }
            String string2 = (String)map.get((Object)"bid_token");
            if (this.v != null && TextUtils.isEmpty((CharSequence)string2)) {
                int n2 = 1000 * this.v.b();
                List<CampaignEx> list = this.R;
                if (list != null && list.size() > 0) {
                    long l2 = ((CampaignEx)this.R.get(0)).getTimestamp();
                    if (System.currentTimeMillis() - l2 < (long)n2) {
                        this.a("hit ltorwc", 0);
                        return;
                    }
                }
            }
            this.a(string2, this.G, map);
        }
    }

    /*
     * Exception decompiling
     */
    public final void a(CopyOnWriteArrayList<CampaignEx> var1, boolean var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl51.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    public final boolean a(CampaignEx campaignEx, boolean bl, com.mbridge.msdk.foundation.entity.e e2, int n2) {
        if (!this.k) {
            this.k = true;
            com.mbridge.msdk.foundation.b.c c2 = new com.mbridge.msdk.reward.a.a(this.m, this.y).a(this.I, this.c, campaignEx, e2, n2, this);
            if (c2 != null && c2.a() > com.mbridge.msdk.foundation.b.c.b) {
                if (c2.c() != null && c2.c().size() > 0) {
                    this.a(c2.c(), bl);
                    return true;
                }
                if (c2.a() == com.mbridge.msdk.foundation.b.c.d && e2 != null) {
                    e2.a(e2.c());
                    e2.a(e2.d());
                    e2.b(21);
                    e2.b(c2.b());
                }
            }
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean a(List<CampaignEx> list, boolean bl) {
        if (list != null && list.size() > 0) {
            String string2;
            CampaignEx campaignEx = (CampaignEx)list.get(0);
            if (campaignEx == null) {
                return false;
            }
            com.mbridge.msdk.videocommon.download.c c2 = com.mbridge.msdk.videocommon.download.c.getInstance();
            n n2 = c2.c(string2 = this.m);
            if (n2 == null) {
                n2 = c2.createUnitCache(com.mbridge.msdk.foundation.controller.b.d().g(), string2, (CopyOnWriteArrayList)list, 94, null);
            }
            if (n2 == null) return false;
            boolean bl2 = n2.a(list, string2);
            if (!bl2) return false;
            if (bl) {
                if (campaignEx.isDynamicView()) {
                    return true;
                }
                if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                    if (campaignEx.getRsIgnoreCheckRule().contains((Object)3)) {
                        aa.b("RewardMVVideoAdapter", "Is not check big template download status");
                        return true;
                    }
                    if (campaignEx.getCMPTEntryUrl().equals((Object)campaignEx.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains((Object)2)) {
                        aa.b("RewardMVVideoAdapter", "Is not check big template ENDCARD download status");
                        return true;
                    }
                }
                i i2 = i.a();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.m);
                stringBuilder.append("_");
                stringBuilder.append(campaignEx.getRequestId());
                stringBuilder.append("_");
                stringBuilder.append(campaignEx.getCMPTEntryUrl());
                if (!i2.c(stringBuilder.toString())) return false;
                aa.a("RewardVideoController", "\u5927\u6a21\u677f\u4e1a\u52a1\uff0c\u5f00\u59cb\u68c0\u67e5\u5927\u6a21\u677f\u9884\u52a0\u8f7d\u60c5\u51b5\uff0c\u5927\u6a21\u677f\u9884\u52a0\u8f7d\u6210\u529f");
                return true;
            }
            if (campaignEx != null && campaignEx.isDynamicView()) {
                return true;
            }
            if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains((Object)1)) {
                aa.b("RewardMVVideoAdapter", "Is not check template download status");
                return true;
            }
            if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty((CharSequence)campaignEx.getRewardTemplateMode().e())) {
                i i3 = i.a();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.m);
                stringBuilder.append("_");
                stringBuilder.append(campaignEx.getRequestId());
                stringBuilder.append("_");
                stringBuilder.append(campaignEx.getRewardTemplateMode().e());
                if (!i3.c(stringBuilder.toString())) return false;
                aa.a("RewardVideoController", "\u975e\u5927\u6a21\u677f\u4e1a\u52a1\uff0c\u5b58\u5728\u64ad\u653e\u6a21\u677f\uff0c\u64ad\u653e\u6a21\u677f\u9884\u52a0\u8f7d\u6210\u529f");
                return true;
            }
            aa.a("RewardVideoController", "\u975e\u5927\u6a21\u677f \u6ca1\u6709 template");
            return true;
        }
        aa.a("RewardVideoController", "\u6570\u636e\u4e3a\u7a7a");
        return false;
    }

    public final boolean a(List<CampaignEx> list, boolean bl, int n2) {
        return this.a(list, bl, n2, false);
    }

    public final boolean a(List<CampaignEx> list, boolean bl, int n2, boolean bl2) {
        block11 : {
            block13 : {
                CampaignEx campaignEx;
                block12 : {
                    if (list == null || list.size() <= 0) break block11;
                    campaignEx = (CampaignEx)list.get(0);
                    if (!com.mbridge.msdk.videocommon.download.c.getInstance().a(94, this.m, this.z, list.size(), bl, n2, list, bl2)) break block11;
                    if (!bl) break block12;
                    if (campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                        if (campaignEx.getRsIgnoreCheckRule().contains((Object)3)) {
                            aa.b("RewardMVVideoAdapter", "Is not check big template download status");
                            return true;
                        }
                        if (campaignEx.getCMPTEntryUrl().equals((Object)campaignEx.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains((Object)2)) {
                            aa.b("RewardMVVideoAdapter", "Is not check big template of ENDCARD download status");
                            return true;
                        }
                    }
                    i i2 = i.a();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.m);
                    stringBuilder.append("_");
                    stringBuilder.append(campaignEx.getRequestId());
                    stringBuilder.append("_");
                    stringBuilder.append(campaignEx.getCMPTEntryUrl());
                    if (i2.c(stringBuilder.toString())) {
                        return true;
                    }
                    break block11;
                }
                if (campaignEx != null && campaignEx.isDynamicView()) {
                    return true;
                }
                if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains((Object)1)) {
                    aa.b("RewardMVVideoAdapter", "Is not check template download status");
                    return true;
                }
                if (campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty((CharSequence)campaignEx.getRewardTemplateMode().e())) break block13;
                i i3 = i.a();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.m);
                stringBuilder.append("_");
                stringBuilder.append(campaignEx.getRequestId());
                stringBuilder.append("_");
                stringBuilder.append(campaignEx.getRewardTemplateMode().e());
                if (!i3.c(stringBuilder.toString())) break block11;
            }
            return true;
        }
        return false;
    }

    public final void b(boolean bl) {
        this.y = bl;
    }

    public final boolean b() {
        CopyOnWriteArrayList copyOnWriteArrayList = com.mbridge.msdk.videocommon.a.a.a().a(this.m, 1, this.z, this.A);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            CampaignEx campaignEx = (CampaignEx)copyOnWriteArrayList.get(0);
            int n2 = com.mbridge.msdk.videocommon.a.a.a().b(this.m, 1, this.z, this.A);
            if (!TextUtils.isEmpty((CharSequence)campaignEx.getCMPTEntryUrl()) && campaignEx.getNscpt() == 1 && copyOnWriteArrayList.size() < n2) {
                return false;
            }
            return this.a((List<CampaignEx>)copyOnWriteArrayList, true ^ TextUtils.isEmpty((CharSequence)campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt());
        }
        aa.a("RewardVideoController", "database has not can use data");
        return false;
    }

    public final void c(boolean bl) {
        this.z = bl;
    }

    public final boolean c() {
        List list = com.mbridge.msdk.videocommon.a.a.a().c(this.m, 1, this.z, this.A);
        if (list != null && list.size() > 0) {
            CampaignEx campaignEx = (CampaignEx)list.get(0);
            int n2 = com.mbridge.msdk.videocommon.a.a.a().b(this.m, 1, this.z, this.A);
            if (!TextUtils.isEmpty((CharSequence)campaignEx.getCMPTEntryUrl()) && campaignEx.getNscpt() == 1 && list.size() < n2) {
                return false;
            }
            return this.a((List<CampaignEx>)list, true ^ TextUtils.isEmpty((CharSequence)campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt());
        }
        aa.a("test_isReay_db", "database has not can use data");
        return false;
    }

    public final CopyOnWriteArrayList<CampaignEx> d() {
        return this.F;
    }

    public final void d(boolean bl) {
        this.N = bl;
    }

    public final void e(boolean bl) {
        if (bl) {
            return;
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.F;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            com.mbridge.msdk.videocommon.a.a.a().a(this.m, this.F);
        }
    }

    public final void f(boolean bl) {
        if (bl) {
            List<CampaignEx> list = this.R;
            if (list != null && list.size() > 0) {
                for (CampaignEx campaignEx : this.R) {
                    if (campaignEx == null) continue;
                    campaignEx.setLoadTimeoutState(0);
                    if (campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty((CharSequence)campaignEx.getRewardTemplateMode().e())) continue;
                    i i2 = i.a();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.m);
                    stringBuilder.append("_");
                    stringBuilder.append(campaignEx.getRequestId());
                    stringBuilder.append("_");
                    stringBuilder.append(campaignEx.getRewardTemplateMode().e());
                    i2.d(stringBuilder.toString(), false);
                }
                com.mbridge.msdk.videocommon.a.a.a().a(this.m, this.R, "load_timeout", 0);
                return;
            }
        } else {
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.F;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                for (CampaignEx campaignEx : this.F) {
                    if (campaignEx == null) continue;
                    campaignEx.setLoadTimeoutState(0);
                    if (campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty((CharSequence)campaignEx.getRewardTemplateMode().e())) continue;
                    i i3 = i.a();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.m);
                    stringBuilder.append("_");
                    stringBuilder.append(campaignEx.getRequestId());
                    stringBuilder.append("_");
                    stringBuilder.append(campaignEx.getRewardTemplateMode().e());
                    i3.d(stringBuilder.toString(), false);
                }
                com.mbridge.msdk.videocommon.a.a.a().a(this.m, this.F, "load_timeout", 0);
            }
        }
    }

    public final boolean g(boolean bl) {
        if (bl) {
            List<CampaignEx> list = this.R;
            if (list != null && list.size() > 0) {
                for (CampaignEx campaignEx : this.R) {
                    if (campaignEx == null) continue;
                    campaignEx.setLoadTimeoutState(1);
                    if (campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty((CharSequence)campaignEx.getRewardTemplateMode().e())) continue;
                    i i2 = i.a();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.m);
                    stringBuilder.append("_");
                    stringBuilder.append(campaignEx.getRequestId());
                    stringBuilder.append("_");
                    stringBuilder.append(campaignEx.getRewardTemplateMode().e());
                    i2.d(stringBuilder.toString(), true);
                }
                com.mbridge.msdk.videocommon.a.a.a().a(this.m, this.R, "load_timeout", 1);
                return true;
            }
        } else {
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.F;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                for (CampaignEx campaignEx : this.F) {
                    if (campaignEx == null) continue;
                    campaignEx.setLoadTimeoutState(1);
                    if (campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty((CharSequence)campaignEx.getRewardTemplateMode().e())) continue;
                    i i3 = i.a();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.m);
                    stringBuilder.append("_");
                    stringBuilder.append(campaignEx.getRequestId());
                    stringBuilder.append("_");
                    stringBuilder.append(campaignEx.getRewardTemplateMode().e());
                    i3.d(stringBuilder.toString(), true);
                }
                com.mbridge.msdk.videocommon.a.a.a().a(this.m, this.F, "load_timeout", 1);
                return true;
            }
        }
        return false;
    }

    private static final class a
    extends com.mbridge.msdk.mbsignalcommon.b.a {
        private c a;
        private String b;
        private String c;
        private a.a d;
        private CampaignEx e;
        private boolean f;
        private boolean g;
        private b h;
        private Handler i;

        public a(String string2, String string3, a.a a2, CampaignEx campaignEx, c c2, b b2, Handler handler) {
            this.b = string2;
            this.c = string3;
            this.d = a2;
            if (c2 != null) {
                this.a = c2;
            }
            this.e = campaignEx;
            this.h = b2;
            this.i = handler;
        }

        /*
         * Exception decompiling
         */
        public final void a(WebView var1_1, int var2_2) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 13[SIMPLE_IF_TAKEN]
            // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
            // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
            // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Converted monitor instructions to comments
         * Lifted jumps to return sites
         */
        public final void a(WebView webView, int n2, String string2, String string3) {
            super.a(webView, n2, string2, string3);
            try {
                c c2 = this.a;
                if (c2 == null) return;
                c c3 = c2;
                // MONITORENTER : c3
            }
            catch (Throwable throwable) {
                aa.b("RVWindVaneWebView", throwable.getMessage(), throwable);
            }
            c.a(this.a, string2, string3);
            this.a = null;
            // MONITOREXIT : c3
            return;
        }

        public final void a(WebView webView, String string2) {
            super.a(webView, string2);
            if (!this.f) {
                com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(webView);
                this.f = true;
            }
        }

        public final void a(WebView webView, String string2, String string3, int n2, int n3) {
        }
    }

    private final class b
    implements Runnable {
        private String b;
        private CampaignEx c;
        private String d;
        private String e;
        private com.mbridge.msdk.videocommon.d.c f;
        private int g;
        private c h;

        public b(String string2, CampaignEx campaignEx, String string3, String string4, com.mbridge.msdk.videocommon.d.c c3, int n2, c c4) {
            this.b = string2;
            this.c = campaignEx;
            this.d = string3;
            this.e = string4;
            this.f = c3;
            this.g = n2;
            this.h = c4;
        }

        public final void run() {
            a.a a2 = new a.a();
            WindVaneWebView windVaneWebView = new WindVaneWebView(com.mbridge.msdk.foundation.controller.b.d().g());
            a2.a(windVaneWebView);
            String string2 = com.mbridge.msdk.video.bt.a.c.a().b();
            a2.a(string2);
            com.mbridge.msdk.video.signal.a.j j2 = c.this.E.getAds() != null && c.this.E.getAds().size() > 0 ? new com.mbridge.msdk.video.signal.a.j(null, this.c, c.this.E.getAds()) : new com.mbridge.msdk.video.signal.a.j(null, this.c);
            com.mbridge.msdk.video.signal.a.j j3 = j2;
            try {
                j3.a(this.g);
                j3.a(this.e);
                j3.c(string2);
                j3.a(this.f);
                j3.d(c.this.G);
                a a3 = new a(this.d, this.b, a2, this.c, this.h, null, null);
                windVaneWebView.setWebViewListener((com.mbridge.msdk.mbsignalcommon.windvane.d)((Object)a3));
                windVaneWebView.setObject((Object)j3);
                MintegralNetworkBridge.webviewLoadUrl((WebView)windVaneWebView, (String)this.d);
                return;
            }
            catch (Throwable throwable) {
                aa.a("RewardMVVideoAdapter", throwable.getMessage());
                return;
            }
            catch (Exception exception) {
                if (MBridgeConstans.DEBUG) {
                    exception.printStackTrace();
                }
                return;
            }
        }
    }

    private final class c
    implements Runnable {
        private WindVaneWebView b;
        private String c;
        private CampaignEx d;
        private List<CampaignEx> e;
        private String f;
        private String g;
        private com.mbridge.msdk.videocommon.d.c h;
        private int i;
        private c j;

        public c(WindVaneWebView windVaneWebView, String string2, CampaignEx campaignEx, List<CampaignEx> list, String string3, String string4, com.mbridge.msdk.videocommon.d.c c3, int n2, c c4) {
            this.b = windVaneWebView;
            this.c = string2;
            this.d = campaignEx;
            this.e = list;
            this.f = string3;
            this.g = string4;
            this.h = c3;
            this.i = n2;
            this.j = c4;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final void run() {
            try {
                a.a a2 = new a.a();
                WindVaneWebView windVaneWebView = new WindVaneWebView(com.mbridge.msdk.foundation.controller.b.d().g());
                a2.a(windVaneWebView);
                List<CampaignEx> list = this.e;
                com.mbridge.msdk.video.signal.a.j j2 = list != null && list.size() > 0 ? new com.mbridge.msdk.video.signal.a.j(null, this.d, this.e) : new com.mbridge.msdk.video.signal.a.j(null, this.d);
                com.mbridge.msdk.video.signal.a.j j3 = j2;
                j3.a(this.i);
                j3.a(this.g);
                j3.a(this.h);
                j3.d(c.this.G);
                f f2 = new f(this.b, this.f, this.c, a2, this.d, this.j, null, null);
                windVaneWebView.setWebViewListener((com.mbridge.msdk.mbsignalcommon.windvane.d)((Object)f2));
                windVaneWebView.setObject((Object)j3);
                MintegralNetworkBridge.webviewLoadUrl((WebView)windVaneWebView, (String)this.f);
                return;
            }
            catch (Throwable throwable) {
                aa.a("RewardMVVideoAdapter", throwable.getMessage());
                return;
            }
            catch (Exception exception) {
                if (MBridgeConstans.DEBUG) {
                    exception.printStackTrace();
                }
                return;
            }
        }
    }

    public final class d
    implements Runnable {
        private String b;
        private Map<String, String> c;

        public d(String string2, Map<String, String> map) {
            this.b = string2;
            this.c = map;
        }

        public final void run() {
            try {
                if (c.this.K) {
                    return;
                }
                c.this.L = true;
                if (c.this.M != null) {
                    Message message = c.this.M.obtainMessage();
                    message.obj = this.b;
                    message.what = 2;
                    c.this.M.sendMessage(message);
                    return;
                }
            }
            catch (Exception exception) {
                aa.d("RewardMVVideoAdapter", exception.getMessage());
            }
        }
    }

    public final class e
    implements Runnable {
        private String b;
        private Map<String, String> c;

        public e(String string2, Map<String, String> map) {
            this.b = string2;
            this.c = map;
            map.put((Object)"bid_token", (Object)string2);
        }

        public final void run() {
            try {
                c c2 = c.this;
                c2.s = af.b(c2.l, c.this.m);
                if (c.this.L) {
                    return;
                }
                if (c.this.J != null && c.this.M != null) {
                    c.this.M.removeCallbacks((Runnable)c.this.J);
                }
                c.this.K = true;
                if (c.this.M != null) {
                    Message message = c.this.M.obtainMessage();
                    message.obj = this.c;
                    message.what = 1;
                    c.this.M.sendMessage(message);
                }
                if (!TextUtils.isEmpty((CharSequence)c.this.s)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("excludeId : ");
                    stringBuilder.append(c.this.s);
                    aa.d("RewardMVVideoAdapter", stringBuilder.toString());
                    return;
                }
            }
            catch (Exception exception) {
                aa.d("RewardMVVideoAdapter", exception.getMessage());
            }
        }
    }

    private static final class f
    extends com.mbridge.msdk.mbsignalcommon.b.b {
        private c a;
        private WindVaneWebView b;
        private String c;
        private String d;
        private a.a e;
        private CampaignEx f;
        private boolean g;
        private boolean h;
        private c i;
        private Handler j;

        public f(WindVaneWebView windVaneWebView, String string2, String string3, a.a a2, CampaignEx campaignEx, c c2, c c3, Handler handler) {
            this.b = windVaneWebView;
            this.c = string2;
            this.d = string3;
            this.e = a2;
            if (c2 != null) {
                this.a = c2;
            }
            this.f = campaignEx;
            this.i = c3;
            this.j = handler;
        }

        /*
         * Exception decompiling
         */
        public final void a(WebView var1_1, int var2_2) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 11[SIMPLE_IF_TAKEN]
            // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
            // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
            // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Converted monitor instructions to comments
         * Lifted jumps to return sites
         */
        public final void a(WebView webView, int n2, String string2, String string3) {
            super.a(webView, n2, string2, string3);
            try {
                c c2 = this.a;
                if (c2 == null) return;
                c c3 = c2;
                // MONITORENTER : c3
            }
            catch (Throwable throwable) {
                aa.b("WindVaneWebView", throwable.getMessage(), throwable);
            }
            c.a(this.a, string2, string3);
            this.a = null;
            // MONITOREXIT : c3
            return;
        }

        public final void a(WebView webView, String string2) {
            super.a(webView, string2);
            if (!this.g) {
                com.mbridge.msdk.mbsignalcommon.windvane.g.a().a(webView);
                this.g = true;
            }
        }
    }

}

