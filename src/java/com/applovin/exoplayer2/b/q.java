/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.media.MediaCrypto
 *  android.media.MediaFormat
 *  android.os.Handler
 *  com.applovin.exoplayer2.am
 *  com.applovin.exoplayer2.ar
 *  com.applovin.exoplayer2.ar$a
 *  com.applovin.exoplayer2.as
 *  com.applovin.exoplayer2.as$-CC
 *  com.applovin.exoplayer2.at
 *  com.applovin.exoplayer2.b.g
 *  com.applovin.exoplayer2.b.g$a
 *  com.applovin.exoplayer2.c.e
 *  com.applovin.exoplayer2.c.g
 *  com.applovin.exoplayer2.c.h
 *  com.applovin.exoplayer2.f.g
 *  com.applovin.exoplayer2.f.g$a
 *  com.applovin.exoplayer2.f.g$b
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  com.applovin.exoplayer2.l.s
 *  com.applovin.exoplayer2.l.t
 *  com.applovin.exoplayer2.l.u
 *  com.applovin.exoplayer2.p
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.v$a
 *  com.applovin.exoplayer2.w
 *  java.lang.Boolean
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.nio.ByteBuffer
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.b;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import com.applovin.exoplayer2.am;
import com.applovin.exoplayer2.ar;
import com.applovin.exoplayer2.as;
import com.applovin.exoplayer2.at;
import com.applovin.exoplayer2.b.d;
import com.applovin.exoplayer2.b.g;
import com.applovin.exoplayer2.b.h;
import com.applovin.exoplayer2.b.k;
import com.applovin.exoplayer2.c.e;
import com.applovin.exoplayer2.f.g;
import com.applovin.exoplayer2.f.i;
import com.applovin.exoplayer2.f.j;
import com.applovin.exoplayer2.f.l;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.s;
import com.applovin.exoplayer2.l.t;
import com.applovin.exoplayer2.l.u;
import com.applovin.exoplayer2.p;
import com.applovin.exoplayer2.v;
import com.applovin.exoplayer2.w;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class q
extends j
implements s {
    private final Context b;
    private final g.a c;
    private final h d;
    private int e;
    private boolean f;
    private v g;
    private long h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private ar.a m;

    public q(Context context, g.b b2, com.applovin.exoplayer2.f.k k2, boolean bl, Handler handler, g g2, h h2) {
        super(1, b2, k2, bl, 44100.0f);
        this.b = context.getApplicationContext();
        this.d = h2;
        this.c = new g.a(handler, g2);
        h2.a(new a());
    }

    public q(Context context, com.applovin.exoplayer2.f.k k2, boolean bl, Handler handler, g g2, h h2) {
        this(context, g.b.a, k2, bl, handler, g2, h2);
    }

    private void R() {
        long l2 = this.d.a(this.A());
        if (l2 != Long.MIN_VALUE) {
            if (!this.j) {
                l2 = Math.max((long)this.h, (long)l2);
            }
            this.h = l2;
            this.j = false;
        }
    }

    private static boolean S() {
        return ai.a == 23 && ("ZTE B2017G".equals((Object)ai.d) || "AXON 7 mini".equals((Object)ai.d));
    }

    private int a(i i2, v v2) {
        if ("OMX.google.raw.decoder".equals((Object)i2.a) && ai.a < 24 && (ai.a != 23 || !ai.c((Context)this.b))) {
            return -1;
        }
        return v2.m;
    }

    private static boolean b(String string) {
        return ai.a < 24 && "OMX.SEC.aac.dec".equals((Object)string) && "samsung".equals((Object)ai.c) && (ai.b.startsWith("zeroflte") || ai.b.startsWith("herolte") || ai.b.startsWith("heroqlte"));
    }

    @Override
    public boolean A() {
        return super.A() && this.d.d();
    }

    protected void B() {
        this.j = true;
    }

    @Override
    protected void C() {
        super.C();
        this.d.b();
    }

    @Override
    protected void D() throws p {
        try {
            this.d.c();
            return;
        }
        catch (h.e e2) {
            throw this.a((Throwable)e2, e2.c, e2.b, 5002);
        }
    }

    @Override
    protected float a(float f2, v v2, v[] arrv) {
        int n2 = arrv.length;
        int n3 = -1;
        for (int i2 = 0; i2 < n2; ++i2) {
            int n4 = arrv[i2].z;
            if (n4 == -1) continue;
            n3 = Math.max((int)n3, (int)n4);
        }
        if (n3 == -1) {
            return -1.0f;
        }
        return f2 * (float)n3;
    }

    protected int a(i i2, v v2, v[] arrv) {
        int n2 = this.a(i2, v2);
        if (arrv.length == 1) {
            return n2;
        }
        for (v v3 : arrv) {
            if (i2.a((v)v2, (v)v3).d == 0) continue;
            n2 = Math.max((int)n2, (int)this.a(i2, v3));
        }
        return n2;
    }

    @Override
    protected int a(com.applovin.exoplayer2.f.k k2, v v2) throws l.b {
        if (!u.a((String)v2.l)) {
            return as.-CC.b((int)0);
        }
        int n2 = ai.a >= 21 ? 32 : 0;
        boolean bl = v2.E != 0;
        boolean bl2 = q.c(v2);
        int n3 = 8;
        int n4 = 4;
        if (bl2 && this.d.a(v2) && (!bl || l.a() != null)) {
            return as.-CC.a((int)n4, (int)n3, (int)n2);
        }
        if ("audio/raw".equals((Object)v2.l) && !this.d.a(v2)) {
            return as.-CC.b((int)1);
        }
        if (!this.d.a(ai.b((int)2, (int)v2.y, (int)v2.z))) {
            return as.-CC.b((int)1);
        }
        List<i> list = this.a(k2, v2, false);
        if (list.isEmpty()) {
            return as.-CC.b((int)1);
        }
        if (!bl2) {
            return as.-CC.b((int)2);
        }
        i i2 = (i)list.get(0);
        boolean bl3 = i2.a(v2);
        if (bl3 && i2.c(v2)) {
            n3 = 16;
        }
        if (!bl3) {
            n4 = 3;
        }
        return as.-CC.a((int)n4, (int)n3, (int)n2);
    }

    protected MediaFormat a(v v2, String string, int n2, float f2) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", string);
        mediaFormat.setInteger("channel-count", v2.y);
        mediaFormat.setInteger("sample-rate", v2.z);
        t.a((MediaFormat)mediaFormat, (List)v2.n);
        t.a((MediaFormat)mediaFormat, (String)"max-input-size", (int)n2);
        if (ai.a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f2 != -1.0f && !q.S()) {
                mediaFormat.setFloat("operating-rate", f2);
            }
        }
        if (ai.a <= 28 && "audio/ac4".equals((Object)v2.l)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (ai.a >= 24 && this.d.b(ai.b((int)4, (int)v2.y, (int)v2.z)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        return mediaFormat;
    }

    @Override
    protected com.applovin.exoplayer2.c.h a(i i2, v v2, v v3) {
        com.applovin.exoplayer2.c.h h2 = i2.a(v2, v3);
        int n2 = h2.e;
        if (this.a(i2, v3) > this.e) {
            n2 |= 64;
        }
        int n3 = n2;
        String string = i2.a;
        int n4 = n3 != 0 ? 0 : h2.d;
        com.applovin.exoplayer2.c.h h3 = new com.applovin.exoplayer2.c.h(string, v2, v3, n4, n3);
        return h3;
    }

    @Override
    protected com.applovin.exoplayer2.c.h a(w w2) throws p {
        com.applovin.exoplayer2.c.h h2 = super.a(w2);
        this.c.a(w2.b, h2);
        return h2;
    }

    @Override
    protected g.a a(i i2, v v2, MediaCrypto mediaCrypto, float f2) {
        this.e = this.a(i2, v2, this.u());
        this.f = q.b(i2.a);
        MediaFormat mediaFormat = this.a(v2, i2.c, this.e, f2);
        boolean bl = "audio/raw".equals((Object)i2.b) && !"audio/raw".equals((Object)v2.l);
        Object object = bl ? v2 : null;
        this.g = object;
        return g.a.a((i)i2, (MediaFormat)mediaFormat, (v)v2, (MediaCrypto)mediaCrypto);
    }

    @Override
    protected List<i> a(com.applovin.exoplayer2.f.k k2, v v2, boolean bl) throws l.b {
        i i2;
        String string = v2.l;
        if (string == null) {
            return Collections.emptyList();
        }
        if (this.d.a(v2) && (i2 = l.a()) != null) {
            return Collections.singletonList((Object)i2);
        }
        ArrayList arrayList = l.a(k2.getDecoderInfos(string, bl, false), v2);
        if ("audio/eac3-joc".equals((Object)string)) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList2.addAll(k2.getDecoderInfos("audio/eac3", bl, false));
            arrayList = arrayList2;
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void a(int n2, Object object) throws p {
        if (n2 != 2) {
            if (n2 != 3) {
                if (n2 != 6) {
                    switch (n2) {
                        default: {
                            super.a(n2, object);
                            return;
                        }
                        case 11: {
                            this.m = (ar.a)object;
                            return;
                        }
                        case 10: {
                            this.d.a((Integer)object);
                            return;
                        }
                        case 9: 
                    }
                    this.d.b((Boolean)object);
                    return;
                }
                k k2 = (k)object;
                this.d.a(k2);
                return;
            }
            d d2 = (d)object;
            this.d.a(d2);
            return;
        }
        this.d.a(((Float)object).floatValue());
    }

    @Override
    protected void a(long l2, boolean bl) throws p {
        super.a(l2, bl);
        if (this.l) {
            this.d.k();
        } else {
            this.d.j();
        }
        this.h = l2;
        this.i = true;
        this.j = true;
    }

    public void a(am am2) {
        this.d.a(am2);
    }

    @Override
    protected void a(com.applovin.exoplayer2.c.g g2) {
        if (this.i && !g2.b()) {
            if (Math.abs((long)(g2.d - this.h)) > 500000L) {
                this.h = g2.d;
            }
            this.i = false;
        }
    }

    @Override
    protected void a(v v2, MediaFormat mediaFormat) throws p {
        int[] arrn;
        v v3 = this.g;
        if (v3 != null) {
            v2 = v3;
            arrn = null;
        } else if (this.G() == null) {
            arrn = null;
        } else {
            int n2 = "audio/raw".equals((Object)v2.l) ? v2.A : (ai.a >= 24 && mediaFormat.containsKey("pcm-encoding") ? mediaFormat.getInteger("pcm-encoding") : (mediaFormat.containsKey("v-bits-per-sample") ? ai.c((int)mediaFormat.getInteger("v-bits-per-sample")) : ("audio/raw".equals((Object)v2.l) ? v2.A : 2)));
            v v4 = new v.a().f("audio/raw").m(n2).n(v2.B).o(v2.C).k(mediaFormat.getInteger("channel-count")).l(mediaFormat.getInteger("sample-rate")).a();
            boolean bl = this.f;
            arrn = null;
            if (bl) {
                int n3 = v4.y;
                arrn = null;
                if (n3 == 6) {
                    int n4 = v2.y;
                    arrn = null;
                    if (n4 < 6) {
                        arrn = new int[v2.y];
                        int n5 = 0;
                        while (n5 < v2.y) {
                            arrn[n5] = n5++;
                        }
                    }
                }
            }
            v2 = v4;
        }
        try {
            this.d.a(v2, 0, arrn);
            return;
        }
        catch (h.a a2) {
            p p2;
            p2 = this.a((Throwable)a2, a2.a, 5001);
            throw p2;
        }
    }

    @Override
    protected void a(Exception exception) {
        com.applovin.exoplayer2.l.q.c((String)"MediaCodecAudioRenderer", (String)"Audio codec error", (Throwable)exception);
        this.c.b(exception);
    }

    @Override
    protected void a(String string) {
        this.c.a(string);
    }

    @Override
    protected void a(String string, long l2, long l3) {
        this.c.a(string, l2, l3);
    }

    @Override
    protected void a(boolean bl, boolean bl2) throws p {
        super.a(bl, bl2);
        this.c.a(this.a);
        if (this.v().b) {
            this.d.g();
            return;
        }
        this.d.h();
    }

    @Override
    protected boolean a(long l2, long l3, com.applovin.exoplayer2.f.g g2, ByteBuffer byteBuffer, int n2, int n3, int n4, long l4, boolean bl, boolean bl2, v v2) throws p {
        block6 : {
            block7 : {
                com.applovin.exoplayer2.l.a.b(byteBuffer);
                if (this.g != null && (n3 & 2) != 0) {
                    com.applovin.exoplayer2.l.a.b(g2).a(n2, false);
                    return true;
                }
                if (bl) {
                    if (g2 != null) {
                        g2.a(n2, false);
                    }
                    e e2 = this.a;
                    e2.f = n4 + e2.f;
                    this.d.b();
                    return true;
                }
                try {
                    boolean bl3 = this.d.a(byteBuffer, l4, n4);
                    if (!bl3) break block6;
                    if (g2 == null) break block7;
                }
                catch (h.e e3) {
                    throw this.a((Throwable)e3, v2, e3.b, 5002);
                }
                catch (h.b b2) {
                    throw this.a((Throwable)b2, b2.c, b2.b, 5001);
                }
                g2.a(n2, false);
            }
            e e4 = this.a;
            e4.e = n4 + e4.e;
            return true;
        }
        return false;
    }

    @Override
    protected boolean b(v v2) {
        return this.d.a(v2);
    }

    public s c() {
        return this;
    }

    public long c_() {
        if (this.d_() == 2) {
            this.R();
        }
        return this.h;
    }

    public am d() {
        return this.d.f();
    }

    @Override
    protected void p() {
        super.p();
        this.d.a();
    }

    @Override
    protected void q() {
        this.R();
        this.d.i();
        super.q();
    }

    @Override
    protected void r() {
        this.k = true;
        try {
            this.d.j();
        }
        catch (Throwable throwable) {
            try {
                super.r();
                throw throwable;
            }
            finally {
                this.c.b(this.a);
            }
        }
        try {
            super.r();
            return;
        }
        finally {
            this.c.b(this.a);
        }
    }

    @Override
    protected void s() {
        try {
            super.s();
            return;
        }
        finally {
            if (this.k) {
                this.k = false;
                this.d.l();
            }
        }
    }

    public String y() {
        return "MediaCodecAudioRenderer";
    }

    @Override
    public boolean z() {
        return this.d.e() || super.z();
        {
        }
    }

    private final class a
    implements h.c {
        private a() {
        }

        @Override
        public void a() {
            q.this.B();
        }

        @Override
        public void a(int n2, long l2, long l3) {
            q.this.c.a(n2, l2, l3);
        }

        @Override
        public void a(long l2) {
            q.this.c.a(l2);
        }

        @Override
        public void a(Exception exception) {
            com.applovin.exoplayer2.l.q.c((String)"MediaCodecAudioRenderer", (String)"Audio sink error", (Throwable)exception);
            q.this.c.a(exception);
        }

        @Override
        public void a(boolean bl) {
            q.this.c.a(bl);
        }

        @Override
        public void b() {
            if (q.this.m != null) {
                q.this.m.a();
            }
        }

        @Override
        public void b(long l2) {
            if (q.this.m != null) {
                q.this.m.a(l2);
            }
        }
    }

}

