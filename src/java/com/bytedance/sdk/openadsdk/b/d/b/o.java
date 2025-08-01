/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.component.video.api.c.a
 *  com.bykv.vk.openvk.component.video.api.c.c
 *  com.bytedance.sdk.openadsdk.core.model.q
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.b.d.b;

import com.bykv.vk.openvk.component.video.api.c.c;
import com.bytedance.sdk.openadsdk.core.model.q;

public class o {
    private long a;
    private String b;
    private int c;
    private c d;
    private q e;

    public o(long l2, String string2, int n2, c c2, q q2) {
        this.a = l2;
        this.b = string2;
        this.c = n2;
        this.d = c2;
        this.e = q2;
    }

    public long a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public c d() {
        return this.d;
    }

    public q e() {
        return this.e;
    }

    public static class a {
        private long a = 0L;
        private long b = 0L;
        private long c = 0L;
        private boolean d = false;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;
        private boolean j = false;
        private com.bykv.vk.openvk.component.video.api.c.a k;

        private void m() {
            long l2;
            long l3 = this.c;
            if (l3 > 0L && (l2 = this.a) > l3) {
                this.a = l2 % l3;
            }
        }

        public long a() {
            return this.a;
        }

        public void a(int n2) {
            this.e = n2;
        }

        public void a(long l2) {
            this.a = l2;
            this.m();
        }

        public void a(com.bykv.vk.openvk.component.video.api.c.a a2) {
            this.k = a2;
        }

        public void a(boolean bl) {
            this.d = bl;
        }

        public long b() {
            return this.b;
        }

        public void b(int n2) {
            this.f = n2;
        }

        public void b(long l2) {
            this.b = l2;
        }

        public long c() {
            return this.c;
        }

        public void c(int n2) {
            this.g = n2;
        }

        public void c(long l2) {
            this.c = l2;
            this.m();
        }

        public int d() {
            return this.e;
        }

        public void d(int n2) {
            this.i = n2;
        }

        public int e() {
            return this.f;
        }

        public int f() {
            long l2 = this.c;
            if (l2 <= 0L) {
                return 0;
            }
            return Math.min((int)((int)(100L * this.a / l2)), (int)100);
        }

        public int g() {
            return this.g;
        }

        public int h() {
            return this.h;
        }

        public int i() {
            return this.i;
        }

        public boolean j() {
            return this.j;
        }

        public boolean k() {
            return this.d;
        }

        public com.bykv.vk.openvk.component.video.api.c.a l() {
            return this.k;
        }
    }

}

