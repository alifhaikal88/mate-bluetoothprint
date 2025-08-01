/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.content.IntentFilter
 *  com.applovin.impl.sdk.o
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashSet
 *  java.util.Map
 *  java.util.Set
 *  java.util.Timer
 *  java.util.TimerTask
 */
package com.applovin.impl.sdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.o;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

public class y {
    private static final Set<y> a = new HashSet();
    private final boolean b;
    private final o c;
    private Runnable d;
    private final Object e = new Object();
    private final Timer f;

    private y(long l2, boolean bl, o o2, Runnable runnable) {
        Timer timer;
        this.f = timer = new Timer();
        if (l2 >= 0L) {
            if (o2 != null) {
                if (runnable != null) {
                    this.b = bl;
                    this.c = o2;
                    this.d = runnable;
                    a.add((Object)this);
                    timer.schedule(this.b(), l2);
                    return;
                }
                throw new IllegalArgumentException("Cannot create wall clock timer. Runnable is null.");
            }
            throw new IllegalArgumentException("Cannot create wall clock timer. Sdk is null");
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot create wall clock timer. Invalid timer length: ");
        stringBuilder.append(l2);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public static y a(long l2, boolean bl, o o2, Runnable runnable) {
        y y2 = new y(l2, bl, o2, runnable);
        return y2;
    }

    private TimerTask b() {
        return new TimerTask(){

            public void run() {
                if (y.this.c.U().isApplicationPaused() && !y.this.b) {
                    AppLovinBroadcastManager.registerReceiver(new AppLovinBroadcastManager.Receiver(){

                        @Override
                        public void onReceive(Intent intent, Map<String, Object> map) {
                            AppLovinBroadcastManager.unregisterReceiver(this);
                            y.this.c();
                        }
                    }, new IntentFilter("com.applovin.application_resumed"));
                    return;
                }
                y.this.c();
            }

        };
    }

    private void c() {
        Runnable runnable = this.d;
        if (runnable != null) {
            runnable.run();
            this.a();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a() {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            this.f.cancel();
            this.d = null;
            a.remove((Object)this);
            return;
        }
    }

}

