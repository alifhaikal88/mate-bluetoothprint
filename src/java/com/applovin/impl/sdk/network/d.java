/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.net.NetworkInfo
 *  android.os.Bundle
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.List
 */
package com.applovin.impl.sdk.network;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.os.Bundle;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class d
extends BroadcastReceiver {
    private final List<a> a = Collections.synchronizedList((List)new ArrayList());

    public d(Context context) {
        context.getApplicationContext().registerReceiver((BroadcastReceiver)this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    private static boolean a(Intent intent) {
        Object object;
        Bundle bundle = intent.getExtras();
        if (bundle != null && (object = bundle.get("networkInfo")) instanceof NetworkInfo) {
            return ((NetworkInfo)object).isConnected();
        }
        return false;
    }

    public void a(a a2) {
        this.a.add((Object)a2);
    }

    public void b(a a2) {
        this.a.remove((Object)a2);
    }

    public void onReceive(Context context, Intent intent) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/network/d;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        this.safedk_d_onReceive_0c545f3ba2a0155b3ffdb1ac3fc58b9b(context, intent);
    }

    public void safedk_d_onReceive_0c545f3ba2a0155b3ffdb1ac3fc58b9b(Context context, Intent intent) {
        block6 : {
            if (intent.getAction() == null) break block6;
            if (!intent.getAction().equals((Object)"android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            if (this.isInitialStickyBroadcast()) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.a);
            if (d.a(intent)) {
                Iterator iterator = arrayList.iterator();
                while (iterator.hasNext()) {
                    ((a)iterator.next()).a();
                }
            } else {
                Iterator iterator = arrayList.iterator();
                while (iterator.hasNext()) {
                    ((a)iterator.next()).b();
                }
            }
        }
    }

    public static interface a {
        public void a();

        public void b();
    }

}

