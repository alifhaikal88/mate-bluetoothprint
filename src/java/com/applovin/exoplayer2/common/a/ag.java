/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.common.a.ai
 *  com.applovin.exoplayer2.common.base.Preconditions
 *  java.io.Serializable
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.common.a;

import com.applovin.exoplayer2.common.a.ai;
import com.applovin.exoplayer2.common.a.an;
import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;

final class ag
extends ai<Comparable>
implements Serializable {
    static final ag a = new ag();

    private ag() {
    }

    public int a(Comparable comparable, Comparable comparable2) {
        Preconditions.checkNotNull((Object)comparable);
        Preconditions.checkNotNull((Object)comparable2);
        return comparable.compareTo((Object)comparable2);
    }

    public <S extends Comparable> ai<S> a() {
        return an.a;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((Comparable)object, (Comparable)object2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}

