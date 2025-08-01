/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.tools.ac
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.Thread
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.LinkedBlockingDeque
 *  java.util.concurrent.RejectedExecutionHandler
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.ThreadPoolExecutor$DiscardPolicy
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.mbridge.msdk.foundation.same.c;

import com.mbridge.msdk.foundation.tools.ac;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class g {
    private static AtomicBoolean a;
    private static AtomicBoolean b;
    private static ThreadPoolExecutor c;

    public static boolean a() {
        AtomicBoolean atomicBoolean;
        if (a == null) {
            a = new AtomicBoolean(ac.a().a("u_i_l_l_n", true));
        }
        return (atomicBoolean = a) != null && atomicBoolean.get();
    }

    public static boolean b() {
        if (b == null) {
            b = new AtomicBoolean(ac.a().a("u_i_l_l_b_d", false));
        }
        AtomicBoolean atomicBoolean = b;
        boolean bl = false;
        if (atomicBoolean != null) {
            boolean bl2 = atomicBoolean.get();
            bl = false;
            if (bl2) {
                bl = true;
            }
        }
        return bl;
    }

    public static ThreadPoolExecutor c() {
        if (c == null) {
            ThreadPoolExecutor threadPoolExecutor;
            int n2 = 1 + 2 * Runtime.getRuntime().availableProcessors();
            c = threadPoolExecutor = new ThreadPoolExecutor(n2, n2, 5L, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingDeque(), new ThreadFactory(){

                public final Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable);
                    thread.setName("mb-image-loader-thread");
                    return thread;
                }
            }, (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy());
        }
        c.allowCoreThreadTimeOut(true);
        return c;
    }

}

