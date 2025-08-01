/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.ArrayDeque
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.LinkedBlockingQueue
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 */
package com.iab.omid.library.mmadbridge.walking.async;

import com.iab.omid.library.mmadbridge.walking.async.b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class c
implements b.a {
    private final BlockingQueue<Runnable> a;
    private final ThreadPoolExecutor b;
    private final ArrayDeque<b> c = new ArrayDeque();
    private b d = null;

    public c() {
        ThreadPoolExecutor threadPoolExecutor;
        LinkedBlockingQueue linkedBlockingQueue;
        this.a = linkedBlockingQueue = new LinkedBlockingQueue();
        this.b = threadPoolExecutor = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, (BlockingQueue)linkedBlockingQueue);
    }

    private void a() {
        b b2;
        this.d = b2 = (b)((Object)this.c.poll());
        if (b2 != null) {
            b2.a(this.b);
        }
    }

    @Override
    public void a(b b2) {
        this.d = null;
        this.a();
    }

    public void b(b b2) {
        b2.a(this);
        this.c.add((Object)b2);
        if (this.d == null) {
            this.a();
        }
    }
}

