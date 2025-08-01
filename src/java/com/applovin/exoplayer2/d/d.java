/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.exoplayer2.ab
 *  com.applovin.exoplayer2.ab$d
 *  com.applovin.exoplayer2.ab$f
 *  com.applovin.exoplayer2.common.a.u
 *  com.applovin.exoplayer2.common.a.w
 *  com.applovin.exoplayer2.common.b.c
 *  com.applovin.exoplayer2.d.h
 *  com.applovin.exoplayer2.d.m
 *  com.applovin.exoplayer2.d.m$c
 *  com.applovin.exoplayer2.d.p
 *  com.applovin.exoplayer2.d.r
 *  com.applovin.exoplayer2.k.q
 *  com.applovin.exoplayer2.k.q$a
 *  com.applovin.exoplayer2.k.t
 *  com.applovin.exoplayer2.k.t$b
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.UUID
 */
package com.applovin.exoplayer2.d;

import android.net.Uri;
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.common.a.ax;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.common.a.u;
import com.applovin.exoplayer2.common.a.w;
import com.applovin.exoplayer2.d.c;
import com.applovin.exoplayer2.d.h;
import com.applovin.exoplayer2.d.i;
import com.applovin.exoplayer2.d.m;
import com.applovin.exoplayer2.d.o;
import com.applovin.exoplayer2.d.p;
import com.applovin.exoplayer2.d.r;
import com.applovin.exoplayer2.k.q;
import com.applovin.exoplayer2.k.t;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;

public final class d
implements i {
    private final Object a = new Object();
    private ab.d b;
    private h c;
    private t.b d;
    private String e;

    private h a(ab.d d2) {
        t.b b2 = this.d;
        if (b2 == null) {
            b2 = new q.a().a(this.e);
        }
        String string = d2.b == null ? null : d2.b.toString();
        p p2 = new p(string, d2.f, b2);
        ax ax2 = d2.c.c().a();
        while (ax2.hasNext()) {
            Map.Entry entry = (Map.Entry)ax2.next();
            p2.a((String)entry.getKey(), (String)entry.getValue());
        }
        c c2 = new c.a().a(d2.a, o.a).a(d2.d).b(d2.e).a(com.applovin.exoplayer2.common.b.c.a((Collection)d2.g)).a((r)p2);
        c2.a(0, d2.a());
        return c2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public h a(ab ab2) {
        Object object;
        a.b(ab2.c);
        ab.d d2 = ab2.c.c;
        if (d2 == null) return h.b;
        if (ai.a < 18) {
            return h.b;
        }
        Object object2 = object = this.a;
        synchronized (object2) {
            if (ai.a((Object)d2, (Object)this.b)) return a.b(this.c);
            this.b = d2;
            this.c = this.a(d2);
            return a.b(this.c);
        }
    }
}

