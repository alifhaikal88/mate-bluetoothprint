/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.mbridge.msdk.dycreator.g;

import com.mbridge.msdk.dycreator.g.a;
import com.mbridge.msdk.dycreator.g.i;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class d
extends a {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void a(Object object) {
        try {
            d d2 = this;
            // MONITORENTER : d2
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
        if (this.a != null && this.a.size() > 0) {
            for (Map.Entry entry : this.a.entrySet()) {
                i i2;
                if (entry == null || !(entry.getValue() instanceof i) || (i2 = (i)entry.getValue()) == null) continue;
                i2.a(object);
            }
        }
        // MONITOREXIT : d2
        return;
    }
}

