/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.AudioTrack
 *  android.os.SystemClock
 *  com.applovin.exoplayer2.b.i
 *  com.applovin.exoplayer2.h
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 *  java.lang.reflect.Method
 */
package com.applovin.exoplayer2.b;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.applovin.exoplayer2.b.i;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.l.ai;
import java.lang.reflect.Method;

final class j {
    private long A;
    private long B;
    private long C;
    private boolean D;
    private long E;
    private long F;
    private final a a;
    private final long[] b;
    private AudioTrack c;
    private int d;
    private int e;
    private i f;
    private int g;
    private boolean h;
    private long i;
    private float j;
    private boolean k;
    private long l;
    private long m;
    private Method n;
    private long o;
    private boolean p;
    private boolean q;
    private long r;
    private long s;
    private long t;
    private long u;
    private int v;
    private int w;
    private long x;
    private long y;
    private long z;

    /*
     * Exception decompiling
     */
    public j(a var1) {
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

    private void a(long l2, long l3) {
        i i2 = (i)com.applovin.exoplayer2.l.a.b((Object)this.f);
        if (!i2.a(l2)) {
            return;
        }
        long l4 = i2.e();
        long l5 = i2.f();
        if (Math.abs((long)(l4 - l2)) > 5000000L) {
            this.a.b(l5, l4, l2, l3);
            i2.a();
            return;
        }
        if (Math.abs((long)(this.h(l5) - l3)) > 5000000L) {
            this.a.a(l5, l4, l2, l3);
            i2.a();
            return;
        }
        i2.b();
    }

    private static boolean a(int n) {
        return ai.a < 23 && (n == 5 || n == 6);
    }

    private void e() {
        long l2 = this.h();
        if (l2 == 0L) {
            return;
        }
        long l3 = System.nanoTime() / 1000L;
        if (l3 - this.m >= 30000L) {
            int n;
            long[] arrl = this.b;
            int n2 = this.v;
            arrl[n2] = l2 - l3;
            this.v = (n2 + 1) % 10;
            int n3 = this.w;
            if (n3 < 10) {
                this.w = n3 + 1;
            }
            this.m = l3;
            this.l = 0L;
            for (int i2 = 0; i2 < (n = this.w); ++i2) {
                this.l += this.b[i2] / (long)n;
            }
        }
        if (this.h) {
            return;
        }
        this.a(l3, l2);
        this.g(l3);
    }

    private void f() {
        this.l = 0L;
        this.w = 0;
        this.v = 0;
        this.m = 0L;
        this.C = 0L;
        this.F = 0L;
        this.k = false;
    }

    /*
     * Exception decompiling
     */
    private void g(long var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl59 : ALOAD_0 : trying to set 1 previously set to 0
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

    private boolean g() {
        return this.h && ((AudioTrack)com.applovin.exoplayer2.l.a.b((Object)this.c)).getPlayState() == 2 && this.i() == 0L;
    }

    private long h() {
        return this.h(this.i());
    }

    private long h(long l2) {
        return l2 * 1000000L / (long)this.g;
    }

    private long i() {
        AudioTrack audioTrack = (AudioTrack)com.applovin.exoplayer2.l.a.b((Object)this.c);
        if (this.x != -9223372036854775807L) {
            long l2 = (1000L * SystemClock.elapsedRealtime() - this.x) * (long)this.g / 1000000L;
            return Math.min((long)this.A, (long)(l2 + this.z));
        }
        int n = audioTrack.getPlayState();
        if (n == 1) {
            return 0L;
        }
        long l3 = 0xFFFFFFFFL & (long)audioTrack.getPlaybackHeadPosition();
        if (this.h) {
            if (n == 2 && l3 == 0L) {
                this.u = this.s;
            }
            l3 += this.u;
        }
        if (ai.a <= 29) {
            if (l3 == 0L && this.s > 0L && n == 3) {
                if (this.y == -9223372036854775807L) {
                    this.y = SystemClock.elapsedRealtime();
                }
                return this.s;
            }
            this.y = -9223372036854775807L;
        }
        if (this.s > l3) {
            this.t = 1L + this.t;
        }
        this.s = l3;
        return l3 + (this.t << 32);
    }

    public long a(boolean bl) {
        long l2;
        long l3;
        long l4;
        if (((AudioTrack)com.applovin.exoplayer2.l.a.b((Object)this.c)).getPlayState() == 3) {
            this.e();
        }
        long l5 = System.nanoTime() / 1000L;
        i i2 = (i)com.applovin.exoplayer2.l.a.b((Object)this.f);
        boolean bl2 = i2.c();
        if (bl2) {
            l3 = this.h(i2.f()) + ai.a((long)(l5 - i2.e()), (float)this.j);
        } else {
            l3 = this.w == 0 ? this.h() : l5 + this.l;
            if (!bl) {
                l3 = Math.max((long)0L, (long)(l3 - this.o));
            }
        }
        if (this.D != bl2) {
            this.F = this.C;
            this.E = this.B;
        }
        if ((l2 = l5 - this.F) < 1000000L) {
            long l6 = this.E + ai.a((long)l2, (float)this.j);
            long l7 = l2 * 1000L / 1000000L;
            l3 = (l3 * l7 + l6 * (1000L - l7)) / 1000L;
        }
        if (!this.k && l3 > (l4 = this.B)) {
            this.k = true;
            long l8 = ai.b((long)h.a((long)(l3 - l4)), (float)this.j);
            long l9 = System.currentTimeMillis() - h.a((long)l8);
            this.a.a(l9);
        }
        this.C = l5;
        this.B = l3;
        this.D = bl2;
        return l3;
    }

    public void a() {
        ((i)com.applovin.exoplayer2.l.a.b((Object)this.f)).d();
    }

    public void a(float f2) {
        this.j = f2;
        i i2 = this.f;
        if (i2 != null) {
            i2.d();
        }
    }

    public void a(AudioTrack audioTrack, boolean bl, int n, int n2, int n3) {
        boolean bl2;
        this.c = audioTrack;
        this.d = n2;
        this.e = n3;
        this.f = new i(audioTrack);
        this.g = audioTrack.getSampleRate();
        boolean bl3 = bl && j.a(n);
        this.h = bl3;
        this.q = bl2 = ai.d((int)n);
        long l2 = bl2 ? this.h(n3 / n2) : -9223372036854775807L;
        this.i = l2;
        this.s = 0L;
        this.t = 0L;
        this.u = 0L;
        this.p = false;
        this.x = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.r = 0L;
        this.o = 0L;
        this.j = 1.0f;
    }

    public boolean a(long l2) {
        boolean bl;
        int n = ((AudioTrack)com.applovin.exoplayer2.l.a.b((Object)this.c)).getPlayState();
        if (this.h) {
            if (n == 2) {
                this.p = false;
                return false;
            }
            if (n == 1 && this.i() == 0L) {
                return false;
            }
        }
        boolean bl2 = this.p;
        this.p = bl = this.f(l2);
        if (bl2 && !bl && n != 1) {
            this.a.a(this.e, h.a((long)this.i));
        }
        return true;
    }

    public int b(long l2) {
        int n = (int)(l2 - this.i() * (long)this.d);
        return this.e - n;
    }

    public boolean b() {
        return ((AudioTrack)com.applovin.exoplayer2.l.a.b((Object)this.c)).getPlayState() == 3;
    }

    public long c(long l2) {
        return h.a((long)this.h(l2 - this.i()));
    }

    public boolean c() {
        this.f();
        if (this.x == -9223372036854775807L) {
            ((i)com.applovin.exoplayer2.l.a.b((Object)this.f)).d();
            return true;
        }
        return false;
    }

    public void d() {
        this.f();
        this.c = null;
        this.f = null;
    }

    public boolean d(long l2) {
        return this.y != -9223372036854775807L && l2 > 0L && SystemClock.elapsedRealtime() - this.y >= 200L;
    }

    public void e(long l2) {
        this.z = this.i();
        this.x = 1000L * SystemClock.elapsedRealtime();
        this.A = l2;
    }

    public boolean f(long l2) {
        return l2 > this.i() || this.g();
        {
        }
    }

    public static interface a {
        public void a(int var1, long var2);

        public void a(long var1);

        public void a(long var1, long var3, long var5, long var7);

        public void b(long var1);

        public void b(long var1, long var3, long var5, long var7);
    }

}

