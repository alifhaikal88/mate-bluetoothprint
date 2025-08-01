/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.openadsdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.aa;
import java.util.concurrent.atomic.AtomicBoolean;

public class l {
    public static volatile boolean a;
    public static AtomicBoolean b;
    public static long c;
    public static float d;
    public static long e;
    private static volatile int f;
    private static volatile HandlerThread g;
    private static volatile Handler h;

    static {
        b = new AtomicBoolean(false);
        c = 0L;
        f = 0;
        d = 1.0f;
        h = null;
        g = new HandlerThread("csj_init_handle", 10);
        g.start();
        e = System.currentTimeMillis();
    }

    public static long a() {
        return e;
    }

    public static void a(int n2) {
        f = n2;
    }

    public static void a(long l2) {
        e = l2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Handler b() {
        if (g != null && g.isAlive()) {
            if (h != null) return h;
            Class<l> class_ = l.class;
            synchronized (l.class) {
                if (h != null) return h;
                h = new Handler(g.getLooper());
                // ** MonitorExit[var2] (shouldn't be in output)
                return h;
            }
        }
        Class<l> class_ = l.class;
        synchronized (l.class) {
            if (g != null) {
                if (g.isAlive()) return h;
            }
            g = new HandlerThread("csj_init_handle", -1);
            g.start();
            h = new Handler(g.getLooper());
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return h;
        }
    }

    public static Handler c() {
        return new Handler(Looper.getMainLooper());
    }

    public static int d() {
        return f;
    }

    public static boolean e() {
        return l.d() == 1;
    }

    public static void f() {
        long l2 = SystemClock.elapsedRealtime();
        if (l2 - c <= 10000L) {
            return;
        }
        c = l2;
        aa.a((h)new h("onSharedPreferenceChanged"){

            public void run() {
                String string = com.bytedance.sdk.openadsdk.core.settings.o.c(o.a());
                if (!TextUtils.equals((CharSequence)string, (CharSequence)com.bytedance.sdk.openadsdk.core.settings.o.a)) {
                    com.bytedance.sdk.openadsdk.core.settings.o.ai().a(6, true);
                    com.bytedance.sdk.openadsdk.core.settings.o.a = string;
                }
            }
        });
    }

}

