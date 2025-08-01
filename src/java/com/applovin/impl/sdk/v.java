/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.mediation.d.c
 *  com.applovin.impl.sdk.AppLovinBroadcastManager
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.sdk;

import com.applovin.impl.mediation.d.c;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class v {
    private static final a a = new a();
    private final o b;
    private final AtomicBoolean c = new AtomicBoolean();
    private long d;
    private final Object e = new Object();
    private final AtomicBoolean f = new AtomicBoolean();
    private long g;
    private Object h;
    private final Map<String, a> i = new HashMap();
    private final Object j = new Object();

    v(o o2) {
        this.b = o2;
    }

    public void a(final Object object) {
        if (c.a((Object)object)) {
            return;
        }
        if (this.c.compareAndSet(false, true)) {
            this.h = object;
            this.d = System.currentTimeMillis();
            this.b.F();
            if (y.a()) {
                y y2 = this.b.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Setting fullscreen ad displayed: ");
                stringBuilder.append(this.d);
                y2.b("FullScreenAdTracker", stringBuilder.toString());
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject((String)"com.applovin.fullscreen_ad_displayed", (Object)object);
            final long l2 = (Long)this.b.a(b.cy);
            if (l2 >= 0L) {
                AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(){

                    public void run() {
                        if (!v.this.c.get()) {
                            return;
                        }
                        if (System.currentTimeMillis() - v.this.d >= l2) {
                            v.this.b.F();
                            if (y.a()) {
                                v.this.b.F().b("FullScreenAdTracker", "Resetting \"display\" state...");
                            }
                            v.this.b(object);
                        }
                    }
                }, (long)l2);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(String string) {
        Object object;
        Object object2 = object = this.j;
        synchronized (object2) {
            a a2 = (a)this.i.get((Object)string);
            if (a2 == null) {
                a2 = new a();
                this.i.put((Object)string, (Object)a2);
            }
            a2.a = System.currentTimeMillis();
            a.a(a2);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(boolean bl) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            this.f.set(bl);
            if (bl) {
                long l2;
                this.g = System.currentTimeMillis();
                this.b.F();
                if (y.a()) {
                    y y2 = this.b.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Setting fullscreen ad pending display: ");
                    stringBuilder.append(this.g);
                    y2.b("FullScreenAdTracker", stringBuilder.toString());
                }
                if ((l2 = ((Long)this.b.a(b.cx)).longValue()) >= 0L) {
                    AppLovinSdkUtils.runOnUiThreadDelayed((Runnable)new Runnable(){

                        public void run() {
                            if (!v.this.a()) {
                                return;
                            }
                            if (System.currentTimeMillis() - v.this.g >= l2) {
                                v.this.b.F();
                                if (y.a()) {
                                    v.this.b.F().b("FullScreenAdTracker", "Resetting \"pending display\" state...");
                                }
                                v.this.f.set(false);
                            }
                        }
                    }, (long)l2);
                }
            } else {
                this.g = 0L;
                this.b.F();
                if (y.a()) {
                    y y3 = this.b.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Setting fullscreen ad not pending display: ");
                    stringBuilder.append(System.currentTimeMillis());
                    y3.b("FullScreenAdTracker", stringBuilder.toString());
                }
            }
            return;
        }
    }

    public boolean a() {
        return this.f.get();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public a b(String string) {
        Object object;
        Object object2 = object = this.j;
        synchronized (object2) {
            a a2 = (a)this.i.get((Object)string);
            if (a2 == null) return a;
            return a2;
        }
    }

    public void b(Object object) {
        if (c.a((Object)object)) {
            return;
        }
        if (this.c.compareAndSet(true, false)) {
            this.h = null;
            this.b.F();
            if (y.a()) {
                y y2 = this.b.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Setting fullscreen ad hidden: ");
                stringBuilder.append(System.currentTimeMillis());
                y2.b("FullScreenAdTracker", stringBuilder.toString());
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject((String)"com.applovin.fullscreen_ad_hidden", (Object)object);
        }
    }

    public boolean b() {
        return this.c.get();
    }

    public Object c() {
        return this.h;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(String string) {
        Object object;
        Object object2 = object = this.j;
        synchronized (object2) {
            this.i.remove((Object)string);
            return;
        }
    }

    public static class a {
        private long a = -1L;
        private int b;

        static /* synthetic */ int a(a a2) {
            int n2 = a2.b;
            a2.b = n2 + 1;
            return n2;
        }

        public long a() {
            return this.a;
        }

        protected boolean a(Object object) {
            return object instanceof a;
        }

        public int b() {
            return this.b;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof a)) {
                return false;
            }
            a a2 = (a)object;
            if (!a2.a(this)) {
                return false;
            }
            if (this.a() != a2.a()) {
                return false;
            }
            return this.b() == a2.b();
        }

        public int hashCode() {
            long l2 = this.a();
            return 59 * (59 + (int)(l2 ^ l2 >>> 32)) + this.b();
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("FullScreenAdTracker.LostShowAttemptsData(lastAttemptedTimeMillis=");
            stringBuilder.append(this.a());
            stringBuilder.append(", attemptCount=");
            stringBuilder.append(this.b());
            stringBuilder.append(")");
            return stringBuilder.toString();
        }
    }

}

