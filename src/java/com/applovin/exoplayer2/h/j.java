/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.exoplayer2.k.l
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collections
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.applovin.exoplayer2.h;

import android.net.Uri;
import com.applovin.exoplayer2.k.l;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public final class j {
    private static final AtomicLong h = new AtomicLong();
    public final long a;
    public final l b;
    public final Uri c;
    public final Map<String, List<String>> d;
    public final long e;
    public final long f;
    public final long g;

    public j(long l2, l l3, long l4) {
        this(l2, l3, l3.a, (Map<String, List<String>>)Collections.emptyMap(), l4, 0L, 0L);
    }

    public j(long l2, l l3, Uri uri, Map<String, List<String>> map, long l4, long l5, long l6) {
        this.a = l2;
        this.b = l3;
        this.c = uri;
        this.d = map;
        this.e = l4;
        this.f = l5;
        this.g = l6;
    }

    public static long a() {
        return h.getAndIncrement();
    }
}

