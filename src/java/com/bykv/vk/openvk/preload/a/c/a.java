/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.b.a
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.reflect.ParameterizedType
 *  java.lang.reflect.Type
 */
package com.bykv.vk.openvk.preload.a.c;

import com.bykv.vk.openvk.preload.a.b.b;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class a<T> {
    public final Class<? super T> b;
    public final Type c;
    final int d;

    protected a() {
        Type type = this.getClass().getGenericSuperclass();
        if (!(type instanceof Class)) {
            Type type2;
            this.c = type2 = b.a(((ParameterizedType)type).getActualTypeArguments()[0]);
            this.b = b.b(type2);
            this.d = type2.hashCode();
            return;
        }
        throw new RuntimeException("Missing type parameter.");
    }

    private a(Type type) {
        Type type2;
        this.c = type2 = b.a((Type)com.bykv.vk.openvk.preload.a.b.a.a((Object)type));
        this.b = b.b(type2);
        this.d = type2.hashCode();
    }

    public static <T> a<T> a(Class<T> class_) {
        return new a<T>((Type)class_);
    }

    public static a<?> a(Type type) {
        return new a<T>(type);
    }

    public final boolean equals(Object object) {
        return object instanceof a && b.a(this.c, ((a)object).c);
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return b.c(this.c);
    }
}

