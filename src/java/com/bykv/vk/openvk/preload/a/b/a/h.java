/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.d.a
 *  com.bykv.vk.openvk.preload.a.d.c
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.IllegalStateException
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 */
package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.c.a;
import com.bykv.vk.openvk.preload.a.d.b;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.util.ArrayList;

public final class h
extends t<Object> {
    public static final u a = new u(){

        @Override
        public final <T> t<T> a(f f2, a<T> a2) {
            if (a2.b == Object.class) {
                return new h(f2);
            }
            return null;
        }
    };
    private final f b;

    h(f f2) {
        this.b = f2;
    }

    @Override
    public final Object a(com.bykv.vk.openvk.preload.a.d.a a2) throws IOException {
        b b2 = a2.f();
        switch (2.a[b2.ordinal()]) {
            default: {
                throw new IllegalStateException();
            }
            case 6: {
                a2.k();
                return null;
            }
            case 5: {
                return a2.j();
            }
            case 4: {
                return a2.l();
            }
            case 3: {
                return a2.i();
            }
            case 2: {
                com.bykv.vk.openvk.preload.a.b.h h2 = new com.bykv.vk.openvk.preload.a.b.h();
                a2.c();
                while (a2.e()) {
                    h2.put((Object)a2.h(), this.a(a2));
                }
                a2.d();
                return h2;
            }
            case 1: 
        }
        ArrayList arrayList = new ArrayList();
        a2.a();
        while (a2.e()) {
            arrayList.add(this.a(a2));
        }
        a2.b();
        return arrayList;
    }

    @Override
    public final void a(c c2, Object object) throws IOException {
        if (object == null) {
            c2.e();
            return;
        }
        t<Object> t2 = this.b.a(object.getClass());
        if (t2 instanceof h) {
            c2.c();
            c2.d();
            return;
        }
        t2.a(c2, object);
    }

}

