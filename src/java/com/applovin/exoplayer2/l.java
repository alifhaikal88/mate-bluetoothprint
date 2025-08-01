/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.aa
 *  com.applovin.exoplayer2.ar
 *  com.applovin.exoplayer2.h.ad
 *  com.applovin.exoplayer2.j.d
 *  com.applovin.exoplayer2.k.b
 *  com.applovin.exoplayer2.k.m
 *  com.applovin.exoplayer2.l.q
 *  java.lang.IllegalArgumentException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2;

import com.applovin.exoplayer2.aa;
import com.applovin.exoplayer2.ar;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.j.d;
import com.applovin.exoplayer2.k.b;
import com.applovin.exoplayer2.k.m;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.q;

public class l
implements aa {
    private final m a;
    private final long b;
    private final long c;
    private final long d;
    private final long e;
    private final int f;
    private final boolean g;
    private final long h;
    private final boolean i;
    private int j;
    private boolean k;

    public l() {
        this(new m(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    protected l(m m2, int n2, int n3, int n4, int n5, int n6, boolean bl, int n7, boolean bl2) {
        l.a(n4, 0, "bufferForPlaybackMs", "0");
        l.a(n5, 0, "bufferForPlaybackAfterRebufferMs", "0");
        l.a(n2, n4, "minBufferMs", "bufferForPlaybackMs");
        l.a(n2, n5, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        l.a(n3, n2, "maxBufferMs", "minBufferMs");
        l.a(n7, 0, "backBufferDurationMs", "0");
        this.a = m2;
        this.b = h.b((long)n2);
        this.c = h.b((long)n3);
        this.d = h.b((long)n4);
        this.e = h.b((long)n5);
        this.f = n6;
        if (n6 == -1) {
            n6 = 13107200;
        }
        this.j = n6;
        this.g = bl;
        this.h = h.b((long)n7);
        this.i = bl2;
    }

    private static int a(int n2) {
        switch (n2) {
            default: {
                throw new IllegalArgumentException();
            }
            case 3: 
            case 4: 
            case 5: 
            case 6: {
                return 131072;
            }
            case 2: {
                return 131072000;
            }
            case 1: {
                return 13107200;
            }
            case 0: {
                return 144310272;
            }
            case -2: 
        }
        return 0;
    }

    private static void a(int n2, int n3, String string, String string2) {
        boolean bl = n2 >= n3;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(" cannot be less than ");
        stringBuilder.append(string2);
        a.a(bl, (Object)stringBuilder.toString());
    }

    private void a(boolean bl) {
        int n2 = this.f;
        if (n2 == -1) {
            n2 = 13107200;
        }
        this.j = n2;
        this.k = false;
        if (bl) {
            this.a.d();
        }
    }

    protected int a(ar[] arrar, d[] arrd) {
        int n2 = 0;
        for (int i2 = 0; i2 < arrar.length; ++i2) {
            if (arrd[i2] == null) continue;
            n2 += l.a(arrar[i2].a());
        }
        return Math.max((int)13107200, (int)n2);
    }

    public void a() {
        this.a(false);
    }

    public void a(ar[] arrar, ad ad2, d[] arrd) {
        int n2 = this.f;
        if (n2 == -1) {
            n2 = this.a(arrar, arrd);
        }
        this.j = n2;
        this.a.a(n2);
    }

    public boolean a(long l2, float f2, boolean bl, long l3) {
        long l4 = ai.b(l2, f2);
        long l5 = bl ? this.e : this.d;
        if (l3 != -9223372036854775807L) {
            l5 = Math.min((long)(l3 / 2L), (long)l5);
        }
        return l5 <= 0L || l4 >= l5 || !this.g && this.a.e() >= this.j;
        {
        }
    }

    public boolean a(long l2, long l3, float f2) {
        int n2 = this.a.e();
        int n3 = this.j;
        boolean bl = true;
        boolean bl2 = n2 >= n3;
        long l4 = this.b;
        if (f2 > 1.0f) {
            l4 = Math.min((long)ai.a(l4, f2), (long)this.c);
        }
        if (l3 < Math.max((long)l4, (long)500000L)) {
            if (!this.g && bl2) {
                bl = false;
            }
            this.k = bl;
            if (!bl && l3 < 500000L) {
                q.c((String)"DefaultLoadControl", (String)"Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (l3 >= this.c || bl2) {
            this.k = false;
        }
        return this.k;
    }

    public void b() {
        this.a(true);
    }

    public void c() {
        this.a(true);
    }

    public b d() {
        return this.a;
    }

    public long e() {
        return this.h;
    }

    public boolean f() {
        return this.i;
    }
}

