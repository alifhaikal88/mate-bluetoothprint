/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Looper
 *  com.applovin.exoplayer2.ar
 *  com.applovin.exoplayer2.au
 *  com.applovin.exoplayer2.b.e
 *  com.applovin.exoplayer2.b.g
 *  com.applovin.exoplayer2.b.n
 *  com.applovin.exoplayer2.b.n$a
 *  com.applovin.exoplayer2.b.n$c
 *  com.applovin.exoplayer2.m.n
 *  java.lang.Object
 *  java.util.ArrayList
 */
package com.applovin.exoplayer2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.applovin.exoplayer2.ar;
import com.applovin.exoplayer2.au;
import com.applovin.exoplayer2.b.g;
import com.applovin.exoplayer2.b.h;
import com.applovin.exoplayer2.b.n;
import com.applovin.exoplayer2.f.k;
import com.applovin.exoplayer2.g.e;
import com.applovin.exoplayer2.g.f;
import com.applovin.exoplayer2.i.l;
import com.applovin.exoplayer2.i.m;
import com.applovin.exoplayer2.m.a.b;
import java.util.ArrayList;

public class n
implements au {
    private final Context a;
    private int b;
    private long c;
    private boolean d;
    private k e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;

    public n(Context context) {
        this.a = context;
        this.b = 0;
        this.c = 5000L;
        this.e = k.a;
    }

    protected h a(Context context, boolean bl, boolean bl2, boolean bl3) {
        com.applovin.exoplayer2.b.n n2 = new com.applovin.exoplayer2.b.n(com.applovin.exoplayer2.b.e.a((Context)context), (n.a)new n.c(new com.applovin.exoplayer2.b.f[0]), bl, bl2, (int)bl3);
        return n2;
    }

    /*
     * Exception decompiling
     */
    protected void a(Context var1, int var2, k var3, boolean var4, Handler var5, com.applovin.exoplayer2.m.n var6, long var7, ArrayList<ar> var9) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl190 : FAKE_TRY : trying to set 1 previously set to 0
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

    /*
     * Exception decompiling
     */
    protected void a(Context var1, int var2, k var3, boolean var4, h var5, Handler var6, g var7, ArrayList<ar> var8) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl153 : FAKE_TRY : trying to set 1 previously set to 0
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

    protected void a(Context context, int n2, ArrayList<ar> arrayList) {
        arrayList.add((Object)new b());
    }

    protected void a(Context context, Handler handler, int n2, ArrayList<ar> arrayList) {
    }

    protected void a(Context context, e e2, Looper looper, int n2, ArrayList<ar> arrayList) {
        arrayList.add((Object)new f(e2, looper));
    }

    protected void a(Context context, l l2, Looper looper, int n2, ArrayList<ar> arrayList) {
        arrayList.add((Object)new m(l2, looper));
    }

    public ar[] a(Handler handler, com.applovin.exoplayer2.m.n n2, g g2, l l2, e e2) {
        ArrayList arrayList = new ArrayList();
        this.a(this.a, this.b, this.e, this.d, handler, n2, this.c, (ArrayList<ar>)arrayList);
        h h2 = this.a(this.a, this.i, this.j, this.k);
        if (h2 != null) {
            this.a(this.a, this.b, this.e, this.d, h2, handler, g2, (ArrayList<ar>)arrayList);
        }
        this.a(this.a, l2, handler.getLooper(), this.b, (ArrayList<ar>)arrayList);
        this.a(this.a, e2, handler.getLooper(), this.b, (ArrayList<ar>)arrayList);
        this.a(this.a, this.b, (ArrayList<ar>)arrayList);
        this.a(this.a, handler, this.b, (ArrayList<ar>)arrayList);
        return (ar[])arrayList.toArray((Object[])new ar[0]);
    }
}

