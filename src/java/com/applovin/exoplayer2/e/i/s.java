/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ag;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;

public final class s
implements com.applovin.exoplayer2.e.i.x {
    private v a;
    private ag b;
    private x c;

    public s(String string) {
        this.a = new v.a().f(string).a();
    }

    private void a() {
        a.a(this.b);
        ai.a(this.c);
    }

    @Override
    public void a(ag ag2, j j2, ad.d d2) {
        x x2;
        this.b = ag2;
        d2.a();
        this.c = x2 = j2.a(d2.b(), 5);
        x2.a(this.a);
    }

    @Override
    public void a(y y2) {
        this.a();
        long l2 = this.b.b();
        long l3 = this.b.c();
        if (l2 != -9223372036854775807L) {
            if (l3 == -9223372036854775807L) {
                return;
            }
            if (l3 != this.a.p) {
                v v2;
                this.a = v2 = this.a.a().a(l3).a();
                this.c.a(v2);
            }
            int n2 = y2.a();
            this.c.a(y2, n2);
            this.c.a(l2, 1, n2, 0, null);
        }
    }
}

