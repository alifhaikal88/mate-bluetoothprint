/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.apm.insight.j;

import android.os.Handler;

public abstract class a
implements Runnable {
    private Handler a;
    private final long b;
    private final long c;

    a(Handler handler, long l2, long l3) {
        this.a = handler;
        this.b = l2;
        this.c = l3;
    }

    void a() {
        long l2 = this.b() LCMP 0L;
        Handler handler = this.a;
        if (l2 > 0) {
            handler.postDelayed((Runnable)this, this.b());
            return;
        }
        handler.post((Runnable)this);
    }

    void a(long l2) {
        if (l2 > 0L) {
            this.a.postDelayed((Runnable)this, l2);
            return;
        }
        this.a.post((Runnable)this);
    }

    long b() {
        return this.b;
    }

    long c() {
        return this.c;
    }
}

