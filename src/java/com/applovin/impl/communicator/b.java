/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  com.applovin.communicator.AppLovinCommunicatorSubscriber
 *  com.applovin.impl.communicator.CommunicatorMessageImpl
 *  com.applovin.impl.sdk.AppLovinBroadcastManager
 *  com.applovin.impl.sdk.AppLovinBroadcastManager$Receiver
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
 *  java.util.LinkedHashSet
 *  java.util.Map
 *  java.util.Set
 */
package com.applovin.impl.communicator;

import android.content.Intent;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.y;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class b
implements AppLovinBroadcastManager.Receiver {
    private boolean a = true;
    private final String b;
    private final WeakReference<AppLovinCommunicatorSubscriber> c;
    private final Set<String> d = new LinkedHashSet();
    private final Object e = new Object();

    b(String string, AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber) {
        this.b = string;
        this.c = new WeakReference((Object)appLovinCommunicatorSubscriber);
    }

    public String a() {
        return this.b;
    }

    public void a(boolean bl) {
        this.a = bl;
    }

    public AppLovinCommunicatorSubscriber b() {
        return (AppLovinCommunicatorSubscriber)this.c.get();
    }

    public boolean c() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof b)) {
            return false;
        }
        AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber = (AppLovinCommunicatorSubscriber)this.c.get();
        b b2 = (b)object;
        AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber2 = (AppLovinCommunicatorSubscriber)b2.c.get();
        return this.a().equals((Object)b2.a()) && (appLovinCommunicatorSubscriber != null ? appLovinCommunicatorSubscriber.equals((Object)appLovinCommunicatorSubscriber2) : appLovinCommunicatorSubscriber == appLovinCommunicatorSubscriber2);
    }

    public int hashCode() {
        int n2 = this.b.hashCode();
        AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber = (AppLovinCommunicatorSubscriber)this.c.get();
        int n3 = n2 * 31;
        int n4 = appLovinCommunicatorSubscriber != null ? appLovinCommunicatorSubscriber.hashCode() : 0;
        return n3 + n4;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void onReceive(Intent intent, Map<String, Object> map) {
        Object object;
        if (this.b() == null) {
            y.j("AppLovinCommunicator", "Message received for GC'd subscriber");
            return;
        }
        CommunicatorMessageImpl communicatorMessageImpl = (CommunicatorMessageImpl)intent;
        Object object2 = object = this.e;
        // MONITORENTER : object2
        boolean bl = this.d.contains((Object)communicatorMessageImpl.getUniqueId());
        boolean bl2 = false;
        if (!bl) {
            this.d.add((Object)communicatorMessageImpl.getUniqueId());
            bl2 = true;
        }
        // MONITOREXIT : object2
        if (!bl2) return;
        this.b().onMessageReceived((AppLovinCommunicatorMessage)communicatorMessageImpl);
    }
}

