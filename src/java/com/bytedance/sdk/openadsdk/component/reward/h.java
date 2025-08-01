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
 *  com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
 *  com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity
 *  com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
 *  com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener
 *  com.bytedance.sdk.openadsdk.apiImpl.d.a
 *  com.bytedance.sdk.openadsdk.component.reward.a.b
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.s
 *  com.bytedance.sdk.openadsdk.multipro.aidl.a.g
 *  com.bytedance.sdk.openadsdk.multipro.b
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.r
 *  com.bytedance.sdk.openadsdk.utils.w
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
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
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.component.reward.a.b;
import com.bytedance.sdk.openadsdk.component.reward.i;
import com.bytedance.sdk.openadsdk.core.model.a;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.g;
import com.bytedance.sdk.openadsdk.multipro.aidl.b.d;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.w;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

class h
extends PAGRewardedAd {
    private final Context a;
    private final a b;
    private final AdSlot c;
    private com.bytedance.sdk.openadsdk.apiImpl.d.a d;
    private boolean e;
    private final AtomicBoolean f = new AtomicBoolean(false);
    private final String g;
    private boolean h;
    private boolean i;

    h(Context context, a a2, AdSlot adSlot) {
        this.a = context;
        this.b = a2;
        this.c = adSlot;
        this.g = r.a();
    }

    static /* synthetic */ Context a(h h2) {
        return h2.a;
    }

    private void a(final int n2) {
        if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return;
        }
        aa.c((com.bytedance.sdk.component.g.h)new com.bytedance.sdk.component.g.h("Reward_registerMultiProcessListener"){

            public void run() {
                com.bytedance.sdk.openadsdk.multipro.aidl.a a2 = com.bytedance.sdk.openadsdk.multipro.aidl.a.a();
                if (n2 == 0 && h.this.d != null) {
                    l.b("MultiProcess", "start registerRewardVideoListener ! ");
                    d d2 = new d(h.this.d);
                    IListenerManager iListenerManager = g.asInterface((IBinder)a2.a(0));
                    if (iListenerManager != null) {
                        try {
                            iListenerManager.registerRewardVideoListener(h.this.g, (IRewardAdInteractionListener)d2);
                            l.b("MultiProcess", "end registerRewardVideoListener ! ");
                            return;
                        }
                        catch (RemoteException remoteException) {
                            l.e("TTRewardVideoAdImpl", remoteException.getMessage());
                        }
                    }
                }
            }
        }, (int)5);
    }

    static /* synthetic */ boolean b(h h2) {
        return h2.e;
    }

    public void a() {
        if (this.f.get()) {
            return;
        }
        this.e = true;
    }

    public Map<String, Object> getMediaExtraInfo() {
        a a2 = this.b;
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

    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.d = new i(pAGRewardedAdInteractionCallback);
        this.a(0);
    }

    public void setAdInteractionListener(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.d = new i(pAGRewardedAdInteractionListener);
        this.a(0);
    }

    public void show(Activity activity) {
        a a2;
        if (activity != null && activity.isFinishing()) {
            l.e("TTRewardVideoAdImpl", "showRewardVideoAd error1: activity is finishing");
            activity = null;
        }
        if ((a2 = this.b) != null) {
            if (!a2.d()) {
                return;
            }
            boolean bl = this.b.f();
            final q q2 = this.b.e();
            if (com.bykv.vk.openvk.component.video.a.c.a.b()) {
                if (!this.f.compareAndSet(false, true)) {
                    return;
                }
                if (q2 != null && q2.K() != null) {
                    Object object = activity == null ? this.a : activity;
                    if (object == null) {
                        object = o.a();
                    }
                    Intent intent = bl ? new Intent((Context)object, TTRewardExpressVideoActivity.class) : (q2.u() == 2 && q2.o() != 5 && q2.o() != 6 && q2.o() != 19 ? new Intent((Context)object, TTRewardExpressVideoActivity.class) : new Intent((Context)object, TTRewardVideoActivity.class));
                    b.a((Intent)intent, (Activity)activity, (boolean)this.e, (a)this.b, (String)this.g);
                    intent.putExtra("media_extra", this.c.getMediaExtra());
                    intent.putExtra("user_id", this.c.getUserID());
                    intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
                    if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
                        s.a().a(this.d);
                        this.d = null;
                    }
                    com.bytedance.sdk.component.utils.b.a((Context)object, intent, new b.a(){

                        @Override
                        public void a() {
                        }

                        @Override
                        public void a(Throwable throwable) {
                            l.c("TTRewardVideoAdImpl", "show reward video error: ", throwable);
                            c.b(q2, "fullscreen_interstitial_ad", "activity start  fail ");
                        }
                    });
                    com.bytedance.sdk.openadsdk.core.l.b().post(new Runnable(){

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
                    });
                    return;
                }
                c.b(q2, "fullscreen_interstitial_ad", "materialMeta error ");
                return;
            }
            c.b(q2, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
            l.e("TTRewardVideoAdImpl", "showRewardVideoAd error2: not main looper");
            throw new IllegalStateException("Cannot be called in a child thread \u2014\u2014 TTRewardVideoAd.showRewardVideoAd");
        }
    }

    public void win(Double d2) {
        if (!this.h) {
            w.a((q)this.b.e(), (Double)d2);
            this.h = true;
        }
    }

}

