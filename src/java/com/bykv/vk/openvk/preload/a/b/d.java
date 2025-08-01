/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.a.d
 *  com.bykv.vk.openvk.preload.a.a.e
 *  com.bykv.vk.openvk.preload.a.d.a
 *  java.io.IOException
 *  java.lang.AssertionError
 *  java.lang.Class
 *  java.lang.CloneNotSupportedException
 *  java.lang.Cloneable
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.annotation.Annotation
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.a.b;

import com.bykv.vk.openvk.preload.a.a.e;
import com.bykv.vk.openvk.preload.a.b;
import com.bykv.vk.openvk.preload.a.c.a;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class d
implements u,
Cloneable {
    public static final d a = new d();
    public double b = -1.0;
    public int c = 136;
    public boolean d = true;
    public boolean e;
    public List<b> f = Collections.emptyList();
    public List<b> g = Collections.emptyList();

    private d a() {
        try {
            d d2 = (d)super.clone();
            return d2;
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            throw new AssertionError((Object)cloneNotSupportedException);
        }
    }

    private boolean a(com.bykv.vk.openvk.preload.a.a.d d2) {
        return d2 == null || !(d2.a() > this.b);
    }

    private boolean a(e e2) {
        return e2 == null || !(e2.a() <= this.b);
    }

    public static boolean b(Class<?> class_) {
        return !Enum.class.isAssignableFrom(class_) && (class_.isAnonymousClass() || class_.isLocalClass());
    }

    public static boolean c(Class<?> class_) {
        return class_.isMemberClass() && !d.d(class_);
    }

    private static boolean d(Class<?> class_) {
        return (8 & class_.getModifiers()) != 0;
    }

    @Override
    public final <T> t<T> a(final f f2, final a<T> a2) {
        boolean bl = this.a(a2.b);
        final boolean bl2 = bl || this.a(true);
        final boolean bl3 = bl || this.a(false);
        if (!bl2 && !bl3) {
            return null;
        }
        t t2 = new t<T>(){
            private t<T> f;

            private t<T> b() {
                t<T> t2 = this.f;
                if (t2 != null) {
                    return t2;
                }
                t t3 = f2.a(d.this, a2);
                this.f = t3;
                return t3;
            }

            @Override
            public final T a(com.bykv.vk.openvk.preload.a.d.a a22) throws IOException {
                if (bl3) {
                    a22.o();
                    return null;
                }
                return this.b().a(a22);
            }

            @Override
            public final void a(c c2, T t2) throws IOException {
                if (bl2) {
                    c2.e();
                    return;
                }
                this.b().a(c2, t2);
            }
        };
        return t2;
    }

    public final boolean a(com.bykv.vk.openvk.preload.a.a.d d2, e e2) {
        return this.a(d2) && this.a(e2);
    }

    public final boolean a(Class<?> class_) {
        if (this.b != -1.0 && !this.a((com.bykv.vk.openvk.preload.a.a.d)class_.getAnnotation(com.bykv.vk.openvk.preload.a.a.d.class), (e)class_.getAnnotation(e.class))) {
            return true;
        }
        if (!this.d && d.c(class_)) {
            return true;
        }
        return d.b(class_);
    }

    public final boolean a(boolean bl) {
        List<b> list = bl ? this.f : this.g;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            if (!((b)iterator.next()).b()) continue;
            return true;
        }
        return false;
    }

    protected final /* synthetic */ Object clone() throws CloneNotSupportedException {
        return this.a();
    }

}

