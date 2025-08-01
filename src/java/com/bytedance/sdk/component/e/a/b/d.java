/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.Looper
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Thread$State
 *  java.lang.Throwable
 *  java.util.Comparator
 *  java.util.concurrent.Executor
 *  java.util.concurrent.PriorityBlockingQueue
 *  java.util.concurrent.atomic.AtomicLong
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.e.a.b;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.e.a.b;
import com.bytedance.sdk.component.e.a.b.a.a;
import com.bytedance.sdk.component.e.a.b.c.c;
import com.bytedance.sdk.component.e.a.e.e;
import com.bytedance.sdk.component.e.a.f;
import com.bytedance.sdk.component.e.a.i;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

public class d {
    public static final d a = new d();
    public static final a d = new a();
    public static final AtomicLong e = new AtomicLong(0L);
    public static final AtomicLong f = new AtomicLong(0L);
    public static final long g = System.currentTimeMillis();
    public static long h = 0L;
    public volatile boolean b = false;
    public volatile boolean c = false;
    private volatile c i;
    private volatile Handler j;
    private final Comparator<com.bytedance.sdk.component.e.a.d.a> k;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.e.a.d.a> l;

    private d() {
        Comparator<com.bytedance.sdk.component.e.a.d.a> comparator;
        this.k = comparator = new Comparator<com.bytedance.sdk.component.e.a.d.a>(){

            public int a(com.bytedance.sdk.component.e.a.d.a a2, com.bytedance.sdk.component.e.a.d.a a3) {
                return d.this.a(a2, a3);
            }

            public /* synthetic */ int compare(Object object, Object object2) {
                return this.a((com.bytedance.sdk.component.e.a.d.a)object, (com.bytedance.sdk.component.e.a.d.a)object2);
            }
        };
        this.l = new PriorityBlockingQueue(8, (Comparator)comparator);
    }

    private int a(com.bytedance.sdk.component.e.a.d.a a2, com.bytedance.sdk.component.e.a.d.a a3) {
        if (a2 == null) {
            if (a3 == null) {
                return 0;
            }
            return -1;
        }
        if (a3 == null) {
            return 1;
        }
        if (a2.e() == a3.e()) {
            long l2;
            long l3;
            long l4;
            long l5;
            if (a2.a() != null) {
                l3 = a2.a().a();
                l4 = a2.a().b();
            } else {
                l4 = l3 = 0L;
            }
            if (a3.a() != null) {
                l2 = a3.a().a();
                l5 = a3.a().b();
            } else {
                l2 = l5 = 0L;
            }
            if (l3 != 0L && l2 != 0L) {
                long l6 = l3 - l2;
                if (Math.abs((long)l6) > Integer.MAX_VALUE) {
                    return 0;
                }
                if (l6 == 0L) {
                    if (l4 != 0L && l5 != 0L) {
                        return (int)(l4 - l5);
                    }
                    return 0;
                }
                return (int)l6;
            }
            return 0;
        }
        return a2.e() - a3.e();
    }

    private void a(f f2, long l2) {
        c c2 = this.i;
        if (f2 != null) {
            if (c2 == null) {
                return;
            }
            a a2 = d;
            c2.a(f2.a(a2.b(l2)), true);
            a2.P();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(final f f2, com.bytedance.sdk.component.e.a.d.a a2) {
        if (f2 == null) return;
        try {
            long l2;
            if (!f2.h()) return;
            long l3 = 0L;
            if (a2 != null && a2.a() != null) {
                l3 = a2.a().b();
            }
            if ((l2 = l3) == 1L) {
                h = System.currentTimeMillis();
            }
            AtomicLong atomicLong = d.aa();
            com.bytedance.sdk.component.e.a.c.b.a(atomicLong, 1);
            if (atomicLong.get() != 200L) return;
            if (Looper.getMainLooper() != Looper.myLooper()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("==> monitor upload index1:");
                stringBuilder.append(l2);
                com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
                this.a(f2, l2);
                return;
            }
            Executor executor = f2.e();
            if (executor == null) {
                executor = f2.f();
            }
            if (executor == null) return;
            e e2 = new e("report"){

                public void run() {
                    d.this.a(f2, l2);
                }
            };
            executor.execute((Runnable)e2);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public PriorityBlockingQueue<com.bytedance.sdk.component.e.a.d.a> a() {
        return this.l;
    }

    public void a(Handler handler) {
        this.j = handler;
    }

    public void a(com.bytedance.sdk.component.e.a.d.a a2, int n2) {
        this.d();
        f f2 = i.e().m();
        c c2 = this.i;
        if (c2 != null) {
            this.a(f2, a2);
            boolean bl = a2.e() == 4;
            c2.a(a2, bl);
        }
    }

    public void b() {
        this.d();
        this.e();
    }

    public void c() {
        d d2 = this;
        synchronized (d2) {
            if (this.i != null && this.i.isAlive()) {
                if (this.j != null) {
                    this.j.removeCallbacksAndMessages(null);
                }
                this.i.a(false);
                if (Build.VERSION.SDK_INT >= 18) {
                    this.i.quitSafely();
                } else {
                    this.i.quit();
                }
                this.i = null;
            }
            return;
        }
    }

    public boolean d() {
        d d2 = this;
        synchronized (d2) {
            block6 : {
                try {
                    if (this.i != null && this.i.isAlive()) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("LogThread state:");
                        stringBuilder.append((Object)this.i.getState());
                        com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
                        break block6;
                    }
                    if (b.b()) break block6;
                    com.bytedance.sdk.component.e.a.c.c.a("--start LogThread--");
                    this.i = new c(this.l);
                    this.i.start();
                    return true;
                }
                catch (Throwable throwable) {
                    com.bytedance.sdk.component.e.a.c.c.d(throwable.getMessage());
                    return false;
                }
            }
            return false;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void e() {
        com.bytedance.sdk.component.e.a.c.b.a(d.H(), 1);
        com.bytedance.sdk.component.e.a.c.c.c("flushMemoryAndDB()");
        final c c2 = this.i;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            f f2 = i.e().m();
            if (f2 != null) {
                Executor executor = f2.e();
                if (executor == null) {
                    executor = f2.f();
                }
                if (executor == null) return;
                executor.execute((Runnable)new e("flush"){

                    public void run() {
                        c c22 = c2;
                        if (c22 != null) {
                            c22.c(2);
                        }
                    }
                });
                return;
            }
            com.bytedance.sdk.component.e.a.c.c.c("discard flush");
            return;
        }
        if (c2 == null) return;
        c2.c(2);
    }

}

