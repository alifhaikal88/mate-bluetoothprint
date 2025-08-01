/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.e.a
 *  com.mbridge.msdk.e.a.a
 *  com.mbridge.msdk.e.a.a.a
 *  com.mbridge.msdk.e.a.a.b
 *  com.mbridge.msdk.e.a.a.i
 *  com.mbridge.msdk.e.a.f
 *  com.mbridge.msdk.e.a.h
 *  com.mbridge.msdk.e.a.m
 *  com.mbridge.msdk.e.a.m$b
 *  com.mbridge.msdk.e.a.n
 *  com.mbridge.msdk.e.a.o
 *  com.mbridge.msdk.e.a.o$a
 *  com.mbridge.msdk.e.a.o$b
 *  com.mbridge.msdk.e.a.q
 *  com.mbridge.msdk.e.a.u
 *  com.mbridge.msdk.e.o
 *  com.mbridge.msdk.e.q
 *  com.mbridge.msdk.e.s
 *  com.mbridge.msdk.e.u
 *  com.mbridge.msdk.e.v
 *  com.mbridge.msdk.e.y
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.Map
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
import com.mbridge.msdk.e.a.a.i;
import com.mbridge.msdk.e.a.f;
import com.mbridge.msdk.e.a.h;
import com.mbridge.msdk.e.a.m;
import com.mbridge.msdk.e.a.o;
import com.mbridge.msdk.e.o;
import com.mbridge.msdk.e.q;
import com.mbridge.msdk.e.s;
import com.mbridge.msdk.e.u;
import com.mbridge.msdk.e.v;
import com.mbridge.msdk.e.y;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

final class n {
    private q a;
    private final int b;
    private final o c;
    private final v d;
    private final int e;
    private com.mbridge.msdk.e.a.n f;
    private final Executor g;

    public n(int n2, o o2, v v2, int n3) {
        this.b = n2;
        this.c = o2;
        this.d = v2;
        this.e = n3;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, n2, 0L, TimeUnit.MILLISECONDS, (BlockingQueue)new LinkedBlockingQueue(), new ThreadFactory(){

            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "MBridgeReportResponseThread");
            }
        }, (RejectedExecutionHandler)new ThreadPoolExecutor.DiscardPolicy());
        this.g = threadPoolExecutor;
    }

    public final void a(q q2) {
        this.a = q2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(s s2, Map<String, String> map, boolean bl) {
        if (y.a(map)) {
            block10 : {
                q q2 = this.a;
                if (q2 != null) {
                    try {
                        q2.a(s2, 0, "params is null");
                        return;
                    }
                    catch (Exception exception) {
                        if (!com.mbridge.msdk.e.a.a) break block10;
                        Log.e((String)"TrackManager", (String)"send error", (Throwable)exception);
                    }
                }
            }
            return;
        }
        try {
            if (!y.b((Object)this.f)) {
                com.mbridge.msdk.e.a.n n2;
                com.mbridge.msdk.e.a.a.b b2 = new com.mbridge.msdk.e.a.a.b(this.c.c());
                f f2 = new f(this.g);
                int n3 = this.b;
                if (n3 <= 0) {
                    n3 = 4;
                }
                this.f = n2 = new com.mbridge.msdk.e.a.n((h)b2, (com.mbridge.msdk.e.a.q)f2, n3, (com.mbridge.msdk.e.a.a)new i());
                n2.a();
            }
            u u2 = this.e == 1 ? new u(this.c.b(), 1, this.c.a()) : new u(this.c.b(), 1);
            u2.a(map);
            u2.a(false);
            u2.b(true);
            u2.c(true);
            u2.a(this.d);
            m.b b3 = bl ? m.b.c : m.b.b;
            u2.a(b3);
            u2.a((o.b)new b(this.a, s2));
            u2.a((o.a)new a(this.a, s2));
            this.f.a((m)u2);
            return;
        }
        catch (Exception exception) {
            if (com.mbridge.msdk.e.a.a) {
                Log.e((String)"TrackManager", (String)"send error", (Throwable)exception);
            }
            if (y.b((Object)this.a)) {
                this.a.a(s2, 0, exception.getMessage());
            }
            return;
        }
    }

    private static final class a
    implements o.a {
        private final q a;
        private final s b;

        public a(q q2, s s2) {
            this.a = q2;
            this.b = s2;
        }

        public final void a(com.mbridge.msdk.e.a.u u2) {
            block3 : {
                if (y.b((Object)this.a)) {
                    try {
                        this.a.a(this.b, 0, u2.getMessage());
                        return;
                    }
                    catch (Exception exception) {
                        if (!com.mbridge.msdk.e.a.a) break block3;
                        Log.e((String)"TrackManager", (String)"onErrorResponse error", (Throwable)exception);
                    }
                }
            }
        }
    }

    private static final class b
    implements o.b {
        private final q a;
        private final s b;

        public b(q q2, s s2) {
            this.a = q2;
            this.b = s2;
        }

        public final void a(Object object) {
            block3 : {
                if (y.b((Object)this.a)) {
                    try {
                        this.a.a(this.b);
                        return;
                    }
                    catch (Exception exception) {
                        if (!com.mbridge.msdk.e.a.a) break block3;
                        Log.e((String)"TrackManager", (String)"onResponse error", (Throwable)exception);
                    }
                }
            }
        }
    }

}

