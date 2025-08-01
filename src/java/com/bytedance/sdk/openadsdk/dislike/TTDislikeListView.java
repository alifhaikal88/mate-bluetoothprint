/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.IBinder
 *  android.os.RemoteException
 *  android.text.TextUtils
 *  android.view.View
 *  android.widget.AdapterView
 *  android.widget.AdapterView$OnItemClickListener
 *  android.widget.ListView
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.openadsdk.core.bannerexpress.a
 *  com.bytedance.sdk.openadsdk.core.bannerexpress.a$a
 *  com.bytedance.sdk.openadsdk.multipro.aidl.b.b
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.dislike;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.core.bannerexpress.a;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.a;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.d;
import com.bytedance.sdk.openadsdk.multipro.aidl.b.b;
import com.bytedance.sdk.openadsdk.utils.aa;

public class TTDislikeListView
extends ListView {
    protected IListenerManager a;
    private AdapterView.OnItemClickListener b;
    private String c;
    private String d;
    private final AdapterView.OnItemClickListener e = new AdapterView.OnItemClickListener(){

        /*
         * Exception decompiling
         */
        public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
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

    public TTDislikeListView(Context context) {
        super(context);
        this.a();
    }

    static /* synthetic */ String a(TTDislikeListView tTDislikeListView) {
        return tTDislikeListView.c;
    }

    private void a() {
        super.setOnItemClickListener(this.e);
    }

    public static void a(final int n2, final String string) {
        if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return;
        }
        aa.c(new h("DislikeClosed_unregisterMultiProcessListener"){

            /*
             * Exception decompiling
             */
            public void run() {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl28 : RETURN : trying to set 1 previously set to 0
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
        }, 5);
    }

    public static void a(final int n2, final String string, final a.a a2) {
        if (!com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return;
        }
        aa.c(new h("DislikeClosed_registerMultiProcessListener"){

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public void run() {
                com.bytedance.sdk.openadsdk.multipro.aidl.a a22 = com.bytedance.sdk.openadsdk.multipro.aidl.a.a();
                if (n2 != 6 || a2 == null) return;
                l.b("TTDislikeListView", "start registerDislikeClickCloseListener ! ");
                b b2 = new b(string, a2);
                IListenerManager iListenerManager = d.asInterface(a22.a(6));
                if (iListenerManager == null) return;
                try {
                    iListenerManager.registerDisLikeClosedListener(string, (IDislikeClosedListener)b2);
                    l.b("TTDislikeListView", "end registerDislikeClickCloseListener ! ");
                    return;
                }
                catch (RemoteException remoteException) {
                    l.e("TTDislikeListView", remoteException.getMessage());
                    l.b("TTDislikeListView", "multiProcess registerDislikeClickCloseListener error");
                }
            }
        }, 5);
    }

    static /* synthetic */ void a(TTDislikeListView tTDislikeListView, String string) {
        tTDislikeListView.a(string);
    }

    private void a(final String string) {
        aa.c(new h("Reward_executeMultiProcessCallback"){

            public void run() {
                try {
                    if (!TextUtils.isEmpty((CharSequence)TTDislikeListView.this.d)) {
                        TTDislikeListView.this.a(6).executeDisLikeClosedCallback(TTDislikeListView.this.d, string);
                        return;
                    }
                }
                catch (Throwable throwable) {
                    l.c("TTDislikeListView", "executeRewardVideoCallback execute throw Exception : ", throwable);
                }
            }
        }, 5);
    }

    static /* synthetic */ AdapterView.OnItemClickListener c(TTDislikeListView tTDislikeListView) {
        return tTDislikeListView.b;
    }

    protected IListenerManager a(int n2) {
        if (this.a == null) {
            this.a = a.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.a.a().a(n2));
        }
        return this.a;
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setClosedListenerKey(String string) {
        this.d = string;
    }

    public void setMaterialMeta(String string) {
        this.c = string;
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.b = onItemClickListener;
    }

}

