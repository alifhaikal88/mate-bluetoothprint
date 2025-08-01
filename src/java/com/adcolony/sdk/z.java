/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.f0
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.k
 *  com.adcolony.sdk.z0
 *  com.adcolony.sdk.z0$c
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.text.SimpleDateFormat
 *  java.util.Date
 */
package com.adcolony.sdk;

import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.k;
import com.adcolony.sdk.z0;
import java.text.SimpleDateFormat;
import java.util.Date;

class z {
    private boolean a = true;
    private final Runnable b = new Runnable(){

        public void run() {
            new h0("AdColony.heartbeat", 1).c();
            z.this.c();
        }
    };
    private Runnable c;
    private c d;

    z() {
    }

    private void a() {
        this.a = true;
        z0.c((Runnable)this.b);
        z0.c((Runnable)this.c);
        this.c = null;
    }

    private void c() {
        Runnable runnable;
        if (!com.adcolony.sdk.a.d()) {
            return;
        }
        final z0.c c2 = new z0.c(com.adcolony.sdk.a.b().i());
        this.c = runnable = new Runnable(){

            public void run() {
                z.this.c = null;
                if (!com.adcolony.sdk.a.d()) {
                    return;
                }
                k k2 = com.adcolony.sdk.a.b();
                if (c2.a() && k2.I()) {
                    k2.a();
                    e0.a a2 = new e0.a().a("Controller heartbeat timeout occurred. ");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Timeout set to: ");
                    stringBuilder.append(c2.b());
                    stringBuilder.append(" ms. ");
                    e0.a a3 = a2.a(stringBuilder.toString());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Interval set to: ");
                    stringBuilder2.append(k2.h());
                    stringBuilder2.append(" ms. ");
                    a3.a(stringBuilder2.toString()).a("Heartbeat last reply: ").a((Object)z.this.d).a(e0.i);
                    z.this.a();
                    return;
                }
                if (k2.F()) {
                    z.this.a();
                    return;
                }
                z0.a((Runnable)z.this.b, (long)k2.h());
            }
        };
        z0.a((Runnable)runnable, (long)c2.d());
    }

    void a(h0 h02) {
        if (com.adcolony.sdk.a.d()) {
            if (this.a) {
                return;
            }
            this.d = new c(h02.a());
            Runnable runnable = this.c;
            if (runnable != null) {
                z0.c((Runnable)runnable);
                z0.b((Runnable)this.c);
                return;
            }
            z0.c((Runnable)this.b);
            z0.a((Runnable)this.b, (long)com.adcolony.sdk.a.b().h());
        }
    }

    void b() {
        this.a();
        this.a = false;
        z0.a((Runnable)this.b, (long)com.adcolony.sdk.a.b().h());
    }

    private static class c {
        private final f1 a;

        private c(f1 f12) {
            f1 f13 = f12 != null ? f12.m("payload") : c0.b();
            this.a = f13;
            c0.a((f1)f13, (String)"heartbeatLastTimestamp", (String)f0.e.format(new Date()));
        }

        public String toString() {
            return this.a.toString();
        }
    }

}

