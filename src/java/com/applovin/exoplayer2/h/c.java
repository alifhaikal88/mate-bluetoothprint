/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.exoplayer2.e.h
 *  com.applovin.exoplayer2.e.i
 *  com.applovin.exoplayer2.e.j
 *  com.applovin.exoplayer2.e.l
 *  com.applovin.exoplayer2.e.u
 *  com.applovin.exoplayer2.k.g
 *  com.applovin.exoplayer2.l.a
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.exoplayer2.h;

import android.net.Uri;
import com.applovin.exoplayer2.e.f.d;
import com.applovin.exoplayer2.e.h;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.l;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.h.s;
import com.applovin.exoplayer2.k.g;
import com.applovin.exoplayer2.l.a;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class c
implements s {
    private final l a;
    private h b;
    private i c;

    public c(l l2) {
        this.a = l2;
    }

    @Override
    public int a(u u2) throws IOException {
        return ((h)a.b((Object)this.b)).a((i)a.b((Object)this.c), u2);
    }

    @Override
    public void a() {
        h h2 = this.b;
        if (h2 != null) {
            h2.c();
            this.b = null;
        }
        this.c = null;
    }

    @Override
    public void a(long l2, long l3) {
        ((h)a.b((Object)this.b)).a(l2, l3);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void a(g var1, Uri var2, Map<String, List<String>> var3, long var4, long var6, j var8) throws IOException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl110 : ICONST_1 : trying to set 1 previously set to 0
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

    @Override
    public void b() {
        h h2 = this.b;
        if (h2 instanceof d) {
            ((d)h2).a();
        }
    }

    @Override
    public long c() {
        i i2 = this.c;
        if (i2 != null) {
            return i2.c();
        }
        return -1L;
    }
}

