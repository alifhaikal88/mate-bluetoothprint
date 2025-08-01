/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.media.AudioManager
 *  com.applovin.impl.sdk.AppLovinBroadcastManager
 *  com.applovin.impl.sdk.AppLovinBroadcastManager$Receiver
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Set
 */
package com.applovin.impl.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.utils.Logger;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class j
extends BroadcastReceiver
implements AppLovinBroadcastManager.Receiver {
    public static int a = -1;
    private final AudioManager b;
    private final Context c;
    private final o d;
    private final Set<a> e = new HashSet();
    private final Object f = new Object();
    private boolean g;
    private int h;

    j(o o2) {
        Context context;
        this.d = o2;
        this.c = context = o.au();
        this.b = (AudioManager)context.getSystemService("audio");
    }

    public static boolean a(int n2) {
        int n3 = 1;
        if (n2 != 0) {
            if (n2 == n3) {
                return n3;
            }
            n3 = 0;
        }
        return n3;
    }

    private void b() {
        this.d.F();
        if (y.a()) {
            this.d.F().b("AudioSessionManager", "Observing ringer mode...");
        }
        this.h = a;
        this.c.registerReceiver((BroadcastReceiver)this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
        AppLovinBroadcastManager.registerReceiver((AppLovinBroadcastManager.Receiver)this, (IntentFilter)new IntentFilter("com.applovin.application_paused"));
        AppLovinBroadcastManager.registerReceiver((AppLovinBroadcastManager.Receiver)this, (IntentFilter)new IntentFilter("com.applovin.application_resumed"));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(int n2) {
        Object object;
        if (this.g) {
            return;
        }
        this.d.F();
        if (y.a()) {
            y y2 = this.d.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Ringer mode is ");
            stringBuilder.append(n2);
            y2.b("AudioSessionManager", stringBuilder.toString());
        }
        Object object2 = object = this.f;
        synchronized (object2) {
            Iterator iterator = this.e.iterator();
            while (iterator.hasNext()) {
                AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable((a)iterator.next(), n2){
                    final /* synthetic */ a a;
                    final /* synthetic */ int b;
                    {
                        this.a = a2;
                        this.b = n2;
                    }

                    public void run() {
                        this.a.a(this.b);
                    }
                });
            }
            return;
        }
    }

    private void c() {
        this.d.F();
        if (y.a()) {
            this.d.F().b("AudioSessionManager", "Stopping observation of mute switch state...");
        }
        this.c.unregisterReceiver((BroadcastReceiver)this);
        AppLovinBroadcastManager.unregisterReceiver((AppLovinBroadcastManager.Receiver)this);
    }

    public int a() {
        return this.b.getRingerMode();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(a a2) {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            if (this.e.contains((Object)a2)) {
                return;
            }
            this.e.add((Object)a2);
            if (this.e.size() == 1) {
                this.b();
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(a a2) {
        Object object;
        Object object2 = object = this.f;
        synchronized (object2) {
            if (!this.e.contains((Object)a2)) {
                return;
            }
            this.e.remove((Object)a2);
            if (this.e.isEmpty()) {
                this.c();
            }
            return;
        }
    }

    public void onReceive(Context context, Intent intent) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/j;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        this.safedk_j_onReceive_85c5264e18ad2d43e5dc58e241045300(context, intent);
    }

    public void onReceive(Intent intent, Map<String, Object> map) {
        String string = intent.getAction();
        if ("com.applovin.application_paused".equals((Object)string)) {
            this.g = true;
            this.h = this.b.getRingerMode();
            return;
        }
        if ("com.applovin.application_resumed".equals((Object)string)) {
            this.g = false;
            if (this.h != this.b.getRingerMode()) {
                this.h = a;
                this.b(this.b.getRingerMode());
            }
        }
    }

    public void safedk_j_onReceive_85c5264e18ad2d43e5dc58e241045300(Context context, Intent intent) {
        if ("android.media.RINGER_MODE_CHANGED".equals((Object)intent.getAction())) {
            this.b(this.b.getRingerMode());
        }
    }

    public static interface a {
        public void a(int var1);
    }

}

