/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.mbridge.msdk.e.a;

import com.mbridge.msdk.e.a.a;
import com.mbridge.msdk.e.a.u;

public final class o<T> {
    public final T a;
    public final a.a b;
    public final u c;
    public boolean d = false;

    private o(u u2) {
        this.a = null;
        this.b = null;
        this.c = u2;
    }

    private o(T t2, a.a a2) {
        this.a = t2;
        this.b = a2;
        this.c = null;
    }

    public static <T> o<T> a(u u2) {
        return new o<T>(u2);
    }

    public static <T> o<T> a(T t2, a.a a2) {
        return new o<T>(t2, a2);
    }

    public final boolean a() {
        return this.c == null;
    }

    public static interface a {
        public void a(u var1);
    }

    public static interface b<T> {
        public void a(T var1);
    }

}

