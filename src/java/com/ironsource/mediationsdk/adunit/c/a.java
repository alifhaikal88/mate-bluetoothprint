/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.lifecycle.a.a
 *  com.ironsource.lifecycle.d
 *  com.ironsource.mediationsdk.S
 *  com.ironsource.mediationsdk.adunit.c.c.a
 *  com.ironsource.mediationsdk.adunit.c.c.a$a
 *  com.ironsource.mediationsdk.logger.IronLog
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.Timer
 *  java.util.TimerTask
 */
package com.ironsource.mediationsdk.adunit.c;

import com.ironsource.lifecycle.d;
import com.ironsource.mediationsdk.S;
import com.ironsource.mediationsdk.adunit.c.c.a;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.n;
import java.util.Timer;
import java.util.TimerTask;

public final class a {
    final com.ironsource.mediationsdk.adunit.c.c.a a;
    final S b;
    final com.ironsource.lifecycle.a.a c;
    private Timer d;

    public a(com.ironsource.mediationsdk.adunit.c.c.a a2, S s2) {
        this.a = a2;
        this.b = s2;
        this.c = new com.ironsource.lifecycle.a.a(new Runnable(this){
            private /* synthetic */ a a;
            {
                this.a = a2;
            }

            public final void run() {
                this.a.b.d();
            }
        }, d.a(), new n());
    }

    private void c() {
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
            this.d = null;
        }
    }

    public final void a() {
        if (this.a.b()) {
            IronLog.INTERNAL.verbose();
            this.a(0L);
        }
    }

    void a(long l2) {
        Timer timer;
        this.c();
        this.d = timer = new Timer();
        timer.schedule(new TimerTask(this){
            private /* synthetic */ a a;
            {
                this.a = a2;
            }

            public final void run() {
                this.a.b.d();
            }
        }, l2);
    }

    public final void b() {
        if (this.a.a == a.a.b && this.a.d > 0L) {
            IronLog.INTERNAL.verbose();
            long l2 = this.a.d;
            this.c.a(l2);
        }
    }

}

