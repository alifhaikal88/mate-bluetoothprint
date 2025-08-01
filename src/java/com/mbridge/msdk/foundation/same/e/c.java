/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.MBridgeConstans
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.ac
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.LinkedBlockingDeque
 *  java.util.concurrent.RejectedExecutionHandler
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.ThreadPoolExecutor$DiscardPolicy
 *  java.util.concurrent.TimeUnit
 */
package com.mbridge.msdk.foundation.same.e;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class c {
    private static volatile ThreadPoolExecutor a;

    private static int a(int n2, String string2) {
        try {
            int n3 = ac.a().a(string2, n2);
            if (n3 <= 0) {
                return n2;
            }
            return n3;
        }
        catch (Exception exception) {
            if (MBridgeConstans.DEBUG) {
                aa.d((String)"CommonTaskLoaderThreadPool", (String)exception.getMessage());
            }
            return n2;
        }
    }

    public static ThreadPoolExecutor a() {
        block5 : {
            if (a == null) {
                int n2 = c.a(10, "c_t_l_t_p_c");
                int n3 = c.a(50, "c_t_l_t_p_m");
                int n4 = c.a(5, "c_t_l_t_p_t");
                int n5 = n3 < n2 ? n2 : n3;
                try {
                    ThreadPoolExecutor threadPoolExecutor;
                    if (MBridgeConstans.DEBUG) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("create ThreadPoolExecutor for core ");
                        stringBuilder.append(n2);
                        stringBuilder.append(" max ");
                        stringBuilder.append(n5);
                        stringBuilder.append(" timeout ");
                        stringBuilder.append(n4);
                        aa.a((String)"CommonTaskLoaderThreadPool", (String)stringBuilder.toString());
                    }
                    a = threadPoolExecutor = new ThreadPoolExecutor(n2, n5, (long)n4, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingDeque(), new ThreadFactory(){

                        public final Thread newThread(Runnable runnable) {
                            Thread thread = new Thread(runnable);
                            thread.setName("mb-task-loader-thread");
                            return thread;
                        }
                    }, (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy());
                }
                catch (Exception exception) {
                    if (!MBridgeConstans.DEBUG) break block5;
                    aa.b((String)"CommonTaskLoaderThreadPool", (String)"create ThreadPoolExecutor failed ", (Throwable)exception);
                }
            }
        }
        if (a == null) {
            ThreadPoolExecutor threadPoolExecutor;
            int n6 = 1 + 2 * Runtime.getRuntime().availableProcessors();
            a = threadPoolExecutor = new ThreadPoolExecutor(n6, n6, 5L, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingDeque(), new /* invalid duplicate definition of identical inner class */, (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy());
        }
        a.allowCoreThreadTimeOut(true);
        return a;
    }

}

