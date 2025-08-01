/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.i.f;

import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.i.f;
import com.applovin.exoplayer2.l.ai;
import java.util.Collections;
import java.util.List;

final class b
implements f {
    private final a[] a;
    private final long[] b;

    public b(a[] arra, long[] arrl) {
        this.a = arra;
        this.b = arrl;
    }

    @Override
    public int a(long l2) {
        int n2 = ai.b(this.b, l2, false, false);
        if (n2 < this.b.length) {
            return n2;
        }
        return -1;
    }

    @Override
    public long a(int n2) {
        boolean bl = true;
        boolean bl2 = n2 >= 0;
        com.applovin.exoplayer2.l.a.a(bl2);
        if (n2 >= this.b.length) {
            bl = false;
        }
        com.applovin.exoplayer2.l.a.a(bl);
        return this.b[n2];
    }

    @Override
    public List<a> b(long l2) {
        int n2 = ai.a(this.b, l2, true, false);
        if (n2 != -1 && this.a[n2] != a.a) {
            return Collections.singletonList((Object)this.a[n2]);
        }
        return Collections.emptyList();
    }

    @Override
    public int f_() {
        return this.b.length;
    }
}

