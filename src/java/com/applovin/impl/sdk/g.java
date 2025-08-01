/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.CollectionUtils
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Boolean
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.applovin.impl.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public class g {
    private static final g l = new g();
    private final AtomicLong a = new AtomicLong(0L);
    private Handler b;
    private final HandlerThread c = new HandlerThread("AppLovinSdk:anr_detector");
    private Handler d;
    private final AtomicBoolean e = new AtomicBoolean();
    private final AtomicBoolean f = new AtomicBoolean();
    private o g;
    private Thread h;
    private long i = TimeUnit.SECONDS.toMillis(4L);
    private long j = TimeUnit.SECONDS.toMillis(3L);
    private long k = TimeUnit.SECONDS.toMillis(3L);

    private g() {
    }

    private void a() {
        if (this.f.get()) {
            this.e.set(true);
        }
    }

    public static void a(o o2) {
        if (o2 != null) {
            if (((Boolean)o2.a(com.applovin.impl.sdk.c.b.gq)).booleanValue() && !w.a((Context)o.au(), (o)o2)) {
                l.b(o2);
                return;
            }
            l.a();
        }
    }

    private void b(o o2) {
        if (this.f.compareAndSet(false, true)) {
            Handler handler;
            this.g = o2;
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    g.this.h = Thread.currentThread();
                }
            });
            this.i = (Long)o2.a(com.applovin.impl.sdk.c.b.gr);
            this.j = (Long)o2.a(com.applovin.impl.sdk.c.b.gs);
            this.k = (Long)o2.a(com.applovin.impl.sdk.c.b.gt);
            this.b = new Handler(o.au().getMainLooper());
            this.c.start();
            this.b.post((Runnable)new b());
            this.d = handler = new Handler(this.c.getLooper());
            handler.postDelayed((Runnable)new a(), this.k / 2L);
        }
    }

    private class a
    implements Runnable {
        private a() {
        }

        public void run() {
            if (!g.this.e.get()) {
                long l2 = System.currentTimeMillis() - g.this.a.get();
                if (l2 < 0L || l2 > g.this.i) {
                    String string;
                    g.this.a();
                    if (g.this.h != null && g.this.h.getStackTrace().length > 0) {
                        StackTraceElement stackTraceElement = g.this.h.getStackTrace()[0];
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(stackTraceElement.getClassName());
                        stringBuilder.append(".");
                        stringBuilder.append(stackTraceElement.getMethodName());
                        string = stringBuilder.toString();
                    } else {
                        string = "None";
                    }
                    g.this.g.ag().a(s.a.a, (Map<String, String>)CollectionUtils.map((Object)"top_main_method", (Object)string));
                }
                g.this.d.postDelayed((Runnable)this, g.this.k);
            }
        }
    }

    private class b
    implements Runnable {
        private b() {
        }

        public void run() {
            if (!g.this.e.get()) {
                g.this.a.set(System.currentTimeMillis());
                g.this.b.postDelayed((Runnable)this, g.this.j);
            }
        }
    }

}

