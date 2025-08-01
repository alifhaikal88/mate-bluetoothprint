/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.c.b
 *  java.lang.Object
 *  java.lang.String
 *  java.util.UUID
 */
package com.applovin.exoplayer2.d;

import com.applovin.exoplayer2.c.b;
import com.applovin.exoplayer2.l.ai;
import java.util.UUID;

public final class n
implements b {
    public static final boolean a;
    public final UUID b;
    public final byte[] c;
    public final boolean d;

    static {
        boolean bl = "Amazon".equals((Object)ai.c) && ("AFTM".equals((Object)ai.d) || "AFTB".equals((Object)ai.d));
        a = bl;
    }

    public n(UUID uUID, byte[] arrby, boolean bl) {
        this.b = uUID;
        this.c = arrby;
        this.d = bl;
    }
}

