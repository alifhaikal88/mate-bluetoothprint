/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.MessageQueue
 *  com.bytedance.sdk.component.g.a.b
 *  com.bytedance.sdk.component.g.a.c
 *  com.bytedance.sdk.component.g.a.d
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 */
package com.bytedance.sdk.component.g.a;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.sdk.component.g.a.b;
import com.bytedance.sdk.component.g.a.c;
import com.bytedance.sdk.component.g.a.d;
import com.bytedance.sdk.component.utils.x;

public class a {
    private final d<b> a = d.a((int)2);
    private Handler b;

    private a() {
    }

    public static a a() {
        return a.a;
    }

    private void a(final Handler handler, final Handler handler2) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (handler.getLooper().getQueue().isIdle()) {
                handler.removeCallbacksAndMessages(null);
                handler.getLooper().quit();
                return;
            }
            handler2.postDelayed(new Runnable(){

                public void run() {
                    a.this.a(handler, handler2);
                }
            }, 1000L);
        }
    }

    private b b(x.a a2, String string) {
        HandlerThread handlerThread = new HandlerThread(string);
        handlerThread.start();
        return new b(handlerThread, a2);
    }

    public x a(x.a a2, final String string) {
        b b2 = (b)this.a.a();
        if (b2 != null) {
            b2.a(a2);
            b2.post(new Runnable(){

                public void run() {
                    Thread.currentThread().setName(string);
                }
            });
            return b2;
        }
        return this.b(a2, string);
    }

    public x a(String string) {
        return this.a(null, string);
    }

    public boolean a(x x2) {
        if (x2 instanceof b) {
            b b2 = (b)x2;
            if (!this.a.a((c)b2)) {
                b2.b();
            }
            return true;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Handler b() {
        if (this.b != null) return this.b;
        Class<a> class_ = a.class;
        synchronized (a.class) {
            if (this.b != null) return this.b;
            this.b = this.a("csj_io_handler");
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return this.b;
        }
    }

    private static class a {
        private static final a a = new a();
    }

}

