/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.applovin.exoplayer2.i.b;

import com.applovin.exoplayer2.i.b.b;
import com.applovin.exoplayer2.i.b.c;
import com.applovin.exoplayer2.i.d;
import com.applovin.exoplayer2.i.f;
import com.applovin.exoplayer2.l.y;
import java.util.List;

public final class a
extends d {
    private final b a;

    public a(List<byte[]> list) {
        super("DvbDecoder");
        y y2 = new y((byte[])list.get(0));
        this.a = new b(y2.i(), y2.i());
    }

    @Override
    protected f a(byte[] arrby, int n2, boolean bl) {
        if (bl) {
            this.a.a();
        }
        return new c(this.a.a(arrby, n2));
    }
}

