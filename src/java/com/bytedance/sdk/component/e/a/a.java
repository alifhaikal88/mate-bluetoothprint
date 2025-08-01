/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.bytedance.sdk.component.e.a;

import com.bytedance.sdk.component.e.a.a.e;
import com.bytedance.sdk.component.e.a.b.c;
import com.bytedance.sdk.component.e.a.f;

public class a {
    private e a;
    private c b;
    private com.bytedance.sdk.component.e.a.d.b.a c;
    private com.bytedance.sdk.component.e.a.d.b.a d;
    private com.bytedance.sdk.component.e.a.d.b.a e;
    private com.bytedance.sdk.component.e.a.d.b.a f;
    private boolean g;
    private f h;
    private int i = 200;
    private int j = 10;

    private a() {
    }

    public e a() {
        return this.a;
    }

    public f b() {
        return this.h;
    }

    public com.bytedance.sdk.component.e.a.d.b.a c() {
        return this.f;
    }

    public com.bytedance.sdk.component.e.a.d.b.a d() {
        return this.c;
    }

    public com.bytedance.sdk.component.e.a.d.b.a e() {
        return this.d;
    }

    public com.bytedance.sdk.component.e.a.d.b.a f() {
        return this.e;
    }

    public c g() {
        return this.b;
    }

    public boolean h() {
        return this.g;
    }

    public int i() {
        return this.i;
    }

    public int j() {
        return this.j;
    }

    public static class a {
        private c a;
        private com.bytedance.sdk.component.e.a.d.b.a b;
        private com.bytedance.sdk.component.e.a.d.b.a c;
        private com.bytedance.sdk.component.e.a.d.b.a d;
        private boolean e;
        private f f;
        private e g;
        private int h = 5000;
        private int i = 10;

        public a a(int n2) {
            this.h = n2;
            return this;
        }

        public a a(e e2) {
            this.g = e2;
            return this;
        }

        public a a(c c2) {
            this.a = c2;
            return this;
        }

        public a a(com.bytedance.sdk.component.e.a.d.b.a a2) {
            this.b = a2;
            return this;
        }

        public a a(f f2) {
            this.f = f2;
            return this;
        }

        public a a(boolean bl) {
            this.e = bl;
            return this;
        }

        public a a() {
            a a2 = new a();
            a2.b = this.a;
            a2.c = this.b;
            a2.d = this.c;
            a2.e = this.d;
            a2.g = this.e;
            a2.h = this.f;
            a2.a = this.g;
            a2.j = this.i;
            a2.i = this.h;
            return a2;
        }

        public a b(int n2) {
            this.i = n2;
            return this;
        }

        public a b(com.bytedance.sdk.component.e.a.d.b.a a2) {
            this.c = a2;
            return this;
        }

        public a c(com.bytedance.sdk.component.e.a.d.b.a a2) {
            this.d = a2;
            return this;
        }
    }

}

