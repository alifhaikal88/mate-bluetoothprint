/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  com.applovin.exoplayer2.l.q
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.i.j;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;

public final class o
implements j {
    private final y a = new y(10);
    private x b;
    private boolean c;
    private long d = -9223372036854775807L;
    private int e;
    private int f;

    @Override
    public void a() {
        this.c = false;
        this.d = -9223372036854775807L;
    }

    @Override
    public void a(long l2, int n2) {
        if ((n2 & 4) == 0) {
            return;
        }
        this.c = true;
        if (l2 != -9223372036854775807L) {
            this.d = l2;
        }
        this.e = 0;
        this.f = 0;
    }

    @Override
    public void a(com.applovin.exoplayer2.e.j j2, ad.d d2) {
        x x2;
        d2.a();
        this.b = x2 = j2.a(d2.b(), 5);
        x2.a(new v.a().a(d2.c()).f("application/id3").a());
    }

    @Override
    public void a(y y2) {
        a.a(this.b);
        if (!this.c) {
            return;
        }
        int n2 = y2.a();
        int n3 = this.f;
        if (n3 < 10) {
            int n4 = Math.min((int)n2, (int)(10 - n3));
            System.arraycopy((Object)y2.d(), (int)y2.c(), (Object)this.a.d(), (int)this.f, (int)n4);
            if (n4 + this.f == 10) {
                this.a.d(0);
                if (73 == this.a.h() && 68 == this.a.h() && 51 == this.a.h()) {
                    this.a.e(3);
                    this.e = 10 + this.a.v();
                } else {
                    q.c((String)"Id3Reader", (String)"Discarding invalid ID3 tag");
                    this.c = false;
                    return;
                }
            }
        }
        int n5 = Math.min((int)n2, (int)(this.e - this.f));
        this.b.a(y2, n5);
        this.f = n5 + this.f;
    }

    @Override
    public void b() {
        int n2;
        a.a(this.b);
        if (this.c && (n2 = this.e) != 0) {
            if (this.f != n2) {
                return;
            }
            long l2 = this.d;
            if (l2 != -9223372036854775807L) {
                this.b.a(l2, 1, n2, 0, null);
            }
            this.c = false;
        }
    }
}

