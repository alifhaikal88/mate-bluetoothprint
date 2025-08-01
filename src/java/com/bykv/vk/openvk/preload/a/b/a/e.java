/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.d.a
 *  com.bykv.vk.openvk.preload.a.d.b
 *  com.bykv.vk.openvk.preload.a.i
 *  com.bykv.vk.openvk.preload.a.m
 *  com.bykv.vk.openvk.preload.a.n
 *  com.bykv.vk.openvk.preload.a.p
 *  java.io.IOException
 *  java.io.Reader
 *  java.lang.AssertionError
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.IllegalStateException
 *  java.lang.Number
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.b.h;
import com.bykv.vk.openvk.preload.a.d.a;
import com.bykv.vk.openvk.preload.a.d.b;
import com.bykv.vk.openvk.preload.a.i;
import com.bykv.vk.openvk.preload.a.m;
import com.bykv.vk.openvk.preload.a.n;
import com.bykv.vk.openvk.preload.a.p;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class e
extends a {
    private static final Reader c = new Reader(){

        public final void close() throws IOException {
            throw new AssertionError();
        }

        public final int read(char[] arrc, int n2, int n3) throws IOException {
            throw new AssertionError();
        }
    };
    private static final Object d = new Object();
    private Object[] e;
    private int f;
    private String[] g;
    private int[] h;

    private Object s() {
        int n2;
        Object[] arrobject = this.e;
        this.f = n2 = -1 + this.f;
        Object object = arrobject[n2];
        arrobject[n2] = null;
        return object;
    }

    private String t() {
        StringBuilder stringBuilder = new StringBuilder(" at path ");
        stringBuilder.append(this.p());
        return stringBuilder.toString();
    }

    public final void a() throws IOException {
        this.a(b.a);
        this.a((Object)((i)this.g()).iterator());
        this.h[-1 + this.f] = 0;
    }

    public final void a(b b2) throws IOException {
        if (this.f() == b2) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder("Expected ");
        stringBuilder.append((Object)b2);
        stringBuilder.append(" but was ");
        stringBuilder.append((Object)this.f());
        stringBuilder.append(this.t());
        throw new IllegalStateException(stringBuilder.toString());
    }

    public final void a(Object object) {
        int n2 = this.f;
        Object[] arrobject = this.e;
        if (n2 == arrobject.length) {
            int n3 = n2 * 2;
            this.e = Arrays.copyOf((Object[])arrobject, (int)n3);
            this.h = Arrays.copyOf((int[])this.h, (int)n3);
            this.g = (String[])Arrays.copyOf((Object[])this.g, (int)n3);
        }
        Object[] arrobject2 = this.e;
        int n4 = this.f;
        this.f = n4 + 1;
        arrobject2[n4] = object;
    }

    public final void b() throws IOException {
        this.a(b.b);
        this.s();
        this.s();
        int n2 = this.f;
        if (n2 > 0) {
            int[] arrn = this.h;
            int n3 = n2 - 1;
            arrn[n3] = 1 + arrn[n3];
        }
    }

    public final void c() throws IOException {
        this.a(b.c);
        this.a((Object)((n)this.g()).a.entrySet().iterator());
    }

    public final void close() throws IOException {
        Object[] arrobject = new Object[]{d};
        this.e = arrobject;
        this.f = 1;
    }

    public final void d() throws IOException {
        this.a(b.d);
        this.s();
        this.s();
        int n2 = this.f;
        if (n2 > 0) {
            int[] arrn = this.h;
            int n3 = n2 - 1;
            arrn[n3] = 1 + arrn[n3];
        }
    }

    public final boolean e() throws IOException {
        b b2 = this.f();
        return b2 != b.d && b2 != b.b;
    }

    public final b f() throws IOException {
        AssertionError assertionError;
        Object object;
        block12 : {
            boolean bl;
            do {
                if (this.f == 0) {
                    return b.j;
                }
                object = this.g();
                if (!(object instanceof Iterator)) break block12;
                bl = this.e[-2 + this.f] instanceof n;
                Iterator iterator = (Iterator)object;
                if (!iterator.hasNext()) break;
                if (bl) {
                    return b.e;
                }
                this.a(iterator.next());
            } while (true);
            if (bl) {
                return b.d;
            }
            return b.b;
        }
        if (object instanceof n) {
            return b.c;
        }
        if (object instanceof i) {
            return b.a;
        }
        if (object instanceof p) {
            p p2 = (p)object;
            if (p2.a instanceof String) {
                return b.f;
            }
            if (p2.a instanceof Boolean) {
                return b.h;
            }
            if (p2.a instanceof Number) {
                return b.g;
            }
            throw new AssertionError();
        }
        if (object instanceof m) {
            return b.i;
        }
        if (object == d) {
            throw new IllegalStateException("JsonReader is closed");
        }
        assertionError = new AssertionError();
        throw assertionError;
    }

    public final Object g() {
        return this.e[-1 + this.f];
    }

    public final String h() throws IOException {
        String string;
        this.a(b.e);
        Map.Entry entry = (Map.Entry)((Iterator)this.g()).next();
        this.g[-1 + this.f] = string = (String)entry.getKey();
        this.a(entry.getValue());
        return string;
    }

    public final String i() throws IOException {
        b b2 = this.f();
        if (b2 != b.f && b2 != b.g) {
            StringBuilder stringBuilder = new StringBuilder("Expected ");
            stringBuilder.append((Object)b.f);
            stringBuilder.append(" but was ");
            stringBuilder.append((Object)b2);
            stringBuilder.append(this.t());
            throw new IllegalStateException(stringBuilder.toString());
        }
        String string = ((p)this.s()).b();
        int n2 = this.f;
        if (n2 > 0) {
            int[] arrn = this.h;
            int n3 = n2 - 1;
            arrn[n3] = 1 + arrn[n3];
        }
        return string;
    }

    public final boolean j() throws IOException {
        this.a(b.h);
        boolean bl = ((p)this.s()).f();
        int n2 = this.f;
        if (n2 > 0) {
            int[] arrn = this.h;
            int n3 = n2 - 1;
            arrn[n3] = 1 + arrn[n3];
        }
        return bl;
    }

    public final void k() throws IOException {
        this.a(b.i);
        this.s();
        int n2 = this.f;
        if (n2 > 0) {
            int[] arrn = this.h;
            int n3 = n2 - 1;
            arrn[n3] = 1 + arrn[n3];
        }
    }

    public final double l() throws IOException {
        b b2 = this.f();
        if (b2 != b.g && b2 != b.f) {
            StringBuilder stringBuilder = new StringBuilder("Expected ");
            stringBuilder.append((Object)b.g);
            stringBuilder.append(" but was ");
            stringBuilder.append((Object)b2);
            stringBuilder.append(this.t());
            throw new IllegalStateException(stringBuilder.toString());
        }
        double d2 = ((p)this.g()).c();
        if (!this.a && (Double.isNaN((double)d2) || Double.isInfinite((double)d2))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: ".concat(String.valueOf((double)d2)));
        }
        this.s();
        int n2 = this.f;
        if (n2 > 0) {
            int[] arrn = this.h;
            int n3 = n2 - 1;
            arrn[n3] = 1 + arrn[n3];
        }
        return d2;
    }

    public final long m() throws IOException {
        b b2 = this.f();
        if (b2 != b.g && b2 != b.f) {
            StringBuilder stringBuilder = new StringBuilder("Expected ");
            stringBuilder.append((Object)b.g);
            stringBuilder.append(" but was ");
            stringBuilder.append((Object)b2);
            stringBuilder.append(this.t());
            throw new IllegalStateException(stringBuilder.toString());
        }
        long l2 = ((p)this.g()).d();
        this.s();
        int n2 = this.f;
        if (n2 > 0) {
            int[] arrn = this.h;
            int n3 = n2 - 1;
            arrn[n3] = 1 + arrn[n3];
        }
        return l2;
    }

    public final int n() throws IOException {
        b b2 = this.f();
        if (b2 != b.g && b2 != b.f) {
            StringBuilder stringBuilder = new StringBuilder("Expected ");
            stringBuilder.append((Object)b.g);
            stringBuilder.append(" but was ");
            stringBuilder.append((Object)b2);
            stringBuilder.append(this.t());
            throw new IllegalStateException(stringBuilder.toString());
        }
        int n2 = ((p)this.g()).e();
        this.s();
        int n3 = this.f;
        if (n3 > 0) {
            int[] arrn = this.h;
            int n4 = n3 - 1;
            arrn[n4] = 1 + arrn[n4];
        }
        return n2;
    }

    public final void o() throws IOException {
        if (this.f() == b.e) {
            this.h();
            this.g[-2 + this.f] = "null";
        } else {
            this.s();
            int n2 = this.f;
            if (n2 > 0) {
                this.g[n2 - 1] = "null";
            }
        }
        int n3 = this.f;
        if (n3 > 0) {
            int[] arrn = this.h;
            int n4 = n3 - 1;
            arrn[n4] = 1 + arrn[n4];
        }
    }

    public final String p() {
        StringBuilder stringBuilder = new StringBuilder("$");
        for (int i2 = 0; i2 < this.f; ++i2) {
            Object[] arrobject = this.e;
            if (arrobject[i2] instanceof i) {
                if (!(arrobject[++i2] instanceof Iterator)) continue;
                stringBuilder.append('[');
                stringBuilder.append(this.h[i2]);
                stringBuilder.append(']');
                continue;
            }
            if (!(arrobject[i2] instanceof n) || !(arrobject[++i2] instanceof Iterator)) continue;
            stringBuilder.append('.');
            String[] arrstring = this.g;
            if (arrstring[i2] == null) continue;
            stringBuilder.append(arrstring[i2]);
        }
        return stringBuilder.toString();
    }

    public final String toString() {
        return this.getClass().getSimpleName();
    }

}

