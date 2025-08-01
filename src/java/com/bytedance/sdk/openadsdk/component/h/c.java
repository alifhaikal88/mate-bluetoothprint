/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.ViewGroup
 *  android.widget.FrameLayout
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$a
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bytedance.sdk.openadsdk.component.h;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.d.b.o;
import com.bytedance.sdk.openadsdk.component.h.b;
import com.bytedance.sdk.openadsdk.core.b.a;
import com.bytedance.sdk.openadsdk.core.model.q;

public class c
implements a.a {
    private Context a;
    private FrameLayout b;
    private q c;
    private b d;

    public c(Context context) {
        this.a = context.getApplicationContext();
    }

    public void a(int n2) {
        if (this.d != null) {
            o.a a2 = new o.a();
            a2.a(this.g());
            a2.c(this.i());
            a2.b(this.h());
            a2.c(n2);
            a2.d(this.d.g());
            this.d.a(a2);
        }
    }

    public void a(FrameLayout frameLayout, q q2) {
        this.b = frameLayout;
        this.c = q2;
        this.d = new b(this.a, (ViewGroup)frameLayout, q2);
    }

    public void a(c.a a2) {
        b b2 = this.d;
        if (b2 != null) {
            b2.a(a2);
        }
    }

    /*
     * Exception decompiling
     */
    public boolean a() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl14 : ALOAD_1 : trying to set 1 previously set to 0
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

    public boolean b() {
        b b2 = this.d;
        return b2 != null && b2.l() != null && this.d.l().f();
    }

    public boolean c() {
        b b2 = this.d;
        return b2 != null && b2.l() != null && this.d.l().g();
    }

    public void d() {
        try {
            if (this.b()) {
                this.d.a();
                return;
            }
        }
        catch (Throwable throwable) {
            Object[] arrobject = new Object[2];
            arrobject[0] = "open_ad";
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AppOpenVideoManager onPause throw Exception :");
            stringBuilder.append(throwable.getMessage());
            arrobject[1] = stringBuilder.toString();
            l.d("TTAppOpenVideoManager", arrobject);
        }
    }

    public void e() {
        b b2 = this.d;
        if (b2 != null) {
            b2.b();
        }
    }

    public void f() {
        b b2 = this.d;
        if (b2 == null) {
            return;
        }
        this.a = null;
        b2.c();
        this.d = null;
    }

    public long g() {
        b b2 = this.d;
        if (b2 != null) {
            return b2.e();
        }
        return 0L;
    }

    @Override
    public long getVideoProgress() {
        return this.g();
    }

    public long h() {
        b b2 = this.d;
        if (b2 != null) {
            return b2.f();
        }
        return 0L;
    }

    public long i() {
        b b2 = this.d;
        if (b2 != null) {
            return b2.h() + this.d.f();
        }
        return 0L;
    }
}

