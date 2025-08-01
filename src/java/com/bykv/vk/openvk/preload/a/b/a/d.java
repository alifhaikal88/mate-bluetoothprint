/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.a.b
 *  com.bykv.vk.openvk.preload.a.b.i
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.annotation.Annotation
 */
package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.a.b;
import com.bykv.vk.openvk.preload.a.b.a.l;
import com.bykv.vk.openvk.preload.a.b.c;
import com.bykv.vk.openvk.preload.a.b.i;
import com.bykv.vk.openvk.preload.a.c.a;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.a.j;
import com.bykv.vk.openvk.preload.a.q;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.lang.annotation.Annotation;

public final class d
implements u {
    private final c a;

    public d(c c2) {
        this.a = c2;
    }

    static t<?> a(c c2, f f2, a<?> a2, b b2) {
        t<?> t2;
        Object object = c2.a(a.a(b2.a())).a();
        if (object instanceof t) {
            t2 = (t<?>)object;
        } else if (object instanceof u) {
            t2 = ((u)object).a(f2, a2);
        } else {
            boolean bl = object instanceof q;
            if (!bl && !(object instanceof j)) {
                StringBuilder stringBuilder = new StringBuilder("Invalid attempt to bind an instance of ");
                stringBuilder.append(object.getClass().getName());
                stringBuilder.append(" as a @JsonAdapter for ");
                stringBuilder.append(a2.toString());
                stringBuilder.append(". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            q q2 = bl ? (q)object : null;
            boolean bl2 = object instanceof j;
            j j2 = null;
            if (bl2) {
                j2 = (j)object;
            }
            t2 = new l(q2, j2, f2, a2);
        }
        if (t2 != null && b2.b()) {
            t2 = t2.a();
        }
        return t2;
    }

    @Override
    public final <T> t<T> a(f f2, a<T> a2) {
        b b2 = (b)a2.b.getAnnotation(b.class);
        if (b2 == null) {
            return null;
        }
        return d.a(this.a, f2, a2, b2);
    }
}

