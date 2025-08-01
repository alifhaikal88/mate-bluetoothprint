/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.d.a
 *  com.bykv.vk.openvk.preload.a.d.c
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.reflect.Array
 *  java.lang.reflect.GenericArrayType
 *  java.lang.reflect.Type
 *  java.util.ArrayList
 */
package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.b.a.m;
import com.bykv.vk.openvk.preload.a.b.b;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

public final class a<E>
extends t<Object> {
    public static final u a = new u(){

        @Override
        public final <T> t<T> a(f f2, com.bykv.vk.openvk.preload.a.c.a<T> a2) {
            Type type = a2.c;
            if (!(type instanceof GenericArrayType || type instanceof Class && ((Class)type).isArray())) {
                return null;
            }
            Type type2 = b.d(type);
            return new a(f2, f2.a(com.bykv.vk.openvk.preload.a.c.a.a(type2)), b.b(type2));
        }
    };
    private final Class<E> b;
    private final t<E> c;

    public a(f f2, t<E> t2, Class<E> class_) {
        this.c = new m<E>(f2, t2, (Type)class_);
        this.b = class_;
    }

    @Override
    public final Object a(com.bykv.vk.openvk.preload.a.d.a a2) throws IOException {
        if (a2.f() == com.bykv.vk.openvk.preload.a.d.b.i) {
            a2.k();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        a2.a();
        while (a2.e()) {
            arrayList.add(this.c.a(a2));
        }
        a2.b();
        int n2 = arrayList.size();
        Object object = Array.newInstance(this.b, (int)n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            Array.set((Object)object, (int)i2, (Object)arrayList.get(i2));
        }
        return object;
    }

    @Override
    public final void a(c c2, Object object) throws IOException {
        if (object == null) {
            c2.e();
            return;
        }
        c2.a();
        int n2 = Array.getLength((Object)object);
        for (int i2 = 0; i2 < n2; ++i2) {
            Object object2 = Array.get((Object)object, (int)i2);
            this.c.a(c2, object2);
        }
        c2.b();
    }

}

