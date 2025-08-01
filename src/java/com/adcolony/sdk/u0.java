/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.concurrent.Executors
 *  java.util.concurrent.RejectedExecutionException
 *  java.util.concurrent.ScheduledExecutorService
 *  java.util.concurrent.ScheduledFuture
 *  java.util.concurrent.TimeUnit
 */
package com.adcolony.sdk;

import com.adcolony.sdk.e0;
import com.adcolony.sdk.i0;
import com.adcolony.sdk.t0;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

class u0 {
    private final ScheduledExecutorService a;
    private ScheduledFuture<?> b;
    private ScheduledFuture<?> c;
    private final t0 d;

    u0(t0 t02) {
        this.d = t02;
        this.a = Executors.newSingleThreadScheduledExecutor();
    }

    private void a() {
        ScheduledFuture<?> scheduledFuture = this.b;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            this.b.cancel(false);
            this.b = null;
        }
    }

    private void d() {
        if (this.b == null) {
            try {
                this.b = this.a.schedule(new Runnable(){

                    public void run() {
                        u0.this.b = null;
                        u0.this.e();
                    }
                }, this.d.a(), TimeUnit.MILLISECONDS);
                return;
            }
            catch (RejectedExecutionException rejectedExecutionException) {
                new e0.a().a("RejectedExecutionException when scheduling session stop ").a(rejectedExecutionException.toString()).a(e0.i);
            }
        }
    }

    private void e() {
        new e0.a().a("AdColony session ending, releasing Context.").a(e0.d);
        com.adcolony.sdk.a.b().c(true);
        com.adcolony.sdk.a.a(null);
        this.d.f(true);
        this.d.g(true);
        this.d.j();
        if (com.adcolony.sdk.a.b().r().f()) {
            ScheduledFuture<?> scheduledFuture = this.c;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.c.cancel(false);
            }
            try {
                this.c = this.a.schedule(new Runnable(){

                    public void run() {
                        if (u0.this.d.g()) {
                            com.adcolony.sdk.a.b().r().i();
                            u0.this.c = null;
                        }
                    }
                }, 10L, TimeUnit.SECONDS);
                return;
            }
            catch (RejectedExecutionException rejectedExecutionException) {
                new e0.a().a("RejectedExecutionException when scheduling message pumping stop ").a(rejectedExecutionException.toString()).a(e0.i);
            }
        }
    }

    void b() {
        this.d();
    }

    void c() {
        this.a();
    }

}

