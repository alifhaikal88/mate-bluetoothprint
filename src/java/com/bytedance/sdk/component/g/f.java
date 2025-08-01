/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Runtime
 *  java.lang.String
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.LinkedBlockingQueue
 *  java.util.concurrent.PriorityBlockingQueue
 *  java.util.concurrent.RejectedExecutionHandler
 *  java.util.concurrent.ScheduledExecutorService
 *  java.util.concurrent.SynchronousQueue
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 */
package com.bytedance.sdk.component.g;

import com.bytedance.sdk.component.g.a;
import com.bytedance.sdk.component.g.c;
import com.bytedance.sdk.component.g.e;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.g.i;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class f
extends e {
    public static final int a = Runtime.getRuntime().availableProcessors();
    public static c b;
    public static int c;
    public static boolean d;
    private static volatile ThreadPoolExecutor e;
    private static volatile ThreadPoolExecutor f;
    private static volatile ThreadPoolExecutor g;
    private static volatile ThreadPoolExecutor h;
    private static volatile ThreadPoolExecutor i;
    private static volatile ThreadPoolExecutor j;
    private static volatile ScheduledExecutorService k;

    static {
        c = 120;
        d = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ExecutorService a(int n2) {
        if (f != null) return f;
        Class<f> class_ = f.class;
        synchronized (f.class) {
            if (f != null) return f;
            f = new a.a().a("io").a(2).b(n2).a(20L).a(TimeUnit.SECONDS).a((BlockingQueue<Runnable>)new LinkedBlockingQueue()).a(f.h()).a(f.a().createThreadFactory(n2, "io")).a();
            f.allowCoreThreadTimeOut(true);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return f;
        }
    }

    public static void a(c c2) {
        b = c2;
    }

    public static void a(h h2) {
        if (e == null) {
            f.b();
        }
        if (h2 != null && e != null) {
            e.execute((Runnable)h2);
        }
    }

    public static void a(h h2, int n2) {
        f.b(h2);
    }

    public static void a(h h2, int n2, int n3) {
        if (f == null) {
            f.a(n3);
        }
        if (h2 != null && f != null) {
            h2.setPriority(n2);
            f.execute((Runnable)h2);
        }
    }

    public static void a(boolean bl) {
        d = bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ExecutorService b() {
        if (e != null) return e;
        Class<f> class_ = f.class;
        synchronized (f.class) {
            if (e != null) return e;
            e = new a.a().a("init").a(0).b(10).a(5L).a(TimeUnit.SECONDS).a((BlockingQueue<Runnable>)new SynchronousQueue()).a(f.h()).a(f.a().createThreadFactory(10, "init")).a();
            // ** MonitorExit[var1] (shouldn't be in output)
            return e;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ExecutorService b(int n2) {
        if (g != null) return g;
        Class<f> class_ = f.class;
        synchronized (f.class) {
            if (g != null) return g;
            g = new a.a().a("ad").a(2).b(n2).a(20L).a(TimeUnit.SECONDS).a((BlockingQueue<Runnable>)new LinkedBlockingQueue()).a(f.h()).a(f.a().createThreadFactory(n2, "ad")).a();
            g.allowCoreThreadTimeOut(true);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return g;
        }
    }

    public static void b(h h2) {
        if (f == null) {
            f.c();
        }
        if (f != null) {
            f.execute((Runnable)h2);
        }
    }

    public static void b(h h2, int n2) {
        if (h2 != null) {
            h2.setPriority(n2);
        }
        f.c(h2);
    }

    public static ExecutorService c() {
        return f.a(10);
    }

    public static void c(int n2) {
        c = n2;
    }

    public static void c(h h2) {
        if (h == null) {
            f.d();
        }
        if (h2 != null && h != null) {
            h.execute((Runnable)h2);
        }
    }

    public static void c(h h2, int n2) {
        if (h2 != null) {
            h2.setPriority(n2);
        }
        f.d(h2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ExecutorService d() {
        if (h != null) return h;
        Class<f> class_ = f.class;
        synchronized (f.class) {
            if (h != null) return h;
            h = new a.a().a("log").b(10).a(4).a(20L).a(TimeUnit.SECONDS).a((BlockingQueue<Runnable>)new PriorityBlockingQueue()).a(f.h()).a(f.a().createThreadFactory(10, "log")).a();
            h.allowCoreThreadTimeOut(true);
            // ** MonitorExit[var1] (shouldn't be in output)
            return h;
        }
    }

    public static void d(h h2) {
        if (j == null) {
            f.e();
        }
        if (h2 != null && j != null) {
            j.execute((Runnable)h2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ExecutorService e() {
        if (j != null) return j;
        Class<f> class_ = f.class;
        synchronized (f.class) {
            if (j != null) return j;
            j = new a.a().a("aidl").b(10).a(2).a(30L).a(TimeUnit.SECONDS).a((BlockingQueue<Runnable>)new PriorityBlockingQueue()).a(f.h()).a(f.a().createThreadFactory(10, "aidl")).a();
            j.allowCoreThreadTimeOut(true);
            // ** MonitorExit[var1] (shouldn't be in output)
            return j;
        }
    }

    public static void e(h h2) {
        if (g == null) {
            f.b(5);
        }
        if (h2 != null && g != null) {
            g.execute((Runnable)h2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ScheduledExecutorService f() {
        if (k != null) return k;
        Class<f> class_ = f.class;
        synchronized (f.class) {
            if (k != null) return k;
            k = Executors.newSingleThreadScheduledExecutor((ThreadFactory)f.a().createThreadFactory(5, "scheduled"));
            // ** MonitorExit[var1] (shouldn't be in output)
            return k;
        }
    }

    public static boolean g() {
        return d;
    }

    public static RejectedExecutionHandler h() {
        return new RejectedExecutionHandler(){

            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        };
    }

    public static c i() {
        return b;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ExecutorService j() {
        if (i != null) return i;
        Class<f> class_ = f.class;
        synchronized (f.class) {
            if (i != null) return i;
            i = new a.a().a("computation").a(3).b(10).a(20L).a(TimeUnit.SECONDS).a((BlockingQueue<Runnable>)new PriorityBlockingQueue()).a(f.h()).a(f.a().createThreadFactory(10, "computation")).a();
            i.allowCoreThreadTimeOut(true);
            // ** MonitorExit[var1] (shouldn't be in output)
            return i;
        }
    }

}

