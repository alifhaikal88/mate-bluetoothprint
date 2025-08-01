/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.os.IBinder
 *  android.os.RemoteException
 *  android.os.SystemClock
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity
 *  com.bytedance.sdk.openadsdk.activity.TTInterstitialExpressActivity
 *  com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
 *  com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener
 *  com.bytedance.sdk.openadsdk.apiImpl.b.b
 *  com.bytedance.sdk.openadsdk.component.reward.a.b
 *  com.bytedance.sdk.openadsdk.component.reward.b.h
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.s
 *  com.bytedance.sdk.openadsdk.multipro.aidl.a.e
 *  com.bytedance.sdk.openadsdk.multipro.b
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.r
 *  com.bytedance.sdk.openadsdk.utils.w
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import com.bytedance.sdk.component.utils.b;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialExpressActivity;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.component.reward.a;
import com.bytedance.sdk.openadsdk.component.reward.a.b;
import com.bytedance.sdk.openadsdk.component.reward.b.h;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.e;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.w;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

class f
extends PAGInterstitialAd {
    private final Context a;
    private final com.bytedance.sdk.openadsdk.core.model.a b;
    private com.bytedance.sdk.openadsdk.apiImpl.b.b c;
    private boolean d;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private boolean f = false;
    private final String g;
    private boolean h;
    private boolean i;

    f(Context context, com.bytedance.sdk.openadsdk.core.model.a a2) {
        this.a = context;
        this.b = a2;
        this.d = false;
        this.g = r.a();
    }

    private void a(final int n2) {
        if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return;
        }
        aa.c((com.bytedance.sdk.component.g.h)new com.bytedance.sdk.component.g.h("FullScreen_registerMultiProcessListener"){

            public void run() {
                com.bytedance.sdk.openadsdk.multipro.aidl.a a2 = com.bytedance.sdk.openadsdk.multipro.aidl.a.a();
                if (n2 == 1 && f.this.c != null) {
                    l.b("MultiProcess", "start registerFullScreenVideoListener ! ");
                    com.bytedance.sdk.openadsdk.multipro.aidl.b.c c2 = new com.bytedance.sdk.openadsdk.multipro.aidl.b.c(f.this.c);
                    IListenerManager iListenerManager = e.asInterface((IBinder)a2.a(1));
                    if (iListenerManager != null) {
                        try {
                            iListenerManager.registerFullVideoListener(f.this.g, c2);
                            l.b("MultiProcess", "end registerFullScreenVideoListener ! ");
                            return;
                        }
                        catch (RemoteException remoteException) {
                            l.e("TTFullScreenVideoAdImpl", remoteException.getMessage());
                        }
                    }
                }
            }
        }, (int)5);
    }

    static /* synthetic */ boolean a(f f2) {
        return f2.f;
    }

    public void a() {
        if (this.e.get()) {
            return;
        }
        this.d = true;
    }

    public void a(boolean bl) {
        this.f = bl;
    }

    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.core.model.a a2 = this.b;
        if (a2 != null && a2.e() != null) {
            return this.b.e().ai();
        }
        return null;
    }

    public void loss(Double d2, String string, String string2) {
        if (!this.i) {
            w.a((q)this.b.e(), (Double)d2, (String)string, (String)string2);
            this.i = true;
        }
    }

    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback) {
        this.c = new com.bytedance.sdk.openadsdk.component.c.a(pAGInterstitialAdInteractionCallback);
        this.a(1);
    }

    public void setAdInteractionListener(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.c = new com.bytedance.sdk.openadsdk.component.c.a(pAGInterstitialAdInteractionListener);
        this.a(1);
    }

    public void show(Activity activity) {
        com.bytedance.sdk.openadsdk.core.model.a a2;
        if (activity != null && activity.isFinishing()) {
            l.e("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error1: activity is finishing");
            activity = null;
        }
        if ((a2 = this.b) != null) {
            if (!a2.d()) {
                return;
            }
            boolean bl = this.b.f();
            final q q2 = this.b.e();
            if (com.bykv.vk.openvk.component.video.a.c.a.b()) {
                if (this.e.get()) {
                    return;
                }
                this.e.set(true);
                if (q2 != null && (q2.K() != null || q2.Q() != null)) {
                    Object object = activity == null ? this.a : activity;
                    if (object == null) {
                        object = o.a();
                    }
                    Intent intent = bl ? new Intent((Context)object, TTFullScreenExpressVideoActivity.class) : (q2.u() == 2 && q2.o() != 5 && q2.o() != 6 && q2.o() != 19 ? (h.a((q)q2) ? new Intent((Context)object, TTInterstitialExpressActivity.class) : new Intent((Context)object, TTFullScreenExpressVideoActivity.class)) : (h.a((q)q2) ? new Intent((Context)object, TTInterstitialActivity.class) : new Intent((Context)object, TTFullScreenVideoActivity.class)));
                    intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
                    b.a((Intent)intent, (Activity)activity, (boolean)this.d, (com.bytedance.sdk.openadsdk.core.model.a)this.b, (String)this.g);
                    intent.putExtra("is_verity_playable", this.f);
                    if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
                        s.a().a(this.c);
                        this.c = null;
                    }
                    com.bytedance.sdk.component.utils.b.a((Context)object, intent, new b.a(){

                        /*
                         * Exception decompiling
                         */
                        @Override
                        public void a() {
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
                        public void a(Throwable var1) {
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
                    });
                    if (!bl) {
                        a.a(this.b.e(), this.d);
                    }
                    return;
                }
                c.b(q2, "fullscreen_interstitial_ad", "materialMeta error ");
                return;
            }
            c.b(q2, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
            l.e("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error2: not main looper");
            throw new IllegalStateException("Cannot be called in a child thread \u2014\u2014 TTFullScreenVideoAd.showFullScreenVideoAd");
        }
    }

    public void win(Double d2) {
        if (!this.h) {
            w.a((q)this.b.e(), (Double)d2);
            this.h = true;
        }
    }

}

