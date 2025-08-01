/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.apm.insight.b;

import android.os.SystemClock;
import com.apm.insight.b.b;
import com.apm.insight.b.f;
import com.apm.insight.runtime.p;

public class c {
    private static long b;
    private final b a;
    private boolean c = false;
    private final Runnable d;

    c(b b2) {
        Runnable runnable;
        this.d = runnable = new Runnable(){

            public void run() {
                if (c.this.c) {
                    return;
                }
                c.this.a.d();
                b = SystemClock.uptimeMillis();
                f.a();
                p.b().a(c.this.d, 500L);
                com.apm.insight.runtime.b.a(b);
            }
        };
        this.a = b2;
        p.b().a(runnable, 5000L);
    }

    public static boolean c() {
        return SystemClock.uptimeMillis() - b <= 15000L;
    }

    public void a() {
        if (this.c) {
            return;
        }
        p.b().a(this.d, 5000L);
    }

    public void b() {
        this.c = true;
    }

}

