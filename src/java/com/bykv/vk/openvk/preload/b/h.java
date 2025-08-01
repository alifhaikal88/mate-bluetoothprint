/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.b.b.a
 *  com.bykv.vk.openvk.preload.b.d
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 */
package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.d;

public final class h {
    Class<? extends d> a;
    com.bykv.vk.openvk.preload.b.b.a b;
    Object[] c;

    private h(a a2) {
        this.a = a2.a;
        this.b = a2.b;
        this.c = a2.c;
        if (this.a != null) {
            return;
        }
        throw new IllegalArgumentException("Interceptor class == null");
    }

    /* synthetic */ h(a a2, byte by) {
        this(a2);
    }

    public static final class a {
        Class<? extends d> a;
        public com.bykv.vk.openvk.preload.b.b.a b;
        public Object[] c;

        public final a a(Class<? extends d> class_) {
            if (class_ != null) {
                this.a = class_;
                return this;
            }
            throw new IllegalArgumentException("interceptor class == null");
        }

        public final h a() {
            return new h(this, 0);
        }
    }

}

