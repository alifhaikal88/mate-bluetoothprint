/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.applovin.exoplayer2.k.aa
 *  com.applovin.exoplayer2.k.i
 *  com.applovin.exoplayer2.k.i$a
 *  java.lang.Deprecated
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.k;

import android.content.Context;
import com.applovin.exoplayer2.k.aa;
import com.applovin.exoplayer2.k.i;
import com.applovin.exoplayer2.k.o;
import com.applovin.exoplayer2.k.q;

@Deprecated
public final class p
implements i.a {
    private final Context a;
    private final aa b;
    private final i.a c;

    public p(Context context, aa aa2, i.a a2) {
        this.a = context.getApplicationContext();
        this.b = aa2;
        this.c = a2;
    }

    public p(Context context, String string) {
        this(context, string, null);
    }

    public p(Context context, String string, aa aa2) {
        this(context, aa2, (i.a)new q.a().a(string));
    }

    public /* synthetic */ i a() {
        return this.b();
    }

    public o b() {
        o o2 = new o(this.a, this.c.a());
        aa aa2 = this.b;
        if (aa2 != null) {
            o2.a(aa2);
        }
        return o2;
    }
}

