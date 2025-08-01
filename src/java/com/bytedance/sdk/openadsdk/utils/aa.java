/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Looper
 *  com.bytedance.sdk.component.g.f
 *  com.bytedance.sdk.component.g.h
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.ScheduledExecutorService
 */
package com.bytedance.sdk.openadsdk.utils;

import android.os.Looper;
import com.bytedance.sdk.component.g.f;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.openadsdk.core.l;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

public class aa {
    public static ScheduledExecutorService a() {
        return f.f();
    }

    public static void a(h h2) {
        f.a((h)h2);
    }

    public static void a(h h2, int n2) {
        if (h2 == null) {
            return;
        }
        f.a((h)h2, (int)5, (int)n2);
    }

    public static void a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (aa.e()) {
            runnable.run();
            return;
        }
        l.c().post(runnable);
    }

    public static ExecutorService b() {
        return f.j();
    }

    public static void b(h h2) {
        f.b((h)h2);
    }

    public static void b(h h2, int n2) {
        if (h2 == null) {
            return;
        }
        f.b((h)h2, (int)n2);
    }

    public static ExecutorService c() {
        return f.d();
    }

    public static void c(h h2) {
        if (h2 == null) {
            return;
        }
        f.c((h)h2);
    }

    public static void c(h h2, int n2) {
        if (h2 == null) {
            return;
        }
        f.c((h)h2, (int)n2);
    }

    public static ExecutorService d() {
        return f.b();
    }

    public static void d(h h2) {
        if (h2 == null) {
            return;
        }
        f.e((h)h2);
    }

    public static boolean e() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static boolean f() {
        return "csj_log".equals((Object)Thread.currentThread().getName());
    }

    public static ExecutorService g() {
        return f.c();
    }
}

