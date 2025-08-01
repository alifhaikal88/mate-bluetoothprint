/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.b.i
 *  com.bykv.vk.openvk.preload.a.d.a
 *  com.bykv.vk.openvk.preload.a.d.c
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.reflect.Type
 *  java.util.Collection
 */
package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.b.a.m;
import com.bykv.vk.openvk.preload.a.b.c;
import com.bykv.vk.openvk.preload.a.b.i;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;

public final class b
implements u {
    private final c a;

    public b(c c2) {
        this.a = c2;
    }

    @Override
    public final <T> t<T> a(f f2, com.bykv.vk.openvk.preload.a.c.a<T> a2) {
        Type type = a2.c;
        Class class_ = a2.b;
        if (!Collection.class.isAssignableFrom(class_)) {
            return null;
        }
        Type type2 = com.bykv.vk.openvk.preload.a.b.b.a(type, class_);
        return new a(f2, type2, f2.a(com.bykv.vk.openvk.preload.a.c.a.a(type2)), this.a.a(a2));
    }

    static final class a<E>
    extends t<Collection<E>> {
        private final t<E> a;
        private final i<? extends Collection<E>> b;

        public a(f f2, Type type, t<E> t2, i<? extends Collection<E>> i2) {
            this.a = new m<E>(f2, t2, type);
            this.b = i2;
        }

        @Override
        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a a2) throws IOException {
            if (a2.f() == com.bykv.vk.openvk.preload.a.d.b.i) {
                a2.k();
                return null;
            }
            Collection collection = (Collection)this.b.a();
            a2.a();
            while (a2.e()) {
                collection.add(this.a.a(a2));
            }
            a2.b();
            return collection;
        }

        @Override
        public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c c2, Object object) throws IOException {
            Collection collection = (Collection)object;
            if (collection == null) {
                c2.e();
                return;
            }
            c2.a();
            for (Object object2 : collection) {
                this.a.a(c2, object2);
            }
            c2.b();
        }
    }

}

