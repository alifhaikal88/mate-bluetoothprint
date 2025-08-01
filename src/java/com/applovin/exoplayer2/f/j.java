/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.MediaCodec
 *  android.media.MediaCodec$BufferInfo
 *  android.media.MediaCodec$CodecException
 *  android.media.MediaCrypto
 *  android.media.MediaCryptoException
 *  android.media.MediaFormat
 *  android.os.Bundle
 *  android.os.SystemClock
 *  com.applovin.exoplayer2.c.b
 *  com.applovin.exoplayer2.c.e
 *  com.applovin.exoplayer2.c.g
 *  com.applovin.exoplayer2.c.h
 *  com.applovin.exoplayer2.d.f$-CC
 *  com.applovin.exoplayer2.d.n
 *  com.applovin.exoplayer2.e
 *  com.applovin.exoplayer2.f.g
 *  com.applovin.exoplayer2.f.g$a
 *  com.applovin.exoplayer2.f.g$b
 *  com.applovin.exoplayer2.h
 *  com.applovin.exoplayer2.l.a
 *  com.applovin.exoplayer2.l.af
 *  com.applovin.exoplayer2.l.ah
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.p
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.w
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 *  java.util.ArrayDeque
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 *  java.util.UUID
 */
package com.applovin.exoplayer2.f;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import com.applovin.exoplayer2.c.b;
import com.applovin.exoplayer2.d.f;
import com.applovin.exoplayer2.d.n;
import com.applovin.exoplayer2.e;
import com.applovin.exoplayer2.f.a;
import com.applovin.exoplayer2.f.d;
import com.applovin.exoplayer2.f.g;
import com.applovin.exoplayer2.f.i;
import com.applovin.exoplayer2.f.k;
import com.applovin.exoplayer2.f.l;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.l.af;
import com.applovin.exoplayer2.l.ah;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.p;
import com.applovin.exoplayer2.v;
import com.applovin.exoplayer2.w;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public abstract class j
extends e {
    private static final byte[] b = new byte[]{0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    private v A;
    private MediaFormat B;
    private boolean C;
    private float D;
    private ArrayDeque<i> E;
    private a F;
    private i G;
    private int H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private com.applovin.exoplayer2.f.e S;
    private long T;
    private int U;
    private int V;
    private ByteBuffer W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    protected com.applovin.exoplayer2.c.e a;
    private boolean aa;
    private boolean ab;
    private boolean ac;
    private int ad;
    private int ae;
    private int af;
    private boolean ag;
    private boolean ah;
    private boolean ai;
    private long aj;
    private long ak;
    private boolean al;
    private boolean am;
    private boolean an;
    private boolean ao;
    private boolean ap;
    private boolean aq;
    private boolean ar;
    private p as;
    private long at;
    private long au;
    private int av;
    private final g.b c;
    private final k d;
    private final boolean e;
    private final float f;
    private final com.applovin.exoplayer2.c.g g;
    private final com.applovin.exoplayer2.c.g h;
    private final com.applovin.exoplayer2.c.g i;
    private final d j;
    private final af<v> k;
    private final ArrayList<Long> l;
    private final MediaCodec.BufferInfo m;
    private final long[] n;
    private final long[] o;
    private final long[] p;
    private v q;
    private v r;
    private f s;
    private f t;
    private MediaCrypto u;
    private boolean v;
    private long w;
    private float x;
    private float y;
    private g z;

    public j(int n2, g.b b2, k k2, boolean bl, float f2) {
        d d2;
        super(n2);
        this.c = b2;
        this.d = (k)com.applovin.exoplayer2.l.a.b((Object)k2);
        this.e = bl;
        this.f = f2;
        this.g = com.applovin.exoplayer2.c.g.f();
        this.h = new com.applovin.exoplayer2.c.g(0);
        this.i = new com.applovin.exoplayer2.c.g(2);
        this.j = d2 = new d();
        this.k = new af();
        this.l = new ArrayList();
        this.m = new MediaCodec.BufferInfo();
        this.x = 1.0f;
        this.y = 1.0f;
        this.w = -9223372036854775807L;
        this.n = new long[10];
        this.o = new long[10];
        this.p = new long[10];
        this.at = -9223372036854775807L;
        this.au = -9223372036854775807L;
        d2.f(0);
        d2.b.order(ByteOrder.nativeOrder());
        this.D = -1.0f;
        this.H = 0;
        this.ad = 0;
        this.U = -1;
        this.V = -1;
        this.T = -9223372036854775807L;
        this.aj = -9223372036854775807L;
        this.ak = -9223372036854775807L;
        this.ae = 0;
        this.af = 0;
    }

    private void B() {
        this.ab = false;
        this.j.a();
        this.i.a();
        this.aa = false;
        this.Z = false;
    }

    private void R() {
        try {
            this.z.d();
            return;
        }
        finally {
            this.M();
        }
    }

    private boolean S() {
        return this.V >= 0;
    }

    private void T() {
        this.U = -1;
        this.h.b = null;
    }

    private void U() {
        this.V = -1;
        this.W = null;
    }

    /*
     * Exception decompiling
     */
    private boolean V() throws p {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [8[SIMPLE_IF_TAKEN]], but top level block is 2[TRYBLOCK]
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

    private boolean W() {
        if (this.ag) {
            this.ae = 1;
            if (!this.J && !this.L) {
                this.af = 1;
                return true;
            }
            this.af = 3;
            return false;
        }
        return true;
    }

    private boolean X() throws p {
        if (this.ag) {
            this.ae = 1;
            if (!this.J && !this.L) {
                this.af = 2;
                return true;
            }
            this.af = 3;
            return false;
        }
        this.ac();
        return true;
    }

    private void Y() throws p {
        if (this.ag) {
            this.ae = 1;
            this.af = 3;
            return;
        }
        this.ab();
    }

    private void Z() {
        this.ai = true;
        MediaFormat mediaFormat = this.z.c();
        if (this.H != 0 && mediaFormat.getInteger("width") == 32 && mediaFormat.getInteger("height") == 32) {
            this.Q = true;
            return;
        }
        if (this.O) {
            mediaFormat.setInteger("channel-count", 1);
        }
        this.B = mediaFormat;
        this.C = true;
    }

    private void a(MediaCrypto mediaCrypto, boolean bl) throws a {
        a a2;
        if (this.E == null) {
            try {
                ArrayDeque arrayDeque;
                List<i> list = this.d(bl);
                this.E = arrayDeque = new ArrayDeque();
                if (this.e) {
                    arrayDeque.addAll(list);
                } else if (!list.isEmpty()) {
                    this.E.add((Object)((i)list.get(0)));
                }
                this.F = null;
            }
            catch (l.b b2) {
                throw new a(this.q, (Throwable)b2, bl, -49998);
            }
        }
        if (!this.E.isEmpty()) {
            while (this.z == null) {
                i i2 = (i)this.E.peekFirst();
                if (!this.a(i2)) {
                    return;
                }
                try {
                    this.a(i2, mediaCrypto);
                }
                catch (Exception exception) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to initialize decoder: ");
                    stringBuilder.append((Object)i2);
                    q.b((String)"MediaCodecRenderer", (String)stringBuilder.toString(), (Throwable)exception);
                    this.E.removeFirst();
                    a a3 = new a(this.q, (Throwable)exception, bl, i2);
                    this.a(a3);
                    this.F = this.F == null ? a3 : this.F.a(a3);
                    if (!this.E.isEmpty()) continue;
                    throw this.F;
                }
            }
            this.E = null;
            return;
        }
        a2 = new a(this.q, null, bl, -49999);
        throw a2;
    }

    private void a(f f2) {
        f.-CC.a((f)this.t, (f)f2);
        this.t = f2;
    }

    private void a(i i2, MediaCrypto mediaCrypto) throws Exception {
        String string2 = i2.a;
        int n2 = ai.a;
        float f2 = -1.0f;
        float f3 = n2 < 23 ? -1.0f : this.a(this.y, this.q, this.u());
        if (!(f3 <= this.f)) {
            f2 = f3;
        }
        long l2 = SystemClock.elapsedRealtime();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("createCodec:");
        stringBuilder.append(string2);
        ah.a((String)stringBuilder.toString());
        g.a a2 = this.a(i2, this.q, mediaCrypto, f2);
        g g2 = this.ap && ai.a >= 23 ? new a.a(this.a(), this.aq, this.ar).a(a2) : this.c.b(a2);
        long l3 = SystemClock.elapsedRealtime();
        this.z = g2;
        this.G = i2;
        this.D = f2;
        this.A = this.q;
        this.H = this.c(string2);
        this.I = j.a(string2, this.A);
        this.J = j.b(string2);
        this.K = j.d(string2);
        this.L = j.e(string2);
        this.M = j.g(string2);
        this.N = j.f(string2);
        this.O = j.b(string2, this.A);
        boolean bl = j.b(i2) || this.F();
        this.R = bl;
        if (g2.a()) {
            this.ac = true;
            this.ad = 1;
            int n3 = this.H;
            boolean bl2 = false;
            if (n3 != 0) {
                bl2 = true;
            }
            this.P = bl2;
        }
        if ("c2.android.mp3.decoder".equals((Object)i2.a)) {
            this.S = new com.applovin.exoplayer2.f.e();
        }
        if (this.d_() == 2) {
            this.T = 1000L + SystemClock.elapsedRealtime();
        }
        com.applovin.exoplayer2.c.e e2 = this.a;
        e2.a = 1 + e2.a;
        this.a(string2, l3, l3 - l2);
    }

    private boolean a(i i2, v v2, f f2, f f3) throws p {
        if (f2 == f3) {
            return false;
        }
        if (f3 != null) {
            if (f2 == null) {
                return true;
            }
            if (ai.a < 23) {
                return true;
            }
            if (!h.e.equals((Object)f2.f())) {
                if (h.e.equals((Object)f3.f())) {
                    return true;
                }
                n n2 = this.c(f3);
                if (n2 == null) {
                    return true;
                }
                boolean bl = n2.d ? false : f3.a(v2.l);
                return !i2.g && bl;
            }
        }
        return true;
    }

    private static boolean a(IllegalStateException illegalStateException) {
        if (ai.a >= 21 && j.b(illegalStateException)) {
            return true;
        }
        StackTraceElement[] arrstackTraceElement = illegalStateException.getStackTrace();
        return arrstackTraceElement.length > 0 && arrstackTraceElement[0].getClassName().equals((Object)"android.media.MediaCodec");
    }

    private static boolean a(String string2, v v2) {
        return ai.a < 21 && v2.n.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals((Object)string2);
    }

    private void aa() throws p {
        int n2 = this.af;
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    this.am = true;
                    this.D();
                    return;
                }
                this.ab();
                return;
            }
            this.R();
            this.ac();
            return;
        }
        this.R();
    }

    private void ab() throws p {
        this.J();
        this.E();
    }

    private void ac() throws p {
        try {
            this.u.setMediaDrmSession(this.c((f)this.t).c);
        }
        catch (MediaCryptoException mediaCryptoException) {
            throw this.a((Throwable)mediaCryptoException, this.q, 6006);
        }
        this.b(this.t);
        this.ae = 0;
        this.af = 0;
    }

    private void ad() throws p {
        w w2;
        block5 : {
            com.applovin.exoplayer2.l.a.b((boolean)(true ^ this.al));
            w2 = this.t();
            this.i.a();
            do {
                this.i.a();
                int n2 = this.a(w2, this.i, 0);
                if (n2 == -5) break block5;
                if (n2 != -4) {
                    if (n2 == -3) {
                        return;
                    }
                    throw new IllegalStateException();
                }
                if (this.i.c()) {
                    this.al = true;
                    return;
                }
                if (this.an) {
                    v v2;
                    this.r = v2 = (v)com.applovin.exoplayer2.l.a.b((Object)this.q);
                    this.a(v2, null);
                    this.an = false;
                }
                this.i.h();
            } while (this.j.a(this.i));
            this.aa = true;
            return;
        }
        this.a(w2);
    }

    private void b(f f2) {
        f.-CC.a((f)this.s, (f)f2);
        this.s = f2;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private boolean b(long l2, long l3) throws p {
        boolean bl;
        block18 : {
            if (!this.S()) {
                long l4;
                ByteBuffer byteBuffer;
                int n2;
                if (this.M && this.ah) {
                    try {
                        n2 = this.z.a(this.m);
                    }
                    catch (IllegalStateException illegalStateException) {
                        this.aa();
                        if (!this.am) return false;
                        this.J();
                        return false;
                    }
                } else {
                    n2 = this.z.a(this.m);
                }
                if (n2 < 0) {
                    if (n2 == -2) {
                        this.Z();
                        return true;
                    }
                    if (!this.R) return false;
                    if (!this.al) {
                        if (this.ae != 2) return false;
                    }
                    this.aa();
                    return false;
                }
                if (this.Q) {
                    this.Q = false;
                    this.z.a(n2, false);
                    return true;
                }
                if (this.m.size == 0 && (4 & this.m.flags) != 0) {
                    this.aa();
                    return false;
                }
                this.V = n2;
                this.W = byteBuffer = this.z.b(n2);
                if (byteBuffer != null) {
                    byteBuffer.position(this.m.offset);
                    this.W.limit(this.m.offset + this.m.size);
                }
                if (this.N && this.m.presentationTimeUs == 0L && (4 & this.m.flags) != 0 && (l4 = this.aj) != -9223372036854775807L) {
                    this.m.presentationTimeUs = l4;
                }
                this.X = this.f(this.m.presentationTimeUs);
                boolean bl2 = this.ak == this.m.presentationTimeUs;
                this.Y = bl2;
                this.c(this.m.presentationTimeUs);
            }
            if (this.M && this.ah) {
                block19 : {
                    g g2 = this.z;
                    ByteBuffer byteBuffer = this.W;
                    int n3 = this.V;
                    int n4 = this.m.flags;
                    long l5 = this.m.presentationTimeUs;
                    boolean bl3 = this.X;
                    boolean bl4 = this.Y;
                    v v2 = this.r;
                    try {
                        bl = this.a(l2, l3, g2, byteBuffer, n3, n4, 1, l5, bl3, bl4, v2);
                        break block18;
                    }
                    catch (IllegalStateException illegalStateException) {
                        break block19;
                    }
                    catch (IllegalStateException illegalStateException) {
                        // empty catch block
                    }
                }
                this.aa();
                if (!this.am) return false;
                this.J();
                return false;
            }
            bl = this.a(l2, l3, this.z, this.W, this.V, this.m.flags, 1, this.m.presentationTimeUs, this.X, this.Y, this.r);
        }
        if (!bl) return false;
        this.d(this.m.presentationTimeUs);
        boolean bl5 = (4 & this.m.flags) != 0;
        this.U();
        if (!bl5) {
            return true;
        }
        this.aa();
        return false;
    }

    private static boolean b(i i2) {
        String string2 = i2.a;
        return ai.a <= 25 && "OMX.rk.video_decoder.avc".equals((Object)string2) || ai.a <= 17 && "OMX.allwinner.video.decoder.avc".equals((Object)string2) || ai.a <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals((Object)string2) || "OMX.broadcom.video_decoder.tunnel.secure".equals((Object)string2)) || "Amazon".equals((Object)ai.c) && "AFTS".equals((Object)ai.d) && i2.g;
    }

    private static boolean b(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    private static boolean b(String string2) {
        return ai.a < 18 || ai.a == 18 && ("OMX.SEC.avc.dec".equals((Object)string2) || "OMX.SEC.avc.dec.secure".equals((Object)string2)) || ai.a == 19 && ai.d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals((Object)string2) || "OMX.Exynos.avc.dec.secure".equals((Object)string2));
        {
        }
    }

    private static boolean b(String string2, v v2) {
        return ai.a <= 18 && v2.y == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals((Object)string2);
    }

    private int c(String string2) {
        if (ai.a <= 25 && "OMX.Exynos.avc.dec.secure".equals((Object)string2) && (ai.d.startsWith("SM-T585") || ai.d.startsWith("SM-A510") || ai.d.startsWith("SM-A520") || ai.d.startsWith("SM-J700"))) {
            return 2;
        }
        return !(ai.a >= 24 || !"OMX.Nvidia.h264.decode".equals((Object)string2) && !"OMX.Nvidia.h264.decode.secure".equals((Object)string2) || !"flounder".equals((Object)ai.b) && !"flounder_lte".equals((Object)ai.b) && !"grouper".equals((Object)ai.b) && !"tilapia".equals((Object)ai.b));
    }

    private n c(f f2) throws p {
        b b2 = f2.g();
        if (b2 != null && !(b2 instanceof n)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Expecting FrameworkCryptoConfig but found: ");
            stringBuilder.append((Object)b2);
            throw this.a((Throwable)new IllegalArgumentException(stringBuilder.toString()), this.q, 6001);
        }
        return (n)b2;
    }

    private boolean c(long l2, long l3) throws p {
        com.applovin.exoplayer2.l.a.b((boolean)(true ^ this.am));
        if (this.j.l()) {
            if (this.a(l2, l3, null, this.j.b, this.V, 0, this.j.k(), this.j.i(), this.j.b(), this.j.c(), this.r)) {
                this.d(this.j.j());
                this.j.a();
            } else {
                return false;
            }
        }
        if (this.al) {
            this.am = true;
            return false;
        }
        if (this.aa) {
            com.applovin.exoplayer2.l.a.b((boolean)this.j.a(this.i));
            this.aa = false;
        }
        if (this.ab) {
            if (this.j.l()) {
                return true;
            }
            this.B();
            this.ab = false;
            this.E();
            if (!this.Z) {
                return false;
            }
        }
        this.ad();
        if (this.j.l()) {
            this.j.h();
        }
        return this.j.l() || this.al || this.ab;
        {
        }
    }

    protected static boolean c(v v2) {
        return v2.E == 0 || v2.E == 2;
        {
        }
    }

    private static boolean c(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException)illegalStateException).isRecoverable();
        }
        return false;
    }

    private List<i> d(boolean bl) throws l.b {
        List<i> list = this.a(this.d, this.q, bl);
        if (list.isEmpty() && bl && !(list = this.a(this.d, this.q, false)).isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Drm session requires secure decoder for ");
            stringBuilder.append(this.q.l);
            stringBuilder.append(", but no secure decoder available. Trying to proceed with ");
            stringBuilder.append(list);
            stringBuilder.append(".");
            q.c((String)"MediaCodecRenderer", (String)stringBuilder.toString());
        }
        return list;
    }

    private void d(v v2) {
        this.B();
        String string2 = v2.l;
        if (!("audio/mp4a-latm".equals((Object)string2) || "audio/mpeg".equals((Object)string2) || "audio/opus".equals((Object)string2))) {
            this.j.g(1);
        } else {
            this.j.g(32);
        }
        this.Z = true;
    }

    private static boolean d(String string2) {
        return ai.a == 29 && "c2.android.aac.decoder".equals((Object)string2);
    }

    private boolean e(int n2) throws p {
        w w2 = this.t();
        this.g.a();
        int n3 = this.a(w2, this.g, n2 | 4);
        if (n3 == -5) {
            this.a(w2);
            return true;
        }
        if (n3 == -4 && this.g.c()) {
            this.al = true;
            this.aa();
        }
        return false;
    }

    private boolean e(long l2) {
        return this.w == -9223372036854775807L || SystemClock.elapsedRealtime() - l2 < this.w;
        {
        }
    }

    private boolean e(v v2) throws p {
        if (ai.a < 23) {
            return true;
        }
        if (this.z != null && this.af != 3) {
            if (this.d_() == 0) {
                return true;
            }
            float f2 = this.D;
            float f3 = this.a(this.y, v2, this.u());
            if (f2 == f3) {
                return true;
            }
            if (f3 == -1.0f) {
                this.Y();
                return false;
            }
            if (f2 == -1.0f && !(f3 > this.f)) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", f3);
            this.z.a(bundle);
            this.D = f3;
        }
        return true;
    }

    private static boolean e(String string2) {
        return ai.a <= 23 && "OMX.google.vorbis.decoder".equals((Object)string2) || ai.a <= 19 && ("hb2000".equals((Object)ai.b) || "stvm8".equals((Object)ai.b)) && ("OMX.amlogic.avc.decoder.awesome".equals((Object)string2) || "OMX.amlogic.avc.decoder.awesome.secure".equals((Object)string2));
    }

    private boolean f(long l2) {
        int n2 = this.l.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            if ((Long)this.l.get(i2) != l2) continue;
            this.l.remove(i2);
            return true;
        }
        return false;
    }

    private static boolean f(String string2) {
        return ai.a < 21 && "OMX.SEC.mp3.dec".equals((Object)string2) && "samsung".equals((Object)ai.c) && (ai.b.startsWith("baffin") || ai.b.startsWith("grand") || ai.b.startsWith("fortuna") || ai.b.startsWith("gprimelte") || ai.b.startsWith("j2y18lte") || ai.b.startsWith("ms01"));
    }

    private static boolean g(String string2) {
        return ai.a == 21 && "OMX.google.aac.decoder".equals((Object)string2);
    }

    public boolean A() {
        return this.am;
    }

    protected void C() {
    }

    protected void D() throws p {
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    protected final void E() throws p {
        if (this.z != null) return;
        if (this.Z) return;
        v v2 = this.q;
        if (v2 == null) {
            return;
        }
        if (this.t == null && this.b(v2)) {
            this.d(this.q);
            return;
        }
        this.b(this.t);
        String string2 = this.q.l;
        f f2 = this.s;
        if (f2 != null) {
            block13 : {
                if (this.u == null) {
                    n n2 = this.c(f2);
                    if (n2 == null) {
                        if (this.s.e() == null) return;
                    } else {
                        this.u = new MediaCrypto(n2.b, n2.c);
                        boolean bl = !n2.d && this.u.requiresSecureDecoderComponent(string2);
                        this.v = bl;
                    }
                    break block13;
                    catch (MediaCryptoException mediaCryptoException) {
                        throw this.a((Throwable)mediaCryptoException, this.q, 6006);
                    }
                }
            }
            if (n.a) {
                int n3 = this.s.c();
                if (n3 == 1) {
                    f.a a2 = (f.a)((Object)com.applovin.exoplayer2.l.a.b((Object)((Object)this.s.e())));
                    throw this.a((Throwable)a2, this.q, a2.a);
                }
                if (n3 != 4) {
                    return;
                }
            }
        }
        try {
            this.a(this.u, this.v);
            return;
        }
        catch (a a3) {
            throw this.a((Throwable)a3, this.q, 4001);
        }
    }

    protected boolean F() {
        return false;
    }

    protected final g G() {
        return this.z;
    }

    protected final MediaFormat H() {
        return this.B;
    }

    protected final i I() {
        return this.G;
    }

    protected void J() {
        block12 : {
            block11 : {
                g g2;
                try {
                    g2 = this.z;
                    if (g2 == null) break block11;
                }
                catch (Throwable throwable) {
                    block13 : {
                        this.z = null;
                        MediaCrypto mediaCrypto = this.u;
                        if (mediaCrypto == null) break block13;
                        mediaCrypto.release();
                    }
                    throw throwable;
                    finally {
                        this.u = null;
                        this.b((f)null);
                        this.N();
                    }
                }
                g2.e();
                com.applovin.exoplayer2.c.e e2 = this.a;
                e2.b = 1 + e2.b;
                this.a(this.G.a);
            }
            this.z = null;
            MediaCrypto mediaCrypto = this.u;
            if (mediaCrypto == null) break block12;
            mediaCrypto.release();
        }
        return;
        finally {
            this.u = null;
            this.b((f)null);
            this.N();
        }
    }

    protected final boolean K() throws p {
        boolean bl = this.L();
        if (bl) {
            this.E();
        }
        return bl;
    }

    protected boolean L() {
        if (this.z == null) {
            return false;
        }
        if (!(this.af == 3 || this.J || this.K && !this.ai || this.L && this.ah)) {
            this.R();
            return false;
        }
        this.J();
        return true;
    }

    protected void M() {
        this.T();
        this.U();
        this.T = -9223372036854775807L;
        this.ah = false;
        this.ag = false;
        this.P = false;
        this.Q = false;
        this.X = false;
        this.Y = false;
        this.l.clear();
        this.aj = -9223372036854775807L;
        this.ak = -9223372036854775807L;
        com.applovin.exoplayer2.f.e e2 = this.S;
        if (e2 != null) {
            e2.a();
        }
        this.ae = 0;
        this.af = 0;
        this.ad = this.ac ? 1 : 0;
    }

    protected void N() {
        this.M();
        this.as = null;
        this.S = null;
        this.E = null;
        this.G = null;
        this.A = null;
        this.B = null;
        this.C = false;
        this.ai = false;
        this.D = -1.0f;
        this.H = 0;
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = false;
        this.R = false;
        this.ac = false;
        this.ad = 0;
        this.v = false;
    }

    protected float O() {
        return this.x;
    }

    protected final void P() {
        this.ao = true;
    }

    protected final long Q() {
        return this.au;
    }

    protected float a(float f2, v v2, v[] arrv) {
        return -1.0f;
    }

    protected abstract int a(k var1, v var2) throws l.b;

    public final int a(v v2) throws p {
        try {
            int n2 = this.a(this.d, v2);
            return n2;
        }
        catch (l.b b2) {
            throw this.a((Throwable)b2, v2, 4002);
        }
    }

    protected com.applovin.exoplayer2.c.h a(i i2, v v2, v v3) {
        com.applovin.exoplayer2.c.h h2 = new com.applovin.exoplayer2.c.h(i2.a, v2, v3, 0, 1);
        return h2;
    }

    protected com.applovin.exoplayer2.c.h a(w w2) throws p {
        v v2;
        block5 : {
            com.applovin.exoplayer2.c.h h2;
            v v3;
            i i2;
            int n2;
            g g2;
            block14 : {
                block11 : {
                    block6 : {
                        block12 : {
                            boolean bl;
                            block13 : {
                                block10 : {
                                    block7 : {
                                        int n3;
                                        block8 : {
                                            block9 : {
                                                this.an = n3 = 1;
                                                v2 = (v)com.applovin.exoplayer2.l.a.b((Object)w2.b);
                                                if (v2.l == null) break block5;
                                                this.a(w2.a);
                                                this.q = v2;
                                                if (this.Z) {
                                                    this.ab = n3;
                                                    return null;
                                                }
                                                g2 = this.z;
                                                if (g2 == null) {
                                                    this.E = null;
                                                    this.E();
                                                    return null;
                                                }
                                                i2 = this.G;
                                                v3 = this.A;
                                                if (this.a(i2, v2, this.s, this.t)) {
                                                    this.Y();
                                                    com.applovin.exoplayer2.c.h h3 = new com.applovin.exoplayer2.c.h(i2.a, v3, v2, 0, 128);
                                                    return h3;
                                                }
                                                bl = this.t != this.s;
                                                boolean bl2 = !bl || ai.a >= 23;
                                                com.applovin.exoplayer2.l.a.b((boolean)bl2);
                                                h2 = this.a(i2, v3, v2);
                                                int n4 = h2.d;
                                                if (n4 == 0) break block6;
                                                if (n4 == n3) break block7;
                                                if (n4 == 2) break block8;
                                                if (n4 != 3) break block9;
                                                if (!this.e(v2)) break block10;
                                                this.A = v2;
                                                if (!bl || this.X()) break block11;
                                                break block12;
                                            }
                                            throw new IllegalStateException();
                                        }
                                        if (!this.e(v2)) break block10;
                                        this.ac = n3;
                                        this.ad = n3;
                                        int n5 = this.H;
                                        if (n5 != 2 && (n5 != n3 || v2.q != v3.q || v2.r != v3.r)) {
                                            n3 = 0;
                                        }
                                        this.P = n3;
                                        this.A = v2;
                                        if (!bl || this.X()) break block11;
                                        break block12;
                                    }
                                    if (this.e(v2)) break block13;
                                }
                                n2 = 16;
                                break block14;
                            }
                            this.A = v2;
                            if (!(bl ? !this.X() : !this.W())) break block11;
                        }
                        n2 = 2;
                        break block14;
                    }
                    this.Y();
                }
                n2 = 0;
            }
            if (h2.d != 0 && (this.z != g2 || this.af == 3)) {
                com.applovin.exoplayer2.c.h h4 = new com.applovin.exoplayer2.c.h(i2.a, v3, v2, 0, n2);
                return h4;
            }
            return h2;
        }
        throw this.a((Throwable)new IllegalArgumentException(), v2, 4005);
    }

    protected abstract g.a a(i var1, v var2, MediaCrypto var3, float var4);

    protected com.applovin.exoplayer2.f.h a(Throwable throwable, i i2) {
        return new com.applovin.exoplayer2.f.h(throwable, i2);
    }

    protected abstract List<i> a(k var1, v var2, boolean var3) throws l.b;

    public void a(float f2, float f3) throws p {
        this.x = f2;
        this.y = f3;
        this.e(this.A);
    }

    public void a(long l2, long l3) throws p {
        p p2;
        if (this.ao) {
            this.ao = false;
            this.aa();
        }
        if ((p2 = this.as) == null) {
            try {
                if (this.am) {
                    this.D();
                    return;
                }
                if (this.q == null && !this.e(2)) {
                    return;
                }
                this.E();
                if (this.Z) {
                    ah.a((String)"bypassRender");
                    while (this.c(l2, l3)) {
                    }
                    ah.a();
                } else if (this.z != null) {
                    long l4 = SystemClock.elapsedRealtime();
                    ah.a((String)"drainAndFeed");
                    while (this.b(l2, l3) && this.e(l4)) {
                    }
                    while (this.V() && this.e(l4)) {
                    }
                    ah.a();
                } else {
                    com.applovin.exoplayer2.c.e e2 = this.a;
                    e2.d += this.b(l2);
                    this.e(1);
                }
                this.a.a();
                return;
            }
            catch (IllegalStateException illegalStateException) {
                if (j.a(illegalStateException)) {
                    this.a((Exception)((Object)illegalStateException));
                    int n2 = ai.a;
                    boolean bl = false;
                    if (n2 >= 21) {
                        boolean bl2 = j.c(illegalStateException);
                        bl = false;
                        if (bl2) {
                            bl = true;
                        }
                    }
                    if (bl) {
                        this.J();
                    }
                    throw this.a((Throwable)this.a(illegalStateException, this.I()), this.q, bl, 4003);
                }
                throw illegalStateException;
            }
        }
        this.as = null;
        throw p2;
    }

    protected void a(long l2, boolean bl) throws p {
        this.al = false;
        this.am = false;
        this.ao = false;
        if (this.Z) {
            this.j.a();
            this.i.a();
            this.aa = false;
        } else {
            this.K();
        }
        if (this.k.b() > 0) {
            this.an = true;
        }
        this.k.a();
        int n2 = this.av;
        if (n2 != 0) {
            this.au = this.o[n2 - 1];
            this.at = this.n[n2 - 1];
            this.av = 0;
        }
    }

    protected void a(com.applovin.exoplayer2.c.g g2) throws p {
    }

    protected final void a(p p2) {
        this.as = p2;
    }

    protected void a(v v2, MediaFormat mediaFormat) throws p {
    }

    protected void a(Exception exception) {
    }

    protected void a(String string2) {
    }

    protected void a(String string2, long l2, long l3) {
    }

    public void a(boolean bl) {
        this.ap = bl;
    }

    protected void a(boolean bl, boolean bl2) throws p {
        this.a = new com.applovin.exoplayer2.c.e();
    }

    protected void a(v[] arrv, long l2, long l3) throws p {
        long l4 = this.au;
        int n2 = 1;
        if (l4 == -9223372036854775807L) {
            if (this.at != -9223372036854775807L) {
                n2 = 0;
            }
            com.applovin.exoplayer2.l.a.b((boolean)n2);
            this.at = l2;
            this.au = l3;
            return;
        }
        int n3 = this.av;
        if (n3 == this.o.length) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Too many stream changes, so dropping offset: ");
            stringBuilder.append(this.o[this.av - n2]);
            q.c((String)"MediaCodecRenderer", (String)stringBuilder.toString());
        } else {
            this.av = n3 + n2;
        }
        long[] arrl = this.n;
        int n4 = this.av;
        arrl[n4 - 1] = l2;
        this.o[n4 - 1] = l3;
        this.p[n4 - n2] = this.aj;
    }

    protected abstract boolean a(long var1, long var3, g var5, ByteBuffer var6, int var7, int var8, int var9, long var10, boolean var12, boolean var13, v var14) throws p;

    protected boolean a(i i2) {
        return true;
    }

    protected void b(com.applovin.exoplayer2.c.g g2) throws p {
    }

    public void b(boolean bl) {
        this.aq = bl;
    }

    protected boolean b(v v2) {
        return false;
    }

    protected final void c(long l2) throws p {
        boolean bl;
        v v2 = (v)this.k.a(l2);
        if (v2 == null && this.C) {
            v2 = (v)this.k.c();
        }
        if (v2 != null) {
            this.r = v2;
            bl = true;
        } else {
            bl = false;
        }
        if (bl || this.C && this.r != null) {
            this.a(this.r, this.B);
            this.C = false;
        }
    }

    public void c(boolean bl) {
        this.ar = bl;
    }

    protected void d(long l2) {
        int n2;
        while ((n2 = this.av) != 0 && l2 >= this.p[0]) {
            int n3;
            long[] arrl = this.n;
            this.at = arrl[0];
            this.au = this.o[0];
            this.av = n3 = n2 - 1;
            System.arraycopy((Object)arrl, (int)1, (Object)arrl, (int)0, (int)n3);
            long[] arrl2 = this.o;
            System.arraycopy((Object)arrl2, (int)1, (Object)arrl2, (int)0, (int)this.av);
            long[] arrl3 = this.p;
            System.arraycopy((Object)arrl3, (int)1, (Object)arrl3, (int)0, (int)this.av);
            this.C();
        }
    }

    public final int o() {
        return 8;
    }

    protected void p() {
    }

    protected void q() {
    }

    protected void r() {
        this.q = null;
        this.at = -9223372036854775807L;
        this.au = -9223372036854775807L;
        this.av = 0;
        this.L();
    }

    protected void s() {
        try {
            this.B();
            this.J();
            return;
        }
        finally {
            this.a((f)null);
        }
    }

    public boolean z() {
        return this.q != null && (this.x() || this.S() || this.T != -9223372036854775807L && SystemClock.elapsedRealtime() < this.T);
    }

    public static class a
    extends Exception {
        public final String a;
        public final boolean b;
        public final i c;
        public final String d;
        public final a e;

        public a(v v2, Throwable throwable, boolean bl, int n2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Decoder init failed: [");
            stringBuilder.append(n2);
            stringBuilder.append("], ");
            stringBuilder.append((Object)v2);
            this(stringBuilder.toString(), throwable, v2.l, bl, null, a.a(n2), null);
        }

        public a(v v2, Throwable throwable, boolean bl, i i2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Decoder init failed: ");
            stringBuilder.append(i2.a);
            stringBuilder.append(", ");
            stringBuilder.append((Object)v2);
            String string2 = stringBuilder.toString();
            String string3 = v2.l;
            String string4 = ai.a >= 21 ? a.a(throwable) : null;
            this(string2, throwable, string3, bl, i2, string4, null);
        }

        private a(String string2, Throwable throwable, String string3, boolean bl, i i2, String string4, a a2) {
            super(string2, throwable);
            this.a = string3;
            this.b = bl;
            this.c = i2;
            this.d = string4;
            this.e = a2;
        }

        private a a(a a2) {
            a a3 = new a(this.getMessage(), this.getCause(), this.a, this.b, this.c, this.d, a2);
            return a3;
        }

        private static String a(int n2) {
            String string2 = n2 < 0 ? "neg_" : "";
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("com.applovin.exoplayer2.mediacodec.MediaCodecRenderer_");
            stringBuilder.append(string2);
            stringBuilder.append(Math.abs((int)n2));
            return stringBuilder.toString();
        }

        private static String a(Throwable throwable) {
            if (throwable instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException)throwable).getDiagnosticInfo();
            }
            return null;
        }
    }

}

