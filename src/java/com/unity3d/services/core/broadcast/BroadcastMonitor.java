/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Set
 */
package com.unity3d.services.core.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.unity3d.services.core.broadcast.BroadcastEventReceiver;
import com.unity3d.services.core.properties.ClientProperties;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class BroadcastMonitor {
    private static BroadcastMonitor _instance;
    private final Context _context;
    private Map<String, BroadcastEventReceiver> _eventReceivers;

    private BroadcastMonitor(Context context) {
        this._context = context;
    }

    public static BroadcastMonitor getInstance() {
        Class<BroadcastMonitor> class_ = BroadcastMonitor.class;
        synchronized (BroadcastMonitor.class) {
            if (_instance == null) {
                _instance = new BroadcastMonitor(ClientProperties.getApplicationContext());
            }
            BroadcastMonitor broadcastMonitor = _instance;
            // ** MonitorExit[var2] (shouldn't be in output)
            return broadcastMonitor;
        }
    }

    public void addBroadcastListener(String string, String string2, String[] arrstring) {
        this.removeBroadcastListener(string);
        IntentFilter intentFilter = new IntentFilter();
        int n2 = arrstring.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            intentFilter.addAction(arrstring[i2]);
        }
        if (string2 != null) {
            intentFilter.addDataScheme(string2);
        }
        if (this._eventReceivers == null) {
            this._eventReceivers = new HashMap();
        }
        BroadcastEventReceiver broadcastEventReceiver = new BroadcastEventReceiver(string);
        this._eventReceivers.put((Object)string, (Object)broadcastEventReceiver);
        this._context.registerReceiver((BroadcastReceiver)broadcastEventReceiver, intentFilter);
    }

    public void removeAllBroadcastListeners() {
        Map<String, BroadcastEventReceiver> map = this._eventReceivers;
        if (map != null) {
            for (String string : map.keySet()) {
                this._context.unregisterReceiver((BroadcastReceiver)this._eventReceivers.get((Object)string));
            }
            this._eventReceivers = null;
        }
    }

    public void removeBroadcastListener(String string) {
        Map<String, BroadcastEventReceiver> map = this._eventReceivers;
        if (map != null && map.containsKey((Object)string)) {
            this._context.unregisterReceiver((BroadcastReceiver)this._eventReceivers.get((Object)string));
            this._eventReceivers.remove((Object)string);
        }
    }
}

