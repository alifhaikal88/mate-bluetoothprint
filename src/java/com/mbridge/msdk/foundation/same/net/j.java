/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Looper
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashSet
 *  java.util.Set
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.LinkedBlockingDeque
 *  java.util.concurrent.RejectedExecutionHandler
 *  java.util.concurrent.SynchronousQueue
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.ThreadPoolExecutor$DiscardPolicy
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicInteger
 *  javax.net.ssl.SSLSocketFactory
 */
package com.mbridge.msdk.foundation.same.net;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.d;
import com.mbridge.msdk.foundation.same.net.h;
import com.mbridge.msdk.foundation.same.net.i;
import com.mbridge.msdk.foundation.same.net.stack.a;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLSocketFactory;

public class j {
    private static final String a = "j";
    private final Context b;
    private final c c;
    private final Set<i> d = new HashSet();
    private ExecutorService e;
    private final AtomicInteger f = new AtomicInteger();
    private a g;

    public j(Context context) {
        this.a();
        this.b = context.getApplicationContext();
        this.c = new d(new Handler(Looper.getMainLooper()));
    }

    public j(Context context, a a2) {
        this.g = a2;
        this.a();
        this.b = context.getApplicationContext();
        this.c = new d(new Handler(Looper.getMainLooper()));
    }

    private void a() {
        ac ac2 = ac.a();
        if (ac2.a("c_v_r_q_t", true)) {
            try {
                int n2 = ac2.a("v_r_q_c_s", 10);
                int n3 = ac2.a("v_r_q_m_s", 25);
                int n4 = ac2.a("v_r_q_c_t", 15);
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(n2, n3, (long)n4, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingDeque(), (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy());
                this.e = threadPoolExecutor;
                return;
            }
            catch (Exception exception) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, (BlockingQueue)new SynchronousQueue(), (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy());
                this.e = threadPoolExecutor;
                return;
            }
        }
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, (BlockingQueue)new SynchronousQueue(), (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy());
        this.e = threadPoolExecutor;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(final i i2) {
        i2.a(this);
        j j2 = this;
        synchronized (j2) {
            this.d.add((Object)i2);
        }
        i2.a(this.f.incrementAndGet());
        String string = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("add-to-queue request=");
        stringBuilder.append(i2.b());
        aa.b(string, stringBuilder.toString());
        this.e.execute(new Runnable(){

            public final void run() {
                if (j.this.g == null) {
                    new h(j.this.b, null, j.this.c).a(i2);
                    return;
                }
                new h(j.this.b, null, j.this.c, j.this.g).a(i2);
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final void b(i i2) {
        j j2 = this;
        synchronized (j2) {
            this.d.remove((Object)i2);
            return;
        }
    }

}

