/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.b.b
 *  com.bykv.vk.openvk.preload.b.d
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.b.e;
import com.bykv.vk.openvk.preload.b.h;
import java.util.List;

final class i
implements b {
    protected e a;
    private int b;
    private List<h> c;
    private d d;

    i(List<h> list, int n2, e e2, d d2) {
        this.c = list;
        this.b = n2;
        this.a = e2;
        this.d = d2;
    }

    private d c(Class class_) {
        d d2 = this.d;
        while (d2 != null && d2.getClass() != class_) {
            d2 = d2.a;
        }
        return d2;
    }

    public final Object a(Class class_) {
        d d2 = this.c(class_);
        if (d2 != null) {
            return d2.b;
        }
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf((Object)class_)));
    }

    public final Object a(Object object) throws Exception {
        d d2 = this.d;
        if (d2 != null) {
            d2.c = object;
            d d3 = this.d;
            if (d3.d != null) {
                d3.d.b(d3.e, d3);
            }
        }
        if (this.b >= this.c.size()) {
            return object;
        }
        h h2 = (h)this.c.get(this.b);
        Class<? extends d> class_ = h2.a;
        d d4 = this.a.a(class_);
        if (d4 != null) {
            Object object2;
            block10 : {
                com.bykv.vk.openvk.preload.b.b.a a2 = h2.b;
                i i2 = new i(this.c, 1 + this.b, this.a, d4);
                d4.a((b)i2, this.d, object, a2, h2.c);
                if (d4.d != null) {
                    d4.d.a(d4.e, d4);
                }
                try {
                    object2 = d4.a((b)i2, object);
                    if (d4.d == null) break block10;
                }
                catch (Throwable throwable) {
                    if (d4.d != null) {
                        d4.d.a(d4.e, d4, throwable);
                    }
                    throw new a(throwable);
                }
                catch (a a3) {
                    Throwable throwable = a3.getCause();
                    if (d4.d != null) {
                        d4.d.b(d4.e, d4, throwable);
                    }
                    throw a3;
                }
                d4.d.c(d4.e, d4);
            }
            return object2;
        }
        StringBuilder stringBuilder = new StringBuilder("interceptor == null , index = ");
        stringBuilder.append(object);
        stringBuilder.append(" , class: ");
        stringBuilder.append(class_);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public final Object b(Class class_) {
        d d2 = this.c(class_);
        if (d2 != null) {
            return d2.c;
        }
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf((Object)class_)));
    }

    static final class a
    extends Exception {
        a(Throwable throwable) {
            super(throwable);
        }
    }

}

