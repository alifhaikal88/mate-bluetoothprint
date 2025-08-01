/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Cloneable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.concurrent.TimeUnit
 */
package com.bytedance.sdk.component.b.a;

import com.bytedance.sdk.component.b.a.b;
import com.bytedance.sdk.component.b.a.d;
import com.bytedance.sdk.component.b.a.h;
import com.bytedance.sdk.component.b.a.l;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public abstract class j
implements Cloneable {
    public List<h> a;
    public long b;
    public TimeUnit c;
    public long d;
    public TimeUnit e;
    public long f;
    public TimeUnit g;

    public j(a a2) {
        this.b = a2.b;
        this.d = a2.d;
        this.f = a2.f;
        this.a = a2.a;
        this.c = a2.c;
        this.e = a2.e;
        this.g = a2.g;
        this.a = a2.a;
    }

    public abstract b a(l var1);

    public abstract d a();

    public a b() {
        return new a(this);
    }

    public static final class a {
        public final List<h> a = new ArrayList();
        public long b = 10000L;
        public TimeUnit c = TimeUnit.MILLISECONDS;
        public long d = 10000L;
        public TimeUnit e = TimeUnit.MILLISECONDS;
        public long f = 10000L;
        public TimeUnit g = TimeUnit.MILLISECONDS;

        public a() {
        }

        public a(j j2) {
            this.b = j2.b;
            this.c = j2.c;
            this.d = j2.d;
            this.e = j2.e;
            this.f = j2.f;
            this.g = j2.g;
        }

        public a(String string) {
        }

        public a a(long l2, TimeUnit timeUnit) {
            this.b = l2;
            this.c = timeUnit;
            return this;
        }

        public a a(h h2) {
            this.a.add((Object)h2);
            return this;
        }

        public j a() {
            return com.bytedance.sdk.component.b.a.a.a.a(this);
        }

        public a b(long l2, TimeUnit timeUnit) {
            this.d = l2;
            this.e = timeUnit;
            return this;
        }

        public a c(long l2, TimeUnit timeUnit) {
            this.f = l2;
            this.g = timeUnit;
            return this;
        }
    }

}

