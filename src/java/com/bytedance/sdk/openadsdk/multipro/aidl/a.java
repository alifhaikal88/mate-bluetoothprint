/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ComponentName
 *  android.content.Context
 *  android.content.Intent
 *  android.content.ServiceConnection
 *  android.os.IBinder
 *  android.os.IBinder$DeathRecipient
 *  android.os.RemoteException
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.IBinderPool
 *  com.bytedance.sdk.openadsdk.IBinderPool$Stub
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService
 *  com.bytedance.sdk.openadsdk.multipro.b
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.aa;

public class a {
    private static final a b = new a();
    private IBinderPool a;
    private com.bytedance.sdk.openadsdk.multipro.aidl.b c;
    private long d = 0L;
    private final ServiceConnection e = new ServiceConnection(){

        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            aa.a((h)new h("onServiceConnected"){

                public void run() {
                    a.this.a = IBinderPool.Stub.asInterface((IBinder)iBinder);
                    try {
                        a.this.a.asBinder().linkToDeath(a.this.f, 0);
                    }
                    catch (RemoteException remoteException) {
                        l.c((String)"TTAD.BinderPool", (String)"onServiceConnected throws :", (Throwable)remoteException);
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onServiceConnected - binderService consume time \uff1a");
                    stringBuilder.append(System.currentTimeMillis() - a.this.d);
                    l.b((String)"TTAD.BinderPool", (String)stringBuilder.toString());
                    if (a.this.c != null) {
                        a.this.c.onServiceConnected();
                    }
                }
            }, (int)5);
        }

        public void onServiceDisconnected(ComponentName componentName) {
            l.c((String)"TTAD.BinderPool", (String)"BinderPool......onServiceDisconnected");
        }

    };
    private final IBinder.DeathRecipient f = new IBinder.DeathRecipient(){

        public void binderDied() {
            aa.a((h)new h("binderDied"){

                public void run() {
                    l.d((String)"TTAD.BinderPool", (String)"binder died.");
                    a.this.a.asBinder().unlinkToDeath(a.this.f, 0);
                    a.this.a = null;
                    a.this.d();
                }
            }, (int)5);
        }

    };

    private a() {
        this.d();
    }

    public static a a() {
        return b;
    }

    private void d() {
        if (!b.c()) {
            return;
        }
        l.c((String)"TTAD.BinderPool", (String)"BinderPool......connectBinderPoolService");
        this.c();
    }

    /*
     * Exception decompiling
     */
    public IBinder a(int var1) {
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

    public void a(com.bytedance.sdk.openadsdk.multipro.aidl.b b2) {
        this.c = b2;
        if (this.a != null) {
            aa.a((h)new h("onServiceConnected2"){

                public void run() {
                    if (a.this.c != null) {
                        a.this.c.onServiceConnected();
                    }
                }
            }, (int)5);
        }
    }

    public void b() {
        try {
            Context context = o.a();
            context.startService(new Intent(context, BinderPoolService.class));
        }
        catch (Exception exception) {}
    }

    public void c() {
        try {
            Context context = o.a();
            context.bindService(new Intent(context, BinderPoolService.class), this.e, 1);
            this.d = System.currentTimeMillis();
        }
        catch (Throwable throwable) {}
    }

}

