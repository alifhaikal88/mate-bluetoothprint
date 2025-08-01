/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.lifecycle.c
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.util.Calendar
 *  java.util.Timer
 *  java.util.TimerTask
 */
package com.ironsource.lifecycle;

import com.ironsource.lifecycle.c;
import com.ironsource.lifecycle.d;
import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

public final class f
implements c {
    Runnable a;
    private String b = "INTERNAL";
    private Timer c;
    private boolean d;
    private Long e;
    private long f;

    public f(long l2, Runnable runnable, boolean bl) {
        this.f = l2;
        this.a = runnable;
        this.d = false;
        this.e = null;
        this.d = true;
        d.a().a(this);
        this.e = System.currentTimeMillis() + this.f;
        if (!d.a().b()) {
            this.d();
        }
    }

    private void d() {
        if (this.c == null) {
            Timer timer;
            this.c = timer = new Timer();
            timer.schedule(new TimerTask(this){
                private /* synthetic */ f a;
                {
                    this.a = f2;
                }

                public final void run() {
                    this.a.a.run();
                }
            }, this.f);
            Calendar.getInstance().setTimeInMillis(this.e.longValue());
        }
    }

    private void e() {
        Timer timer = this.c;
        if (timer != null) {
            timer.cancel();
            this.c = null;
        }
    }

    public final void a() {
        if (this.c != null) {
            return;
        }
        Long l2 = this.e;
        if (l2 != null) {
            long l3;
            this.f = l3 = l2 - System.currentTimeMillis();
            if (l3 <= 0L) {
                this.c();
                this.a.run();
                return;
            }
            this.d();
        }
    }

    public final void b() {
        if (this.c != null) {
            this.e();
        }
    }

    public final void c() {
        this.e();
        this.d = false;
        this.e = null;
        d.a().b(this);
    }

}

