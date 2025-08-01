/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.g0
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.j0
 *  com.adcolony.sdk.k
 *  com.adcolony.sdk.k0
 *  com.adcolony.sdk.s0
 *  com.adcolony.sdk.z0
 *  java.lang.Double
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Collection
 *  java.util.LinkedHashMap
 */
package com.adcolony.sdk;

import android.os.SystemClock;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.g0;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.i0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.k;
import com.adcolony.sdk.k0;
import com.adcolony.sdk.l;
import com.adcolony.sdk.s0;
import com.adcolony.sdk.u0;
import com.adcolony.sdk.v;
import com.adcolony.sdk.z0;
import java.util.Collection;
import java.util.LinkedHashMap;

class t0 {
    private long a = 1800000L;
    private int b;
    private long c;
    private boolean d = true;
    private boolean e = true;
    private boolean f;
    private boolean g = false;
    private boolean h = false;
    private boolean i;
    private boolean j;
    private boolean k;
    private u0 l;

    t0() {
    }

    private void h() {
        this.a(false);
    }

    private void i() {
        this.b(false);
    }

    long a() {
        return this.a;
    }

    void a(int n2) {
        long l2 = n2 <= 0 ? this.a : (long)(n2 * 1000);
        this.a = l2;
    }

    void a(final boolean bl) {
        this.e = true;
        this.l.b();
        if (!AdColony.a(new Runnable(){

            /*
             * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
             * Loose catch block
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Converted monitor instructions to comments
             * Lifted jumps to return sites
             */
            public void run() {
                LinkedHashMap<Integer, k0> linkedHashMap;
                LinkedHashMap<Integer, k0> linkedHashMap2 = linkedHashMap = com.adcolony.sdk.a.b().r().d();
                // MONITORENTER : linkedHashMap2
                for (k0 k02 : linkedHashMap.values()) {
                    f1 f12 = c0.b();
                    c0.b((f1)f12, (String)"from_window_focus", (boolean)bl);
                    if (t0.this.h && !t0.this.g) {
                        c0.b((f1)f12, (String)"app_in_foreground", (boolean)false);
                        t0.this.h = false;
                    }
                    new h0("SessionInfo.on_pause", k02.getModuleId(), f12).c();
                }
                // MONITOREXIT : linkedHashMap2
                {
                    catch (Throwable throwable) {}
                    {
                        // MONITOREXIT : linkedHashMap2
                        throw throwable;
                    }
                }
                com.adcolony.sdk.a.f();
            }
        })) {
            new e0.a().a("RejectedExecutionException on session pause.").a(e0.i);
        }
    }

    int b() {
        return this.b;
    }

    void b(final boolean bl) {
        this.e = false;
        this.l.c();
        if (!AdColony.a(new Runnable(){

            /*
             * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
             * Loose catch block
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Converted monitor instructions to comments
             * Lifted jumps to return sites
             */
            public void run() {
                LinkedHashMap<Integer, k0> linkedHashMap;
                k k2 = com.adcolony.sdk.a.b();
                LinkedHashMap<Integer, k0> linkedHashMap2 = linkedHashMap = k2.r().d();
                // MONITORENTER : linkedHashMap2
                for (k0 k02 : linkedHashMap.values()) {
                    f1 f12 = c0.b();
                    c0.b((f1)f12, (String)"from_window_focus", (boolean)bl);
                    if (t0.this.h && t0.this.g) {
                        c0.b((f1)f12, (String)"app_in_foreground", (boolean)true);
                        t0.this.h = false;
                    }
                    new h0("SessionInfo.on_resume", k02.getModuleId(), f12).c();
                }
                // MONITOREXIT : linkedHashMap2
                {
                    catch (Throwable throwable) {}
                    {
                        // MONITOREXIT : linkedHashMap2
                        throw throwable;
                    }
                }
                k2.q().d();
            }
        })) {
            new e0.a().a("RejectedExecutionException on session resume.").a(e0.i);
        }
    }

    void c() {
        this.b = 1 + this.b;
    }

    void c(boolean bl) {
        final k k2 = com.adcolony.sdk.a.b();
        if (this.f) {
            return;
        }
        if (this.i) {
            k2.c(false);
            this.i = false;
        }
        this.b = 0;
        this.c = SystemClock.uptimeMillis();
        this.d = true;
        this.f = true;
        this.g = true;
        this.h = false;
        AdColony.c();
        if (bl) {
            f1 f12 = c0.b();
            c0.a((f1)f12, (String)"id", (String)z0.a());
            new h0("SessionInfo.on_start", 1, f12).c();
            final l l2 = com.adcolony.sdk.a.b().r().c();
            if (l2 != null && !AdColony.a(new Runnable(this){

                public void run() {
                    l2.b();
                    k2.q().d();
                }
            })) {
                new e0.a().a("RejectedExecutionException on controller update.").a(e0.i);
            }
        }
        k2.r().h();
        v.a().b();
    }

    public void d() {
        com.adcolony.sdk.a.a("SessionInfo.stopped", new j0(){

            public void a(h0 h02) {
                t0.this.j = true;
            }
        });
        this.l = new u0(this);
    }

    void d(boolean bl) {
        if (bl && this.e) {
            this.i();
        } else if (!bl && !this.e) {
            this.h();
        }
        this.d = bl;
    }

    void e(boolean bl) {
        if (this.g != bl) {
            this.g = bl;
            this.h = true;
            if (!bl) {
                this.h();
            }
        }
    }

    boolean e() {
        return this.d;
    }

    public void f(boolean bl) {
        this.i = bl;
    }

    boolean f() {
        return this.f;
    }

    void g(boolean bl) {
        this.k = bl;
    }

    boolean g() {
        return this.k;
    }

    void j() {
        s0 s02 = com.adcolony.sdk.a.b().q().a();
        this.f = false;
        this.d = false;
        if (s02 != null) {
            s02.b();
        }
        f1 f12 = c0.b();
        double d2 = SystemClock.uptimeMillis() - this.c;
        Double.isNaN((double)d2);
        c0.a((f1)f12, (String)"session_length", (double)(d2 / 1000.0));
        new h0("SessionInfo.on_stop", 1, f12).c();
        com.adcolony.sdk.a.f();
        AdColony.g();
    }

}

