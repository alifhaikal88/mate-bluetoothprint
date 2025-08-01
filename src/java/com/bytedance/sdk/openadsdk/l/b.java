/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.openadsdk.l.g
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.System
 *  java.util.concurrent.Executors
 *  java.util.concurrent.ScheduledExecutorService
 *  java.util.concurrent.ScheduledFuture
 *  java.util.concurrent.TimeUnit
 */
package com.bytedance.sdk.openadsdk.l;

import com.bytedance.sdk.openadsdk.l.g;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class b {
    private ScheduledExecutorService a = null;
    private g b;
    private long c = 0L;
    private a d;

    public b(g g2) {
        this.b = g2;
    }

    public void a() {
        ScheduledExecutorService scheduledExecutorService = this.a;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }

    public void a(int n2) {
        ScheduledExecutorService scheduledExecutorService;
        this.a = scheduledExecutorService = Executors.newScheduledThreadPool((int)1);
        scheduledExecutorService.scheduleAtFixedRate(new Runnable(){

            public void run() {
                if (System.currentTimeMillis() - b.this.c > 2000L) {
                    b.this.a.shutdown();
                    if (b.this.b != null) {
                        b.this.b.t();
                    }
                    if (b.this.d != null) {
                        b.this.d.a();
                    }
                }
            }
        }, 0L, (long)n2, TimeUnit.MILLISECONDS);
    }

    public void a(long l2) {
        this.c = l2;
    }

    public static interface a {
        public void a();
    }

}

