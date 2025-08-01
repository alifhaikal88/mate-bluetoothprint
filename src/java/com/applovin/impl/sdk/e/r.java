/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Thread$UncaughtExceptionHandler
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 *  java.util.concurrent.Executor
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.Future
 *  java.util.concurrent.ScheduledFuture
 *  java.util.concurrent.ScheduledThreadPoolExecutor
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.f;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class r {
    private static final ExecutorService a = Executors.newFixedThreadPool((int)4);
    private final o b;
    private final y c;
    private final ScheduledThreadPoolExecutor d;
    private final ScheduledThreadPoolExecutor e;
    private final List<d> f = new ArrayList(5);
    private final Object g = new Object();
    private boolean h;
    private final AtomicBoolean i = new AtomicBoolean();
    private List<String> j = new ArrayList();
    private long k = -1L;

    public r(o o2) {
        this.b = o2;
        this.c = o2.F();
        this.d = this.b("auxiliary_operations", o2.a(com.applovin.impl.sdk.c.b.cv));
        this.e = this.b("shared_thread_pool", o2.a(com.applovin.impl.sdk.c.b.at));
    }

    private void a(final Runnable runnable, long l2, boolean bl) {
        if (l2 > 0L) {
            if (bl) {
                f.a(l2, this.b, new Runnable(){

                    public void run() {
                        r.this.e.execute(runnable);
                    }
                });
                return;
            }
            this.e.schedule(runnable, l2, TimeUnit.MILLISECONDS);
            return;
        }
        this.e.submit(runnable);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(d d2) {
        Object object;
        if (d2.d.g()) {
            return false;
        }
        Object object2 = object = this.g;
        synchronized (object2) {
            if (this.h) {
                return false;
            }
            this.f.add((Object)d2);
            return true;
        }
    }

    private ScheduledThreadPoolExecutor b(String string2, int n2) {
        return new ScheduledThreadPoolExecutor(n2, (ThreadFactory)new c(string2));
    }

    private void g() {
        f.a(this.k, this.b, new Runnable(){

            public void run() {
                for (Thread thread : Thread.getAllStackTraces().keySet()) {
                    if (thread.getPriority() <= 1 || !StringUtils.startsWithAtLeastOnePrefix(thread.getName(), (List<String>)r.this.j)) continue;
                    thread.setPriority(1);
                }
                r.this.g();
            }
        });
    }

    private boolean h() {
        return this.b.a(com.applovin.impl.sdk.c.b.cw);
    }

    public List<Future<Boolean>> a(List<com.applovin.impl.sdk.e.a> list, ExecutorService executorService) {
        try {
            if (y.a()) {
                y y2 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Awaiting ");
                stringBuilder.append(list.size());
                stringBuilder.append(" tasks...");
                y2.b("TaskManager", stringBuilder.toString());
            }
            List list2 = executorService.invokeAll(list);
            return list2;
        }
        catch (Throwable throwable) {
            if (y.a()) {
                this.c.b("TaskManager", "Awaiting tasks were interrupted", throwable);
            }
            return null;
        }
    }

    public ExecutorService a(String string2, int n2) {
        return Executors.newFixedThreadPool((int)n2, (ThreadFactory)new a(string2));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(com.applovin.impl.sdk.e.d d2) {
        void var3_3;
        block6 : {
            block5 : {
                if (d2 == null) {
                    throw new IllegalArgumentException("No task specified");
                }
                try {
                    if (!w.b()) {
                        d2.run();
                        return;
                    }
                    if (!this.h()) break block5;
                    d d3 = new d(this.b, d2, b.a);
                    break block6;
                }
                catch (Throwable throwable) {
                    if (y.a()) {
                        this.c.b(d2.e(), "Task failed execution", throwable);
                    }
                    d2.a(throwable);
                    return;
                }
            }
            com.applovin.impl.sdk.e.d d4 = d2;
        }
        this.e.submit((Runnable)var3_3);
    }

    public void a(com.applovin.impl.sdk.e.d d2, b b2) {
        this.a(d2, b2, 0L);
    }

    public void a(com.applovin.impl.sdk.e.d d2, b b2, long l2) {
        this.a(d2, b2, l2, false);
    }

    public void a(com.applovin.impl.sdk.e.d object, b b2, long l2, boolean bl) {
        if (object != null) {
            if (l2 >= 0L) {
                d d2 = new d(this.b, (com.applovin.impl.sdk.e.d)object, b2);
                if (!this.a(d2)) {
                    if (this.h()) {
                        object = d2;
                    }
                    this.a((Runnable)object, l2, bl);
                    return;
                }
                if (y.a()) {
                    this.c.c(((com.applovin.impl.sdk.e.d)object).e(), "Task execution delayed until after init");
                }
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid delay (millis) specified: ");
            stringBuilder.append(l2);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        throw new IllegalArgumentException("No task specified");
    }

    public void a(Runnable runnable) {
        this.d.submit(runnable);
    }

    public boolean a() {
        return this.h;
    }

    public Executor b() {
        return this.e;
    }

    public ExecutorService c() {
        return a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d() {
        Object object;
        Object object2 = object = this.g;
        synchronized (object2) {
            this.h = false;
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e() {
        Object object;
        Object object2 = object = this.g;
        synchronized (object2) {
            this.h = true;
            Iterator iterator = this.f.iterator();
            do {
                if (!iterator.hasNext()) {
                    this.f.clear();
                    return;
                }
                d d2 = (d)iterator.next();
                this.a(d2.d, d2.e);
            } while (true);
        }
    }

    public void f() {
        long l2;
        this.k = l2 = this.b.a(com.applovin.impl.sdk.c.b.gQ).longValue();
        if (l2 < 0L) {
            return;
        }
        if (!this.i.compareAndSet(false, true)) {
            return;
        }
        this.j = this.b.b(com.applovin.impl.sdk.c.b.gR);
        this.g();
    }

    private class a
    implements ThreadFactory {
        private final String b;
        private final AtomicInteger c = new AtomicInteger(1);

        a(String string2) {
            this.b = string2;
        }

        public Thread newThread(Runnable runnable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AppLovinSdk:");
            stringBuilder.append(this.b);
            stringBuilder.append("-");
            stringBuilder.append(this.c.getAndIncrement());
            Thread thread = new Thread(runnable, stringBuilder.toString());
            thread.setDaemon(true);
            thread.setPriority(r.this.b.a(com.applovin.impl.sdk.c.b.gE).intValue());
            thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler(){

                public void uncaughtException(Thread thread, Throwable throwable) {
                    r.this.b.F();
                    if (y.a()) {
                        r.this.b.F().b("TaskManager", "Caught unhandled exception", throwable);
                    }
                }
            });
            return thread;
        }

    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        public static final /* enum */ b c;
        public static final /* enum */ b d;
        public static final /* enum */ b e;
        public static final /* enum */ b f;
        public static final /* enum */ b g;
        public static final /* enum */ b h;
        public static final /* enum */ b i;
        public static final /* enum */ b j;
        public static final /* enum */ b k;
        public static final /* enum */ b l;
        public static final /* enum */ b m;
        public static final /* enum */ b n;
        public static final /* enum */ b o;
        public static final /* enum */ b p;
        public static final /* enum */ b q;
        public static final /* enum */ b r;
        public static final /* enum */ b s;
        public static final /* enum */ b t;
        private static final /* synthetic */ b[] u;

        static {
            b b2;
            b b3;
            b b4;
            b b5;
            b b6;
            b b7;
            b b8;
            b b9;
            b b10;
            b b11;
            b b12;
            b b13;
            b b14;
            b b15;
            b b16;
            b b17;
            b b18;
            b b19;
            b b20;
            b b21;
            a = b17 = new b();
            b = b10 = new b();
            c = b21 = new b();
            d = b6 = new b();
            e = b11 = new b();
            f = b3 = new b();
            g = b16 = new b();
            h = b9 = new b();
            i = b2 = new b();
            j = b13 = new b();
            k = b12 = new b();
            l = b8 = new b();
            m = b5 = new b();
            n = b19 = new b();
            o = b18 = new b();
            p = b14 = new b();
            q = b7 = new b();
            r = b4 = new b();
            s = b15 = new b();
            t = b20 = new b();
            u = new b[]{b17, b10, b21, b6, b11, b3, b16, b9, b2, b13, b12, b8, b5, b19, b18, b14, b7, b4, b15, b20};
        }

        public static b valueOf(String string2) {
            return (b)Enum.valueOf(b.class, (String)string2);
        }

        public static b[] values() {
            return (b[])u.clone();
        }
    }

    private class c
    implements ThreadFactory {
        private final String b;

        c(String string2) {
            this.b = string2;
        }

        public Thread newThread(Runnable runnable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AppLovinSdk:");
            stringBuilder.append(this.b);
            Thread thread = new Thread(runnable, stringBuilder.toString());
            thread.setDaemon(true);
            thread.setPriority(r.this.b.a(com.applovin.impl.sdk.c.b.gE).intValue());
            thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler(){

                public void uncaughtException(Thread thread, Throwable throwable) {
                    r.this.c;
                    if (y.a()) {
                        r.this.c.b("TaskManager", "Caught unhandled exception", throwable);
                    }
                }
            });
            return thread;
        }

    }

    private static class d
    implements Runnable {
        private final o a;
        private final String b;
        private final y c;
        private final com.applovin.impl.sdk.e.d d;
        private final b e;

        public d(o o2, com.applovin.impl.sdk.e.d d2, b b2) {
            this.a = o2;
            this.c = o2.F();
            this.b = d2.e();
            this.d = d2;
            this.e = b2;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void run() {
            y y2;
            StringBuilder stringBuilder;
            String string2;
            block13 : {
                try {
                    h.a();
                    if (this.a.c() && !this.d.g()) {
                        if (y.a()) {
                            this.c.c(this.b, "Task re-scheduled...");
                        }
                        this.a.G().a(this.d, this.e, 2000L);
                        break block13;
                    }
                    this.d.run();
                }
                catch (Throwable throwable) {
                    try {
                        if (y.a()) {
                            this.c.b(this.b, "Task failed execution", throwable);
                        }
                        this.d.a(throwable);
                    }
                    finally {
                        if (!y.a()) {
                            return;
                        }
                        y2 = this.c;
                        string2 = this.b;
                        stringBuilder = new StringBuilder();
                    }
                }
            }
            if (!y.a()) return;
            {
                y2 = this.c;
                string2 = this.b;
                stringBuilder = new StringBuilder();
                stringBuilder.append((Object)this.e);
                stringBuilder.append(" queue finished task ");
                stringBuilder.append(this.d.e());
                y2.c(string2, stringBuilder.toString());
                return;
            }
        }
    }

}

