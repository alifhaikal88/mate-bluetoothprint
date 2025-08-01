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
import com.mbridge.msdk.dycreator.g.g;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class h
extends a {
    public final void a(Object object) {
        if (this.a != null && this.a.size() > 0) {
            for (Map.Entry entry : this.a.entrySet()) {
                g g2;
                if (entry == null) continue;
                if (entry.getValue() == null || (g2 = (g)entry.getValue()) == null) continue;
                try {
                    g2.a(object);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
    }
}

