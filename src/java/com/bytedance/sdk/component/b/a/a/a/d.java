/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.b.a.b
 *  com.bytedance.sdk.component.b.a.d
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.util.List
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.SynchronousQueue
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.bytedance.sdk.component.b.a.a.a;

import com.bytedance.sdk.component.b.a.b;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class d
extends com.bytedance.sdk.component.b.a.d {
    private ExecutorService a;
    private List<b> b = new CopyOnWriteArrayList();
    private List<b> c = new CopyOnWriteArrayList();
    private AtomicInteger d = new AtomicInteger(64);

    public d() {
        if (this.a == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, (BlockingQueue)new SynchronousQueue(), new ThreadFactory(){

                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable, "systemHttp Dispatcher");
                    thread.setDaemon(false);
                    thread.setPriority(10);
                    return thread;
                }
            });
            this.a = threadPoolExecutor;
        }
    }

    public int a() {
        return this.d.get();
    }

    public void a(int n2) {
        this.d.set(n2);
    }

    public ExecutorService b() {
        return this.a;
    }

    public List<b> c() {
        return this.b;
    }

    public List<b> d() {
        return this.c;
    }

}

