/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ar
 *  com.applovin.exoplayer2.as
 *  com.applovin.exoplayer2.at
 *  com.applovin.exoplayer2.c.g
 *  com.applovin.exoplayer2.l.s
 *  java.io.IOException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Throwable
 */
package com.applovin.exoplayer2;

import com.applovin.exoplayer2.ar;
import com.applovin.exoplayer2.ar$-CC;
import com.applovin.exoplayer2.as;
import com.applovin.exoplayer2.at;
import com.applovin.exoplayer2.c.g;
import com.applovin.exoplayer2.h.x;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.s;
import com.applovin.exoplayer2.p;
import com.applovin.exoplayer2.v;
import com.applovin.exoplayer2.w;
import java.io.IOException;

public abstract class e
implements ar,
as {
    private final int a;
    private final w b;
    private at c;
    private int d;
    private int e;
    private x f;
    private v[] g;
    private long h;
    private long i;
    private long j;
    private boolean k;
    private boolean l;

    public e(int n2) {
        this.a = n2;
        this.b = new w();
        this.j = Long.MIN_VALUE;
    }

    public final int a() {
        return this.a;
    }

    protected final int a(w w2, g g2, int n2) {
        int n3 = a.b(this.f).a(w2, g2, n2);
        if (n3 == -4) {
            if (g2.c()) {
                this.j = Long.MIN_VALUE;
                if (this.k) {
                    return -4;
                }
                return -3;
            }
            g2.d += this.h;
            this.j = Math.max((long)this.j, (long)g2.d);
            return n3;
        }
        if (n3 == -5) {
            v v2 = a.b(w2.b);
            if (v2.p != Long.MAX_VALUE) {
                w2.b = v2.a().a(v2.p + this.h).a();
            }
        }
        return n3;
    }

    protected final p a(Throwable throwable, v v2, int n2) {
        return this.a(throwable, v2, false, n2);
    }

    /*
     * Exception decompiling
     */
    protected final p a(Throwable var1, v var2, boolean var3, int var4) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl31 : ALOAD_1 : trying to set 1 previously set to 0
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

    public /* synthetic */ void a(float f2, float f3) {
        ar$-CC.$default$a(this, f2, f3);
    }

    public final void a(int n2) {
        this.d = n2;
    }

    public void a(int n2, Object object) throws p {
    }

    public final void a(long l2) throws p {
        this.k = false;
        this.i = l2;
        this.j = l2;
        this.a(l2, false);
    }

    protected void a(long l2, boolean bl) throws p {
    }

    public final void a(at at2, v[] arrv, x x2, long l2, boolean bl, boolean bl2, long l3, long l4) throws p {
        boolean bl3 = this.e == 0;
        a.b(bl3);
        this.c = at2;
        this.e = 1;
        this.i = l2;
        this.a(bl, bl2);
        this.a(arrv, x2, l3, l4);
        this.a(l2, bl);
    }

    protected void a(boolean bl, boolean bl2) throws p {
    }

    protected void a(v[] arrv, long l2, long l3) throws p {
    }

    public final void a(v[] arrv, x x2, long l2, long l3) throws p {
        a.b(true ^ this.k);
        this.f = x2;
        if (this.j == Long.MIN_VALUE) {
            this.j = l2;
        }
        this.g = arrv;
        this.h = l3;
        this.a(arrv, l2, l3);
    }

    protected int b(long l2) {
        return a.b(this.f).a(l2 - this.h);
    }

    public final as b() {
        return this;
    }

    public s c() {
        return null;
    }

    public final int d_() {
        return this.e;
    }

    public final void e() throws p {
        int n2 = this.e;
        int n3 = 1;
        if (n2 != n3) {
            n3 = 0;
        }
        a.b((boolean)n3);
        this.e = 2;
        this.p();
    }

    public final x f() {
        return this.f;
    }

    public final boolean g() {
        return this.j == Long.MIN_VALUE;
    }

    public final long h() {
        return this.j;
    }

    public final void i() {
        this.k = true;
    }

    public final boolean j() {
        return this.k;
    }

    public final void k() throws IOException {
        a.b(this.f).c();
    }

    public final void l() {
        boolean bl = this.e == 2;
        a.b(bl);
        this.e = 1;
        this.q();
    }

    public final void m() {
        int n2 = this.e;
        int n3 = 1;
        if (n2 != n3) {
            n3 = 0;
        }
        a.b((boolean)n3);
        this.b.a();
        this.e = 0;
        this.f = null;
        this.g = null;
        this.k = false;
        this.r();
    }

    public final void n() {
        boolean bl = this.e == 0;
        a.b(bl);
        this.b.a();
        this.s();
    }

    public int o() throws p {
        return 0;
    }

    protected void p() throws p {
    }

    protected void q() {
    }

    protected void r() {
    }

    protected void s() {
    }

    protected final w t() {
        this.b.a();
        return this.b;
    }

    protected final v[] u() {
        return a.b(this.g);
    }

    protected final at v() {
        return a.b(this.c);
    }

    protected final int w() {
        return this.d;
    }

    protected final boolean x() {
        if (this.g()) {
            return this.k;
        }
        return a.b(this.f).b();
    }
}

