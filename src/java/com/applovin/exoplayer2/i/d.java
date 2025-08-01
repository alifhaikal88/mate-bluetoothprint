/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.c.f
 *  com.applovin.exoplayer2.c.g
 *  com.applovin.exoplayer2.c.i
 *  com.applovin.exoplayer2.c.i$a
 *  com.applovin.exoplayer2.i.d$
 *  com.applovin.exoplayer2.i.d$$ExternalSyntheticLambda0
 *  java.lang.String
 *  java.lang.Throwable
 *  java.nio.ByteBuffer
 */
package com.applovin.exoplayer2.i;

import com.applovin.exoplayer2.c.i;
import com.applovin.exoplayer2.i.d$;
import com.applovin.exoplayer2.i.e;
import com.applovin.exoplayer2.i.f;
import com.applovin.exoplayer2.i.g;
import com.applovin.exoplayer2.i.h;
import com.applovin.exoplayer2.i.j;
import com.applovin.exoplayer2.i.k;
import com.applovin.exoplayer2.l.a;
import java.nio.ByteBuffer;

public abstract class d
extends com.applovin.exoplayer2.c.j<j, k, h>
implements g {
    private final String a;

    public static /* synthetic */ void $r8$lambda$6vKZtFvcpK81jH_gtxqHGZGV9BA(d d2, i i2) {
        d2.a(i2);
    }

    protected d(String string) {
        super((com.applovin.exoplayer2.c.g[])new j[2], (i[])new k[2]);
        this.a = string;
        this.a(1024);
    }

    @Override
    protected /* synthetic */ com.applovin.exoplayer2.c.f a(Throwable throwable) {
        return this.b(throwable);
    }

    @Override
    protected abstract f a(byte[] var1, int var2, boolean var3) throws h;

    @Override
    protected final h a(j j2, k k2, boolean bl) {
        try {
            ByteBuffer byteBuffer = a.b(j2.b);
            f f2 = this.a(byteBuffer.array(), byteBuffer.limit(), bl);
            k2.a(j2.d, f2, j2.f);
            k2.c(Integer.MIN_VALUE);
            return null;
        }
        catch (h h2) {
            return h2;
        }
    }

    @Override
    public void a(long l2) {
    }

    protected final h b(Throwable throwable) {
        return new h("Unexpected decode error", throwable);
    }

    @Override
    protected /* synthetic */ com.applovin.exoplayer2.c.g g() {
        return this.i();
    }

    @Override
    protected /* synthetic */ i h() {
        return this.j();
    }

    protected final j i() {
        return new j();
    }

    protected final k j() {
        return new e((i.a<k>)new $ExternalSyntheticLambda0(this));
    }
}

