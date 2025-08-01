/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.k.t
 *  com.applovin.exoplayer2.k.t$a
 *  com.applovin.exoplayer2.k.v
 *  com.applovin.exoplayer2.k.v$a
 *  java.io.FileNotFoundException
 *  java.io.IOException
 *  java.lang.Math
 *  java.lang.Object
 */
package com.applovin.exoplayer2.k;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.k.j;
import com.applovin.exoplayer2.k.t;
import com.applovin.exoplayer2.k.v;
import com.applovin.exoplayer2.k.v$-CC;
import com.applovin.exoplayer2.k.w;
import java.io.FileNotFoundException;
import java.io.IOException;

public class r
implements v {
    private final int a;

    public r() {
        this(-1);
    }

    public r(int n2) {
        this.a = n2;
    }

    public int a(int n2) {
        int n3 = this.a;
        if (n3 == -1) {
            if (n2 == 7) {
                return 6;
            }
            return 3;
        }
        return n3;
    }

    public long a(v.a a2) {
        IOException iOException = a2.c;
        if (!(iOException instanceof ai || iOException instanceof FileNotFoundException || iOException instanceof t.a || iOException instanceof w.g || j.a(iOException))) {
            return Math.min((int)(1000 * (-1 + a2.d)), (int)5000);
        }
        return -9223372036854775807L;
    }

    public /* synthetic */ void a(long l2) {
        v$-CC.$default$a(this, l2);
    }
}

