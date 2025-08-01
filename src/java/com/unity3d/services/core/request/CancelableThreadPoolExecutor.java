/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.LinkedList
 *  java.util.List
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.LinkedBlockingQueue
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 */
package com.unity3d.services.core.request;

import com.unity3d.services.core.request.WebRequestRunnable;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class CancelableThreadPoolExecutor
extends ThreadPoolExecutor {
    private final List<Runnable> _activeRunnable = new LinkedList();

    public CancelableThreadPoolExecutor(int n2, int n3, long l2, TimeUnit timeUnit, LinkedBlockingQueue<Runnable> linkedBlockingQueue) {
        super(n2, n3, l2, timeUnit, linkedBlockingQueue);
    }

    protected void afterExecute(Runnable runnable, Throwable throwable) {
        CancelableThreadPoolExecutor cancelableThreadPoolExecutor = this;
        synchronized (cancelableThreadPoolExecutor) {
            super.afterExecute(runnable, throwable);
            this._activeRunnable.remove((Object)runnable);
            return;
        }
    }

    protected void beforeExecute(Thread thread, Runnable runnable) {
        CancelableThreadPoolExecutor cancelableThreadPoolExecutor = this;
        synchronized (cancelableThreadPoolExecutor) {
            super.beforeExecute(thread, runnable);
            this._activeRunnable.add((Object)runnable);
            return;
        }
    }

    public void cancel() {
        CancelableThreadPoolExecutor cancelableThreadPoolExecutor = this;
        synchronized (cancelableThreadPoolExecutor) {
            try {
                for (Runnable runnable : this._activeRunnable) {
                    if (!(runnable instanceof WebRequestRunnable)) continue;
                    ((WebRequestRunnable)runnable).setCancelStatus(true);
                }
                return;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
        }
    }
}

