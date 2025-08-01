/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Looper
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.OutOfMemoryError
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Collections
 *  java.util.List
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.LinkedBlockingQueue
 *  java.util.concurrent.RejectedExecutionHandler
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 */
package com.bytedance.sdk.component.g;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.g.b;
import com.bytedance.sdk.component.g.e;
import com.bytedance.sdk.component.g.f;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.g.i;
import com.bytedance.sdk.component.utils.l;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

class a
extends ThreadPoolExecutor {
    private String a;

    public a(String string2, int n2, int n3, long l2, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(n2, n3, l2, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.a = string2;
    }

    private void a(Runnable runnable) {
        try {
            super.execute(runnable);
            return;
        }
        catch (Throwable throwable) {
            this.a(runnable, throwable);
            return;
        }
        catch (OutOfMemoryError outOfMemoryError) {
            this.a(runnable, outOfMemoryError);
            return;
        }
    }

    private void a(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        this.a(runnable, (Throwable)outOfMemoryError);
    }

    private void a(Runnable runnable, Throwable throwable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            runnable.run();
            return;
        }
        catch (Throwable throwable2) {
            l.c("", "try exc failed", throwable2);
            return;
        }
    }

    private void a(BlockingQueue<Runnable> blockingQueue, int n2) {
        if (this.getCorePoolSize() != n2 && blockingQueue != null && blockingQueue.size() <= 0) {
            try {
                this.setCorePoolSize(n2);
                Object[] arrobject = new Object[]{"reduceCoreThreadSize: reduce poolType =  ", this.a, " coreSize=", this.getCorePoolSize(), "  maxSize=", this.getMaximumPoolSize()};
                l.b("ADThreadPoolExecutor", arrobject);
                return;
            }
            catch (Exception exception) {
                l.c("ADThreadPoolExecutor", exception.getMessage());
            }
        }
    }

    private void a(BlockingQueue<Runnable> blockingQueue, int n2, int n3) {
        if (this.getCorePoolSize() != n2 && blockingQueue != null && blockingQueue.size() >= n3) {
            try {
                this.setCorePoolSize(n2);
                Object[] arrobject = new Object[]{"increaseCoreThreadSize: increase poolType =  ", this.a, " coreSize=", this.getCorePoolSize(), "  maxSize=", this.getMaximumPoolSize()};
                l.b("ADThreadPoolExecutor", arrobject);
                return;
            }
            catch (Exception exception) {
                l.c("ADThreadPoolExecutor", exception.getMessage());
            }
        }
    }

    public String a() {
        return this.a;
    }

    protected void afterExecute(Runnable runnable, Throwable throwable) {
        BlockingQueue blockingQueue;
        super.afterExecute(runnable, throwable);
        if (f.g() && !TextUtils.isEmpty((CharSequence)this.a) && (blockingQueue = this.getQueue()) != null) {
            String string2 = this.a;
            string2.hashCode();
            int n2 = -1;
            switch (string2.hashCode()) {
                default: {
                    break;
                }
                case 2993840: {
                    if (!string2.equals((Object)"aidl")) break;
                    n2 = 2;
                    break;
                }
                case 107332: {
                    if (!string2.equals((Object)"log")) break;
                    n2 = 1;
                    break;
                }
                case 3366: {
                    if (!string2.equals((Object)"io")) break;
                    n2 = 0;
                }
            }
            switch (n2) {
                default: {
                    return;
                }
                case 2: {
                    this.a((BlockingQueue<Runnable>)blockingQueue, 2);
                    return;
                }
                case 1: {
                    this.a((BlockingQueue<Runnable>)blockingQueue, 4);
                    return;
                }
                case 0: 
            }
            this.a((BlockingQueue<Runnable>)blockingQueue, 2);
        }
    }

    public void execute(final Runnable runnable) {
        BlockingQueue blockingQueue;
        if (runnable instanceof h) {
            this.a(new b((h)runnable, this));
        } else {
            this.a(new b(new h("unknown"){

                public void run() {
                    runnable.run();
                }
            }, this));
        }
        if (f.g() && !TextUtils.isEmpty((CharSequence)this.a) && (blockingQueue = this.getQueue()) != null) {
            String string2 = this.a;
            string2.hashCode();
            int n2 = -1;
            switch (string2.hashCode()) {
                default: {
                    break;
                }
                case 2993840: {
                    if (!string2.equals((Object)"aidl")) break;
                    n2 = 2;
                    break;
                }
                case 107332: {
                    if (!string2.equals((Object)"log")) break;
                    n2 = 1;
                    break;
                }
                case 3366: {
                    if (!string2.equals((Object)"io")) break;
                    n2 = 0;
                }
            }
            switch (n2) {
                default: {
                    return;
                }
                case 2: {
                    this.a((BlockingQueue<Runnable>)blockingQueue, 5, 5);
                    return;
                }
                case 1: {
                    this.a((BlockingQueue<Runnable>)blockingQueue, 8, 8);
                    return;
                }
                case 0: 
            }
            this.a((BlockingQueue<Runnable>)blockingQueue, 2 + f.a, 2 * this.getCorePoolSize());
        }
    }

    public void shutdown() {
        if (!"io".equals((Object)this.a)) {
            if ("aidl".equals((Object)this.a)) {
                return;
            }
            super.shutdown();
        }
    }

    public List<Runnable> shutdownNow() {
        if (!"io".equals((Object)this.a) && !"aidl".equals((Object)this.a)) {
            return super.shutdownNow();
        }
        return Collections.emptyList();
    }

    public static class a {
        private String a = "io";
        private int b = 1;
        private long c = 30L;
        private TimeUnit d = TimeUnit.SECONDS;
        private int e = Integer.MAX_VALUE;
        private BlockingQueue<Runnable> f = null;
        private ThreadFactory g = null;
        private RejectedExecutionHandler h;
        private int i = 5;

        public a a(int n2) {
            this.b = n2;
            return this;
        }

        public a a(long l2) {
            this.c = l2;
            return this;
        }

        public a a(String string2) {
            this.a = string2;
            return this;
        }

        public a a(BlockingQueue<Runnable> blockingQueue) {
            this.f = blockingQueue;
            return this;
        }

        public a a(RejectedExecutionHandler rejectedExecutionHandler) {
            this.h = rejectedExecutionHandler;
            return this;
        }

        public a a(ThreadFactory threadFactory) {
            this.g = threadFactory;
            return this;
        }

        public a a(TimeUnit timeUnit) {
            this.d = timeUnit;
            return this;
        }

        public a a() {
            if (this.g == null) {
                this.g = e.a().createThreadFactory(this.i, this.a);
            }
            if (this.h == null) {
                this.h = f.h();
            }
            if (this.f == null) {
                this.f = new LinkedBlockingQueue();
            }
            a a2 = new a(this.a, this.b, this.e, this.c, this.d, this.f, this.g, this.h);
            return a2;
        }

        public a b(int n2) {
            this.i = n2;
            return this;
        }
    }

}

