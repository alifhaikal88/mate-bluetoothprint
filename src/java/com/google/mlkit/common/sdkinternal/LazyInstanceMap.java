/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.HashMap
 *  java.util.Map
 */
package com.google.mlkit.common.sdkinternal;

import java.util.HashMap;
import java.util.Map;

public abstract class LazyInstanceMap<K, V> {
    private final Map zza = new HashMap();

    protected abstract V create(K var1);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public V get(K k2) {
        Map map;
        Map map2 = map = this.zza;
        synchronized (map2) {
            if (this.zza.containsKey(k2)) {
                Object object = this.zza.get(k2);
                return (V)object;
            }
            V v2 = this.create(k2);
            this.zza.put(k2, v2);
            return v2;
        }
    }
}

