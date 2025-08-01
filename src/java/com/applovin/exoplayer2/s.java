/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.Message
 *  android.os.SystemClock
 *  android.util.Pair
 *  com.applovin.exoplayer2.a.a
 *  com.applovin.exoplayer2.aa
 *  com.applovin.exoplayer2.ab
 *  com.applovin.exoplayer2.ab$e
 *  com.applovin.exoplayer2.ad
 *  com.applovin.exoplayer2.ae
 *  com.applovin.exoplayer2.af
 *  com.applovin.exoplayer2.ah
 *  com.applovin.exoplayer2.ah$c
 *  com.applovin.exoplayer2.ah$d
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.al
 *  com.applovin.exoplayer2.am
 *  com.applovin.exoplayer2.ao
 *  com.applovin.exoplayer2.ao$a
 *  com.applovin.exoplayer2.ao$b
 *  com.applovin.exoplayer2.ap
 *  com.applovin.exoplayer2.ar
 *  com.applovin.exoplayer2.ar$a
 *  com.applovin.exoplayer2.as
 *  com.applovin.exoplayer2.at
 *  com.applovin.exoplayer2.av
 *  com.applovin.exoplayer2.ba
 *  com.applovin.exoplayer2.ba$a
 *  com.applovin.exoplayer2.ba$c
 *  com.applovin.exoplayer2.common.a.aq
 *  com.applovin.exoplayer2.common.base.Supplier
 *  com.applovin.exoplayer2.g.a
 *  com.applovin.exoplayer2.g.a$a
 *  com.applovin.exoplayer2.h
 *  com.applovin.exoplayer2.h.ad
 *  com.applovin.exoplayer2.i.m
 *  com.applovin.exoplayer2.j.d
 *  com.applovin.exoplayer2.j.j
 *  com.applovin.exoplayer2.j.j$a
 *  com.applovin.exoplayer2.j.k
 *  com.applovin.exoplayer2.k.aa
 *  com.applovin.exoplayer2.k.b
 *  com.applovin.exoplayer2.k.d
 *  com.applovin.exoplayer2.k.j
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.ah
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.d
 *  com.applovin.exoplayer2.l.o
 *  com.applovin.exoplayer2.l.o$a
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.p
 *  com.applovin.exoplayer2.s$
 *  com.applovin.exoplayer2.s$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.s$$ExternalSyntheticLambda1
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.z
 *  java.io.IOException
 *  java.lang.Boolean
 *  java.lang.Comparable
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 *  java.util.Set
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.ae;
import com.applovin.exoplayer2.af;
import com.applovin.exoplayer2.ah;
import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.al;
import com.applovin.exoplayer2.am;
import com.applovin.exoplayer2.ao;
import com.applovin.exoplayer2.ap;
import com.applovin.exoplayer2.ar;
import com.applovin.exoplayer2.as;
import com.applovin.exoplayer2.at;
import com.applovin.exoplayer2.av;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.common.a.aq;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.common.base.Supplier;
import com.applovin.exoplayer2.d.f;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.h.n;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.h.x;
import com.applovin.exoplayer2.h.y;
import com.applovin.exoplayer2.h.z;
import com.applovin.exoplayer2.i.m;
import com.applovin.exoplayer2.j.j;
import com.applovin.exoplayer2.j.k;
import com.applovin.exoplayer2.k.aa;
import com.applovin.exoplayer2.k.j;
import com.applovin.exoplayer2.l.o;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.m;
import com.applovin.exoplayer2.s$;
import com.applovin.exoplayer2.v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
final class s
implements Handler.Callback,
ah.d,
ao.a,
n.a,
j.a,
m.a {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private int E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private int J;
    private g K;
    private long L;
    private int M;
    private boolean N;
    private com.applovin.exoplayer2.p O;
    private long P;
    private final ar[] a;
    private final Set<ar> b;
    private final as[] c;
    private final com.applovin.exoplayer2.j.j d;
    private final k e;
    private final com.applovin.exoplayer2.aa f;
    private final com.applovin.exoplayer2.k.d g;
    private final o h;
    private final HandlerThread i;
    private final Looper j;
    private final ba.c k;
    private final ba.a l;
    private final long m;
    private final boolean n;
    private final com.applovin.exoplayer2.m o;
    private final ArrayList<c> p;
    private final com.applovin.exoplayer2.l.d q;
    private final e r;
    private final af s;
    private final ah t;
    private final com.applovin.exoplayer2.z u;
    private final long v;
    private av w;
    private al x;
    private d y;
    private boolean z;

    public static /* synthetic */ void $r8$lambda$UVu6ogh3PiEYsDvWTB6P-eGQNC8(s s2, ao ao2) {
        s2.f(ao2);
    }

    public static /* synthetic */ Boolean $r8$lambda$twNzVbXUybsqAVx7nWSq2WUWTLc(s s2) {
        return s2.K();
    }

    public s(ar[] arrar, com.applovin.exoplayer2.j.j j2, k k2, com.applovin.exoplayer2.aa aa2, com.applovin.exoplayer2.k.d d2, int n2, boolean bl, com.applovin.exoplayer2.a.a a2, av av2, com.applovin.exoplayer2.z z2, long l2, boolean bl2, Looper looper, com.applovin.exoplayer2.l.d d3, e e2) {
        HandlerThread handlerThread;
        Looper looper2;
        al al2;
        this.r = e2;
        this.a = arrar;
        this.d = j2;
        this.e = k2;
        this.f = aa2;
        this.g = d2;
        this.E = n2;
        this.F = bl;
        this.w = av2;
        this.u = z2;
        this.v = l2;
        this.P = l2;
        this.A = bl2;
        this.q = d3;
        this.m = aa2.e();
        this.n = aa2.f();
        this.x = al2 = al.a((k)k2);
        this.y = new d(al2);
        this.c = new as[arrar.length];
        for (int i2 = 0; i2 < arrar.length; ++i2) {
            arrar[i2].a(i2);
            this.c[i2] = arrar[i2].b();
        }
        this.o = new com.applovin.exoplayer2.m(this, d3);
        this.p = new ArrayList();
        this.b = aq.b();
        this.k = new ba.c();
        this.l = new ba.a();
        j2.a((j.a)this, d2);
        this.N = true;
        Handler handler = new Handler(looper);
        this.s = new af(a2, handler);
        this.t = new ah((ah.d)this, a2, handler);
        this.i = handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        handlerThread.start();
        this.j = looper2 = handlerThread.getLooper();
        this.h = d3.a(looper2, (Handler.Callback)this);
    }

    private void A() {
        com.applovin.exoplayer2.ad ad2 = this.s.c();
        boolean bl = ad2 != null && ad2.f.h && this.A;
        this.B = bl;
    }

    private boolean B() {
        if (!this.J()) {
            return false;
        }
        if (this.B) {
            return false;
        }
        com.applovin.exoplayer2.ad ad2 = this.s.c();
        if (ad2 == null) {
            return false;
        }
        com.applovin.exoplayer2.ad ad3 = ad2.g();
        boolean bl = false;
        if (ad3 != null) {
            long l2 = this.L LCMP ad3.b();
            bl = false;
            if (l2 >= 0) {
                boolean bl2 = ad3.g;
                bl = false;
                if (bl2) {
                    bl = true;
                }
            }
        }
        return bl;
    }

    private boolean C() {
        ar[] arrar;
        com.applovin.exoplayer2.ad ad2 = this.s.d();
        if (!ad2.d) {
            return false;
        }
        for (int i2 = 0; i2 < (arrar = this.a).length; ++i2) {
            ar ar2 = arrar[i2];
            x x2 = ad2.c[i2];
            if (ar2.f() == x2) {
                if (x2 == null || ar2.g() || this.a(ar2, ad2)) continue;
                return false;
            }
            return false;
        }
        return true;
    }

    private void D() {
        boolean bl;
        this.D = bl = this.E();
        if (bl) {
            this.s.b().e(this.L);
        }
        this.G();
    }

    private boolean E() {
        if (!this.F()) {
            return false;
        }
        com.applovin.exoplayer2.ad ad2 = this.s.b();
        long l2 = this.d(ad2.e());
        long l3 = ad2 == this.s.c() ? ad2.b(this.L) : ad2.b(this.L) - ad2.f.b;
        return this.f.a(l3, l2, this.o.d().b);
    }

    private boolean F() {
        com.applovin.exoplayer2.ad ad2 = this.s.b();
        if (ad2 == null) {
            return false;
        }
        return ad2.e() != Long.MIN_VALUE;
    }

    private void G() {
        com.applovin.exoplayer2.ad ad2 = this.s.b();
        boolean bl = this.D || ad2 != null && ad2.a.f();
        if (bl != this.x.g) {
            this.x = this.x.a(bl);
        }
    }

    private void H() throws com.applovin.exoplayer2.p {
        this.a(new boolean[this.a.length]);
    }

    private long I() {
        return this.d(this.x.q);
    }

    private boolean J() {
        return this.x.l && this.x.m == 0;
    }

    private /* synthetic */ Boolean K() {
        return this.z;
    }

    private long a(ba ba2, Object object, long l2) {
        ba2.a(ba2.a((Object)object, (ba.a)this.l).c, this.k);
        if (this.k.g != -9223372036854775807L && this.k.e()) {
            if (!this.k.j) {
                return -9223372036854775807L;
            }
            return h.b((long)(this.k.d() - this.k.g)) - (l2 + this.l.c());
        }
        return -9223372036854775807L;
    }

    private long a(p.a a2, long l2, boolean bl) throws com.applovin.exoplayer2.p {
        boolean bl2 = this.s.c() != this.s.d();
        return this.a(a2, l2, bl2, bl);
    }

    private long a(p.a a2, long l2, boolean bl, boolean bl2) throws com.applovin.exoplayer2.p {
        com.applovin.exoplayer2.ad ad2;
        com.applovin.exoplayer2.ad ad3;
        this.j();
        this.C = false;
        if (bl2 || this.x.e == 3) {
            this.b(2);
        }
        for (ad2 = ad3 = this.s.c(); ad2 != null && !a2.equals(ad2.f.a); ad2 = ad2.g()) {
        }
        if (bl || ad3 != ad2 || ad2 != null && ad2.a(l2) < 0L) {
            ar[] arrar = this.a;
            int n2 = arrar.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                this.b(arrar[i2]);
            }
            if (ad2 != null) {
                while (this.s.c() != ad2) {
                    this.s.f();
                }
                this.s.a(ad2);
                ad2.c(0L);
                this.H();
            }
        }
        if (ad2 != null) {
            this.s.a(ad2);
            if (!ad2.d) {
                ad2.f = ad2.f.a(l2);
            } else if (ad2.e) {
                long l3 = ad2.a.b(l2);
                ad2.a.a(l3 - this.m, this.n);
                l2 = l3;
            }
            this.b(l2);
            this.D();
        } else {
            this.s.g();
            this.b(l2);
        }
        this.h(false);
        this.h.c(2);
        return l2;
    }

    private Pair<p.a, Long> a(ba ba2) {
        boolean bl = ba2.d();
        long l2 = 0L;
        if (bl) {
            return Pair.create((Object)al.a(), (Object)l2);
        }
        int n2 = ba2.b(this.F);
        Pair pair = ba2.a(this.k, this.l, n2, -9223372036854775807L);
        p.a a2 = this.s.a(ba2, pair.first, l2);
        long l3 = (Long)pair.second;
        if (a2.a()) {
            ba2.a(a2.a, this.l);
            if (a2.c == this.l.b(a2.b)) {
                l2 = this.l.f();
            }
            l3 = l2;
        }
        return Pair.create((Object)a2, (Object)l3);
    }

    /*
     * Exception decompiling
     */
    private static Pair<Object, Long> a(ba var0, g var1, boolean var2, int var3, boolean var4, ba.c var5, ba.a var6) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl100.1 : ACONST_NULL : trying to set 1 previously set to 0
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

    private al a(p.a a2, long l2, long l3, long l4, boolean bl, int n2) {
        k k2;
        ad ad2;
        com.applovin.exoplayer2.common.a.s<Object> s2;
        boolean bl2 = this.N || l2 != this.x.s || !a2.equals(this.x.b);
        this.N = bl2;
        this.A();
        ad ad3 = this.x.h;
        k k3 = this.x.i;
        com.applovin.exoplayer2.common.a.s s3 = this.x.j;
        if (this.t.a()) {
            com.applovin.exoplayer2.ad ad4 = this.s.c();
            ad ad5 = ad4 == null ? ad.a : ad4.h();
            k k4 = ad4 == null ? this.e : ad4.i();
            com.applovin.exoplayer2.common.a.s<com.applovin.exoplayer2.g.a> s4 = this.a(k4.c);
            if (ad4 != null && ad4.f.c != l3) {
                ad4.f = ad4.f.b(l3);
            }
            ad2 = ad5;
            k2 = k4;
            s2 = s4;
        } else {
            if (!a2.equals(this.x.b)) {
                ad3 = ad.a;
                k3 = this.e;
                s3 = com.applovin.exoplayer2.common.a.s.g();
            }
            ad2 = ad3;
            k2 = k3;
            s2 = s3;
        }
        if (bl) {
            this.y.b(n2);
        }
        return this.x.a(a2, l2, l3, l4, this.I(), ad2, k2, s2);
    }

    private com.applovin.exoplayer2.common.a.s<com.applovin.exoplayer2.g.a> a(com.applovin.exoplayer2.j.d[] arrd) {
        s.a<com.applovin.exoplayer2.g.a> a2 = new s.a<com.applovin.exoplayer2.g.a>();
        int n2 = arrd.length;
        boolean bl = false;
        for (int i2 = 0; i2 < n2; ++i2) {
            com.applovin.exoplayer2.j.d d2 = arrd[i2];
            if (d2 == null) continue;
            v v2 = d2.a(0);
            if (v2.j == null) {
                a2.b(new com.applovin.exoplayer2.g.a(new a.a[0]));
                continue;
            }
            a2.b(v2.j);
            bl = true;
        }
        if (bl) {
            return a2.a();
        }
        return com.applovin.exoplayer2.common.a.s.g();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private static f a(ba var0, al var1_1, g var2_2, af var3_3, int var4_4, boolean var5_5, ba.c var6_6, ba.a var7_7) {
        block26 : {
            block27 : {
                block21 : {
                    block25 : {
                        block23 : {
                            block24 : {
                                block22 : {
                                    block20 : {
                                        if (var0.d()) {
                                            return new f(al.a(), 0L, -9223372036854775807L, false, true, false);
                                        }
                                        var9_9 = var1_1.b;
                                        var10_10 = var9_9.a;
                                        var11_11 = s.a(var1_1, var7_7);
                                        var12_12 = !var1_1.b.a() && !var11_11 ? var1_1.s : var1_1.c;
                                        var14_13 = var12_12;
                                        if (var2_2 == null) break block20;
                                        var16_14 = -1;
                                        var54_15 = s.a(var0, var2_2, true, var4_4, var5_5, var6_6, var7_7);
                                        if (var54_15 == null) {
                                            var56_16 = var0.b(var5_5);
                                            var18_17 = var14_13;
                                            var58_18 = true;
                                            var55_19 = false;
                                            var57_20 = false;
                                        } else {
                                            if (var2_2.c == -9223372036854775807L) {
                                                var56_16 = var0.a((Object)var54_15.first, (ba.a)var7_7).c;
                                                var18_17 = var14_13;
                                                var55_19 = false;
                                            } else {
                                                var10_10 = var54_15.first;
                                                var18_17 = (Long)var54_15.second;
                                                var55_19 = true;
                                                var56_16 = -1;
                                            }
                                            var57_20 = var1_1.e == 4;
                                            var58_18 = false;
                                        }
                                        var23_21 = var55_19;
                                        var22_22 = var57_20;
                                        var21_23 = var58_18;
                                        var20_24 = var56_16;
                                        var17_25 = var9_9;
                                        break block21;
                                    }
                                    var16_14 = -1;
                                    if (!var1_1.a.d()) break block22;
                                    var49_26 = var0.b(var5_5);
                                    break block23;
                                }
                                if (var0.c(var10_10) != var16_14) break block24;
                                var50_27 = var1_1.a;
                                var51_28 = s.a(var6_6, var7_7, var4_4, var5_5, var10_10, var50_27, var0);
                                if (var51_28 == null) {
                                    var52_29 = var0.b(var5_5);
                                    var53_30 = true;
                                } else {
                                    var52_29 = var0.a((Object)var51_28, (ba.a)var7_7).c;
                                    var53_30 = false;
                                }
                                var20_24 = var52_29;
                                var21_23 = var53_30;
                                var18_17 = var14_13;
                                var17_25 = var9_9;
                                ** GOTO lbl86
                            }
                            if (var14_13 != -9223372036854775807L) break block25;
                            var49_26 = var0.a((Object)var10_10, (ba.a)var7_7).c;
                        }
                        var20_24 = var49_26;
                        var18_17 = var14_13;
                        var17_25 = var9_9;
                        ** GOTO lbl85
                    }
                    if (var11_11) {
                        var41_31 = var1_1.a;
                        var17_25 = var9_9;
                        var41_31.a(var17_25.a, var7_7);
                        if (var1_1.a.a((int)var7_7.c, (ba.c)var6_6).p == var1_1.a.c(var17_25.a)) {
                            var43_32 = var14_13 + var7_7.c();
                            var45_33 = var0.a(var6_6, var7_7, var0.a((Object)var10_10, (ba.a)var7_7).c, var43_32);
                            var46_34 = var45_33.first;
                            var47_35 = (Long)var45_33.second;
                            var10_10 = var46_34;
                            var18_17 = var47_35;
                        } else {
                            var18_17 = var14_13;
                        }
                        var20_24 = -1;
                        var23_21 = true;
                        var22_22 = false;
                        var21_23 = false;
                    } else {
                        var17_25 = var9_9;
                        var18_17 = var14_13;
                        var20_24 = -1;
lbl85: // 2 sources:
                        var21_23 = false;
lbl86: // 2 sources:
                        var22_22 = false;
                        var23_21 = false;
                    }
                }
                if (var20_24 != var16_14) {
                    var40_36 = var0.a(var6_6, var7_7, var20_24, -9223372036854775807L);
                    var10_10 = var40_36.first;
                    var18_17 = (Long)var40_36.second;
                    var24_37 = var3_3;
                    var25_38 = -9223372036854775807L;
                } else {
                    var24_37 = var3_3;
                    var25_38 = var18_17;
                }
                var27_39 = var24_37.a(var0, var10_10, var18_17);
                var28_40 = var27_39.e == var16_14 || var17_25.e != var16_14 && var27_39.b >= var17_25.e;
                var29_41 = var17_25.a.equals(var10_10);
                var30_42 = var29_41 != false && var17_25.a() == false && var27_39.a() == false && var28_40 != false;
                var0.a(var10_10, var7_7);
                var32_43 = false;
                if (!var29_41) break block26;
                var32_43 = false;
                if (var11_11) break block26;
                var37_44 = var14_13 LCMP var25_38;
                var32_43 = false;
                if (var37_44 != false) break block26;
                if (var27_39.a() && var7_7.e(var27_39.b)) break block27;
                var38_45 = var17_25.a();
                var32_43 = false;
                if (!var38_45) break block26;
                var39_46 = var7_7.e(var17_25.b);
                var32_43 = false;
                if (!var39_46) break block26;
            }
            var32_43 = true;
        }
        if (var30_42 || var32_43) {
            var27_39 = var17_25;
        }
        if (var27_39.a()) {
            if (var27_39.equals(var17_25)) {
                var18_17 = var1_1.s;
            } else {
                var0.a(var27_39.a, var7_7);
                var18_17 = var27_39.c == var7_7.b(var27_39.b) ? var7_7.f() : 0L;
            }
        }
        var33_47 = var18_17;
        return new f(var27_39, var33_47, var25_38, var22_22, var21_23, var23_21);
    }

    static Object a(ba.c c2, ba.a a2, int n2, boolean bl, Object object, ba ba2, ba ba3) {
        int n3 = ba2.c(object);
        int n4 = ba2.c();
        int n5 = n3;
        int n6 = -1;
        for (int i2 = 0; i2 < n4 && n6 == -1 && (n5 = ba2.a(n5, a2, c2, n2, bl)) != -1; ++i2) {
            n6 = ba3.c(ba2.a(n5));
        }
        if (n6 == -1) {
            return null;
        }
        return ba3.a(n6);
    }

    @Override
    private void a(float f2) {
        for (com.applovin.exoplayer2.ad ad2 = this.s.c(); ad2 != null; ad2 = ad2.g()) {
            for (com.applovin.exoplayer2.j.d d2 : ad2.i().c) {
                if (d2 == null) continue;
                d2.a(f2);
            }
        }
    }

    private void a(int n2, boolean bl) throws com.applovin.exoplayer2.p {
        ar ar2 = this.a[n2];
        if (s.c(ar2)) {
            return;
        }
        com.applovin.exoplayer2.ad ad2 = this.s.d();
        boolean bl2 = ad2 == this.s.c();
        k k2 = ad2.i();
        at at2 = k2.b[n2];
        v[] arrv = s.a(k2.c[n2]);
        boolean bl3 = this.J() && this.x.e == 3;
        boolean bl4 = !bl && bl3;
        this.J = 1 + this.J;
        this.b.add((Object)ar2);
        ar2.a(at2, arrv, ad2.c[n2], this.L, bl4, bl2, ad2.b(), ad2.a());
        ar2.a(11, (Object)new ar.a(){

            public void a() {
                s.this.h.c(2);
            }

            public void a(long l2) {
                if (l2 >= 2000L) {
                    s.this.H = true;
                }
            }
        });
        this.o.a(ar2);
        if (bl3) {
            ar2.e();
        }
    }

    private void a(long l2, long l3) {
        this.h.d(2);
        this.h.a(2, l2 + l3);
    }

    private void a(am am2, float f2, boolean bl, boolean bl2) throws com.applovin.exoplayer2.p {
        if (bl) {
            if (bl2) {
                this.y.a(1);
            }
            this.x = this.x.a(am2);
        }
        this.a(am2.b);
        for (ar ar2 : this.a) {
            if (ar2 == null) continue;
            ar2.a(f2, am2.b);
        }
    }

    private void a(am am2, boolean bl) throws com.applovin.exoplayer2.p {
        this.a(am2, am2.b, true, bl);
    }

    @Override
    private void a(ar ar2) throws com.applovin.exoplayer2.p {
        if (ar2.d_() == 2) {
            ar2.l();
        }
    }

    private void a(ar ar2, long l2) {
        ar2.i();
        if (ar2 instanceof m) {
            ((m)ar2).c(l2);
        }
    }

    @Override
    private void a(av av2) {
        this.w = av2;
    }

    private void a(ba ba2, ba ba3) {
        if (ba2.d() && ba3.d()) {
            return;
        }
        for (int i2 = -1 + this.p.size(); i2 >= 0; --i2) {
            if (s.a((c)this.p.get(i2), ba2, ba3, this.E, this.F, this.k, this.l)) continue;
            ((c)this.p.get((int)i2)).a.a(false);
            this.p.remove(i2);
        }
        Collections.sort(this.p);
    }

    private void a(ba ba2, p.a a2, ba ba3, p.a a3, long l2) {
        if (!ba2.d() && this.a(ba2, a2)) {
            ba2.a(ba2.a((Object)a2.a, (ba.a)this.l).c, this.k);
            this.u.a((ab.e)com.applovin.exoplayer2.l.ai.a((Object)this.k.l));
            if (l2 != -9223372036854775807L) {
                this.u.a(this.a(ba2, a2.a, l2));
                return;
            }
            Object object = this.k.b;
            boolean bl = ba3.d();
            Object object2 = null;
            if (!bl) {
                object2 = ba3.a((int)ba3.a((Object)a3.a, (ba.a)this.l).c, (ba.c)this.k).b;
            }
            if (!com.applovin.exoplayer2.l.ai.a(object2, (Object)object)) {
                this.u.a(-9223372036854775807L);
            }
            return;
        }
        if (this.o.d().b != this.x.n.b) {
            this.o.a(this.x.n);
        }
    }

    private static void a(ba ba2, c c2, ba.c c3, ba.a a2) {
        int n2 = ba2.a((int)ba2.a((Object)c2.d, (ba.a)a2).c, (ba.c)c3).q;
        Object object = ba2.a((int)n2, (ba.a)a2, (boolean)true).b;
        long l2 = a2.d != -9223372036854775807L ? a2.d - 1L : Long.MAX_VALUE;
        c2.a(n2, l2, object);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void a(ba var1_1, boolean var2_2) throws com.applovin.exoplayer2.p {
        block17 : {
            var3_3 = s.a(var1_1, this.x, this.K, this.s, this.E, this.F, this.k, this.l);
            var4_4 = var3_3.a;
            var5_5 = var3_3.c;
            var7_6 = var3_3.d;
            var8_7 = var3_3.b;
            var10_8 = !this.x.b.equals(var4_4) || var8_7 != this.x.s;
            var11_9 = 3;
            var12_10 = -9223372036854775807L;
            if (var3_3.e) {
                if (this.x.e != 1) {
                    this.b(4);
                }
                this.a(false, false, false, true);
            }
            if (var10_8) ** GOTO lbl22
            var22_11 = this.s;
            var23_12 = this.L;
            var25_13 = this.t();
            try {
                block16 : {
                    if (!var22_11.a(var1_1, var23_12, var25_13)) {
                        this.f(false);
                    }
                    break block16;
lbl22: // 1 sources:
                    if (!var1_1.d()) {
                        for (var36_14 = this.s.c(); var36_14 != null; var36_14 = var36_14.g()) {
                            if (!var36_14.f.a.equals(var4_4)) continue;
                            var36_14.f = this.s.a(var1_1, var36_14.f);
                            var36_14.j();
                        }
                        var8_7 = var37_15 = this.a(var4_4, var8_7, var7_6);
                    }
                }
                var27_16 = this.x.a;
                var28_17 = this.x.b;
                var29_18 = var3_3.f != false ? var8_7 : var12_10;
            }
            catch (Throwable var14_23) {}
            this.a(var1_1, var4_4, var27_16, var28_17, var29_18);
            if (var10_8 || var5_5 != this.x.c) {
                var31_19 = this.x.b.a;
                var32_20 = this.x.a;
                var33_21 = var10_8 != false && var2_2 != false && var32_20.d() == false && var32_20.a((Object)var31_19, (ba.a)this.l).f == false;
                var34_22 = this.x.d;
                if (var1_1.c(var31_19) == -1) {
                    var11_9 = 4;
                }
                this.x = this.a(var4_4, var8_7, var5_5, var34_22, var33_21, var11_9);
            }
            this.A();
            this.a(var1_1, this.x.a);
            this.x = this.x.a(var1_1);
            if (!var1_1.d()) {
                this.K = null;
            }
            this.h(false);
            return;
            break block17;
            catch (Throwable var14_24) {
                // empty catch block
            }
        }
        var15_26 = this.x.a;
        var16_27 = this.x.b;
        if (var3_3.f) {
            var12_10 = var8_7;
        }
        this.a(var1_1, var4_4, var15_26, var16_27, var12_10);
        if (var10_8 || var5_5 != this.x.c) {
            var17_28 = this.x.b.a;
            var18_29 = this.x.a;
            var19_30 = var10_8 != false && var2_2 != false && var18_29.d() == false && var18_29.a((Object)var17_28, (ba.a)this.l).f == false;
            var20_31 = this.x.d;
            if (var1_1.c(var17_28) == -1) {
                var11_9 = 4;
            }
            this.x = this.a(var4_4, var8_7, var5_5, var20_31, var19_30, var11_9);
        }
        this.A();
        this.a(var1_1, this.x.a);
        this.x = this.x.a(var1_1);
        if (!var1_1.d()) {
            this.K = null;
        }
        this.h(false);
        throw var14_25;
    }

    /*
     * Exception decompiling
     */
    private void a(Supplier<Boolean> var1, long var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl33 : LLOAD : trying to set 1 previously set to 0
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

    private void a(ad ad2, k k2) {
        this.f.a(this.a, ad2, k2.c);
    }

    @Override
    private void a(z z2) throws com.applovin.exoplayer2.p {
        this.y.a(1);
        this.a(this.t.a(z2), false);
    }

    @Override
    private void a(a a2) throws com.applovin.exoplayer2.p {
        this.y.a(1);
        if (a2.c != -1) {
            this.K = new g((ba)new ap((Collection)a2.a, a2.b), a2.c, a2.d);
        }
        this.a(this.t.a(a2.a, a2.b), false);
    }

    private void a(a a2, int n2) throws com.applovin.exoplayer2.p {
        this.y.a(1);
        ah ah2 = this.t;
        if (n2 == -1) {
            n2 = ah2.b();
        }
        this.a(ah2.a(n2, a2.a, a2.b), false);
    }

    @Override
    private void a(b b2) throws com.applovin.exoplayer2.p {
        this.y.a(1);
        this.a(this.t.a(b2.a, b2.b, b2.c, b2.d), false);
    }

    /*
     * Exception decompiling
     */
    @Override
    private void a(g var1_1) throws com.applovin.exoplayer2.p {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 8[SIMPLE_IF_TAKEN]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    private void a(IOException iOException, int n2) {
        com.applovin.exoplayer2.p p2 = com.applovin.exoplayer2.p.a((IOException)iOException, (int)n2);
        com.applovin.exoplayer2.ad ad2 = this.s.c();
        if (ad2 != null) {
            p2 = p2.a((com.applovin.exoplayer2.h.o)ad2.f.a);
        }
        q.c((String)"ExoPlayerImplInternal", (String)"Playback error", (Throwable)p2);
        this.a(false, false);
        this.x = this.x.a(p2);
    }

    private void a(boolean bl, int n2, boolean bl2, int n3) throws com.applovin.exoplayer2.p {
        this.y.a((int)bl2);
        this.y.c(n3);
        this.x = this.x.a(bl, n2);
        this.C = false;
        this.b(bl);
        if (!this.J()) {
            this.j();
            this.l();
            return;
        }
        if (this.x.e == 3) {
            this.i();
            this.h.c(2);
            return;
        }
        if (this.x.e == 2) {
            this.h.c(2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(boolean bl, AtomicBoolean atomicBoolean) {
        if (this.G != bl) {
            this.G = bl;
            if (!bl) {
                for (ar ar2 : this.a) {
                    if (s.c(ar2) || !this.b.remove((Object)ar2)) continue;
                    ar2.n();
                }
            }
        }
        if (atomicBoolean != null) {
            s s2 = this;
            synchronized (s2) {
                atomicBoolean.set(true);
                this.notifyAll();
                return;
            }
        }
    }

    private void a(boolean bl, boolean bl2) {
        boolean bl3 = bl || !this.G;
        this.a(bl3, false, true, false);
        this.y.a((int)bl2);
        this.f.b();
        this.b(1);
    }

    private void a(boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        boolean bl5;
        long l2;
        p.a a2;
        al al2;
        long l3;
        block11 : {
            block12 : {
                long l4;
                long l5;
                p.a a3;
                block9 : {
                    p.a a4;
                    long l6;
                    block10 : {
                        this.h.d(2);
                        this.O = null;
                        this.C = false;
                        this.o.b();
                        this.L = 0L;
                        for (ar ar2 : this.a) {
                            void var44_9;
                            try {
                                this.b(ar2);
                                continue;
                            }
                            catch (RuntimeException runtimeException) {
                            }
                            catch (com.applovin.exoplayer2.p p2) {
                                // empty catch block
                            }
                            q.c((String)"ExoPlayerImplInternal", (String)"Disable failed.", (Throwable)var44_9);
                        }
                        if (bl) {
                            for (ar ar3 : this.a) {
                                if (!this.b.remove((Object)ar3)) continue;
                                try {
                                    ar3.n();
                                }
                                catch (RuntimeException runtimeException) {
                                    q.c((String)"ExoPlayerImplInternal", (String)"Reset failed.", (Throwable)runtimeException);
                                }
                            }
                        }
                        this.J = 0;
                        a3 = this.x.b;
                        l4 = this.x.s;
                        l5 = !this.x.b.a() && !s.a(this.x, this.l) ? this.x.s : this.x.c;
                        if (!bl2) break block9;
                        this.K = null;
                        Pair<p.a, Long> pair = this.a(this.x.a);
                        a4 = (p.a)pair.first;
                        l6 = (Long)pair.second;
                        if (a4.equals(this.x.b)) break block10;
                        bl5 = true;
                        a2 = a4;
                        l3 = l6;
                        l2 = -9223372036854775807L;
                        break block11;
                    }
                    a2 = a4;
                    l3 = l6;
                    l2 = -9223372036854775807L;
                    break block12;
                }
                a2 = a3;
                l3 = l4;
                l2 = l5;
            }
            bl5 = false;
        }
        this.s.g();
        this.D = false;
        ba ba2 = this.x.a;
        int n2 = this.x.e;
        com.applovin.exoplayer2.p p3 = bl4 ? null : this.x.f;
        com.applovin.exoplayer2.p p4 = p3;
        ad ad2 = bl5 ? ad.a : this.x.h;
        ad ad3 = ad2;
        k k2 = bl5 ? this.e : this.x.i;
        k k3 = k2;
        List list = bl5 ? com.applovin.exoplayer2.common.a.s.g() : this.x.j;
        List list2 = list;
        boolean bl6 = this.x.l;
        int n3 = this.x.m;
        am am2 = this.x.n;
        boolean bl7 = this.I;
        this.x = al2 = new al(ba2, a2, l2, l3, n2, p4, false, ad3, k3, list2, a2, bl6, n3, am2, l3, 0L, l3, bl7, false);
        if (bl3) {
            this.t.c();
        }
    }

    @Override
    private void a(boolean[] arrbl) throws com.applovin.exoplayer2.p {
        com.applovin.exoplayer2.ad ad2 = this.s.d();
        k k2 = ad2.i();
        int n2 = 0;
        do {
            int n3 = this.a.length;
            if (n2 >= n3) break;
            if (!k2.a(n2) && this.b.remove((Object)this.a[n2])) {
                this.a[n2].n();
            }
            ++n2;
        } while (true);
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            if (!k2.a(i2)) continue;
            this.a(i2, arrbl[i2]);
        }
        ad2.g = true;
    }

    private static boolean a(al al2, ba.a a2) {
        p.a a3 = al2.b;
        ba ba2 = al2.a;
        return ba2.d() || ba2.a((Object)a3.a, (ba.a)a2).f;
        {
        }
    }

    private boolean a(ar ar2, com.applovin.exoplayer2.ad ad2) {
        com.applovin.exoplayer2.ad ad3 = ad2.g();
        return ad2.f.f && ad3.d && (ar2 instanceof m || ar2.h() >= ad3.b());
    }

    private boolean a(ba ba2, p.a a2) {
        boolean bl = a2.a();
        boolean bl2 = false;
        if (!bl) {
            if (ba2.d()) {
                return false;
            }
            ba2.a(ba2.a((Object)a2.a, (ba.a)this.l).c, this.k);
            boolean bl3 = this.k.e();
            bl2 = false;
            if (bl3) {
                boolean bl4 = this.k.j;
                bl2 = false;
                if (bl4) {
                    long l2 = this.k.g LCMP -9223372036854775807L;
                    bl2 = false;
                    if (l2 != false) {
                        bl2 = true;
                    }
                }
            }
        }
        return bl2;
    }

    private static boolean a(c c2, ba ba2, ba ba3, int n2, boolean bl, ba.c c3, ba.a a2) {
        if (c2.d == null) {
            long l2 = c2.a.f() == Long.MIN_VALUE ? -9223372036854775807L : h.b((long)c2.a.f());
            Pair<Object, Long> pair = s.a(ba2, new g(c2.a.a(), c2.a.g(), l2), false, n2, bl, c3, a2);
            if (pair == null) {
                return false;
            }
            c2.a(ba2.c(pair.first), (Long)pair.second, pair.first);
            if (c2.a.f() == Long.MIN_VALUE) {
                s.a(ba2, c2, c3, a2);
            }
            return true;
        }
        int n3 = ba2.c(c2.d);
        if (n3 == -1) {
            return false;
        }
        if (c2.a.f() == Long.MIN_VALUE) {
            s.a(ba2, c2, c3, a2);
            return true;
        }
        c2.b = n3;
        ba3.a(c2.d, a2);
        if (a2.f && ba3.a((int)a2.c, (ba.c)c3).p == ba3.c(c2.d)) {
            long l3 = c2.c + a2.c();
            Pair pair = ba2.a(c3, a2, ba2.a((Object)c2.d, (ba.a)a2).c, l3);
            c2.a(ba2.c(pair.first), (Long)pair.second, pair.first);
        }
        return true;
    }

    private static v[] a(com.applovin.exoplayer2.j.d d2) {
        int n2 = d2 != null ? d2.e() : 0;
        v[] arrv = new v[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            arrv[i2] = d2.a(i2);
        }
        return arrv;
    }

    private void b(int n2) {
        if (this.x.e != n2) {
            this.x = this.x.a(n2);
        }
    }

    private void b(int n2, int n3, z z2) throws com.applovin.exoplayer2.p {
        this.y.a(1);
        this.a(this.t.a(n2, n3, z2), false);
    }

    private void b(long l2) throws com.applovin.exoplayer2.p {
        com.applovin.exoplayer2.ad ad2 = this.s.c();
        if (ad2 != null) {
            l2 = ad2.a(l2);
        }
        this.L = l2;
        this.o.a(l2);
        for (ar ar2 : this.a) {
            if (!s.c(ar2)) continue;
            ar2.a(this.L);
        }
        this.r();
    }

    private void b(am am2) throws com.applovin.exoplayer2.p {
        this.o.a(am2);
        this.a(this.o.d(), true);
    }

    private void b(ao ao2) throws com.applovin.exoplayer2.p {
        if (ao2.f() == -9223372036854775807L) {
            this.c(ao2);
            return;
        }
        if (this.x.a.d()) {
            this.p.add((Object)new c(ao2));
            return;
        }
        c c2 = new c(ao2);
        if (s.a(c2, this.x.a, this.x.a, this.E, this.F, this.k, this.l)) {
            this.p.add((Object)c2);
            Collections.sort(this.p);
            return;
        }
        ao2.a(false);
    }

    private void b(ar ar2) throws com.applovin.exoplayer2.p {
        if (!s.c(ar2)) {
            return;
        }
        this.o.b(ar2);
        this.a(ar2);
        ar2.m();
        this.J = -1 + this.J;
    }

    private void b(boolean bl) {
        for (com.applovin.exoplayer2.ad ad2 = this.s.c(); ad2 != null; ad2 = ad2.g()) {
            for (com.applovin.exoplayer2.j.d d2 : ad2.i().c) {
                if (d2 == null) continue;
                d2.a(bl);
            }
        }
    }

    private boolean b(long l2, long l3) {
        if (this.I && this.H) {
            return false;
        }
        this.a(l2, l3);
        return true;
    }

    private void c(int n2) throws com.applovin.exoplayer2.p {
        this.E = n2;
        if (!this.s.a(this.x.a, n2)) {
            this.f(true);
        }
        this.h(false);
    }

    private void c(long l2) {
        for (ar ar2 : this.a) {
            if (ar2.f() == null) continue;
            this.a(ar2, l2);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void c(long var1_1, long var3_2) throws com.applovin.exoplayer2.p {
        block14 : {
            block13 : {
                if (this.p.isEmpty() != false) return;
                if (this.x.b.a()) {
                    return;
                }
                if (this.N) {
                    --var1_1;
                    this.N = false;
                }
                var5_3 = this.x.a.c(this.x.b.a);
                var6_4 = Math.min((int)this.M, (int)this.p.size());
                if (var6_4 <= 0) break block13;
                var7_5 = (c)this.p.get(var6_4 - 1);
                ** GOTO lbl15
            }
            block2 : do {
                var7_5 = null;
lbl15: // 3 sources:
                while (var7_5 != null && (var7_5.b > var5_3 || var7_5.b == var5_3 && var7_5.c > var1_1)) {
                    if (--var6_4 <= 0) continue block2;
                    var7_5 = (c)this.p.get(var6_4 - 1);
                }
                break;
            } while (true);
            if (var6_4 >= this.p.size()) break block14;
            var8_6 = (c)this.p.get(var6_4);
            ** GOTO lbl25
        }
        block4 : do {
            var8_6 = null;
lbl25: // 3 sources:
            while (var8_6 != null && var8_6.d != null && (var8_6.b < var5_3 || var8_6.b == var5_3 && var8_6.c <= var1_1)) {
                if (++var6_4 >= this.p.size()) continue block4;
                var8_6 = (c)this.p.get(var6_4);
            }
            break;
        } while (true);
        while (var8_6 != null && var8_6.d != null && var8_6.b == var5_3 && var8_6.c > var1_1 && var8_6.c <= var3_2) {
            try {
                this.c(var8_6.a);
            }
            catch (Throwable var9_7) {
                if (!var8_6.a.h()) {
                    if (var8_6.a.j() == false) throw var9_7;
                }
                this.p.remove(var6_4);
                throw var9_7;
            }
            if (!var8_6.a.h() && !var8_6.a.j()) {
                ++var6_4;
            } else {
                this.p.remove(var6_4);
            }
            if (var6_4 < this.p.size()) {
                var8_6 = (c)this.p.get(var6_4);
                continue;
            }
            var8_6 = null;
        }
        this.M = var6_4;
    }

    private void c(ao ao2) throws com.applovin.exoplayer2.p {
        if (ao2.e() == this.j) {
            this.e(ao2);
            if (this.x.e == 3 || this.x.e == 2) {
                this.h.c(2);
                return;
            }
        } else {
            this.h.a(15, (Object)ao2).a();
        }
    }

    private void c(n n2) throws com.applovin.exoplayer2.p {
        if (!this.s.a(n2)) {
            return;
        }
        com.applovin.exoplayer2.ad ad2 = this.s.b();
        ad2.a(this.o.d().b, this.x.a);
        this.a(ad2.h(), ad2.i());
        if (ad2 == this.s.c()) {
            this.b(ad2.f.b);
            this.H();
            this.x = this.a(this.x.b, ad2.f.b, this.x.c, ad2.f.b, false, 5);
        }
        this.D();
    }

    private void c(boolean bl) throws com.applovin.exoplayer2.p {
        this.A = bl;
        this.A();
        if (this.B && this.s.d() != this.s.c()) {
            this.f(true);
            this.h(false);
        }
    }

    private static boolean c(ar ar2) {
        return ar2.d_() != 0;
    }

    private long d(long l2) {
        com.applovin.exoplayer2.ad ad2 = this.s.b();
        if (ad2 == null) {
            return 0L;
        }
        return Math.max((long)0L, (long)(l2 - ad2.b(this.L)));
    }

    private void d(ao ao2) {
        Looper looper = ao2.e();
        if (!looper.getThread().isAlive()) {
            q.c((String)"TAG", (String)"Trying to send message on a dead thread.");
            ao2.a(false);
            return;
        }
        this.q.a(looper, null).a((Runnable)new $ExternalSyntheticLambda1(this, ao2));
    }

    private void d(n n2) {
        if (!this.s.a(n2)) {
            return;
        }
        this.s.a(this.L);
        this.D();
    }

    private void d(boolean bl) {
        if (bl == this.I) {
            return;
        }
        this.I = bl;
        int n2 = this.x.e;
        if (!bl && n2 != 4 && n2 != 1) {
            this.h.c(2);
            return;
        }
        this.x = this.x.b(bl);
    }

    private void e(ao ao2) throws com.applovin.exoplayer2.p {
        if (ao2.j()) {
            return;
        }
        try {
            ao2.b().a(ao2.c(), ao2.d());
            return;
        }
        finally {
            ao2.a(true);
        }
    }

    private void e(boolean bl) throws com.applovin.exoplayer2.p {
        this.F = bl;
        if (!this.s.a(this.x.a, bl)) {
            this.f(true);
        }
        this.h(false);
    }

    private void f() {
        this.y.a(this.x);
        if (this.y.g) {
            this.r.onPlaybackInfoUpdate(this.y);
            this.y = new d(this.x);
        }
    }

    private /* synthetic */ void f(ao ao2) {
        try {
            this.e(ao2);
            return;
        }
        catch (com.applovin.exoplayer2.p p2) {
            q.c((String)"ExoPlayerImplInternal", (String)"Unexpected error delivering message on external thread.", (Throwable)p2);
            throw new RuntimeException((Throwable)p2);
        }
    }

    private void f(boolean bl) throws com.applovin.exoplayer2.p {
        p.a a2 = this.s.c().f.a;
        long l2 = this.a(a2, this.x.s, true, false);
        if (l2 != this.x.s) {
            this.x = this.a(a2, l2, this.x.c, this.x.d, bl, 5);
        }
    }

    private void g() {
        this.y.a(1);
        this.a(false, false, false, true);
        this.f.a();
        int n2 = this.x.a.d() ? 4 : 2;
        this.b(n2);
        this.t.a(this.g.a());
        this.h.c(2);
    }

    private boolean g(boolean bl) {
        boolean bl2;
        block7 : {
            block6 : {
                if (this.J == 0) {
                    return this.s();
                }
                if (!bl) {
                    return false;
                }
                if (!this.x.g) {
                    return true;
                }
                long l2 = this.a(this.x.a, this.s.c().f.a) ? this.u.b() : -9223372036854775807L;
                long l3 = l2;
                com.applovin.exoplayer2.ad ad2 = this.s.b();
                boolean bl3 = ad2.c() && ad2.f.i;
                boolean bl4 = ad2.f.a.a() && !ad2.d;
                if (bl3 || bl4) break block6;
                boolean bl5 = this.f.a(this.I(), this.o.d().b, this.C, l3);
                bl2 = false;
                if (!bl5) break block7;
            }
            bl2 = true;
        }
        return bl2;
    }

    private void h() throws com.applovin.exoplayer2.p {
        this.a(this.t.d(), true);
    }

    private void h(boolean bl) {
        com.applovin.exoplayer2.ad ad2 = this.s.b();
        p.a a2 = ad2 == null ? this.x.b : ad2.f.a;
        boolean bl2 = true ^ this.x.k.equals(a2);
        if (bl2) {
            this.x = this.x.a(a2);
        }
        al al2 = this.x;
        long l2 = ad2 == null ? al2.s : ad2.d();
        al2.q = l2;
        this.x.r = this.I();
        if ((bl2 || bl) && ad2 != null && ad2.d) {
            this.a(ad2.h(), ad2.i());
        }
    }

    private void i() throws com.applovin.exoplayer2.p {
        this.C = false;
        this.o.a();
        for (ar ar2 : this.a) {
            if (!s.c(ar2)) continue;
            ar2.e();
        }
    }

    private void j() throws com.applovin.exoplayer2.p {
        this.o.b();
        for (ar ar2 : this.a) {
            if (!s.c(ar2)) continue;
            this.a(ar2);
        }
    }

    private void k() throws com.applovin.exoplayer2.p {
        this.f(true);
    }

    private void l() throws com.applovin.exoplayer2.p {
        float f2;
        com.applovin.exoplayer2.ad ad2 = this.s.c();
        if (ad2 == null) {
            return;
        }
        long l2 = ad2.d ? ad2.a.c() : -9223372036854775807L;
        if (l2 != -9223372036854775807L) {
            this.b(l2);
            if (l2 != this.x.s) {
                p.a a2 = this.x.b;
                long l3 = this.x.c;
                this.x = this.a(a2, l2, l3, l2, true, 5);
            }
        } else {
            long l4;
            com.applovin.exoplayer2.m m2 = this.o;
            boolean bl = ad2 != this.s.d();
            this.L = l4 = m2.a(bl);
            long l5 = ad2.b(l4);
            this.c(this.x.s, l5);
            this.x.s = l5;
        }
        com.applovin.exoplayer2.ad ad3 = this.s.b();
        this.x.q = ad3.d();
        this.x.r = this.I();
        if (this.x.l && this.x.e == 3 && this.a(this.x.a, this.x.b) && this.x.n.b == 1.0f && this.o.d().b != (f2 = this.u.a(this.o(), this.I()))) {
            this.o.a(this.x.n.a(f2));
            this.a(this.x.n, this.o.d().b, false, false);
        }
    }

    private void m() {
        for (com.applovin.exoplayer2.ad ad2 = this.s.c(); ad2 != null; ad2 = ad2.g()) {
            for (com.applovin.exoplayer2.j.d d2 : ad2.i().c) {
                if (d2 == null) continue;
                d2.h();
            }
        }
    }

    private void n() throws com.applovin.exoplayer2.p, IOException {
        long l2 = this.q.b();
        this.u();
        if (this.x.e != 1 && this.x.e != 4) {
            boolean bl;
            boolean bl2;
            boolean bl3;
            com.applovin.exoplayer2.ad ad2 = this.s.c();
            if (ad2 == null) {
                this.a(l2, 10L);
                return;
            }
            com.applovin.exoplayer2.l.ah.a((String)"doSomeWork");
            this.l();
            if (ad2.d) {
                ar[] arrar;
                long l3 = 1000L * SystemClock.elapsedRealtime();
                ad2.a.a(this.x.s - this.m, this.n);
                bl = true;
                bl3 = true;
                for (int i2 = 0; i2 < (arrar = this.a).length; ++i2) {
                    ar ar2 = arrar[i2];
                    if (!s.c(ar2)) continue;
                    ar2.a(this.L, l3);
                    bl = bl && ar2.A();
                    boolean bl4 = ad2.c[i2] != ar2.f();
                    boolean bl5 = !bl4 && ar2.g();
                    boolean bl6 = bl4 || bl5 || ar2.z() || ar2.A();
                    bl3 = bl3 && bl6;
                    if (bl6) continue;
                    ar2.k();
                }
            } else {
                ad2.a.e_();
                bl = true;
                bl3 = true;
            }
            long l4 = ad2.f.e;
            boolean bl7 = bl && ad2.d && (l4 == -9223372036854775807L || l4 <= this.x.s);
            if (bl7 && this.B) {
                this.B = false;
                this.a(false, this.x.m, false, 5);
            }
            if (bl7 && ad2.f.i) {
                this.b(4);
                this.j();
            } else if (this.x.e == 2 && this.g(bl3)) {
                this.b(3);
                this.O = null;
                if (this.J()) {
                    this.i();
                }
            } else if (this.x.e == 3 && !(this.J != 0 ? bl3 : this.s())) {
                this.C = this.J();
                this.b(2);
                if (this.C) {
                    this.m();
                    this.u.a();
                }
                this.j();
            }
            if (this.x.e == 2) {
                ar[] arrar;
                for (int i3 = 0; i3 < (arrar = this.a).length; ++i3) {
                    if (!s.c(arrar[i3]) || this.a[i3].f() != ad2.c[i3]) continue;
                    this.a[i3].k();
                }
                if (!this.x.g && this.x.r < 500000L && this.F()) {
                    throw new IllegalStateException("Playback stuck buffering and not loading");
                }
            }
            if (this.I != this.x.o) {
                this.x = this.x.b(this.I);
            }
            if (this.J() && this.x.e == 3 || this.x.e == 2) {
                bl2 = true ^ this.b(l2, 10L);
            } else {
                if (this.J != 0 && this.x.e != 4) {
                    this.a(l2, 1000L);
                } else {
                    this.h.d(2);
                }
                bl2 = false;
            }
            if (this.x.p != bl2) {
                this.x = this.x.c(bl2);
            }
            this.H = false;
            com.applovin.exoplayer2.l.ah.a();
            return;
        }
        this.h.d(2);
    }

    private long o() {
        return this.a(this.x.a, this.x.b.a, this.x.s);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void p() {
        this.a(true, false, true, false);
        this.f.c();
        this.b(1);
        this.i.quit();
        s s2 = this;
        synchronized (s2) {
            this.z = true;
            this.notifyAll();
            return;
        }
    }

    private void q() throws com.applovin.exoplayer2.p {
        float f2 = this.o.d().b;
        com.applovin.exoplayer2.ad ad2 = this.s.d();
        boolean bl = true;
        for (com.applovin.exoplayer2.ad ad3 = this.s.c(); ad3 != null; ad3 = ad3.g()) {
            if (!ad3.d) {
                return;
            }
            k k2 = ad3.b(f2, this.x.a);
            if (!k2.a(ad3.i())) {
                if (bl) {
                    ar[] arrar;
                    com.applovin.exoplayer2.ad ad4 = this.s.c();
                    boolean bl2 = this.s.a(ad4);
                    boolean[] arrbl = new boolean[this.a.length];
                    long l2 = ad4.a(k2, this.x.s, bl2, arrbl);
                    boolean bl3 = this.x.e != 4 && l2 != this.x.s;
                    this.x = this.a(this.x.b, l2, this.x.c, this.x.d, bl3, 5);
                    if (bl3) {
                        this.b(l2);
                    }
                    boolean[] arrbl2 = new boolean[this.a.length];
                    for (int i2 = 0; i2 < (arrar = this.a).length; ++i2) {
                        ar ar2 = arrar[i2];
                        arrbl2[i2] = s.c(ar2);
                        x x2 = ad4.c[i2];
                        if (!arrbl2[i2]) continue;
                        if (x2 != ar2.f()) {
                            this.b(ar2);
                            continue;
                        }
                        if (!arrbl[i2]) continue;
                        ar2.a(this.L);
                    }
                    this.a(arrbl2);
                } else {
                    this.s.a(ad3);
                    if (ad3.d) {
                        ad3.a(k2, Math.max((long)ad3.f.b, (long)ad3.b(this.L)), false);
                    }
                }
                this.h(true);
                if (this.x.e != 4) {
                    this.D();
                    this.l();
                    this.h.c(2);
                }
                return;
            }
            if (ad3 != ad2) continue;
            bl = false;
        }
    }

    private void r() {
        for (com.applovin.exoplayer2.ad ad2 = this.s.c(); ad2 != null; ad2 = ad2.g()) {
            for (com.applovin.exoplayer2.j.d d2 : ad2.i().c) {
                if (d2 == null) continue;
                d2.g();
            }
        }
    }

    private boolean s() {
        com.applovin.exoplayer2.ad ad2 = this.s.c();
        long l2 = ad2.f.e;
        return ad2.d && (l2 == -9223372036854775807L || this.x.s < l2 || !this.J());
    }

    private long t() {
        ar[] arrar;
        com.applovin.exoplayer2.ad ad2 = this.s.d();
        if (ad2 == null) {
            return 0L;
        }
        long l2 = ad2.a();
        if (!ad2.d) {
            return l2;
        }
        for (int i2 = 0; i2 < (arrar = this.a).length; ++i2) {
            if (!s.c(arrar[i2]) || this.a[i2].f() != ad2.c[i2]) continue;
            long l3 = this.a[i2].h();
            if (l3 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            l2 = Math.max((long)l3, (long)l2);
        }
        return l2;
    }

    private void u() throws com.applovin.exoplayer2.p, IOException {
        if (!this.x.a.d()) {
            if (!this.t.a()) {
                return;
            }
            this.v();
            this.w();
            this.x();
            this.z();
        }
    }

    private void v() throws com.applovin.exoplayer2.p {
        ae ae2;
        this.s.a(this.L);
        if (this.s.a() && (ae2 = this.s.a(this.L, this.x)) != null) {
            com.applovin.exoplayer2.ad ad2 = this.s.a(this.c, this.d, this.f.d(), this.t, ae2, this.e);
            ad2.a.a(this, ae2.b);
            if (this.s.c() == ad2) {
                this.b(ad2.b());
            }
            this.h(false);
        }
        if (this.D) {
            this.D = this.F();
            this.G();
            return;
        }
        this.D();
    }

    private void w() {
        block12 : {
            com.applovin.exoplayer2.ad ad2;
            ar[] arrar;
            int n2;
            block11 : {
                ad2 = this.s.d();
                if (ad2 == null) {
                    return;
                }
                if (ad2.g() != null && !this.B) {
                    if (!this.C()) {
                        return;
                    }
                    if (!ad2.g().d && this.L < ad2.g().b()) {
                        return;
                    }
                    k k2 = ad2.i();
                    com.applovin.exoplayer2.ad ad3 = this.s.e();
                    k k3 = ad3.i();
                    if (ad3.d && ad3.a.c() != -9223372036854775807L) {
                        this.c(ad3.b());
                        return;
                    }
                    for (int i2 = 0; i2 < this.a.length; ++i2) {
                        boolean bl = k2.a(i2);
                        boolean bl2 = k3.a(i2);
                        if (!bl || this.a[i2].j()) continue;
                        boolean bl3 = this.c[i2].a() == -2;
                        at at2 = k2.b[i2];
                        at at3 = k3.b[i2];
                        if (bl2 && at3.equals((Object)at2) && !bl3) continue;
                        this.a(this.a[i2], ad3.b());
                    }
                    return;
                }
                boolean bl = ad2.f.i;
                n2 = 0;
                if (bl) break block11;
                boolean bl4 = this.B;
                n2 = 0;
                if (!bl4) break block12;
            }
            while (n2 < (arrar = this.a).length) {
                ar ar2 = arrar[n2];
                x x2 = ad2.c[n2];
                if (x2 != null && ar2.f() == x2 && ar2.g()) {
                    long l2 = ad2.f.e != -9223372036854775807L && ad2.f.e != Long.MIN_VALUE ? ad2.a() + ad2.f.e : -9223372036854775807L;
                    this.a(ar2, l2);
                }
                ++n2;
            }
        }
    }

    private void x() throws com.applovin.exoplayer2.p {
        com.applovin.exoplayer2.ad ad2 = this.s.d();
        if (ad2 != null && this.s.c() != ad2) {
            if (ad2.g) {
                return;
            }
            if (this.y()) {
                this.H();
            }
        }
    }

    private boolean y() throws com.applovin.exoplayer2.p {
        ar[] arrar;
        com.applovin.exoplayer2.ad ad2 = this.s.d();
        k k2 = ad2.i();
        boolean bl = false;
        for (int i2 = 0; i2 < (arrar = this.a).length; ++i2) {
            ar ar2 = arrar[i2];
            if (!s.c(ar2)) continue;
            boolean bl2 = ar2.f() != ad2.c[i2];
            if (k2.a(i2) && !bl2) continue;
            if (!ar2.j()) {
                ar2.a(s.a(k2.c[i2]), ad2.c[i2], ad2.b(), ad2.a());
                continue;
            }
            if (ar2.A()) {
                this.b(ar2);
                continue;
            }
            bl = true;
        }
        return bl ^ true;
    }

    private void z() throws com.applovin.exoplayer2.p {
        boolean bl = false;
        while (this.B()) {
            al al2;
            if (bl) {
                this.f();
            }
            com.applovin.exoplayer2.ad ad2 = this.s.c();
            com.applovin.exoplayer2.ad ad3 = this.s.f();
            this.x = al2 = this.a(ad3.f.a, ad3.f.b, ad3.f.c, ad3.f.b, true, 0);
            this.a(al2.a, ad3.f.a, this.x.a, ad2.f.a, -9223372036854775807L);
            this.A();
            this.l();
            bl = true;
        }
    }

    public void a() {
        this.h.b(0).a();
    }

    @Override
    public void a(int n2) {
        this.h.a(11, n2, 0).a();
    }

    public void a(int n2, int n3, z z2) {
        this.h.a(20, n2, n3, (Object)z2).a();
    }

    @Override
    public void a(long l2) {
        this.P = l2;
    }

    @Override
    public void a(am am2) {
        this.h.a(16, (Object)am2).a();
    }

    @Override
    public void a(ao ao2) {
        s s2 = this;
        synchronized (s2) {
            if (!this.z && this.i.isAlive()) {
                this.h.a(14, (Object)ao2).a();
                return;
            }
            q.c((String)"ExoPlayerImplInternal", (String)"Ignoring messages sent after release.");
            ao2.a(false);
            return;
        }
    }

    public void a(ba ba2, int n2, long l2) {
        this.h.a(3, (Object)new g(ba2, n2, l2)).a();
    }

    @Override
    public void a(n n2) {
        this.h.a(8, (Object)n2).a();
    }

    @Override
    public /* synthetic */ void a(y y2) {
        this.b((n)y2);
    }

    public void a(List<ah.c> list, int n2, long l2, z z2) {
        o o2 = this.h;
        a a2 = new a(list, z2, n2, l2);
        o2.a(17, (Object)a2).a();
    }

    @Override
    public void a(boolean bl) {
        this.h.a(12, (int)bl, 0).a();
    }

    public void a(boolean bl, int n2) {
        this.h.a(1, (int)bl, n2).a();
    }

    public void b() {
        this.h.b(6).a();
    }

    public void b(n n2) {
        this.h.a(9, (Object)n2).a();
    }

    public boolean c() {
        s s2 = this;
        synchronized (s2) {
            if (!this.z) {
                if (!this.i.isAlive()) {
                } else {
                    this.h.c(7);
                    this.a((Supplier<Boolean>)new $ExternalSyntheticLambda0(this), this.v);
                    boolean bl = this.z;
                    return bl;
                }
            }
            return true;
        }
    }

    public Looper d() {
        return this.j;
    }

    public void e() {
        this.h.c(22);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean handleMessage(Message var1_1) {
        var2_2 = 1000;
        try {
            switch (var1_1.what) {
                case 25: {
                    this.k();
                    ** break;
                }
                case 24: {
                    var19_3 = var1_1.arg1 == 1;
                }
                case 23: {
                    var18_4 = var1_1.arg1 != 0;
                }
                case 22: {
                    this.h();
                    ** break;
                }
                case 21: {
                    this.a((z)var1_1.obj);
                    ** break;
                }
                case 20: {
                    this.b(var1_1.arg1, var1_1.arg2, (z)var1_1.obj);
                    ** break;
                }
                case 19: {
                    this.a((b)var1_1.obj);
                    ** break;
                }
                case 18: {
                    this.a((a)var1_1.obj, var1_1.arg1);
                    ** break;
                }
                case 17: {
                    this.a((a)var1_1.obj);
                    ** break;
                }
                case 16: {
                    this.a((am)var1_1.obj, false);
                    ** break;
                }
                case 15: {
                    this.d((ao)var1_1.obj);
                    ** break;
                }
                case 14: {
                    this.b((ao)var1_1.obj);
                    ** break;
                }
                case 13: {
                    var17_5 = var1_1.arg1 != 0;
                }
                case 12: {
                    var16_6 = var1_1.arg1 != 0;
                }
                case 11: {
                    this.c(var1_1.arg1);
                    ** break;
                }
                case 10: {
                    this.q();
                    ** break;
                }
                case 9: {
                    this.d((n)var1_1.obj);
                    ** break;
                }
                case 8: {
                    this.c((n)var1_1.obj);
                    ** break;
                }
                case 7: {
                    this.p();
                    return true;
                }
                case 6: {
                    this.a(false, true);
                    ** break;
                }
                case 5: {
                    this.a((av)var1_1.obj);
                    ** break;
                }
                case 4: {
                    this.b((am)var1_1.obj);
                    ** break;
                }
                case 3: {
                    this.a((g)var1_1.obj);
                    ** break;
                }
                case 2: {
                    this.n();
                    ** break;
                }
                case 1: {
                    var15_7 = var1_1.arg1 != 0;
                }
                case 0: {
                    this.g();
                    ** break;
                }
                default: {
                    return false;
                }
            }
            this.d(var19_3);
            ** break;
            this.c(var18_4);
            ** break;
            this.a(var17_5, (AtomicBoolean)var1_1.obj);
            ** break;
            this.e(var16_6);
            ** break;
            this.a(var15_7, var1_1.arg2, true, 1);
            ** break;
        }
        catch (RuntimeException var13_8) {
            if (var13_8 instanceof IllegalStateException || var13_8 instanceof IllegalArgumentException) {
                var2_2 = 1004;
            }
            var14_9 = com.applovin.exoplayer2.p.a((RuntimeException)var13_8, (int)var2_2);
            q.c((String)"ExoPlayerImplInternal", (String)"Playback error", (Throwable)var14_9);
            this.a(true, false);
            this.x = this.x.a(var14_9);
            ** break;
        }
        catch (IOException var12_10) {
            this.a(var12_10, 2000);
            ** break;
        }
        catch (com.applovin.exoplayer2.h.b var11_11) {
            this.a(var11_11, 1002);
            ** break;
        }
        catch (j var10_12) {
            this.a((IOException)var10_12, var10_12.a);
            ** break;
        }
        catch (ai var9_13) {
            if (var9_13.b == 1) {
                var2_2 = var9_13.a ? 3001 : 3003;
            } else if (var9_13.b == 4) {
                var2_2 = var9_13.a != false ? 3002 : 3004;
            }
            this.a((IOException)var9_13, var2_2);
            ** break;
        }
        catch (f.a var8_14) {
            this.a(var8_14, var8_14.a);
            ** break;
        }
        catch (com.applovin.exoplayer2.p var3_15) {
            if (var3_15.a == 1 && (var7_17 = this.s.d()) != null) {
                var3_16 = var3_15.a((com.applovin.exoplayer2.h.o)var7_17.f.a);
            }
            if (var3_16.g && this.O == null) {
                q.b((String)"ExoPlayerImplInternal", (String)"Recoverable renderer error", (Throwable)var3_16);
                this.O = var3_16;
                var5_18 = this.h;
                var5_18.a(var5_18.a(25, (Object)var3_16));
                ** break;
            }
            var4_19 = this.O;
            if (var4_19 != null) {
                var4_19.addSuppressed((Throwable)var3_16);
                var3_16 = this.O;
            }
            q.c((String)"ExoPlayerImplInternal", (String)"Playback error", (Throwable)var3_16);
            this.a(true, false);
            this.x = this.x.a(var3_16);
        }
lbl133: // 33 sources:
        this.f();
        return true;
    }

    private static final class a {
        private final List<ah.c> a;
        private final z b;
        private final int c;
        private final long d;

        private a(List<ah.c> list, z z2, int n2, long l2) {
            this.a = list;
            this.b = z2;
            this.c = n2;
            this.d = l2;
        }
    }

    private static class b {
        public final int a;
        public final int b;
        public final int c;
        public final z d;
    }

    private static final class c
    implements Comparable<c> {
        public final ao a;
        public int b;
        public long c;
        public Object d;

        public c(ao ao2) {
            this.a = ao2;
        }

        public int a(c c2) {
            boolean bl;
            Object object = this.d;
            int n2 = 1;
            boolean bl2 = object == null;
            if (bl2 != (bl = c2.d == null)) {
                if (object != null) {
                    n2 = -1;
                }
                return n2;
            }
            if (object == null) {
                return 0;
            }
            int n3 = this.b - c2.b;
            if (n3 != 0) {
                return n3;
            }
            return com.applovin.exoplayer2.l.ai.a((long)this.c, (long)c2.c);
        }

        public void a(int n2, long l2, Object object) {
            this.b = n2;
            this.c = l2;
            this.d = object;
        }

        public /* synthetic */ int compareTo(Object object) {
            return this.a((c)object);
        }
    }

    public static final class d {
        public al a;
        public int b;
        public boolean c;
        public int d;
        public boolean e;
        public int f;
        private boolean g;

        public d(al al2) {
            this.a = al2;
        }

        public void a(int n2) {
            boolean bl = this.g;
            boolean bl2 = n2 > 0;
            this.g = bl | bl2;
            this.b = n2 + this.b;
        }

        public void a(al al2) {
            boolean bl = this.g;
            boolean bl2 = this.a != al2;
            this.g = bl | bl2;
            this.a = al2;
        }

        public void b(int n2) {
            boolean bl = this.c;
            boolean bl2 = true;
            if (bl && this.d != 5) {
                if (n2 != 5) {
                    bl2 = false;
                }
                com.applovin.exoplayer2.l.a.a((boolean)bl2);
                return;
            }
            this.g = bl2;
            this.c = bl2;
            this.d = n2;
        }

        public void c(int n2) {
            this.g = true;
            this.e = true;
            this.f = n2;
        }
    }

    public static interface e {
        public void onPlaybackInfoUpdate(d var1);
    }

    private static final class f {
        public final p.a a;
        public final long b;
        public final long c;
        public final boolean d;
        public final boolean e;
        public final boolean f;

        public f(p.a a2, long l2, long l3, boolean bl, boolean bl2, boolean bl3) {
            this.a = a2;
            this.b = l2;
            this.c = l3;
            this.d = bl;
            this.e = bl2;
            this.f = bl3;
        }
    }

    private static final class g {
        public final ba a;
        public final int b;
        public final long c;

        public g(ba ba2, int n2, long l2) {
            this.a = ba2;
            this.b = n2;
            this.c = l2;
        }
    }

}

