/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.b.a.f
 *  com.bykv.vk.openvk.preload.a.d.a
 *  com.bykv.vk.openvk.preload.a.d.b
 *  com.bykv.vk.openvk.preload.a.d.c
 *  java.io.IOException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.a;

import com.bykv.vk.openvk.preload.a.b.a.f;
import com.bykv.vk.openvk.preload.a.d.a;
import com.bykv.vk.openvk.preload.a.d.b;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.k;
import com.bykv.vk.openvk.preload.a.l;
import java.io.IOException;
import java.util.List;

public abstract class t<T> {
    public final k a(T t2) {
        try {
            f f2 = new f();
            this.a((c)f2, t2);
            if (f2.a.isEmpty()) {
                return f2.b;
            }
            StringBuilder stringBuilder = new StringBuilder("Expected one JSON element but was ");
            stringBuilder.append((Object)f2.a);
            throw new IllegalStateException(stringBuilder.toString());
        }
        catch (IOException iOException) {
            throw new l(iOException);
        }
    }

    public final t<T> a() {
        return new t<T>(){

            @Override
            public final T a(a a2) throws IOException {
                if (a2.f() == b.i) {
                    a2.k();
                    return null;
                }
                return t.this.a(a2);
            }

            @Override
            public final void a(c c2, T t2) throws IOException {
                if (t2 == null) {
                    c2.e();
                    return;
                }
                t.this.a(c2, t2);
            }
        };
    }

    public abstract T a(a var1) throws IOException;

    public abstract void a(c var1, T var2) throws IOException;

}

