/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.content.IntentFilter
 *  com.applovin.impl.sdk.AppLovinBroadcastManager
 *  com.applovin.impl.sdk.AppLovinBroadcastManager$Receiver
 *  com.applovin.impl.sdk.ad.g
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 */
package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.ad.g;
import com.applovin.impl.sdk.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class b
implements AppLovinBroadcastManager.Receiver {
    private static final long a = TimeUnit.SECONDS.toMillis(2L);
    private final o b;
    private final y c;
    private final HashSet<c> d = new HashSet();
    private final Object e = new Object();

    public b(o o2) {
        this.b = o2;
        this.c = o2.F();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a() {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            Iterator iterator = this.d.iterator();
            while (iterator.hasNext()) {
                ((c)iterator.next()).b();
            }
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private c b(g var1_1) {
        var6_3 = var2_2 = this.e;
        // MONITORENTER : var6_3
        if (var1_1 != null) ** GOTO lbl7
        // MONITOREXIT : var6_3
        return null;
lbl7: // 1 sources:
        var4_4 = this.d.iterator();
        do {
            if (var4_4.hasNext()) continue;
            // MONITOREXIT : var6_3
            return null;
        } while (var1_1 != (var5_5 = (c)var4_4.next()).a());
        // MONITOREXIT : var6_3
        return var5_5;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void b() {
        Object object;
        HashSet hashSet = new HashSet();
        Object object2 = object = this.e;
        // MONITORENTER : object2
        for (c c2 : this.d) {
            g g2 = c2.a();
            if (g2 == null) {
                hashSet.add((Object)c2);
                continue;
            }
            long l2 = g2.U();
            if (l2 <= 0L) {
                if (y.a()) {
                    y y2 = this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Ad expired while app was paused. Preparing to notify listener for ad: ");
                    stringBuilder.append((Object)g2);
                    y2.b("AdExpirationManager", stringBuilder.toString());
                }
                hashSet.add((Object)c2);
                continue;
            }
            if (y.a()) {
                y y3 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rescheduling expiration with remaining ");
                stringBuilder.append(TimeUnit.MILLISECONDS.toSeconds(l2));
                stringBuilder.append(" seconds for ad: ");
                stringBuilder.append((Object)g2);
                y3.b("AdExpirationManager", stringBuilder.toString());
            }
            c2.a(l2);
        }
        // MONITOREXIT : object2
        Iterator iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            c c3 = (c)iterator.next();
            this.a(c3);
            c3.c();
        }
        return;
        {
            catch (Throwable throwable) {}
            {
                // MONITOREXIT : object2
                throw throwable;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(g g2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            c c2 = this.b(g2);
            if (c2 != null) {
                if (y.a()) {
                    y y2 = this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Cancelling expiration timer for ad: ");
                    stringBuilder.append((Object)g2);
                    y2.b("AdExpirationManager", stringBuilder.toString());
                }
                c2.b();
                this.a(c2);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(c c2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            this.d.remove((Object)c2);
            if (this.d.isEmpty()) {
                AppLovinBroadcastManager.unregisterReceiver((AppLovinBroadcastManager.Receiver)this);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(g g2, a a2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            if (this.b(g2) != null) {
                if (y.a()) {
                    y y2 = this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Ad expiration already scheduled for ad: ");
                    stringBuilder.append((Object)g2);
                    y2.b("AdExpirationManager", stringBuilder.toString());
                }
                return true;
            }
            if (g2.U() <= a) {
                if (y.a()) {
                    y y3 = this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Ad has already expired: ");
                    stringBuilder.append((Object)g2);
                    y3.b("AdExpirationManager", stringBuilder.toString());
                }
                g2.V();
                return false;
            }
            if (y.a()) {
                y y4 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Scheduling ad expiration ");
                stringBuilder.append(TimeUnit.MILLISECONDS.toSeconds(g2.U()));
                stringBuilder.append(" seconds from now for ");
                stringBuilder.append((Object)g2);
                stringBuilder.append("...");
                y4.b("AdExpirationManager", stringBuilder.toString());
            }
            if (this.d.isEmpty()) {
                AppLovinBroadcastManager.registerReceiver((AppLovinBroadcastManager.Receiver)this, (IntentFilter)new IntentFilter("com.applovin.application_paused"));
                AppLovinBroadcastManager.registerReceiver((AppLovinBroadcastManager.Receiver)this, (IntentFilter)new IntentFilter("com.applovin.application_resumed"));
            }
            c c2 = c.a(g2, a2, this.b);
            this.d.add((Object)c2);
            return true;
        }
    }

    public void onReceive(Intent intent, Map<String, Object> map) {
        String string = intent.getAction();
        if ("com.applovin.application_paused".equals((Object)string)) {
            this.a();
            return;
        }
        if ("com.applovin.application_resumed".equals((Object)string)) {
            this.b();
        }
    }

    public static interface a {
        public void onAdExpired(g var1);
    }

}

