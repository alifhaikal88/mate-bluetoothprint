/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.content.res.Configuration
 *  android.os.Bundle
 *  android.view.KeyEvent
 *  android.view.MotionEvent
 *  android.window.OnBackInvokedCallback
 *  android.window.OnBackInvokedDispatcher
 *  com.applovin.impl.adview.activity.b.a
 *  com.applovin.impl.adview.activity.b.a$a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.b
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinAdDisplayListener
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.adview;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.applovin.impl.adview.activity.b.a;
import com.applovin.impl.adview.l;
import com.applovin.impl.adview.q;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.concurrent.atomic.AtomicBoolean;

public class AppLovinFullscreenActivity
extends Activity
implements l {
    public static q parentInterstitialWrapper;
    private o a;
    private com.applovin.impl.adview.activity.b.a b;
    private final AtomicBoolean c = new AtomicBoolean(true);
    private com.applovin.impl.adview.activity.a d;
    private a e;
    private boolean f;

    private void a() {
        com.applovin.impl.adview.activity.b.a a2 = this.b;
        if (a2 != null) {
            a2.l();
        }
        if (w.d((Context)this.getApplicationContext())) {
            super.onBackPressed();
        }
    }

    @Override
    public void dismiss() {
        com.applovin.impl.adview.activity.b.a a2;
        if (h.l() && this.e != null) {
            this.getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback((OnBackInvokedCallback)this.e);
            this.e = null;
        }
        if ((a2 = this.b) != null) {
            a2.h();
            return;
        }
        this.finish();
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.applovin", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void onBackPressed() {
        this.a();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        com.applovin.impl.adview.activity.b.a a2 = this.b;
        if (a2 != null) {
            a2.a(configuration);
        }
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinFullscreenActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_AppLovinFullscreenActivity_onCreate_553636955f8a122ebf5c3419d76c3f1f(bundle);
    }

    /*
     * Exception decompiling
     */
    protected void onDestroy() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl12.1 : ALOAD_0 : trying to set 1 previously set to 0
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

    public boolean onKeyDown(int n2, KeyEvent keyEvent) {
        com.applovin.impl.adview.activity.b.a a2 = this.b;
        if (a2 != null) {
            a2.a(n2, keyEvent);
        }
        return super.onKeyDown(n2, keyEvent);
    }

    protected void onPause() {
        super.onPause();
        com.applovin.impl.adview.activity.b.a a2 = this.b;
        if (a2 != null) {
            a2.g();
        }
    }

    protected void onResume() {
        com.applovin.impl.adview.activity.b.a a2;
        try {
            super.onResume();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            this.a.F();
            if (y.a()) {
                this.a.F().b("AppLovinFullscreenActivity", "Error was encountered in onResume().", illegalArgumentException);
            }
            this.a.ag().a("AppLovinFullscreenActivity", "onResume", illegalArgumentException);
            this.dismiss();
            return;
        }
        if (!this.c.get() && (a2 = this.b) != null) {
            a2.f();
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        o o2 = this.a;
        if (o2 != null) {
            bundle.putBoolean("com.applovin.dismiss_on_restore", ((Boolean)o2.a(b.gp)).booleanValue());
        }
    }

    protected void onStop() {
        super.onStop();
        com.applovin.impl.adview.activity.b.a a2 = this.b;
        if (a2 != null) {
            a2.j();
        }
    }

    public void onWindowFocusChanged(boolean bl) {
        if (this.b != null) {
            if (!this.c.getAndSet(false) || this.b instanceof com.applovin.impl.adview.activity.b.e) {
                this.b.c(bl);
            }
            if (bl) {
                com.applovin.impl.sdk.utils.b.a((boolean)this.f, (Activity)this);
            }
        }
        super.onWindowFocusChanged(bl);
    }

    /*
     * Exception decompiling
     */
    protected void safedk_AppLovinFullscreenActivity_onCreate_553636955f8a122ebf5c3419d76c3f1f(Bundle var1) {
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

    public void setPresenter(com.applovin.impl.adview.activity.b.a a2) {
        this.b = a2;
    }

    private static class a
    implements OnBackInvokedCallback {
        private final Runnable a;

        protected a(Runnable runnable) {
            this.a = runnable;
        }

        public void onBackInvoked() {
            this.a.run();
        }
    }

}

