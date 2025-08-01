/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.content.IntentFilter
 *  com.applovin.impl.sdk.AppLovinBroadcastManager
 *  com.applovin.impl.sdk.AppLovinBroadcastManager$Receiver
 *  com.applovin.impl.sdk.c.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.t
 *  java.lang.Boolean
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.ref.WeakReference
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.t;
import com.applovin.impl.sdk.v;
import com.applovin.impl.sdk.y;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class e
implements AppLovinBroadcastManager.Receiver {
    private t a;
    private final Object b = new Object();
    private final AtomicBoolean c = new AtomicBoolean();
    private boolean d;
    private final o e;
    private final WeakReference<a> f;
    private long g;

    public e(o o2, a a2) {
        this.f = new WeakReference((Object)a2);
        this.e = o2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void i() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            t t2 = this.a;
            if (t2 != null) {
                t2.b();
            } else {
                this.e.F();
                if (y.a()) {
                    this.e.F().b("AdRefreshManager", "An ad load is in progress. Will pause refresh once the ad finishes loading.");
                }
                this.c.set(true);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void j() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            t t2 = this.a;
            if (t2 != null) {
                t2.c();
            } else {
                this.c.set(false);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void k() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            this.a = null;
            if (!((Boolean)this.e.a(com.applovin.impl.sdk.c.a.r)).booleanValue()) {
                AppLovinBroadcastManager.unregisterReceiver((AppLovinBroadcastManager.Receiver)this);
            }
            return;
        }
    }

    private void l() {
        if (((Boolean)this.e.a(com.applovin.impl.sdk.c.a.q)).booleanValue()) {
            this.i();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void m() {
        Object object;
        if (!((Boolean)this.e.a(com.applovin.impl.sdk.c.a.q)).booleanValue()) {
            return;
        }
        Object object2 = object = this.b;
        synchronized (object2) {
            if (this.d) {
                this.e.F();
                if (y.a()) {
                    this.e.F().b("AdRefreshManager", "Fullscreen ad dismissed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");
                }
                return;
            }
            if (this.e.U().isApplicationPaused()) {
                this.e.F();
                if (y.a()) {
                    this.e.F().b("AdRefreshManager", "Waiting for the application to enter foreground to resume the timer.");
                }
                return;
            }
            t t2 = this.a;
            if (t2 != null) {
                t2.c();
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(long l2) {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            this.c();
            this.g = l2;
            this.a = t.a((long)l2, (o)this.e, (Runnable)new Runnable(){

                public void run() {
                    e.this.k();
                    a a2 = (a)e.this.f.get();
                    if (a2 != null) {
                        a2.onAdRefresh();
                    }
                }
            });
            if (!((Boolean)this.e.a(com.applovin.impl.sdk.c.a.r)).booleanValue()) {
                AppLovinBroadcastManager.registerReceiver((AppLovinBroadcastManager.Receiver)this, (IntentFilter)new IntentFilter("com.applovin.application_paused"));
                AppLovinBroadcastManager.registerReceiver((AppLovinBroadcastManager.Receiver)this, (IntentFilter)new IntentFilter("com.applovin.application_resumed"));
                AppLovinBroadcastManager.registerReceiver((AppLovinBroadcastManager.Receiver)this, (IntentFilter)new IntentFilter("com.applovin.fullscreen_ad_displayed"));
                AppLovinBroadcastManager.registerReceiver((AppLovinBroadcastManager.Receiver)this, (IntentFilter)new IntentFilter("com.applovin.fullscreen_ad_hidden"));
            }
            if (((Boolean)this.e.a(com.applovin.impl.sdk.c.a.q)).booleanValue() && (this.e.V().b() || this.e.U().isApplicationPaused())) {
                this.a.b();
            }
            if (this.c.compareAndSet(true, false) && ((Boolean)this.e.a(com.applovin.impl.sdk.c.a.s)).booleanValue()) {
                this.e.F();
                if (y.a()) {
                    this.e.F().b("AdRefreshManager", "Pausing refresh for a previous request.");
                }
                this.a.b();
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            if (this.a == null) return false;
            return true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public long b() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            t t2 = this.a;
            if (t2 == null) return -1L;
            return t2.a();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            t t2 = this.a;
            if (t2 != null) {
                t2.d();
                this.k();
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            this.i();
            this.d = true;
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            this.j();
            this.d = false;
            return;
        }
    }

    public boolean f() {
        return this.d;
    }

    public void g() {
        if (((Boolean)this.e.a(com.applovin.impl.sdk.c.a.p)).booleanValue()) {
            this.i();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void h() {
        Object object;
        if ((Boolean)this.e.a(com.applovin.impl.sdk.c.a.p) == false) return;
        Object object2 = object = this.b;
        // MONITORENTER : object2
        if (this.d) {
            this.e.F();
            if (y.a()) {
                this.e.F().b("AdRefreshManager", "Application resumed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");
            }
            // MONITOREXIT : object2
            return;
        }
        if (this.e.V().b()) {
            this.e.F();
            if (y.a()) {
                this.e.F().b("AdRefreshManager", "Waiting for the full screen ad to be dismissed to resume the timer.");
            }
            // MONITOREXIT : object2
            return;
        }
        t t2 = this.a;
        boolean bl = false;
        if (t2 != null) {
            long l2 = this.g - this.b();
            long l3 = (Long)this.e.a(com.applovin.impl.sdk.c.a.o);
            if (l3 >= 0L && l2 > l3) {
                this.c();
                bl = true;
            } else {
                this.a.c();
            }
        }
        // MONITOREXIT : object2
        if (!bl) return;
        a a2 = (a)this.f.get();
        if (a2 == null) return;
        a2.onAdRefresh();
    }

    public void onReceive(Intent intent, Map<String, Object> map) {
        String string = intent.getAction();
        if ("com.applovin.application_paused".equals((Object)string)) {
            this.g();
            return;
        }
        if ("com.applovin.application_resumed".equals((Object)string)) {
            this.h();
            return;
        }
        if ("com.applovin.fullscreen_ad_displayed".equals((Object)string)) {
            this.l();
            return;
        }
        if ("com.applovin.fullscreen_ad_hidden".equals((Object)string)) {
            this.m();
        }
    }

    public static interface a {
        public void onAdRefresh();
    }

}

