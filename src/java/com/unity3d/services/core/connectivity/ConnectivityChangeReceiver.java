/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.net.ConnectivityManager
 *  android.net.NetworkInfo
 *  com.safedk.android.utils.Logger
 *  com.unity3d.services.core.connectivity.ConnectivityMonitor
 *  com.unity3d.services.core.properties.ClientProperties
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.safedk.android.utils.Logger;
import com.unity3d.services.core.connectivity.ConnectivityMonitor;
import com.unity3d.services.core.properties.ClientProperties;

public class ConnectivityChangeReceiver
extends BroadcastReceiver {
    private static ConnectivityChangeReceiver _receiver;

    public static void register() {
        if (_receiver == null) {
            _receiver = new ConnectivityChangeReceiver();
            ClientProperties.getApplicationContext().registerReceiver((BroadcastReceiver)_receiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    public static void unregister() {
        if (_receiver != null) {
            ClientProperties.getApplicationContext().unregisterReceiver((BroadcastReceiver)_receiver);
            _receiver = null;
        }
    }

    public void onReceive(Context context, Intent intent) {
        Logger.d((String)"UnityCore|SafeDK: Execution> Lcom/unity3d/services/core/connectivity/ConnectivityChangeReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        this.safedk_ConnectivityChangeReceiver_onReceive_d7ea50581dde8b272ff2228c521b6b10(context, intent);
    }

    public void safedk_ConnectivityChangeReceiver_onReceive_d7ea50581dde8b272ff2228c521b6b10(Context context, Intent intent) {
        if (intent.getBooleanExtra("noConnectivity", false)) {
            ConnectivityMonitor.disconnected();
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager)context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return;
        }
        NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
        if (networkInfo != null && networkInfo.isConnected()) {
            ConnectivityMonitor.connected();
        }
    }
}

