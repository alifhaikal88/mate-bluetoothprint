/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.app.Application$ActivityLifecycleCallbacks
 *  android.content.BroadcastReceiver
 *  android.content.ComponentCallbacks
 *  android.content.ComponentCallbacks2
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.content.res.Configuration
 *  com.applovin.impl.sdk.AppLovinBroadcastManager
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.d.f
 *  com.applovin.impl.sdk.d.g
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.a
 *  com.applovin.impl.sdk.utils.w
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.Date
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.d.f;
import com.applovin.impl.sdk.d.g;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.a;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.safedk.android.utils.Logger;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class SessionTracker {
    public static final String ACTION_APPLICATION_PAUSED = "com.applovin.application_paused";
    public static final String ACTION_APPLICATION_RESUMED = "com.applovin.application_resumed";
    final o a;
    private final AtomicBoolean b = new AtomicBoolean();
    private final AtomicBoolean c = new AtomicBoolean();
    private final AtomicInteger d = new AtomicInteger();
    private Date e;
    private Date f;

    SessionTracker(o o2) {
        this.a = o2;
        Application application = (Application)o.au();
        application.registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)new a(){

            public void onActivityResumed(Activity activity) {
                super.onActivityResumed(activity);
                SessionTracker.this.a();
            }
        });
        application.registerComponentCallbacks((ComponentCallbacks)new ComponentCallbacks2(){

            public void onConfigurationChanged(Configuration configuration) {
            }

            public void onLowMemory() {
            }

            public void onTrimMemory(int n2) {
                SessionTracker.this.d.set(n2);
                if (n2 == 20) {
                    SessionTracker.this.b();
                }
            }
        });
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        application.registerReceiver(new BroadcastReceiver(){

            public void onReceive(Context context, Intent intent) {
                Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/SessionTracker$3;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                this.safedk_SessionTracker$3_onReceive_33a51796121387e678a24bb5426654b2(context, intent);
            }

            public void safedk_SessionTracker$3_onReceive_33a51796121387e678a24bb5426654b2(Context context, Intent intent) {
                String string = intent.getAction();
                if ("android.intent.action.USER_PRESENT".equals((Object)string)) {
                    if (w.c()) {
                        SessionTracker.this.a();
                        return;
                    }
                } else if ("android.intent.action.SCREEN_OFF".equals((Object)string)) {
                    SessionTracker.this.b();
                }
            }
        }, intentFilter);
    }

    private void a() {
        if (this.c.compareAndSet(true, false)) {
            this.d();
        }
    }

    private void b() {
        if (this.c.compareAndSet(false, true)) {
            this.c();
        }
    }

    private void c() {
        this.a.F();
        if (y.a()) {
            this.a.F().b("SessionTracker", "Application Paused");
        }
        AppLovinBroadcastManager.sendBroadcastSync((Intent)new Intent(ACTION_APPLICATION_PAUSED), null);
        if (this.b.get()) {
            return;
        }
        boolean bl = (Boolean)this.a.a(b.dW);
        long l2 = (Long)this.a.a(b.dY);
        long l3 = TimeUnit.MINUTES.toMillis(l2);
        if (this.e == null || System.currentTimeMillis() - this.e.getTime() >= l3) {
            this.a.x().trackEvent("paused");
            if (bl) {
                this.e = new Date();
            }
        }
        if (!bl) {
            this.e = new Date();
        }
    }

    private void d() {
        this.a.F();
        if (y.a()) {
            this.a.F().b("SessionTracker", "Application Resumed");
        }
        boolean bl = (Boolean)this.a.a(b.dW);
        long l2 = (Long)this.a.a(b.dX);
        AppLovinBroadcastManager.sendBroadcastSync((Intent)new Intent(ACTION_APPLICATION_RESUMED), null);
        if (this.b.getAndSet(false)) {
            return;
        }
        long l3 = TimeUnit.MINUTES.toMillis(l2);
        if (this.f == null || System.currentTimeMillis() - this.f.getTime() >= l3) {
            this.a.x().trackEvent("resumed");
            if (bl) {
                this.f = new Date();
            }
        }
        if (!bl) {
            this.f = new Date();
        }
        this.a.J().a(f.m);
    }

    public int getLastTrimMemoryLevel() {
        return this.d.get();
    }

    public boolean isApplicationPaused() {
        return this.c.get();
    }

    public void pauseForClick() {
        this.b.set(true);
    }

    public void resumeForClick() {
        this.b.set(false);
    }

}

