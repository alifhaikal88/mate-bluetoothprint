/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.preload.geckox.utils;

import com.bykv.vk.openvk.preload.geckox.utils.d;

public final class b {
    public static void a(Throwable throwable) {
        if (!d.a()) {
            com.bykv.vk.openvk.preload.geckox.h.b.a("gecko-debug-tag", "throwIfDebug:", throwable);
            return;
        }
        com.bykv.vk.openvk.preload.geckox.h.b.b("gecko-debug-tag", "throwIfDebug:", throwable);
        throw new RuntimeException(throwable);
    }
}

