/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.geckox.statistic.model.a
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.bykv.vk.openvk.preload.geckox.statistic;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class a {
    private static final Map<Long, a> a = new HashMap();
    private final Map<String, com.bykv.vk.openvk.preload.geckox.statistic.model.a> b = new HashMap();

    a() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static a a(long l2) {
        Map<Long, a> map;
        Map<Long, a> map2 = map = a;
        synchronized (map2) {
            a a2 = (a)map.get((Object)l2);
            if (a2 == null) {
                a2 = new a();
                map.put((Object)l2, (Object)a2);
            }
            return a2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final com.bykv.vk.openvk.preload.geckox.statistic.model.a a(String string) {
        Map<String, com.bykv.vk.openvk.preload.geckox.statistic.model.a> map;
        Map<String, com.bykv.vk.openvk.preload.geckox.statistic.model.a> map2 = map = this.b;
        synchronized (map2) {
            com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = (com.bykv.vk.openvk.preload.geckox.statistic.model.a)this.b.get((Object)string);
            if (a2 == null) {
                a2 = new com.bykv.vk.openvk.preload.geckox.statistic.model.a();
                this.b.put((Object)string, (Object)a2);
            }
            return a2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final List<com.bykv.vk.openvk.preload.geckox.statistic.model.a> a() {
        Map<String, com.bykv.vk.openvk.preload.geckox.statistic.model.a> map;
        Map<String, com.bykv.vk.openvk.preload.geckox.statistic.model.a> map2 = map = this.b;
        synchronized (map2) {
            return new ArrayList(this.b.values());
        }
    }
}

