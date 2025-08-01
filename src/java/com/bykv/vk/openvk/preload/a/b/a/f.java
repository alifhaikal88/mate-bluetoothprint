/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.d.c
 *  java.io.IOException
 *  java.io.Writer
 *  java.lang.AssertionError
 *  java.lang.Boolean
 *  java.lang.Double
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Objects
 */
package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.i;
import com.bykv.vk.openvk.preload.a.k;
import com.bykv.vk.openvk.preload.a.m;
import com.bykv.vk.openvk.preload.a.n;
import com.bykv.vk.openvk.preload.a.p;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class f
extends c {
    private static final Writer f = new Writer(){

        public final void close() throws IOException {
            throw new AssertionError();
        }

        public final void flush() throws IOException {
            throw new AssertionError();
        }

        public final void write(char[] arrc, int n2, int n3) {
            throw new AssertionError();
        }
    };
    private static final p g = new p("closed");
    public final List<k> a = new ArrayList();
    public k b = m.a;
    private String h;

    public f() {
        super(f);
    }

    private void a(k k2) {
        if (this.h != null) {
            if (!(k2 instanceof m) || this.e) {
                ((n)this.f()).a(this.h, k2);
            }
            this.h = null;
            return;
        }
        if (this.a.isEmpty()) {
            this.b = k2;
            return;
        }
        k k3 = this.f();
        if (k3 instanceof i) {
            ((i)k3).a(k2);
            return;
        }
        throw new IllegalStateException();
    }

    private k f() {
        List<k> list = this.a;
        return (k)list.get(-1 + list.size());
    }

    public final c a() throws IOException {
        i i2 = new i();
        this.a(i2);
        this.a.add((Object)i2);
        return this;
    }

    public final c a(long l2) throws IOException {
        this.a(new p(l2));
        return this;
    }

    public final c a(Boolean bl) throws IOException {
        if (bl == null) {
            return this.e();
        }
        this.a(new p(bl));
        return this;
    }

    public final c a(Number number) throws IOException {
        double d2;
        if (number == null) {
            return this.e();
        }
        if (!this.c && (Double.isNaN((double)(d2 = number.doubleValue())) || Double.isInfinite((double)d2))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: ".concat(String.valueOf((Object)number)));
        }
        this.a(new p(number));
        return this;
    }

    public final c a(String string) throws IOException {
        Objects.requireNonNull((Object)string, (String)"name == null");
        if (!this.a.isEmpty() && this.h == null) {
            if (this.f() instanceof n) {
                this.h = string;
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    public final c a(boolean bl) throws IOException {
        this.a(new p(bl));
        return this;
    }

    public final c b() throws IOException {
        if (!this.a.isEmpty() && this.h == null) {
            if (this.f() instanceof i) {
                List<k> list = this.a;
                list.remove(-1 + list.size());
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    public final c b(String string) throws IOException {
        if (string == null) {
            return this.e();
        }
        this.a(new p(string));
        return this;
    }

    public final c c() throws IOException {
        n n2 = new n();
        this.a(n2);
        this.a.add((Object)n2);
        return this;
    }

    public final void close() throws IOException {
        if (this.a.isEmpty()) {
            this.a.add((Object)g);
            return;
        }
        throw new IOException("Incomplete document");
    }

    public final c d() throws IOException {
        if (!this.a.isEmpty() && this.h == null) {
            if (this.f() instanceof n) {
                List<k> list = this.a;
                list.remove(-1 + list.size());
                return this;
            }
            throw new IllegalStateException();
        }
        throw new IllegalStateException();
    }

    public final c e() throws IOException {
        this.a(m.a);
        return this;
    }

    public final void flush() throws IOException {
    }

}

