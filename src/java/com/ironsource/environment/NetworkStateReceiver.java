/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.net.ConnectivityManager
 *  android.os.Bundle
 *  com.ironsource.environment.j
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.ironsource.environment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.Bundle;
import com.ironsource.environment.j;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.safedk.android.utils.Logger;

public class NetworkStateReceiver
extends BroadcastReceiver {
    private ConnectivityManager a;
    private j b;
    private boolean c = false;

    public NetworkStateReceiver(Context context, j j2) {
        this.b = j2;
        if (context != null) {
            this.a = (ConnectivityManager)context.getSystemService("connectivity");
        }
        this.a();
    }

    /*
     * Exception decompiling
     */
    private boolean a() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl27 : ILOAD_1 : trying to set 1 previously set to 0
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

    public void onReceive(Context context, Intent intent) {
        Logger.d((String)"IronSource|SafeDK: Execution> Lcom/ironsource/environment/NetworkStateReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        this.safedk_NetworkStateReceiver_onReceive_3db8d87dad7261887215522bb519f353(context, intent);
    }

    public void safedk_NetworkStateReceiver_onReceive_3db8d87dad7261887215522bb519f353(Context context, Intent intent) {
        if (intent != null) {
            if (intent.getExtras() == null) {
                return;
            }
            if (this.a()) {
                IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new Runnable(this){
                    private /* synthetic */ NetworkStateReceiver a;
                    {
                        this.a = networkStateReceiver;
                    }

                    public final void run() {
                        if (this.a.b != null) {
                            this.a.b.a(this.a.c);
                        }
                    }
                });
            }
        }
    }

}

