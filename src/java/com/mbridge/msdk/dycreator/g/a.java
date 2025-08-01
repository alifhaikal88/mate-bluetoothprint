/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.dycreator.c.a
 *  java.lang.Integer
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.mbridge.msdk.dycreator.g;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public abstract class a
extends com.mbridge.msdk.dycreator.c.a {
    protected ConcurrentHashMap<Integer, Object> a = new ConcurrentHashMap();
    private List<Object> b = new ArrayList();

    public final void a() {
        a a2 = this;
        synchronized (a2) {
            this.a.clear();
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(Object object, int n2) {
        a a2 = this;
        synchronized (a2) {
            if (object == null) return;
            ConcurrentHashMap<Integer, Object> concurrentHashMap = this.a;
            if (concurrentHashMap == null) return;
            if (concurrentHashMap.containsValue(object)) return;
            this.a.put((Object)n2, object);
            return;
        }
    }
}

