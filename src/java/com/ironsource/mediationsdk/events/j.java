/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  com.ironsource.mediationsdk.logger.c
 *  java.lang.Class
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Thread$UncaughtExceptionHandler
 */
package com.ironsource.mediationsdk.events;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.ironsource.mediationsdk.logger.c;

public final class j
extends Thread {
    private static j b;
    private a a;

    private j() {
        a a2;
        this.a = a2 = new a(this, this.getClass().getSimpleName());
        a2.start();
        a a3 = this.a;
        a3.a = new Handler(a3.getLooper());
    }

    public static j a() {
        Class<j> class_ = j.class;
        synchronized (j.class) {
            if (b == null) {
                b = new j();
            }
            j j2 = b;
            // ** MonitorExit[var2] (shouldn't be in output)
            return j2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(Runnable runnable) {
        j j2 = this;
        synchronized (j2) {
            a a2 = this.a;
            if (a2 == null) {
                return;
            }
            Handler handler = a2.a;
            if (handler != null) {
                handler.post(runnable);
            }
            return;
        }
    }

    final class a
    extends HandlerThread {
        Handler a;
        private /* synthetic */ j b;

        a(j j2, String string) {
            this.b = j2;
            super(string);
            this.setUncaughtExceptionHandler((Thread.UncaughtExceptionHandler)new c());
        }
    }

}

