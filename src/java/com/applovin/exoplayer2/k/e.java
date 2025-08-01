/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.k.aa
 *  com.applovin.exoplayer2.k.i
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Map
 */
package com.applovin.exoplayer2.k;

import com.applovin.exoplayer2.k.aa;
import com.applovin.exoplayer2.k.i;
import com.applovin.exoplayer2.k.i$-CC;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import java.util.ArrayList;
import java.util.Map;

public abstract class e
implements i {
    private final boolean a;
    private final ArrayList<aa> b;
    private int c;
    private l d;

    protected e(boolean bl) {
        this.a = bl;
        this.b = new ArrayList(1);
    }

    protected final void a(int n2) {
        l l2 = ai.a(this.d);
        for (int i2 = 0; i2 < this.c; ++i2) {
            ((aa)this.b.get(i2)).a((i)this, l2, this.a, n2);
        }
    }

    public final void a(aa aa2) {
        a.b(aa2);
        if (!this.b.contains((Object)aa2)) {
            this.b.add((Object)aa2);
            this.c = 1 + this.c;
        }
    }

    public /* synthetic */ Map b() {
        return i$-CC.$default$b(this);
    }

    protected final void b(l l2) {
        for (int i2 = 0; i2 < this.c; ++i2) {
            ((aa)this.b.get(i2)).a((i)this, l2, this.a);
        }
    }

    protected final void c(l l2) {
        this.d = l2;
        for (int i2 = 0; i2 < this.c; ++i2) {
            ((aa)this.b.get(i2)).b((i)this, l2, this.a);
        }
    }

    protected final void d() {
        l l2 = ai.a(this.d);
        for (int i2 = 0; i2 < this.c; ++i2) {
            ((aa)this.b.get(i2)).c((i)this, l2, this.a);
        }
        this.d = null;
    }
}

