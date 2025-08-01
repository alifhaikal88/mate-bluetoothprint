/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.IntentFilter
 *  com.applovin.communicator.AppLovinCommunicatorSubscriber
 *  com.applovin.impl.sdk.AppLovinBroadcastManager
 *  com.applovin.impl.sdk.AppLovinBroadcastManager$Receiver
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.Set
 */
package com.applovin.impl.communicator;

import android.content.IntentFilter;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.communicator.b;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class a {
    private final Set<b> a = new HashSet(32);
    private final Object b = new Object();

    private b a(String string, AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber) {
        for (b b2 : this.a) {
            if (!string.equals((Object)b2.a()) || !appLovinCommunicatorSubscriber.equals((Object)b2.b())) continue;
            return b2;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String string) {
        if (appLovinCommunicatorSubscriber != null && StringUtils.isValidString(string)) {
            Object object;
            Object object2 = object = this.b;
            synchronized (object2) {
                b b2 = this.a(string, appLovinCommunicatorSubscriber);
                if (b2 == null) {
                    b b3 = new b(string, appLovinCommunicatorSubscriber);
                    this.a.add((Object)b3);
                    // MONITOREXIT [2, 4, 5] lbl8 : w: MONITOREXIT : var20_4
                    AppLovinBroadcastManager.registerReceiver((AppLovinBroadcastManager.Receiver)b3, (IntentFilter)new IntentFilter(string));
                    return true;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Attempting to re-subscribe subscriber (");
                stringBuilder.append((Object)appLovinCommunicatorSubscriber);
                stringBuilder.append(") to topic (");
                stringBuilder.append(string);
                stringBuilder.append(")");
                y.j("AppLovinCommunicator", stringBuilder.toString());
                if (!b2.c()) {
                    b2.a(true);
                    AppLovinBroadcastManager.registerReceiver((AppLovinBroadcastManager.Receiver)b2, (IntentFilter)new IntentFilter(string));
                }
                return true;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unable to subscribe - invalid subscriber (");
        stringBuilder.append((Object)appLovinCommunicatorSubscriber);
        stringBuilder.append(") or topic (");
        stringBuilder.append(string);
        stringBuilder.append(")");
        y.j("AppLovinCommunicator", stringBuilder.toString());
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(String string) {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            Iterator iterator = this.a.iterator();
            do {
                if (!iterator.hasNext()) return false;
            } while (!string.equals((Object)((b)iterator.next()).a()));
            return true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void b(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String string) {
        Object object;
        if (!StringUtils.isValidString(string)) {
            return;
        }
        Object object2 = object = this.b;
        // MONITORENTER : object2
        b b2 = this.a(string, appLovinCommunicatorSubscriber);
        // MONITOREXIT : object2
        if (b2 == null) return;
        b2.a(false);
        AppLovinBroadcastManager.unregisterReceiver((AppLovinBroadcastManager.Receiver)b2);
    }
}

