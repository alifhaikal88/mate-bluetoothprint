/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.e.a
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.Executor
 *  java.util.concurrent.LinkedBlockingQueue
 *  java.util.concurrent.RejectedExecutionHandler
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.ThreadPoolExecutor$DiscardPolicy
 *  java.util.concurrent.TimeUnit
 */
package com.mbridge.msdk.e;

import android.util.Log;
import com.mbridge.msdk.e.y;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

final class j {
    private final Executor a;
    private final Executor b;

    public j() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, (BlockingQueue)new LinkedBlockingQueue(), new ThreadFactory(){

            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "MBridgeTrackThread");
            }
        }, (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy());
        this.a = threadPoolExecutor;
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, (BlockingQueue)new LinkedBlockingQueue(), new ThreadFactory(){

            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "MBridgeTrackDatabaseThread");
            }
        }, (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy());
        this.b = threadPoolExecutor2;
    }

    public final void a(Runnable runnable) {
        this.a.execute((Runnable)new a(runnable));
    }

    public final void b(Runnable runnable) {
        this.b.execute((Runnable)new a(runnable));
    }

    private static final class a
    implements Runnable {
        private final Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        public final void run() {
            if (y.a((Object)this.a)) {
                return;
            }
            try {
                this.a.run();
                return;
            }
            catch (Exception exception) {
                if (com.mbridge.msdk.e.a.a) {
                    Log.e((String)"TrackManager", (String)"execute error", (Throwable)exception);
                }
                return;
            }
        }
    }

}

