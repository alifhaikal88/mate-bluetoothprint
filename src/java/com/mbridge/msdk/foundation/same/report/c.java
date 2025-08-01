/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.mbridge.msdk.foundation.same.report;

import com.mbridge.msdk.foundation.same.report.b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class c {
    private final String a;
    private final Map<String, b> b;

    public c() {
        this(null);
    }

    private c(String string2) {
        this.a = string2;
        this.b = new ConcurrentHashMap();
    }

    public final b a(b b2) {
        if (b2 == null) {
            return null;
        }
        this.b.put((Object)b2.i(), (Object)b2);
        return b2;
    }

    public final b a(b b2, String string2, boolean bl, boolean bl2) {
        if (b2 == null) {
            return null;
        }
        b b3 = bl ? (b)this.b.remove((Object)string2) : (b)this.b.get((Object)string2);
        if (b3 != null) {
            b2 = b2.a().a(b2.q() - b3.q()).a();
        }
        if (!bl2) {
            this.b.put((Object)b2.i(), (Object)b2);
        }
        return b2;
    }
}

