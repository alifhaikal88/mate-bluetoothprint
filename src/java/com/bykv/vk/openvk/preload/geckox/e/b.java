/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.util.HashMap
 *  java.util.Map
 */
package com.bykv.vk.openvk.preload.geckox.e;

import com.bykv.vk.openvk.preload.b.b.a;
import com.bykv.vk.openvk.preload.b.d;
import java.util.HashMap;
import java.util.Map;

public final class b {
    private final Map<Class<? extends d<?, ?>>, com.bykv.vk.openvk.preload.b.b.b> a = new HashMap();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final a a(Class<? extends d<?, ?>> class_) {
        Map<Class<? extends d<?, ?>>, com.bykv.vk.openvk.preload.b.b.b> map;
        Map<Class<? extends d<?, ?>>, com.bykv.vk.openvk.preload.b.b.b> map2 = map = this.a;
        synchronized (map2) {
            return (a)this.a.get(class_);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(Class<? extends d<?, ?>> class_, a a2) {
        Map<Class<? extends d<?, ?>>, com.bykv.vk.openvk.preload.b.b.b> map;
        Map<Class<? extends d<?, ?>>, com.bykv.vk.openvk.preload.b.b.b> map2 = map = this.a;
        synchronized (map2) {
            com.bykv.vk.openvk.preload.b.b.b b2 = (com.bykv.vk.openvk.preload.b.b.b)this.a.get(class_);
            if (b2 == null) {
                b2 = new com.bykv.vk.openvk.preload.b.b.b(new a[0]);
                this.a.put(class_, (Object)b2);
            }
            b2.a(a2);
            return;
        }
    }
}

