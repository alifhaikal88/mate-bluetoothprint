/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.CountDownTimer
 *  com.bykv.vk.openvk.component.video.a.e.a
 *  com.bykv.vk.openvk.component.video.api.a
 *  com.bykv.vk.openvk.component.video.api.b.a
 *  com.bykv.vk.openvk.component.video.api.c.b
 *  com.bykv.vk.openvk.component.video.api.c.c
 *  com.bykv.vk.openvk.component.video.api.d.b
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$a
 *  com.bykv.vk.openvk.component.video.api.d.c$b
 *  com.bykv.vk.openvk.component.video.api.d.c$d
 *  com.bytedance.sdk.openadsdk.b.d.a.a
 *  com.bytedance.sdk.openadsdk.b.g
 *  com.bytedance.sdk.openadsdk.core.model.q
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.component.reward;

import android.os.CountDownTimer;
import com.bykv.vk.openvk.component.video.api.d.b;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.openadsdk.b.d.b.o;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.model.q;
import java.util.Map;

public class c
implements com.bykv.vk.openvk.component.video.api.d.c {
    private final a a;
    private boolean b = true;
    private long c = 0L;
    private boolean d = false;
    private boolean e;
    private final q f;
    private final com.bykv.vk.openvk.component.video.api.b.a g;

    public c(q q2, g g2) {
        com.bykv.vk.openvk.component.video.api.b.a a2;
        this.g = a2 = new com.bykv.vk.openvk.component.video.api.b.a(){};
        this.f = q2;
        com.bykv.vk.openvk.component.video.api.c.b b2 = q2.K();
        long l2 = 10L;
        long l3 = b2 != null ? (long)b2.f() : l2;
        if (l3 <= 0L) {
            b2.a((double)l2);
        } else {
            l2 = l3;
        }
        this.a = new a(l2 * 1000L, a2, g2);
    }

    public void a() {
        this.a.j();
        o.a a2 = new o.a();
        a2.a(this.e());
        a2.c(this.h());
        a2.b(this.f());
        com.bytedance.sdk.openadsdk.b.d.a.a.a((com.bykv.vk.openvk.component.video.api.b.a)this.g, (o.a)a2);
    }

    public void a(long l2) {
        this.a.a(l2);
    }

    public void a(c.a a2) {
        this.a.a(a2);
    }

    public void a(c.b b2) {
    }

    public void a(c.d d2) {
    }

    public void a(Map<String, Object> map) {
    }

    public void a(boolean bl) {
        this.b = bl;
    }

    public void a(boolean bl, int n2) {
        this.c();
    }

    public boolean a(com.bykv.vk.openvk.component.video.api.c.c c2) {
        this.d = c2.h();
        if (c2.g() > 0L) {
            this.a.a(c2.g());
        }
        com.bytedance.sdk.openadsdk.b.d.a.a.a((q)this.f, (com.bykv.vk.openvk.component.video.api.b.a)this.g, (com.bykv.vk.openvk.component.video.api.c.c)c2);
        this.a.i();
        return true;
    }

    public void b() {
        this.a.i();
        o.a a2 = new o.a();
        a2.a(this.e());
        a2.c(this.h());
        a2.b(this.f());
        com.bytedance.sdk.openadsdk.b.d.a.a.b((com.bykv.vk.openvk.component.video.api.b.a)this.g, (o.a)a2);
    }

    public void b(long l2) {
        this.c = l2;
    }

    public void b(com.bykv.vk.openvk.component.video.api.c.c c2) {
    }

    public void b(boolean bl) {
        this.d = bl;
    }

    public void c() {
        this.a.k();
    }

    public void c(long l2) {
    }

    public void c(boolean bl) {
        this.e = bl;
    }

    public void d() {
        this.c();
    }

    public void d(boolean bl) {
    }

    public long e() {
        return this.a.o();
    }

    public void e(boolean bl) {
    }

    public long f() {
        return 0L;
    }

    public int g() {
        return 0;
    }

    public long h() {
        return this.a.n();
    }

    public long i() {
        return this.e();
    }

    public int j() {
        return com.bykv.vk.openvk.component.video.a.e.a.a((long)this.a.f, (long)this.a.a);
    }

    public boolean k() {
        return false;
    }

    public com.bykv.vk.openvk.component.video.api.a l() {
        return this.a;
    }

    public b m() {
        return null;
    }

    public boolean n() {
        return this.d;
    }

    public boolean o() {
        return this.e;
    }

    public boolean p() {
        return false;
    }

    public boolean q() {
        return false;
    }

    public com.bykv.vk.openvk.component.video.api.b.a r() {
        return this.g;
    }

    private static class a
    implements com.bykv.vk.openvk.component.video.api.a {
        private final long a;
        private long b;
        private int c = 0;
        private CountDownTimer d;
        private c.a e;
        private long f;
        private final com.bykv.vk.openvk.component.video.api.b.a g;
        private final g h;

        public a(long l2, com.bykv.vk.openvk.component.video.api.b.a a2, g g2) {
            this.a = l2;
            this.g = a2;
            this.h = g2;
        }

        public void a(long l2) {
            this.b = l2;
        }

        public void a(c.a a2) {
            this.e = a2;
        }

        public boolean a() {
            return false;
        }

        public boolean b() {
            return false;
        }

        public boolean c() {
            return false;
        }

        public int d() {
            return 0;
        }

        public int e() {
            return 0;
        }

        public boolean f() {
            return this.c == 1;
        }

        public boolean g() {
            return this.c == 2;
        }

        public boolean h() {
            return this.c == 0;
        }

        public void i() {
            CountDownTimer countDownTimer;
            if (this.c == 1) {
                return;
            }
            this.c = 1;
            final long l2 = this.n();
            final long l3 = l2 - this.b;
            this.d = countDownTimer = new CountDownTimer(l3, 200L){

                public void onFinish() {
                    a.this.c = 4;
                    if (a.this.e != null) {
                        a.this.e.a(a.this.o(), 100);
                    }
                    o.a a2 = new o.a();
                    a2.a(l2);
                    a2.c(l2);
                    a2.b(a.this.l());
                    a2.d(a.this.m());
                    com.bytedance.sdk.openadsdk.b.d.a.a.b((com.bykv.vk.openvk.component.video.api.b.a)a.this.g, (o.a)a2, (g)a.this.h);
                }

                public void onTick(long l22) {
                    long l32 = l3 - l22 + a.this.b;
                    a.this.f = l32;
                    if (a.this.e != null) {
                        a.this.e.a(l32, l2);
                    }
                }
            };
            countDownTimer.start();
        }

        public void j() {
            this.c = 2;
            this.b = this.f;
            CountDownTimer countDownTimer = this.d;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.d = null;
            }
        }

        public void k() {
            this.c = 0;
            CountDownTimer countDownTimer = this.d;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.d = null;
            }
            if (this.e != null) {
                this.e = null;
            }
        }

        public long l() {
            return 0L;
        }

        public int m() {
            return 0;
        }

        public long n() {
            return this.a;
        }

        public long o() {
            return this.f;
        }

    }

}

