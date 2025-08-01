/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.MBridgeConstans
 *  com.mbridge.msdk.foundation.tools.FastKV
 *  com.mbridge.msdk.foundation.tools.FastKV$b
 *  com.mbridge.msdk.foundation.tools.aa
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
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
package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class n {
    static FastKV.b a = new FastKV.b(){

        public final void a(String string, Exception exception) {
            if (MBridgeConstans.DEBUG) {
                aa.a((String)"FastKVConfig", (String)string, (Throwable)exception);
            }
        }

        public final void a(String string, String string2) {
            if (MBridgeConstans.DEBUG) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append(" ");
                stringBuilder.append(string2);
                aa.b((String)"FastKVConfig", (String)stringBuilder.toString());
            }
        }

        public final void b(String string, Exception exception) {
            if (MBridgeConstans.DEBUG) {
                aa.b((String)"FastKVConfig", (String)string, (Throwable)exception);
            }
        }
    };
    static volatile Executor b;

    private n() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static Executor a() {
        if (b != null) return b;
        Class<n> class_ = n.class;
        synchronized (n.class) {
            if (b != null) return b;
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 10, 1L, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingQueue(), new ThreadFactory(){

                public final Thread newThread(Runnable runnable) {
                    return new Thread(runnable, "mb-sp-handler");
                }
            }, (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            b = threadPoolExecutor;
            // ** MonitorExit[var2] (shouldn't be in output)
            return b;
        }
    }

}

