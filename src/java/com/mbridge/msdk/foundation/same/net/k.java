/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.mbridge.msdk.foundation.same.net;

import com.mbridge.msdk.foundation.same.net.a.a;
import com.mbridge.msdk.foundation.same.net.e.c;

public final class k<T> {
    public T a = null;
    public a b = null;
    public c c = null;

    private k(a a2) {
        this.b = a2;
    }

    private k(T t2, c c2) {
        this.a = t2;
        this.c = c2;
    }

    public static <T> k<T> a(a a2) {
        return new k<T>(a2);
    }

    public static <T> k<T> a(T t2, c c2) {
        return new k<T>(t2, c2);
    }
}

