/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.widget.ImageView
 *  com.bytedance.sdk.component.b.a.d
 *  com.bytedance.sdk.component.b.a.j
 *  com.bytedance.sdk.component.d.i
 *  com.bytedance.sdk.component.d.j
 *  com.bytedance.sdk.component.d.o
 *  com.bytedance.sdk.component.d.u
 *  com.bytedance.sdk.component.f.a
 *  com.bytedance.sdk.component.f.a$a
 *  com.bytedance.sdk.openadsdk.core.o
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.TimeUnit
 */
package com.bytedance.sdk.openadsdk.k;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.d.i;
import com.bytedance.sdk.component.d.o;
import com.bytedance.sdk.component.d.u;
import com.bytedance.sdk.component.f.a;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.f.d;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.concurrent.TimeUnit;

public class c {
    private static volatile c a;
    private final Context b;
    private final a c;
    private com.bytedance.sdk.openadsdk.k.a.c d;

    private c(Context context) {
        a a2;
        Context context2 = context == null ? com.bytedance.sdk.openadsdk.core.o.a() : context.getApplicationContext();
        this.b = context2;
        this.c = a2 = new a.a().a(10000L, TimeUnit.MILLISECONDS).b(10000L, TimeUnit.MILLISECONDS).c(10000L, TimeUnit.MILLISECONDS).a(true).a();
        com.bytedance.sdk.component.b.a.d d2 = a2.e().a();
        if (d2 != null) {
            d2.a(32);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static c a() {
        if (a != null) return a;
        Class<c> class_ = c.class;
        synchronized (c.class) {
            if (a != null) return a;
            a = new c(com.bytedance.sdk.openadsdk.core.o.a());
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    private void d() {
        if (this.d == null) {
            this.d = new com.bytedance.sdk.openadsdk.k.a.c();
        }
    }

    public void a(int n2, final ImageView imageView, final q q2) {
        d.a(q2.f()).a(n2).b(n2).d(ad.d(com.bytedance.sdk.openadsdk.core.o.a())).c(ad.c(com.bytedance.sdk.openadsdk.core.o.a())).a(u.b).a(com.bytedance.sdk.openadsdk.f.c.a(q2, q2.f(), imageView));
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener(){

                /*
                 * Exception decompiling
                 */
                public void onClick(View var1) {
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
        }
    }

    public void a(n n2, ImageView imageView, q q2) {
        if (n2 != null && !TextUtils.isEmpty((CharSequence)n2.a()) && imageView != null) {
            d.a(n2).a(u.b).a(com.bytedance.sdk.openadsdk.f.c.a(q2, n2.a(), imageView));
        }
    }

    public void a(String string, int n2, int n3, ImageView imageView, q q2) {
        d.a(string).a(n2).b(n3).d(ad.d(com.bytedance.sdk.openadsdk.core.o.a())).c(ad.c(com.bytedance.sdk.openadsdk.core.o.a())).a(u.b).a(com.bytedance.sdk.openadsdk.f.c.a(q2, string, imageView));
    }

    public a b() {
        return this.c;
    }

    public com.bytedance.sdk.openadsdk.k.a.c c() {
        this.d();
        return this.d;
    }

}

