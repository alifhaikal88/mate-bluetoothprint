/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.e.i.ad
 *  com.applovin.exoplayer2.e.i.ad$d
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 */
package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.b;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.util.List;

public final class z {
    private final List<v> a;
    private final x[] b;

    public z(List<v> list) {
        this.a = list;
        this.b = new x[list.size()];
    }

    public void a(long l2, y y2) {
        b.a(l2, y2, this.b);
    }

    public void a(j j2, ad.d d2) {
        for (int i2 = 0; i2 < this.b.length; ++i2) {
            d2.a();
            x x2 = j2.a(d2.b(), 3);
            v v2 = (v)this.a.get(i2);
            String string = v2.l;
            boolean bl = "application/cea-608".equals((Object)string) || "application/cea-708".equals((Object)string);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid closed caption mime type provided: ");
            stringBuilder.append(string);
            a.a(bl, (Object)stringBuilder.toString());
            String string2 = v2.a != null ? v2.a : d2.c();
            x2.a(new v.a().a(string2).f(string).b(v2.d).c(v2.c).p(v2.D).a(v2.n).a());
            this.b[i2] = x2;
        }
    }
}

