/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.i.h;

import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.i.f;
import java.util.Collections;
import java.util.List;

final class b
implements f {
    public static final b a = new b();
    private final List<a> b;

    private b() {
        this.b = Collections.emptyList();
    }

    public b(a a2) {
        this.b = Collections.singletonList((Object)a2);
    }

    @Override
    public int a(long l2) {
        if (l2 < 0L) {
            return 0;
        }
        return -1;
    }

    @Override
    public long a(int n2) {
        boolean bl = n2 == 0;
        com.applovin.exoplayer2.l.a.a(bl);
        return 0L;
    }

    @Override
    public List<a> b(long l2) {
        if (l2 >= 0L) {
            return this.b;
        }
        return Collections.emptyList();
    }

    @Override
    public int f_() {
        return 1;
    }
}

