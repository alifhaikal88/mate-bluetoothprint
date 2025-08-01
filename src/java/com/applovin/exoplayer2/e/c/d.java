/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.applovin.exoplayer2.e.c;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.y;

abstract class d {
    protected final x a;

    protected d(x x2) {
        this.a = x2;
    }

    protected abstract boolean a(y var1) throws ai;

    protected abstract boolean a(y var1, long var2) throws ai;

    public final boolean b(y y2, long l2) throws ai {
        return this.a(y2) && this.a(y2, l2);
    }

    public static final class a
    extends ai {
        public a(String string) {
            super(string, null, false, 1);
        }
    }

}

