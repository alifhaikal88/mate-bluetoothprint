/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.os.IBinder
 *  android.os.RemoteException
 *  com.bytedance.sdk.component.g.h
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.b;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.component.e;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.b;
import com.bytedance.sdk.openadsdk.multipro.aidl.b.a;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.w;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class d
extends PAGAppOpenAd {
    private final Context a;
    private final q b;
    private final AdSlot c;
    private com.bytedance.sdk.openadsdk.apiImpl.c.b d;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private final String f;
    private final boolean g;
    private boolean h;
    private boolean i;

    public d(Context context, q q2, boolean bl, AdSlot adSlot) {
        this.a = context;
        this.b = q2;
        this.g = bl;
        this.f = r.a();
        this.c = adSlot;
    }

    private void a() {
        if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return;
        }
        aa.c(new h("AppOpenAd_registerMultiProcessListener"){

            public void run() {
                com.bytedance.sdk.openadsdk.multipro.aidl.a a2 = com.bytedance.sdk.openadsdk.multipro.aidl.a.a();
                if (d.this.d != null) {
                    l.b("MultiProcess", "start registerAppOpenListener ! ");
                    IListenerManager iListenerManager = b.asInterface(a2.a(7));
                    if (iListenerManager != null) {
                        try {
                            a a3 = new a(d.this.d);
                            iListenerManager.registerAppOpenAdListener(d.this.f, a3);
                            d.this.d = null;
                            l.b("MultiProcess", "end registerAppOpenAdListener ! ");
                            return;
                        }
                        catch (RemoteException remoteException) {
                            l.e("TTAppOpenAdImpl", remoteException.getMessage());
                        }
                    }
                }
            }
        }, 5);
    }

    @Override
    public Map<String, Object> getMediaExtraInfo() {
        q q2 = this.b;
        if (q2 != null) {
            return q2.ai();
        }
        return null;
    }

    @Override
    public void loss(Double d2, String string, String string2) {
        if (!this.i) {
            w.a(this.b, d2, string, string2);
            this.i = true;
        }
    }

    @Override
    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback) {
        this.d = new e(pAGAppOpenAdInteractionCallback);
        this.a();
    }

    @Override
    public void setAdInteractionListener(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.d = new e(pAGAppOpenAdInteractionListener);
        this.a();
    }

    /*
     * Exception decompiling
     */
    @Override
    public void show(Activity var1) {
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
    public void win(Double d2) {
        if (!this.h) {
            w.a(this.b, d2);
            this.h = true;
        }
    }

}

