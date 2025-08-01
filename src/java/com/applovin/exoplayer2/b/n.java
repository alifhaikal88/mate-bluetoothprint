/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.AudioAttributes
 *  android.media.AudioAttributes$Builder
 *  android.media.AudioFormat
 *  android.media.AudioFormat$Builder
 *  android.media.AudioManager
 *  android.media.AudioTrack
 *  android.media.AudioTrack$Builder
 *  android.media.AudioTrack$StreamEventCallback
 *  android.media.PlaybackParams
 *  android.os.ConditionVariable
 *  android.os.Handler
 *  android.os.SystemClock
 *  android.util.Pair
 *  androidx.emoji2.text.ConcurrencyHelpers$
 *  androidx.emoji2.text.ConcurrencyHelpers$$ExternalSyntheticLambda0
 *  com.applovin.exoplayer2.am
 *  com.applovin.exoplayer2.b.e
 *  com.applovin.exoplayer2.b.r
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.u
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.UnsupportedOperationException
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 *  java.util.ArrayDeque
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Objects
 *  java.util.concurrent.Executor
 */
package com.applovin.exoplayer2.b;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import androidx.emoji2.text.ConcurrencyHelpers$;
import com.applovin.exoplayer2.am;
import com.applovin.exoplayer2.b.f;
import com.applovin.exoplayer2.b.h;
import com.applovin.exoplayer2.b.j;
import com.applovin.exoplayer2.b.k;
import com.applovin.exoplayer2.b.l;
import com.applovin.exoplayer2.b.m;
import com.applovin.exoplayer2.b.o;
import com.applovin.exoplayer2.b.p;
import com.applovin.exoplayer2.b.r;
import com.applovin.exoplayer2.b.t;
import com.applovin.exoplayer2.b.u;
import com.applovin.exoplayer2.b.w;
import com.applovin.exoplayer2.b.x;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.v;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;

public final class n
implements com.applovin.exoplayer2.b.h {
    public static boolean a;
    private long A;
    private long B;
    private long C;
    private long D;
    private int E;
    private boolean F;
    private boolean G;
    private long H;
    private float I;
    private com.applovin.exoplayer2.b.f[] J;
    private ByteBuffer[] K;
    private ByteBuffer L;
    private int M;
    private ByteBuffer N;
    private byte[] O;
    private int P;
    private int Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private boolean U;
    private int V;
    private k W;
    private boolean X;
    private long Y;
    private boolean Z;
    private boolean aa;
    private final com.applovin.exoplayer2.b.e b;
    private final a c;
    private final boolean d;
    private final m e;
    private final x f;
    private final com.applovin.exoplayer2.b.f[] g;
    private final com.applovin.exoplayer2.b.f[] h;
    private final ConditionVariable i;
    private final j j;
    private final ArrayDeque<e> k;
    private final boolean l;
    private final int m;
    private h n;
    private final f<h.b> o;
    private final f<h.e> p;
    private h.c q;
    private b r;
    private b s;
    private AudioTrack t;
    private com.applovin.exoplayer2.b.d u;
    private e v;
    private e w;
    private am x;
    private ByteBuffer y;
    private int z;

    public n(com.applovin.exoplayer2.b.e e2, a a2, boolean bl, boolean bl2, int n2) {
        e e3;
        m m2;
        x x2;
        this.b = e2;
        this.c = com.applovin.exoplayer2.l.a.b(a2);
        boolean bl3 = ai.a >= 21 && bl;
        this.d = bl3;
        boolean bl4 = ai.a >= 23 && bl2;
        this.l = bl4;
        if (ai.a < 29) {
            n2 = 0;
        }
        this.m = n2;
        this.i = new ConditionVariable(true);
        this.j = new j(new g());
        this.e = m2 = new m();
        this.f = x2 = new x();
        ArrayList arrayList = new ArrayList();
        Object[] arrobject = new l[]{new t(), m2, x2};
        Collections.addAll((Collection)arrayList, (Object[])arrobject);
        Collections.addAll((Collection)arrayList, (Object[])a2.a());
        this.g = (com.applovin.exoplayer2.b.f[])arrayList.toArray((Object[])new com.applovin.exoplayer2.b.f[0]);
        com.applovin.exoplayer2.b.f[] arrf = new com.applovin.exoplayer2.b.f[]{new p()};
        this.h = arrf;
        this.I = 1.0f;
        this.u = com.applovin.exoplayer2.b.d.a;
        this.V = 0;
        this.W = new k(0, 0.0f);
        this.w = e3 = new e(am.a, false, 0L, 0L);
        this.x = am.a;
        this.Q = -1;
        this.J = new com.applovin.exoplayer2.b.f[0];
        this.K = new ByteBuffer[0];
        this.k = new ArrayDeque();
        this.o = new f(100L);
        this.p = new f(100L);
    }

    private long A() {
        if (this.s.c == 0) {
            return this.C / (long)this.s.d;
        }
        return this.D;
    }

    private void B() {
        if (!this.S) {
            this.S = true;
            this.j.e(this.A());
            this.t.stop();
            this.z = 0;
        }
    }

    private static int a(int n2, int n3) {
        AudioAttributes audioAttributes = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
        for (int i2 = 8; i2 > 0; --i2) {
            if (!AudioTrack.isDirectPlaybackSupported((AudioFormat)new AudioFormat.Builder().setEncoding(n2).setSampleRate(n3).setChannelMask(ai.f(i2)).build(), (AudioAttributes)audioAttributes)) continue;
            return i2;
        }
        return 0;
    }

    private static int a(int n2, ByteBuffer byteBuffer) {
        switch (n2) {
            default: {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unexpected audio encoding: ");
                stringBuilder.append(n2);
                throw new IllegalStateException(stringBuilder.toString());
            }
            case 17: {
                return com.applovin.exoplayer2.b.c.a(byteBuffer);
            }
            case 16: {
                return 1024;
            }
            case 15: {
                return 512;
            }
            case 14: {
                int n3 = com.applovin.exoplayer2.b.b.b(byteBuffer);
                if (n3 == -1) {
                    return 0;
                }
                return 16 * com.applovin.exoplayer2.b.b.a(byteBuffer, n3);
            }
            case 11: 
            case 12: {
                return 2048;
            }
            case 10: {
                return 1024;
            }
            case 9: {
                int n4 = r.b((int)ai.a(byteBuffer, byteBuffer.position()));
                if (n4 != -1) {
                    return n4;
                }
                throw new IllegalArgumentException();
            }
            case 7: 
            case 8: {
                return o.a(byteBuffer);
            }
            case 5: 
            case 6: 
            case 18: 
        }
        return com.applovin.exoplayer2.b.b.a(byteBuffer);
    }

    private int a(AudioFormat audioFormat, AudioAttributes audioAttributes) {
        if (ai.a >= 31) {
            return AudioManager.getPlaybackOffloadSupport((AudioFormat)audioFormat, (AudioAttributes)audioAttributes);
        }
        if (!AudioManager.isOffloadedPlaybackSupported((AudioFormat)audioFormat, (AudioAttributes)audioAttributes)) {
            return 0;
        }
        if (ai.a == 30 && ai.d.startsWith("Pixel")) {
            return 2;
        }
        return 1;
    }

    private static int a(AudioTrack audioTrack, ByteBuffer byteBuffer, int n2) {
        return audioTrack.write(byteBuffer, n2, 1);
    }

    private int a(AudioTrack audioTrack, ByteBuffer byteBuffer, int n2, long l2) {
        int n3;
        int n4;
        if (ai.a >= 26) {
            return audioTrack.write(byteBuffer, n2, 1, l2 * 1000L);
        }
        if (this.y == null) {
            ByteBuffer byteBuffer2;
            this.y = byteBuffer2 = ByteBuffer.allocate((int)16);
            byteBuffer2.order(ByteOrder.BIG_ENDIAN);
            this.y.putInt(1431633921);
        }
        if (this.z == 0) {
            this.y.putInt(4, n2);
            this.y.putLong(8, l2 * 1000L);
            this.y.position(0);
            this.z = n2;
        }
        if ((n4 = this.y.remaining()) > 0) {
            int n5 = audioTrack.write(this.y, n4, 1);
            if (n5 < 0) {
                this.z = 0;
                return n5;
            }
            if (n5 < n4) {
                return 0;
            }
        }
        if ((n3 = n.a(audioTrack, byteBuffer, n2)) < 0) {
            this.z = 0;
            return n3;
        }
        this.z -= n3;
        return n3;
    }

    private void a(long l2) throws h.e {
        int n2;
        int n3 = n2 = this.J.length;
        while (n3 >= 0) {
            ByteBuffer byteBuffer;
            if (n3 > 0) {
                byteBuffer = this.K[n3 - 1];
            } else {
                byteBuffer = this.L;
                if (byteBuffer == null) {
                    byteBuffer = com.applovin.exoplayer2.b.f.a;
                }
            }
            if (n3 == n2) {
                this.a(byteBuffer, l2);
            } else {
                ByteBuffer byteBuffer2;
                com.applovin.exoplayer2.b.f f2 = this.J[n3];
                if (n3 > this.Q) {
                    f2.a(byteBuffer);
                }
                this.K[n3] = byteBuffer2 = f2.c();
                if (byteBuffer2.hasRemaining()) {
                    ++n3;
                    continue;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            }
            --n3;
        }
    }

    private void a(AudioTrack audioTrack) {
        if (this.n == null) {
            this.n = new h();
        }
        this.n.a(audioTrack);
    }

    private static void a(AudioTrack audioTrack, float f2) {
        audioTrack.setVolume(f2);
    }

    private void a(am am2, boolean bl) {
        e e2 = this.w();
        if (!am2.equals((Object)e2.a) || bl != e2.b) {
            e e3 = new e(am2, bl, -9223372036854775807L, -9223372036854775807L);
            if (this.y()) {
                this.v = e3;
                return;
            }
            this.w = e3;
        }
    }

    private void a(ByteBuffer byteBuffer, long l2) throws h.e {
        int n2;
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        ByteBuffer byteBuffer2 = this.N;
        boolean bl = true;
        if (byteBuffer2 != null) {
            boolean bl2 = byteBuffer2 == byteBuffer;
            com.applovin.exoplayer2.l.a.a(bl2);
        } else {
            this.N = byteBuffer;
            if (ai.a < 21) {
                int n3 = byteBuffer.remaining();
                byte[] arrby = this.O;
                if (arrby == null || arrby.length < n3) {
                    this.O = new byte[n3];
                }
                int n4 = byteBuffer.position();
                byteBuffer.get(this.O, 0, n3);
                byteBuffer.position(n4);
                this.P = 0;
            }
        }
        int n5 = byteBuffer.remaining();
        if (ai.a < 21) {
            int n6 = this.j.b(this.C);
            if (n6 > 0) {
                int n7 = Math.min((int)n5, (int)n6);
                n2 = this.t.write(this.O, this.P, n7);
                if (n2 > 0) {
                    this.P = n2 + this.P;
                    byteBuffer.position(n2 + byteBuffer.position());
                }
            } else {
                n2 = 0;
            }
        } else if (this.X) {
            boolean bl3 = l2 != -9223372036854775807L;
            com.applovin.exoplayer2.l.a.b(bl3);
            n2 = this.a(this.t, byteBuffer, n5, l2);
        } else {
            n2 = n.a(this.t, byteBuffer, n5);
        }
        this.Y = SystemClock.elapsedRealtime();
        if (n2 < 0) {
            boolean bl4 = n.c(n2);
            if (bl4) {
                this.r();
            }
            h.e e2 = new h.e(n2, this.s.a, bl4);
            h.c c2 = this.q;
            if (c2 != null) {
                c2.a(e2);
            }
            if (!e2.b) {
                this.p.a(e2);
                return;
            }
            throw e2;
        }
        this.p.a();
        if (n.b(this.t)) {
            long l3 = this.D;
            if (l3 > 0L) {
                this.aa = false;
            }
            if (this.T && this.q != null && n2 < n5 && !this.aa) {
                long l4 = this.j.c(l3);
                this.q.b(l4);
            }
        }
        if (this.s.c == 0) {
            this.C += (long)n2;
        }
        if (n2 == n5) {
            if (this.s.c != 0) {
                if (byteBuffer != this.L) {
                    bl = false;
                }
                com.applovin.exoplayer2.l.a.b(bl);
                this.D += (long)(this.E * this.M);
            }
            this.N = null;
        }
    }

    private boolean a(v v2, com.applovin.exoplayer2.b.d d2) {
        boolean bl;
        block8 : {
            block9 : {
                int n2 = ai.a;
                bl = false;
                if (n2 < 29) break block8;
                if (this.m == 0) {
                    return false;
                }
                int n3 = com.applovin.exoplayer2.l.u.b((String)com.applovin.exoplayer2.l.a.b(v2.l), (String)v2.i);
                if (n3 == 0) {
                    return false;
                }
                int n4 = ai.f(v2.y);
                if (n4 == 0) {
                    return false;
                }
                int n5 = this.a(n.b(v2.z, n4, n3), d2.a());
                bl = false;
                if (n5 == 0) break block8;
                if (n5 != 1) {
                    if (n5 == 2) {
                        return true;
                    }
                    throw new IllegalStateException();
                }
                boolean bl2 = v2.B != 0 || v2.C != 0;
                boolean bl3 = this.m == 1;
                if (!bl2) break block9;
                bl = false;
                if (bl3) break block8;
            }
            bl = true;
        }
        return bl;
    }

    private static boolean a(v v2, com.applovin.exoplayer2.b.e e2) {
        return n.b(v2, e2) != null;
    }

    private static AudioFormat b(int n2, int n3, int n4) {
        return new AudioFormat.Builder().setSampleRate(n2).setChannelMask(n3).setEncoding(n4).build();
    }

    private static Pair<Integer, Integer> b(v v2, com.applovin.exoplayer2.b.e e2) {
        int n2;
        if (e2 == null) {
            return null;
        }
        int n3 = com.applovin.exoplayer2.l.u.b((String)com.applovin.exoplayer2.l.a.b(v2.l), (String)v2.i);
        int n4 = 6;
        boolean bl = n3 == 5 || n3 == n4 || n3 == 18 || n3 == 17 || n3 == 7 || n3 == 8 || n3 == 14;
        if (!bl) {
            return null;
        }
        if (n3 == 18 && !e2.a(18)) {
            n3 = 6;
        } else if (n3 == 8 && !e2.a(8)) {
            n3 = 7;
        }
        if (!e2.a(n3)) {
            return null;
        }
        if (n3 == 18) {
            if (ai.a >= 29 && (n4 = n.a(18, v2.z)) == 0) {
                q.c((String)"DefaultAudioSink", (String)"E-AC3 JOC encoding supported but no channel count supported");
                return null;
            }
        } else {
            n4 = v2.y;
            if (n4 > e2.a()) {
                return null;
            }
        }
        if ((n2 = n.e(n4)) == 0) {
            return null;
        }
        return Pair.create((Object)n3, (Object)n2);
    }

    private void b(long l2) {
        am am2 = this.x() ? this.c.a(this.v()) : am.a;
        am am3 = am2;
        boolean bl = this.x() ? this.c.a(this.m()) : false;
        ArrayDeque<e> arrayDeque = this.k;
        long l3 = Math.max((long)0L, (long)l2);
        long l4 = this.s.b(this.A());
        e e2 = new e(am3, bl, l3, l4);
        arrayDeque.add((Object)e2);
        this.n();
        h.c c2 = this.q;
        if (c2 != null) {
            c2.a(bl);
        }
    }

    private static void b(AudioTrack audioTrack, float f2) {
        audioTrack.setStereoVolume(f2, f2);
    }

    private void b(am am2) {
        if (this.y()) {
            PlaybackParams playbackParams = new PlaybackParams().allowDefaults().setSpeed(am2.b).setPitch(am2.c).setAudioFallbackMode(2);
            try {
                this.t.setPlaybackParams(playbackParams);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                q.b((String)"DefaultAudioSink", (String)"Failed to set playback params", (Throwable)illegalArgumentException);
            }
            am2 = new am(this.t.getPlaybackParams().getSpeed(), this.t.getPlaybackParams().getPitch());
            this.j.a(am2.b);
        }
        this.x = am2;
    }

    private static boolean b(AudioTrack audioTrack) {
        return ai.a >= 29 && audioTrack.isOffloadedPlayback();
    }

    private long c(long l2) {
        while (!this.k.isEmpty() && l2 >= ((e)this.k.getFirst()).d) {
            this.w = (e)this.k.remove();
        }
        long l3 = l2 - this.w.d;
        if (this.w.a.equals((Object)am.a)) {
            return l3 + this.w.c;
        }
        if (this.k.isEmpty()) {
            return this.c.a(l3) + this.w.c;
        }
        e e2 = (e)this.k.getFirst();
        long l4 = ai.a(e2.d - l2, this.w.a.b);
        return e2.c - l4;
    }

    private static boolean c(int n2) {
        return ai.a >= 24 && n2 == -6 || n2 == -32;
    }

    private long d(long l2) {
        return l2 + this.s.b(this.c.b());
    }

    private boolean d(int n2) {
        return this.d && ai.e(n2);
    }

    private static int e(int n2) {
        if (ai.a <= 28) {
            if (n2 == 7) {
                n2 = 8;
            } else if (n2 == 3 || n2 == 4 || n2 == 5) {
                n2 = 6;
            }
        }
        if (ai.a <= 26 && "fugu".equals((Object)ai.b) && n2 == 1) {
            n2 = 2;
        }
        return ai.f(n2);
    }

    private static int f(int n2) {
        switch (n2) {
            default: {
                throw new IllegalArgumentException();
            }
            case 17: {
                return 336000;
            }
            case 16: {
                return 256000;
            }
            case 15: {
                return 8000;
            }
            case 14: {
                return 3062500;
            }
            case 12: {
                return 7000;
            }
            case 11: {
                return 16000;
            }
            case 10: {
                return 100000;
            }
            case 9: {
                return 40000;
            }
            case 8: {
                return 2250000;
            }
            case 7: {
                return 192000;
            }
            case 6: 
            case 18: {
                return 768000;
            }
            case 5: 
        }
        return 80000;
    }

    private void n() {
        com.applovin.exoplayer2.b.f[] arrf = this.s.i;
        ArrayList arrayList = new ArrayList();
        for (com.applovin.exoplayer2.b.f f2 : arrf) {
            if (f2.a()) {
                arrayList.add((Object)f2);
                continue;
            }
            f2.e();
        }
        int n2 = arrayList.size();
        this.J = (com.applovin.exoplayer2.b.f[])arrayList.toArray((Object[])new com.applovin.exoplayer2.b.f[n2]);
        this.K = new ByteBuffer[n2];
        this.o();
    }

    private void o() {
        com.applovin.exoplayer2.b.f[] arrf;
        for (int i2 = 0; i2 < (arrf = this.J).length; ++i2) {
            com.applovin.exoplayer2.b.f f2 = arrf[i2];
            f2.e();
            this.K[i2] = f2.c();
        }
    }

    private void p() throws h.b {
        AudioTrack audioTrack;
        this.i.block();
        this.t = audioTrack = this.q();
        if (n.b(audioTrack)) {
            this.a(this.t);
            if (this.m != 3) {
                this.t.setOffloadDelayPadding(this.s.a.B, this.s.a.C);
            }
        }
        this.V = this.t.getAudioSessionId();
        j j2 = this.j;
        AudioTrack audioTrack2 = this.t;
        boolean bl = this.s.c == 2;
        j2.a(audioTrack2, bl, this.s.g, this.s.d, this.s.h);
        this.t();
        if (this.W.a != 0) {
            this.t.attachAuxEffect(this.W.a);
            this.t.setAuxEffectSendLevel(this.W.b);
        }
        this.G = true;
    }

    private AudioTrack q() throws h.b {
        try {
            AudioTrack audioTrack = com.applovin.exoplayer2.l.a.b(this.s).a(this.X, this.u, this.V);
            return audioTrack;
        }
        catch (h.b b2) {
            this.r();
            h.c c2 = this.q;
            if (c2 != null) {
                c2.a(b2);
            }
            throw b2;
        }
    }

    private void r() {
        if (!this.s.a()) {
            return;
        }
        this.Z = true;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private boolean s() throws h.e {
        block5 : {
            if (this.Q == -1) break block5;
            var1_1 = false;
            ** GOTO lbl8
        }
        this.Q = 0;
        do {
            var1_1 = true;
lbl8: // 2 sources:
            var2_2 = this.Q;
            var3_3 = this.J;
            if (var2_2 >= var3_3.length) break;
            var5_4 = var3_3[var2_2];
            if (var1_1) {
                var5_4.b();
            }
            this.a(-9223372036854775807L);
            if (!var5_4.d()) {
                return false;
            }
            this.Q = 1 + this.Q;
        } while (true);
        var4_5 = this.N;
        if (var4_5 != null) {
            this.a(var4_5, -9223372036854775807L);
            if (this.N != null) {
                return false;
            }
        }
        this.Q = -1;
        return true;
    }

    private void t() {
        if (!this.y()) {
            return;
        }
        if (ai.a >= 21) {
            n.a(this.t, this.I);
            return;
        }
        n.b(this.t, this.I);
    }

    private void u() {
        e e2;
        this.A = 0L;
        this.B = 0L;
        this.C = 0L;
        this.D = 0L;
        this.aa = false;
        this.E = 0;
        this.w = e2 = new e(this.v(), this.m(), 0L, 0L);
        this.H = 0L;
        this.v = null;
        this.k.clear();
        this.L = null;
        this.M = 0;
        this.N = null;
        this.S = false;
        this.R = false;
        this.Q = -1;
        this.y = null;
        this.z = 0;
        this.f.k();
        this.o();
    }

    private am v() {
        return this.w().a;
    }

    private e w() {
        e e2 = this.v;
        if (e2 != null) {
            return e2;
        }
        if (!this.k.isEmpty()) {
            return (e)this.k.getLast();
        }
        return this.w;
    }

    private boolean x() {
        return !this.X && "audio/raw".equals((Object)this.s.a.l) && !this.d(this.s.a.A);
    }

    private boolean y() {
        return this.t != null;
    }

    private long z() {
        if (this.s.c == 0) {
            return this.A / (long)this.s.b;
        }
        return this.B;
    }

    @Override
    public long a(boolean bl) {
        if (this.y() && !this.G) {
            return this.d(this.c(Math.min((long)this.j.a(bl), (long)this.s.b(this.A()))));
        }
        return Long.MIN_VALUE;
    }

    @Override
    public void a() {
        this.T = true;
        if (this.y()) {
            this.j.a();
            this.t.play();
        }
    }

    @Override
    public void a(float f2) {
        if (this.I != f2) {
            this.I = f2;
            this.t();
        }
    }

    @Override
    public void a(int n2) {
        if (this.V != n2) {
            this.V = n2;
            boolean bl = n2 != 0;
            this.U = bl;
            this.j();
        }
    }

    @Override
    public void a(am am2) {
        am am3 = new am(ai.a(am2.b, 0.1f, 8.0f), ai.a(am2.c, 0.1f, 8.0f));
        if (this.l && ai.a >= 23) {
            this.b(am3);
            return;
        }
        this.a(am3, this.m());
    }

    @Override
    public void a(com.applovin.exoplayer2.b.d d2) {
        if (this.u.equals(d2)) {
            return;
        }
        this.u = d2;
        if (this.X) {
            return;
        }
        this.j();
    }

    @Override
    public void a(h.c c2) {
        this.q = c2;
    }

    @Override
    public void a(k k2) {
        if (this.W.equals(k2)) {
            return;
        }
        int n2 = k2.a;
        float f2 = k2.b;
        if (this.t != null) {
            if (this.W.a != n2) {
                this.t.attachAuxEffect(n2);
            }
            if (n2 != 0) {
                this.t.setAuxEffectSendLevel(f2);
            }
        }
        this.W = k2;
    }

    @Override
    public void a(v v2, int n2, int[] arrn) throws h.a {
        h.a a2;
        block15 : {
            int n3;
            int n4;
            int n5;
            int n6;
            int n7;
            int n8;
            com.applovin.exoplayer2.b.f[] arrf;
            block13 : {
                com.applovin.exoplayer2.b.f[] arrf2;
                int n9;
                block14 : {
                    block12 : {
                        int[] arrn2;
                        if (!"audio/raw".equals((Object)v2.l)) break block12;
                        com.applovin.exoplayer2.l.a.a(ai.d(v2.A));
                        n8 = ai.c(v2.A, v2.y);
                        com.applovin.exoplayer2.b.f[] arrf3 = this.d(v2.A) ? this.h : this.g;
                        this.f.a(v2.B, v2.C);
                        if (ai.a < 21 && v2.y == 8 && arrn == null) {
                            arrn2 = new int[6];
                            int n10 = 0;
                            while (n10 < 6) {
                                arrn2[n10] = n10++;
                            }
                        } else {
                            arrn2 = arrn;
                        }
                        this.e.a(arrn2);
                        f.a a3 = new f.a(v2.z, v2.y, v2.A);
                        int n11 = arrf3.length;
                        for (int i2 = 0; i2 < n11; ++i2) {
                            com.applovin.exoplayer2.b.f f2 = arrf3[i2];
                            try {
                                f.a a4 = f2.a(a3);
                                boolean bl = f2.a();
                                if (!bl) continue;
                                a3 = a4;
                            }
                            catch (f.b b2) {
                                throw new h.a((Throwable)b2, v2);
                            }
                        }
                        int n12 = a3.d;
                        n4 = a3.b;
                        n3 = ai.f(a3.c);
                        int n13 = ai.c(n12, a3.c);
                        arrf = arrf3;
                        n5 = n12;
                        n7 = n13;
                        n6 = 0;
                        break block13;
                    }
                    arrf2 = new com.applovin.exoplayer2.b.f[]{};
                    n9 = v2.z;
                    if (!this.a(v2, this.u)) break block14;
                    int n14 = com.applovin.exoplayer2.l.u.b((String)com.applovin.exoplayer2.l.a.b(v2.l), (String)v2.i);
                    int n15 = ai.f(v2.y);
                    arrf = arrf2;
                    n5 = n14;
                    n3 = n15;
                    n8 = -1;
                    n7 = -1;
                    n4 = n9;
                    n6 = 1;
                    break block13;
                }
                Pair<Integer, Integer> pair = n.b(v2, this.b);
                if (pair == null) break block15;
                int n16 = (Integer)pair.first;
                int n17 = (Integer)pair.second;
                arrf = arrf2;
                n5 = n16;
                n8 = -1;
                n7 = -1;
                n3 = n17;
                n4 = n9;
                n6 = 2;
            }
            if (n5 != 0) {
                if (n3 != 0) {
                    this.Z = false;
                    boolean bl = this.l;
                    b b3 = new b(v2, n8, n6, n7, n4, n3, n5, n2, bl, arrf);
                    if (this.y()) {
                        this.r = b3;
                        return;
                    }
                    this.s = b3;
                    return;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid output channel config (mode=");
                stringBuilder.append(n6);
                stringBuilder.append(") for: ");
                stringBuilder.append((Object)v2);
                throw new h.a(stringBuilder.toString(), v2);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid output encoding (mode=");
            stringBuilder.append(n6);
            stringBuilder.append(") for: ");
            stringBuilder.append((Object)v2);
            throw new h.a(stringBuilder.toString(), v2);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unable to configure passthrough for: ");
        stringBuilder.append((Object)v2);
        a2 = new h.a(stringBuilder.toString(), v2);
        throw a2;
    }

    @Override
    public boolean a(v v2) {
        return this.b(v2) != 0;
    }

    @Override
    public boolean a(ByteBuffer byteBuffer, long l2, int n2) throws h.b, h.e {
        ByteBuffer byteBuffer2 = this.L;
        boolean bl = byteBuffer2 == null || byteBuffer == byteBuffer2;
        com.applovin.exoplayer2.l.a.a(bl);
        if (this.r != null) {
            if (!this.s()) {
                return false;
            }
            if (!this.r.a(this.s)) {
                this.B();
                if (this.e()) {
                    return false;
                }
                this.j();
            } else {
                this.s = this.r;
                this.r = null;
                if (n.b(this.t) && this.m != 3) {
                    this.t.setOffloadEndOfStream();
                    this.t.setOffloadDelayPadding(this.s.a.B, this.s.a.C);
                    this.aa = true;
                }
            }
            this.b(l2);
        }
        if (!this.y()) {
            try {
                this.p();
            }
            catch (h.b b2) {
                if (!b2.b) {
                    this.o.a(b2);
                    return false;
                }
                throw b2;
            }
        }
        this.o.a();
        if (this.G) {
            this.H = Math.max((long)0L, (long)l2);
            this.F = false;
            this.G = false;
            if (this.l && ai.a >= 23) {
                this.b(this.x);
            }
            this.b(l2);
            if (this.T) {
                this.a();
            }
        }
        if (!this.j.a(this.A())) {
            return false;
        }
        if (this.L == null) {
            boolean bl2 = byteBuffer.order() == ByteOrder.LITTLE_ENDIAN;
            com.applovin.exoplayer2.l.a.a(bl2);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (this.s.c != 0 && this.E == 0) {
                int n3;
                this.E = n3 = n.a(this.s.g, byteBuffer);
                if (n3 == 0) {
                    return true;
                }
            }
            if (this.v != null) {
                if (!this.s()) {
                    return false;
                }
                this.b(l2);
                this.v = null;
            }
            long l3 = this.H + this.s.a(this.z() - this.f.l());
            if (!this.F && Math.abs((long)(l3 - l2)) > 200000L) {
                this.q.a(new h.d(l2, l3));
                this.F = true;
            }
            if (this.F) {
                if (!this.s()) {
                    return false;
                }
                long l4 = l2 - l3;
                this.H = l4 + this.H;
                this.F = false;
                this.b(l2);
                h.c c2 = this.q;
                if (c2 != null && l4 != 0L) {
                    c2.a();
                }
            }
            if (this.s.c == 0) {
                this.A += (long)byteBuffer.remaining();
            } else {
                this.B += (long)(n2 * this.E);
            }
            this.L = byteBuffer;
            this.M = n2;
        }
        this.a(l2);
        if (!this.L.hasRemaining()) {
            this.L = null;
            this.M = 0;
            return true;
        }
        if (this.j.d(this.A())) {
            q.c((String)"DefaultAudioSink", (String)"Resetting stalled audio track");
            this.j();
            return true;
        }
        return false;
    }

    @Override
    public int b(v v2) {
        if ("audio/raw".equals((Object)v2.l)) {
            if (!ai.d(v2.A)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid PCM encoding: ");
                stringBuilder.append(v2.A);
                q.c((String)"DefaultAudioSink", (String)stringBuilder.toString());
                return 0;
            }
            if (v2.A != 2) {
                if (this.d && v2.A == 4) {
                    return 2;
                }
                return 1;
            }
            return 2;
        }
        if (!this.Z && this.a(v2, this.u)) {
            return 2;
        }
        if (n.a(v2, this.b)) {
            return 2;
        }
        return 0;
    }

    @Override
    public void b() {
        this.F = true;
    }

    @Override
    public void b(boolean bl) {
        this.a(this.v(), bl);
    }

    @Override
    public void c() throws h.e {
        if (!this.R && this.y() && this.s()) {
            this.B();
            this.R = true;
        }
    }

    @Override
    public boolean d() {
        return !this.y() || this.R && !this.e();
        {
        }
    }

    @Override
    public boolean e() {
        return this.y() && this.j.f(this.A());
    }

    @Override
    public am f() {
        if (this.l) {
            return this.x;
        }
        return this.v();
    }

    @Override
    public void g() {
        boolean bl = ai.a >= 21;
        com.applovin.exoplayer2.l.a.b(bl);
        com.applovin.exoplayer2.l.a.b(this.U);
        if (!this.X) {
            this.X = true;
            this.j();
        }
    }

    @Override
    public void h() {
        if (this.X) {
            this.X = false;
            this.j();
        }
    }

    @Override
    public void i() {
        this.T = false;
        if (this.y() && this.j.c()) {
            this.t.pause();
        }
    }

    @Override
    public void j() {
        if (this.y()) {
            b b2;
            this.u();
            if (this.j.b()) {
                this.t.pause();
            }
            if (n.b(this.t)) {
                com.applovin.exoplayer2.l.a.b(this.n).b(this.t);
            }
            final AudioTrack audioTrack = this.t;
            this.t = null;
            if (ai.a < 21 && !this.U) {
                this.V = 0;
            }
            if ((b2 = this.r) != null) {
                this.s = b2;
                this.r = null;
            }
            this.j.d();
            this.i.close();
            new Thread("ExoPlayer:AudioTrackReleaseThread"){

                public void run() {
                    try {
                        audioTrack.flush();
                        audioTrack.release();
                        return;
                    }
                    finally {
                        n.this.i.open();
                    }
                }
            }.start();
        }
        this.p.a();
        this.o.a();
    }

    @Override
    public void k() {
        if (ai.a < 25) {
            this.j();
            return;
        }
        this.p.a();
        this.o.a();
        if (!this.y()) {
            return;
        }
        this.u();
        if (this.j.b()) {
            this.t.pause();
        }
        this.t.flush();
        this.j.d();
        j j2 = this.j;
        AudioTrack audioTrack = this.t;
        boolean bl = this.s.c == 2;
        j2.a(audioTrack, bl, this.s.g, this.s.d, this.s.h);
        this.G = true;
    }

    @Override
    public void l() {
        this.j();
        com.applovin.exoplayer2.b.f[] arrf = this.g;
        int n2 = arrf.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            arrf[i2].f();
        }
        com.applovin.exoplayer2.b.f[] arrf2 = this.h;
        int n3 = arrf2.length;
        for (int i3 = 0; i3 < n3; ++i3) {
            arrf2[i3].f();
        }
        this.T = false;
        this.Z = false;
    }

    public boolean m() {
        return this.w().b;
    }

    public static interface a {
        public long a(long var1);

        public am a(am var1);

        public boolean a(boolean var1);

        public com.applovin.exoplayer2.b.f[] a();

        public long b();
    }

    private static final class b {
        public final v a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final com.applovin.exoplayer2.b.f[] i;

        public b(v v2, int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl, com.applovin.exoplayer2.b.f[] arrf) {
            this.a = v2;
            this.b = n2;
            this.c = n3;
            this.d = n4;
            this.e = n5;
            this.f = n6;
            this.g = n7;
            this.i = arrf;
            this.h = this.a(n8, bl);
        }

        private int a(float f2) {
            int n2 = AudioTrack.getMinBufferSize((int)this.e, (int)this.f, (int)this.g);
            boolean bl = n2 != -2;
            com.applovin.exoplayer2.l.a.b(bl);
            int n3 = ai.a(n2 * 4, (int)this.c(250000L) * this.d, Math.max((int)n2, (int)((int)this.c(750000L) * this.d)));
            if (f2 != 1.0f) {
                n3 = Math.round((float)(f2 * (float)n3));
            }
            return n3;
        }

        private int a(int n2, boolean bl) {
            if (n2 != 0) {
                return n2;
            }
            int n3 = this.c;
            if (n3 != 0) {
                if (n3 != 1) {
                    if (n3 == 2) {
                        return this.d(250000L);
                    }
                    throw new IllegalStateException();
                }
                return this.d(50000000L);
            }
            float f2 = bl ? 8.0f : 1.0f;
            return this.a(f2);
        }

        private static AudioAttributes a(com.applovin.exoplayer2.b.d d2, boolean bl) {
            if (bl) {
                return b.b();
            }
            return d2.a();
        }

        private AudioTrack a(com.applovin.exoplayer2.b.d d2, int n2) {
            int n3 = ai.g(d2.d);
            if (n2 == 0) {
                AudioTrack audioTrack = new AudioTrack(n3, this.e, this.f, this.g, this.h, 1);
                return audioTrack;
            }
            AudioTrack audioTrack = new AudioTrack(n3, this.e, this.f, this.g, this.h, 1, n2);
            return audioTrack;
        }

        private static AudioAttributes b() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        private AudioTrack b(boolean bl, com.applovin.exoplayer2.b.d d2, int n2) {
            if (ai.a >= 29) {
                return this.c(bl, d2, n2);
            }
            if (ai.a >= 21) {
                return this.d(bl, d2, n2);
            }
            return this.a(d2, n2);
        }

        private AudioTrack c(boolean bl, com.applovin.exoplayer2.b.d d2, int n2) {
            AudioFormat audioFormat = n.b(this.e, this.f, this.g);
            AudioAttributes audioAttributes = b.a(d2, bl);
            AudioTrack.Builder builder = new AudioTrack.Builder().setAudioAttributes(audioAttributes).setAudioFormat(audioFormat);
            int n3 = 1;
            AudioTrack.Builder builder2 = builder.setTransferMode(n3).setBufferSizeInBytes(this.h).setSessionId(n2);
            if (this.c != n3) {
                n3 = 0;
            }
            return builder2.setOffloadedPlayback((boolean)n3).build();
        }

        private int d(long l2) {
            int n2 = n.f(this.g);
            if (this.g == 5) {
                n2 *= 2;
            }
            return (int)(l2 * (long)n2 / 1000000L);
        }

        private AudioTrack d(boolean bl, com.applovin.exoplayer2.b.d d2, int n2) {
            AudioTrack audioTrack = new AudioTrack(b.a(d2, bl), n.b(this.e, this.f, this.g), this.h, 1, n2);
            return audioTrack;
        }

        public long a(long l2) {
            return l2 * 1000000L / (long)this.a.z;
        }

        /*
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        public AudioTrack a(boolean bl, com.applovin.exoplayer2.b.d d2, int n2) throws h.b {
            void var4_9;
            int n3;
            AudioTrack audioTrack = this.b(bl, d2, n2);
            n3 = audioTrack.getState();
            if (n3 == 1) {
                return audioTrack;
            }
            try {
                audioTrack.release();
            }
            catch (Exception exception) {}
            h.b b2 = new h.b(n3, this.e, this.f, this.h, this.a, this.a(), null);
            throw b2;
            catch (IllegalArgumentException illegalArgumentException) {
            }
            catch (UnsupportedOperationException unsupportedOperationException) {
                // empty catch block
            }
            void var5_10 = var4_9;
            h.b b3 = new h.b(0, this.e, this.f, this.h, this.a, this.a(), (Exception)var5_10);
            throw b3;
        }

        public boolean a() {
            return this.c == 1;
        }

        public boolean a(b b2) {
            return b2.c == this.c && b2.g == this.g && b2.e == this.e && b2.f == this.f && b2.d == this.d;
        }

        public long b(long l2) {
            return l2 * 1000000L / (long)this.e;
        }

        public long c(long l2) {
            return l2 * (long)this.e / 1000000L;
        }
    }

    public static class c
    implements a {
        private final com.applovin.exoplayer2.b.f[] a;
        private final u b;
        private final w c;

        public /* varargs */ c(com.applovin.exoplayer2.b.f ... arrf) {
            this(arrf, new u(), new w());
        }

        public c(com.applovin.exoplayer2.b.f[] arrf, u u2, w w2) {
            com.applovin.exoplayer2.b.f[] arrf2 = new com.applovin.exoplayer2.b.f[2 + arrf.length];
            this.a = arrf2;
            System.arraycopy((Object)arrf, (int)0, (Object)arrf2, (int)0, (int)arrf.length);
            this.b = u2;
            this.c = w2;
            arrf2[arrf.length] = u2;
            arrf2[1 + arrf.length] = w2;
        }

        @Override
        public long a(long l2) {
            return this.c.a(l2);
        }

        @Override
        public am a(am am2) {
            this.c.a(am2.b);
            this.c.b(am2.c);
            return am2;
        }

        @Override
        public boolean a(boolean bl) {
            this.b.a(bl);
            return bl;
        }

        @Override
        public com.applovin.exoplayer2.b.f[] a() {
            return this.a;
        }

        @Override
        public long b() {
            return this.b.k();
        }
    }

    public static final class d
    extends RuntimeException {
        private d(String string2) {
            super(string2);
        }
    }

    private static final class e {
        public final am a;
        public final boolean b;
        public final long c;
        public final long d;

        private e(am am2, boolean bl, long l2, long l3) {
            this.a = am2;
            this.b = bl;
            this.c = l2;
            this.d = l3;
        }
    }

    private static final class f<T extends Exception> {
        private final long a;
        private T b;
        private long c;

        public f(long l2) {
            this.a = l2;
        }

        public void a() {
            this.b = null;
        }

        public void a(T t2) throws Exception {
            long l2 = SystemClock.elapsedRealtime();
            if (this.b == null) {
                this.b = t2;
                this.c = l2 + this.a;
            }
            if (l2 >= this.c) {
                T t3 = this.b;
                if (t3 != t2) {
                    t3.addSuppressed(t2);
                }
                T t4 = this.b;
                this.a();
                throw t4;
            }
        }
    }

    private final class g
    implements j.a {
        private g() {
        }

        @Override
        public void a(int n2, long l2) {
            if (n.this.q != null) {
                long l3 = SystemClock.elapsedRealtime() - n.this.Y;
                n.this.q.a(n2, l2, l3);
            }
        }

        @Override
        public void a(long l2) {
            if (n.this.q != null) {
                n.this.q.a(l2);
            }
        }

        @Override
        public void a(long l2, long l3, long l4, long l5) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Spurious audio timestamp (frame position mismatch): ");
            stringBuilder.append(l2);
            stringBuilder.append(", ");
            stringBuilder.append(l3);
            stringBuilder.append(", ");
            stringBuilder.append(l4);
            stringBuilder.append(", ");
            stringBuilder.append(l5);
            stringBuilder.append(", ");
            stringBuilder.append(n.this.z());
            stringBuilder.append(", ");
            stringBuilder.append(n.this.A());
            String string2 = stringBuilder.toString();
            if (!n.a) {
                q.c((String)"DefaultAudioSink", (String)string2);
                return;
            }
            throw new d(string2);
        }

        @Override
        public void b(long l2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ignoring impossibly large audio latency: ");
            stringBuilder.append(l2);
            q.c((String)"DefaultAudioSink", (String)stringBuilder.toString());
        }

        @Override
        public void b(long l2, long l3, long l4, long l5) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Spurious audio timestamp (system clock mismatch): ");
            stringBuilder.append(l2);
            stringBuilder.append(", ");
            stringBuilder.append(l3);
            stringBuilder.append(", ");
            stringBuilder.append(l4);
            stringBuilder.append(", ");
            stringBuilder.append(l5);
            stringBuilder.append(", ");
            stringBuilder.append(n.this.z());
            stringBuilder.append(", ");
            stringBuilder.append(n.this.A());
            String string2 = stringBuilder.toString();
            if (!n.a) {
                q.c((String)"DefaultAudioSink", (String)string2);
                return;
            }
            throw new d(string2);
        }
    }

    private final class h {
        private final Handler b = new Handler();
        private final AudioTrack.StreamEventCallback c;

        public h() {
            this.c = new AudioTrack.StreamEventCallback(){

                public void onDataRequest(AudioTrack audioTrack, int n2) {
                    boolean bl = audioTrack == n.this.t;
                    com.applovin.exoplayer2.l.a.b(bl);
                    if (n.this.q != null && n.this.T) {
                        n.this.q.b();
                    }
                }

                public void onTearDown(AudioTrack audioTrack) {
                    boolean bl = audioTrack == n.this.t;
                    com.applovin.exoplayer2.l.a.b(bl);
                    if (n.this.q != null && n.this.T) {
                        n.this.q.b();
                    }
                }
            };
        }

        public void a(AudioTrack audioTrack) {
            Handler handler = this.b;
            Objects.requireNonNull((Object)handler);
            audioTrack.registerStreamEventCallback((Executor)new ConcurrencyHelpers$.ExternalSyntheticLambda0(handler), this.c);
        }

        public void b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.c);
            this.b.removeCallbacksAndMessages(null);
        }

    }

}

