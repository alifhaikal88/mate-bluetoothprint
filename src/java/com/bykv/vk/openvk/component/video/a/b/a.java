/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.component.video.a.b.a.b
 *  java.io.IOException
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicInteger
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.bykv.vk.openvk.component.video.a.b;

import com.bykv.vk.openvk.component.video.a.b.c;
import com.bykv.vk.openvk.component.video.a.b.d;
import com.bykv.vk.openvk.component.video.a.b.e;
import com.bykv.vk.openvk.component.video.a.b.e.b;
import com.bykv.vk.openvk.component.video.a.b.f;
import com.bykv.vk.openvk.component.video.a.b.i;
import com.bykv.vk.openvk.component.video.a.b.k;
import com.bykv.vk.openvk.component.video.a.b.l;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

abstract class a
implements k {
    private static final AtomicLong m = new AtomicLong();
    protected volatile com.bykv.vk.openvk.component.video.a.b.a.a a;
    protected final com.bykv.vk.openvk.component.video.a.b.b.c b;
    protected final AtomicInteger c = new AtomicInteger();
    protected final AtomicLong d = new AtomicLong();
    protected com.bykv.vk.openvk.component.video.a.b.d.a e;
    protected volatile List<i.b> f;
    protected volatile String g;
    protected volatile String h;
    protected volatile i i;
    protected volatile l j;
    protected volatile boolean k = false;
    public final long l = m.incrementAndGet();
    private final AtomicInteger n = new AtomicInteger(0);
    private int o = -1;

    public a(com.bykv.vk.openvk.component.video.a.b.a.a a2, com.bykv.vk.openvk.component.video.a.b.b.c c2) {
        this.a = a2;
        this.b = c2;
    }

    protected com.bykv.vk.openvk.component.video.a.b.e.a a(l.a a2, int n2, int n3, String string2) throws IOException {
        String string3;
        List<i.b> list;
        b b2 = com.bykv.vk.openvk.component.video.a.b.e.c.a().b();
        com.bykv.vk.openvk.component.video.a.b.e.e e2 = new com.bykv.vk.openvk.component.video.a.b.e.e();
        HashMap hashMap = new HashMap();
        e2.b = a2.a;
        e2.a = 0;
        if ("HEAD".equalsIgnoreCase(string2)) {
            e2.a = 4;
        }
        if ((list = this.f) != null && !list.isEmpty()) {
            for (i.b b3 : list) {
                if ("Range".equalsIgnoreCase(b3.a) || "Connection".equalsIgnoreCase(b3.a) || "Proxy-Connection".equalsIgnoreCase(b3.a) || "Host".equalsIgnoreCase(b3.a)) continue;
                hashMap.put((Object)b3.a, (Object)b3.b);
            }
        }
        if ((string3 = com.bykv.vk.openvk.component.video.a.c.a.a(n2, n3)) != null) {
            hashMap.put((Object)"Range", (Object)string3);
        }
        if (e.f) {
            hashMap.put((Object)"Cache-Control", (Object)"no-cache");
        }
        d d2 = d.c();
        f f2 = f.a();
        boolean bl = this.i == null;
        c c2 = bl ? d2.a() : f2.b();
        c c3 = bl ? d2.b() : f2.c();
        if (c2 != null || c3 != null) {
            if (c2 != null) {
                e2.c = c2.a(a2.b);
            }
            if (c3 != null) {
                e2.d = c3.a(a2.b);
            }
        }
        e2.e = hashMap;
        if (this.k) {
            this.k = false;
            return null;
        }
        return b2.a(e2);
    }

    public void a() {
        this.n.compareAndSet(0, 1);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void a(int n2, int n3) {
        if (n2 <= 0) {
            return;
        }
        if (n3 < 0) {
            return;
        }
        int n4 = e.g;
        int n5 = this.f();
        if (n4 == 1 || n4 == 2 && n5 == 1) {
            int n6 = (int)(100.0f * ((float)n3 / (float)n2));
            if (n6 > 100) {
                n6 = 100;
            }
            a a2 = this;
            synchronized (a2) {
                if (n6 <= this.o) {
                    return;
                }
                this.o = n6;
            }
            com.bykv.vk.openvk.component.video.a.c.a.a(new Runnable(){

                public void run() {
                    if (a.this.e != null) {
                        a.this.e.a(a.this.j, a.this.o);
                    }
                }
            });
        }
    }

    protected void a(Boolean bl, String string2, Throwable throwable) {
    }

    public boolean b() {
        return this.n.get() == 1;
    }

    protected void c() {
        this.n.compareAndSet(0, 2);
    }

    public boolean d() {
        return this.n.get() == 2;
    }

    protected void e() throws com.bykv.vk.openvk.component.video.a.b.c.a {
        if (!this.b()) {
            return;
        }
        throw new com.bykv.vk.openvk.component.video.a.b.c.a();
    }

    protected int f() {
        if (this.i != null) {
            return this.i.c.a;
        }
        return this.a instanceof com.bykv.vk.openvk.component.video.a.b.a.b;
    }

    protected boolean g() {
        return this.f() == 1;
    }

}

