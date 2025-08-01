/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.Timer
 *  java.util.TimerTask
 */
package com.ironsource.mediationsdk.c;

import java.util.Timer;
import java.util.TimerTask;

public abstract class a<T> {
    protected T a;
    private Timer b;
    private long c;

    public a(long l2) {
        this.c = l2;
    }

    protected abstract void a();

    protected final void a(T t2) {
        Timer timer;
        boolean bl = this.c <= 0L;
        if (bl) {
            return;
        }
        if (t2 == null) {
            return;
        }
        this.a = t2;
        this.b();
        this.b = timer = new Timer();
        timer.schedule(new TimerTask(this){
            private /* synthetic */ a a;
            {
                this.a = a2;
            }

            public final void run() {
                this.a.a();
            }
        }, this.c);
    }

    protected final void b() {
        Timer timer = this.b;
        if (timer != null) {
            timer.cancel();
            this.b = null;
        }
    }

    public final void c() {
        this.a = null;
    }

}

