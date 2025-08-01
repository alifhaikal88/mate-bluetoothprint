/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.d.a
 *  com.bykv.vk.openvk.preload.a.d.c
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.reflect.Type
 *  java.lang.reflect.TypeVariable
 */
package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.b.a.i;
import com.bykv.vk.openvk.preload.a.c.a;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.a.t;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

final class m<T>
extends t<T> {
    private final f a;
    private final t<T> b;
    private final Type c;

    m(f f2, t<T> t2, Type type) {
        this.a = f2;
        this.b = t2;
        this.c = type;
    }

    @Override
    public final T a(com.bykv.vk.openvk.preload.a.d.a a2) throws IOException {
        return this.b.a(a2);
    }

    @Override
    public final void a(c c2, T t2) throws IOException {
        t<T> t3;
        t<Object> t4 = this.b;
        Type type = this.c;
        if (t2 != null && (type == Object.class || type instanceof TypeVariable || type instanceof Class)) {
            type = t2.getClass();
        }
        if (type != this.c && (t4 = this.a.a(a.a(type))) instanceof i.a && !((t3 = this.b) instanceof i.a)) {
            t4 = t3;
        }
        t4.a(c2, t2);
    }
}

