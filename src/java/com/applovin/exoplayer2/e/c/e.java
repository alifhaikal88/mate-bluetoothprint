/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.l.v
 *  com.applovin.exoplayer2.m.a
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.v$a
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.applovin.exoplayer2.e.c;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.e.c.d;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.m.a;
import com.applovin.exoplayer2.v;
import java.util.List;

final class e
extends d {
    private final y b = new y(com.applovin.exoplayer2.l.v.a);
    private final y c = new y(4);
    private int d;
    private boolean e;
    private boolean f;
    private int g;

    public e(x x2) {
        super(x2);
    }

    @Override
    protected boolean a(y y2) throws d.a {
        int n2 = y2.h();
        int n3 = 15 & n2 >> 4;
        int n4 = n2 & 15;
        if (n4 == 7) {
            this.g = n3;
            return n3 != 5;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Video format not supported: ");
        stringBuilder.append(n4);
        throw new d.a(stringBuilder.toString());
    }

    @Override
    protected boolean a(y y2, long l2) throws ai {
        int n2 = y2.h();
        long l3 = l2 + 1000L * (long)y2.n();
        if (n2 == 0 && !this.e) {
            y y3 = new y(new byte[y2.a()]);
            y2.a(y3.d(), 0, y2.a());
            a a2 = a.a((y)y3);
            this.d = a2.b;
            v v2 = new v.a().f("video/avc").d(a2.f).g(a2.c).h(a2.d).b(a2.e).a(a2.a).a();
            this.a.a(v2);
            this.e = true;
            return false;
        }
        if (n2 == 1 && this.e) {
            int n3 = this.g == 1 ? 1 : 0;
            if (!this.f && n3 == 0) {
                return false;
            }
            byte[] arrby = this.c.d();
            arrby[0] = 0;
            arrby[1] = 0;
            arrby[2] = 0;
            int n4 = 4 - this.d;
            int n5 = 0;
            while (y2.a() > 0) {
                y2.a(this.c.d(), n4, this.d);
                this.c.d(0);
                int n6 = this.c.w();
                this.b.d(0);
                this.a.a(this.b, 4);
                int n7 = n5 + 4;
                this.a.a(y2, n6);
                n5 = n7 + n6;
            }
            this.a.a(l3, n3, n5, 0, null);
            this.f = true;
            return true;
        }
        return false;
    }
}

