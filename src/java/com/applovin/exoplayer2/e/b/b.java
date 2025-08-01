/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.v
 *  com.applovin.exoplayer2.e.v$b
 *  java.io.IOException
 *  java.lang.IllegalStateException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 */
package com.applovin.exoplayer2.e.b;

import com.applovin.exoplayer2.e.b.a;
import com.applovin.exoplayer2.e.b.b$$ExternalSyntheticLambda0;
import com.applovin.exoplayer2.e.h;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.l;
import com.applovin.exoplayer2.e.m;
import com.applovin.exoplayer2.e.n;
import com.applovin.exoplayer2.e.o;
import com.applovin.exoplayer2.e.p;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.y;
import java.io.IOException;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class b
implements h {
    public static final l a = b$$ExternalSyntheticLambda0.INSTANCE;
    private final byte[] b = new byte[42];
    private final y c = new y(new byte[32768], 0);
    private final boolean d;
    private final m.a e;
    private j f;
    private x g;
    private int h;
    private com.applovin.exoplayer2.g.a i;
    private p j;
    private int k;
    private int l;
    private a m;
    private int n;
    private long o;

    public static /* synthetic */ h[] $r8$lambda$_y9Jkbs8S3-mXtIm_xf-7ijwlKg() {
        return arrh = new h[]{new b()};
    }

    public b() {
        this(0);
    }

    public b(int n2) {
        int n3 = 1;
        if ((n2 & n3) == 0) {
            n3 = 0;
        }
        this.d = n3;
        this.e = new m.a();
        this.h = 0;
    }

    /*
     * Exception decompiling
     */
    private long a(y var1, boolean var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl59 : ALOAD_1 : trying to set 1 previously set to 0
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

    private void a() {
        long l2 = 1000000L * this.o / (long)ai.a(this.j).e;
        ai.a(this.g).a(l2, 1, this.n, 0, null);
    }

    private int b(i i2, u u2) throws IOException {
        boolean bl;
        com.applovin.exoplayer2.l.a.b(this.g);
        com.applovin.exoplayer2.l.a.b(this.j);
        a a2 = this.m;
        if (a2 != null && a2.b()) {
            return this.m.a(i2, u2);
        }
        if (this.o == -1L) {
            this.o = m.a(i2, this.j);
            return 0;
        }
        int n2 = this.c.b();
        if (n2 < 32768) {
            int n3 = i2.a(this.c.d(), n2, 32768 - n2);
            bl = n3 == -1;
            if (!bl) {
                this.c.c(n2 + n3);
            } else if (this.c.a() == 0) {
                this.a();
                return -1;
            }
        } else {
            bl = false;
        }
        int n4 = this.c.c();
        int n5 = this.n;
        int n6 = this.k;
        if (n5 < n6) {
            y y2 = this.c;
            y2.e(Math.min((int)(n6 - n5), (int)y2.a()));
        }
        long l2 = this.a(this.c, bl);
        int n7 = this.c.c() - n4;
        this.c.d(n4);
        this.g.a(this.c, n7);
        this.n = n7 + this.n;
        if (l2 != -1L) {
            this.a();
            this.n = 0;
            this.o = l2;
        }
        if (this.c.a() < 16) {
            int n8 = this.c.a();
            System.arraycopy((Object)this.c.d(), (int)this.c.c(), (Object)this.c.d(), (int)0, (int)n8);
            this.c.d(0);
            this.c.c(n8);
        }
        return 0;
    }

    private v b(long l2, long l3) {
        com.applovin.exoplayer2.l.a.b(this.j);
        if (this.j.k != null) {
            return new o(this.j, l2);
        }
        if (l3 != -1L && this.j.j > 0L) {
            a a2;
            this.m = a2 = new a(this.j, this.l, l2, l3);
            return a2.a();
        }
        return new v.b(this.j.a());
    }

    private void b(i i2) throws IOException {
        this.i = n.b(i2, true ^ this.d);
        this.h = 1;
    }

    private void c(i i2) throws IOException {
        byte[] arrby = this.b;
        i2.d(arrby, 0, arrby.length);
        i2.a();
        this.h = 2;
    }

    private void d(i i2) throws IOException {
        n.b(i2);
        this.h = 3;
    }

    private void e(i i2) throws IOException {
        n.a a2 = new n.a(this.j);
        boolean bl = false;
        while (!bl) {
            bl = n.a(i2, a2);
            this.j = ai.a(a2.a);
        }
        com.applovin.exoplayer2.l.a.b(this.j);
        this.k = Math.max((int)this.j.c, (int)6);
        ai.a(this.g).a(this.j.a(this.b, this.i));
        this.h = 4;
    }

    private void f(i i2) throws IOException {
        this.l = n.c(i2);
        ai.a(this.f).a(this.b(i2.c(), i2.d()));
        this.h = 5;
    }

    @Override
    public int a(i i2, u u2) throws IOException {
        int n2 = this.h;
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 != 4) {
                            if (n2 == 5) {
                                return this.b(i2, u2);
                            }
                            throw new IllegalStateException();
                        }
                        this.f(i2);
                        return 0;
                    }
                    this.e(i2);
                    return 0;
                }
                this.d(i2);
                return 0;
            }
            this.c(i2);
            return 0;
        }
        this.b(i2);
        return 0;
    }

    @Override
    public void a(long l2, long l3) {
        long l4 = 0L;
        if (l2 == l4) {
            this.h = 0;
        } else {
            a a2 = this.m;
            if (a2 != null) {
                a2.a(l3);
            }
        }
        if (l3 != l4) {
            l4 = -1L;
        }
        this.o = l4;
        this.n = 0;
        this.c.a(0);
    }

    @Override
    public void a(j j2) {
        this.f = j2;
        this.g = j2.a(0, 1);
        j2.a();
    }

    @Override
    public boolean a(i i2) throws IOException {
        n.a(i2, false);
        return n.a(i2);
    }

    @Override
    public void c() {
    }
}

