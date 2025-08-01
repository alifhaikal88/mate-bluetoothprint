/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.MediaFormat
 *  com.applovin.exoplayer2.l.af
 *  com.applovin.exoplayer2.m.a.a
 *  com.applovin.exoplayer2.m.l
 *  com.applovin.exoplayer2.v
 *  java.lang.Long
 *  java.lang.Object
 *  java.util.Arrays
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.exoplayer2.m.a;

import android.media.MediaFormat;
import com.applovin.exoplayer2.l.af;
import com.applovin.exoplayer2.m.a.a;
import com.applovin.exoplayer2.m.a.c;
import com.applovin.exoplayer2.m.a.e;
import com.applovin.exoplayer2.m.a.f;
import com.applovin.exoplayer2.m.a.g;
import com.applovin.exoplayer2.m.l;
import com.applovin.exoplayer2.v;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

final class h
implements a,
l {
    private final AtomicBoolean a;
    private final c b;
    private final af<Long> c;
    private final af<e> d;
    private volatile int e;
    private int f;
    private byte[] g;

    private void a(byte[] arrby, int n2, long l2) {
        byte[] arrby2 = this.g;
        int n3 = this.f;
        this.g = arrby;
        if (n2 == -1) {
            n2 = this.e;
        }
        this.f = n2;
        if (n3 == n2 && Arrays.equals((byte[])arrby2, (byte[])this.g)) {
            return;
        }
        byte[] arrby3 = this.g;
        e e2 = null;
        if (arrby3 != null) {
            e2 = f.a(arrby3, this.f);
        }
        if (e2 == null || !g.a(e2)) {
            e2 = e.a(this.f);
        }
        this.d.a(l2, (Object)e2);
    }

    public void a() {
        this.c.a();
        this.b.a();
        this.a.set(true);
    }

    public void a(int n2) {
        this.e = n2;
    }

    public void a(long l2, long l3, v v2, MediaFormat mediaFormat) {
        this.c.a(l3, (Object)l2);
        this.a(v2.v, v2.w, l3);
    }

    public void a(long l2, float[] arrf) {
        this.b.a(l2, arrf);
    }
}

