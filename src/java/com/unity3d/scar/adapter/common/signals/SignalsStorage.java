/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.unity3d.scar.adapter.common.signals;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SignalsStorage<T> {
    private final Map<String, T> _queryInfoMap = new ConcurrentHashMap();

    public T getQueryInfo(String string) {
        return (T)this._queryInfoMap.get((Object)string);
    }

    public void put(String string, T t2) {
        this._queryInfoMap.put((Object)string, t2);
    }
}

