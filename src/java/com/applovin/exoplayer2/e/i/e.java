/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$b
 *  com.applovin.exoplayer2.l.x
 *  java.io.IOException
 *  java.lang.Object
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.d;
import com.applovin.exoplayer2.e.h;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.e$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.e.i.f;
import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.l;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.x;
import com.applovin.exoplayer2.l.y;
import java.io.IOException;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class e
implements h {
    public static final l a = e$$ExternalSyntheticLambda0.INSTANCE;
    private final int b;
    private final f c;
    private final y d;
    private final y e;
    private final x f;
    private j g;
    private long h;
    private long i;
    private int j;
    private boolean k;
    private boolean l;
    private boolean m;

    public static /* synthetic */ h[] $r8$lambda$GMyNRC-Av_5cGJyHn2R5MKloaRk() {
        return arrh = new h[]{new e()};
    }

    public e() {
        this(0);
    }

    public e(int n2) {
        y y2;
        if ((n2 & 2) != 0) {
            n2 |= 1;
        }
        this.b = n2;
        this.c = new f(true);
        this.d = new y(2048);
        this.j = -1;
        this.i = -1L;
        this.e = y2 = new y(10);
        this.f = new x(y2.d());
    }

    private static int a(int n2, long l2) {
        return (int)(1000000L * (long)(n2 * 8) / l2);
    }

    private void a(long l2, boolean bl) {
        if (this.m) {
            return;
        }
        boolean bl2 = (1 & this.b) != 0 && this.j > 0;
        if (bl2 && this.c.c() == -9223372036854775807L && !bl) {
            return;
        }
        if (bl2 && this.c.c() != -9223372036854775807L) {
            j j2 = this.g;
            int n2 = 2 & this.b;
            boolean bl3 = false;
            if (n2 != 0) {
                bl3 = true;
            }
            j2.a(this.b(l2, bl3));
        } else {
            this.g.a((v)new v.b(-9223372036854775807L));
        }
        this.m = true;
    }

    private int b(i i2) throws IOException {
        int n2 = 0;
        do {
            i2.d(this.e.d(), 0, 10);
            this.e.d(0);
            if (this.e.m() != 4801587) {
                i2.a();
                i2.c(n2);
                if (this.i == -1L) {
                    this.i = n2;
                }
                return n2;
            }
            this.e.e(3);
            int n3 = this.e.v();
            n2 += n3 + 10;
            i2.c(n3);
        } while (true);
    }

    private v b(long l2, boolean bl) {
        int n2 = e.a(this.j, this.c.c());
        d d2 = new d(l2, this.i, n2, this.j, bl);
        return d2;
    }

    /*
     * Exception decompiling
     */
    private void c(i var1) throws IOException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl93.1 : ILOAD : trying to set 1 previously set to 0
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
    public int a(i i2, u u2) throws IOException {
        int n2;
        a.a(this.g);
        long l2 = i2.d();
        int n3 = this.b;
        boolean bl = (n3 & 2) != 0 || (n3 & 1) != 0 && l2 != -1L;
        if (bl) {
            this.c(i2);
        }
        boolean bl2 = (n2 = i2.a(this.d.d(), 0, 2048)) == -1;
        this.a(l2, bl2);
        if (bl2) {
            return -1;
        }
        this.d.d(0);
        this.d.c(n2);
        if (!this.l) {
            this.c.a(this.h, 4);
            this.l = true;
        }
        this.c.a(this.d);
        return 0;
    }

    @Override
    public void a(long l2, long l3) {
        this.l = false;
        this.c.a();
        this.h = l3;
    }

    @Override
    public void a(j j2) {
        this.g = j2;
        this.c.a(j2, new ad.d(0, 1));
        j2.a();
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public boolean a(i i2) throws IOException {
        int n2;
        int n3 = n2 = this.b(i2);
        int n4 = 0;
        int n5 = 0;
        do {
            int n6;
            block7 : {
                block6 : {
                    block5 : {
                        i2.d(this.e.d(), 0, 2);
                        this.e.d(0);
                        if (f.a(this.e.i())) break block5;
                        i2.a();
                        i2.c(++n3);
                        break block6;
                    }
                    if (++n4 >= 4 && n5 > 188) {
                        return true;
                    }
                    i2.d(this.e.d(), 0, 4);
                    this.f.a(14);
                    n6 = this.f.c(13);
                    if (n6 > 6) break block7;
                    i2.a();
                    i2.c(++n3);
                }
                n4 = 0;
                n5 = 0;
                continue;
            }
            i2.c(n6 - 6);
            n5 += n6;
        } while (n3 - n2 < 8192);
        return false;
    }

    @Override
    public void c() {
    }
}

