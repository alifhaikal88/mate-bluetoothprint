/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.j0
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.LinkedBlockingQueue
 *  java.util.concurrent.RejectedExecutionException
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 */
package com.adcolony.sdk;

import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.s;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

class t
implements s.a {
    private LinkedBlockingQueue<Runnable> a = new LinkedBlockingQueue();
    private int b = 4;
    private int c = 16;
    private double d = 1.0;
    private ThreadPoolExecutor e;

    t() {
        ThreadPoolExecutor threadPoolExecutor;
        this.e = threadPoolExecutor = new ThreadPoolExecutor(this.b, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, this.a);
    }

    private void b() {
        int n2 = this.e.getCorePoolSize();
        int n3 = this.a.size();
        int n4 = this.b;
        int n5 = n2 - n4;
        double d2 = n3;
        double d3 = this.d;
        Double.isNaN((double)d2);
        if (d2 * d3 > (double)(n5 + 1) && n2 < this.c) {
            this.e.setCorePoolSize(n2 + 1);
            return;
        }
        if (n3 == 0 && n2 > n4) {
            this.e.setCorePoolSize(n4);
        }
    }

    void a() {
        this.e.allowCoreThreadTimeOut(true);
        com.adcolony.sdk.a.a("WebServices.download", new j0(){

            public void a(h0 h02) {
                t t2 = t.this;
                t2.a(new s(h02, t2));
            }
        });
        com.adcolony.sdk.a.a("WebServices.get", new j0(){

            public void a(h0 h02) {
                t t2 = t.this;
                t2.a(new s(h02, t2));
            }
        });
        com.adcolony.sdk.a.a("WebServices.post", new j0(){

            public void a(h0 h02) {
                t t2 = t.this;
                t2.a(new s(h02, t2));
            }
        });
    }

    void a(double d2) {
        this.d = d2;
    }

    void a(int n2) {
        int n3;
        this.b = n2;
        int n4 = this.e.getCorePoolSize();
        if (n4 < (n3 = this.b)) {
            this.e.setCorePoolSize(n3);
        }
    }

    void a(s s2) {
        this.b();
        try {
            this.e.execute((Runnable)s2);
            return;
        }
        catch (RejectedExecutionException rejectedExecutionException) {
            e0.a a2 = new e0.a().a("RejectedExecutionException: ThreadPoolExecutor unable to ");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("execute download for url ");
            stringBuilder.append(s2.l);
            a2.a(stringBuilder.toString()).a(e0.i);
            this.a(s2, s2.b(), null);
            return;
        }
    }

    @Override
    public void a(s s2, h0 h02, Map<String, List<String>> map) {
        f1 f12 = c0.b();
        c0.a((f1)f12, (String)"url", (String)s2.l);
        c0.b((f1)f12, (String)"success", (boolean)s2.n);
        c0.b((f1)f12, (String)"status", (int)s2.p);
        c0.a((f1)f12, (String)"body", (String)s2.m);
        c0.b((f1)f12, (String)"size", (int)s2.o);
        if (map != null) {
            f1 f13 = c0.b();
            for (Map.Entry entry : map.entrySet()) {
                String string2 = ((List)entry.getValue()).toString();
                String string3 = string2.substring(1, string2.length() - 1);
                if (entry.getKey() == null) continue;
                c0.a((f1)f13, (String)((String)entry.getKey()), (String)string3);
            }
            c0.a((f1)f12, (String)"headers", (f1)f13);
        }
        h02.a(f12).c();
    }

    void b(int n2) {
        int n3;
        this.c = n2;
        int n4 = this.e.getCorePoolSize();
        if (n4 > (n3 = this.c)) {
            this.e.setCorePoolSize(n3);
        }
    }

    void c(int n2) {
        this.e.setKeepAliveTime((long)n2, TimeUnit.SECONDS);
    }

}

