/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.content.IntentFilter
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.HashSet
 *  java.util.Map
 *  java.util.Set
 */
package com.applovin.impl.sdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.t;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class f
implements AppLovinBroadcastManager.Receiver {
    private static final Set<f> a = new HashSet();
    private final t b;
    private final o c;

    private f(long l2, o o2, final Runnable runnable) {
        this.b = t.a(l2, o2, new Runnable(){

            public void run() {
                f.this.a();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        this.c = o2;
        a.add((Object)this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));
    }

    public static f a(long l2, o o2, Runnable runnable) {
        return new f(l2, o2, runnable);
    }

    public void a() {
        this.b.d();
        AppLovinBroadcastManager.unregisterReceiver(this);
        a.remove((Object)this);
    }

    public long b() {
        return this.b.a();
    }

    @Override
    public void onReceive(Intent intent, Map<String, Object> map) {
        String string2 = intent.getAction();
        if ("com.applovin.application_paused".equals((Object)string2)) {
            this.b.b();
            return;
        }
        if ("com.applovin.application_resumed".equals((Object)string2)) {
            this.b.c();
        }
    }

}

