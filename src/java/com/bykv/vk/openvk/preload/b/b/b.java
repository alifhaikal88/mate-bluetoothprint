/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.b.b
 *  com.bykv.vk.openvk.preload.b.d
 *  java.lang.Object
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.List
 *  java.util.concurrent.CopyOnWriteArrayList
 */
package com.bykv.vk.openvk.preload.b.b;

import com.bykv.vk.openvk.preload.b.b.a;
import com.bykv.vk.openvk.preload.b.d;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class b
extends a {
    private List<a> a;

    public /* varargs */ b(a ... arra) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        this.a = copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll((Collection)Arrays.asList((Object[])arra));
    }

    public final void a(a a2) {
        if (a2 == null) {
            return;
        }
        this.a.add((Object)a2);
    }

    @Override
    public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b2, d d2) {
        for (a a2 : this.a) {
            if (a2 == null) continue;
            a2.a(b2, d2);
        }
    }

    @Override
    public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b2, d d2, Throwable throwable) {
        for (a a2 : this.a) {
            if (a2 == null) continue;
            a2.a(b2, d2, throwable);
        }
    }

    @Override
    public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b2, d d2) {
        for (a a2 : this.a) {
            if (a2 == null) continue;
            a2.b(b2, d2);
        }
    }

    @Override
    public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b2, d d2, Throwable throwable) {
        for (a a2 : this.a) {
            if (a2 == null) continue;
            a2.b(b2, d2, throwable);
        }
    }

    @Override
    public final <T> void c(com.bykv.vk.openvk.preload.b.b<T> b2, d d2) {
        for (a a2 : this.a) {
            if (a2 == null) continue;
            a2.c(b2, d2);
        }
    }

    @Override
    public final <T> void c(com.bykv.vk.openvk.preload.b.b<T> b2, d d2, Throwable throwable) {
        for (a a2 : this.a) {
            if (a2 == null) continue;
            a2.c(b2, d2, throwable);
        }
    }
}

