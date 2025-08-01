/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.ConnectivityManager
 *  android.net.ConnectivityManager$NetworkCallback
 *  android.net.LinkProperties
 *  android.net.Network
 *  android.net.NetworkCapabilities
 *  android.net.NetworkRequest
 *  android.net.NetworkRequest$Builder
 *  com.unity3d.services.core.connectivity.ConnectivityMonitor
 *  com.unity3d.services.core.properties.ClientProperties
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.connectivity;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.unity3d.services.core.connectivity.ConnectivityMonitor;
import com.unity3d.services.core.properties.ClientProperties;

public class ConnectivityNetworkCallback
extends ConnectivityManager.NetworkCallback {
    private static ConnectivityNetworkCallback _impl;

    public static void register() {
        Class<ConnectivityNetworkCallback> class_ = ConnectivityNetworkCallback.class;
        synchronized (ConnectivityNetworkCallback.class) {
            if (_impl == null) {
                _impl = new ConnectivityNetworkCallback();
                ((ConnectivityManager)ClientProperties.getApplicationContext().getSystemService("connectivity")).registerNetworkCallback(new NetworkRequest.Builder().build(), (ConnectivityManager.NetworkCallback)_impl);
            }
            // ** MonitorExit[var1] (shouldn't be in output)
            return;
        }
    }

    public static void unregister() {
        Class<ConnectivityNetworkCallback> class_ = ConnectivityNetworkCallback.class;
        synchronized (ConnectivityNetworkCallback.class) {
            if (_impl != null) {
                ((ConnectivityManager)ClientProperties.getApplicationContext().getSystemService("connectivity")).unregisterNetworkCallback((ConnectivityManager.NetworkCallback)_impl);
                _impl = null;
            }
            // ** MonitorExit[var1] (shouldn't be in output)
            return;
        }
    }

    public void onAvailable(Network network) {
        ConnectivityMonitor.connected();
    }

    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        ConnectivityMonitor.connectionStatusChanged();
    }

    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        ConnectivityMonitor.connectionStatusChanged();
    }

    public void onLost(Network network) {
        ConnectivityMonitor.disconnected();
    }
}

