/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.ConnectivityManager
 *  android.net.NetworkInfo
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.telephony.TelephonyManager
 *  com.unity3d.services.core.connectivity.ConnectivityEvent
 *  java.lang.Enum
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.SecurityException
 *  java.lang.String
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.unity3d.services.core.connectivity;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.unity3d.services.core.connectivity.ConnectivityChangeReceiver;
import com.unity3d.services.core.connectivity.ConnectivityEvent;
import com.unity3d.services.core.connectivity.ConnectivityNetworkCallback;
import com.unity3d.services.core.connectivity.IConnectivityListener;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ConnectivityMonitor {
    private static int _connected = -1;
    private static Set<IConnectivityListener> _listeners;
    private static boolean _listening = false;
    private static int _networkType = -1;
    private static boolean _webappMonitoring;
    private static boolean _wifi;

    public static void addListener(IConnectivityListener iConnectivityListener) {
        if (_listeners == null) {
            _listeners = Collections.newSetFromMap((Map)new ConcurrentHashMap());
        }
        _listeners.add((Object)iConnectivityListener);
        ConnectivityMonitor.updateListeningStatus();
    }

    public static void connected() {
        if (_connected == 1) {
            return;
        }
        DeviceLog.debug("Unity Ads connectivity change: connected");
        ConnectivityMonitor.initConnectionStatus();
        Set<IConnectivityListener> set = _listeners;
        if (set != null) {
            Iterator iterator = set.iterator();
            while (iterator.hasNext()) {
                ((IConnectivityListener)iterator.next()).onConnected();
            }
        }
        ConnectivityMonitor.sendToWebview(ConnectivityEvent.CONNECTED, _wifi, _networkType);
    }

    /*
     * Exception decompiling
     */
    public static void connectionStatusChanged() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl40 : GETSTATIC : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public static void disconnected() {
        if (_connected == 0) {
            return;
        }
        _connected = 0;
        DeviceLog.debug("Unity Ads connectivity change: disconnected");
        Set<IConnectivityListener> set = _listeners;
        if (set != null) {
            Iterator iterator = set.iterator();
            while (iterator.hasNext()) {
                ((IConnectivityListener)iterator.next()).onDisconnected();
            }
        }
        ConnectivityMonitor.sendToWebview(ConnectivityEvent.DISCONNECTED, false, 0);
    }

    private static void initConnectionStatus() {
        ConnectivityManager connectivityManager = (ConnectivityManager)ClientProperties.getApplicationContext().getSystemService("connectivity");
        if (connectivityManager == null) {
            return;
        }
        NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
        if (networkInfo != null && networkInfo.isConnected()) {
            _connected = 1;
            int n2 = networkInfo.getType();
            boolean bl = false;
            if (n2 == 1) {
                bl = true;
            }
            _wifi = bl;
            if (!bl) {
                TelephonyManager telephonyManager = (TelephonyManager)ClientProperties.getApplicationContext().getSystemService("phone");
                try {
                    _networkType = telephonyManager.getNetworkType();
                    return;
                }
                catch (SecurityException securityException) {
                    DeviceLog.warning("Unity Ads was not able to get current network type due to missing permission");
                    return;
                }
            }
        } else {
            _connected = 0;
        }
    }

    public static void removeListener(IConnectivityListener iConnectivityListener) {
        Set<IConnectivityListener> set = _listeners;
        if (set == null) {
            return;
        }
        set.remove((Object)iConnectivityListener);
        ConnectivityMonitor.updateListeningStatus();
    }

    private static void sendToWebview(ConnectivityEvent connectivityEvent, boolean bl, int n2) {
        if (!_webappMonitoring) {
            return;
        }
        WebViewApp webViewApp = WebViewApp.getCurrentApp();
        if (webViewApp != null) {
            if (!webViewApp.isWebAppLoaded()) {
                return;
            }
            int n3 = 1.$SwitchMap$com$unity3d$services$core$connectivity$ConnectivityEvent[connectivityEvent.ordinal()];
            if (n3 != 1) {
                if (n3 != 2) {
                    if (n3 != 3) {
                        return;
                    }
                    if (bl) {
                        WebViewEventCategory webViewEventCategory = WebViewEventCategory.CONNECTIVITY;
                        ConnectivityEvent connectivityEvent2 = ConnectivityEvent.NETWORK_CHANGE;
                        Object[] arrobject = new Object[]{bl, 0};
                        webViewApp.sendEvent(webViewEventCategory, (Enum)connectivityEvent2, arrobject);
                        return;
                    }
                    WebViewEventCategory webViewEventCategory = WebViewEventCategory.CONNECTIVITY;
                    ConnectivityEvent connectivityEvent3 = ConnectivityEvent.NETWORK_CHANGE;
                    Object[] arrobject = new Object[]{bl, n2};
                    webViewApp.sendEvent(webViewEventCategory, (Enum)connectivityEvent3, arrobject);
                    return;
                }
                webViewApp.sendEvent(WebViewEventCategory.CONNECTIVITY, (Enum)ConnectivityEvent.DISCONNECTED, new Object[0]);
                return;
            }
            if (bl) {
                WebViewEventCategory webViewEventCategory = WebViewEventCategory.CONNECTIVITY;
                ConnectivityEvent connectivityEvent4 = ConnectivityEvent.CONNECTED;
                Object[] arrobject = new Object[]{bl, 0};
                webViewApp.sendEvent(webViewEventCategory, (Enum)connectivityEvent4, arrobject);
                return;
            }
            WebViewEventCategory webViewEventCategory = WebViewEventCategory.CONNECTIVITY;
            ConnectivityEvent connectivityEvent5 = ConnectivityEvent.CONNECTED;
            Object[] arrobject = new Object[]{bl, n2};
            webViewApp.sendEvent(webViewEventCategory, (Enum)connectivityEvent5, arrobject);
        }
    }

    public static void setConnectionMonitoring(boolean bl) {
        _webappMonitoring = bl;
        ConnectivityMonitor.updateListeningStatus();
    }

    private static void startListening() {
        if (_listening) {
            return;
        }
        _listening = true;
        ConnectivityMonitor.initConnectionStatus();
        if (Build.VERSION.SDK_INT < 21) {
            ConnectivityChangeReceiver.register();
            return;
        }
        ConnectivityNetworkCallback.register();
    }

    public static void stopAll() {
        _listeners = null;
        _webappMonitoring = false;
        ConnectivityMonitor.updateListeningStatus();
    }

    private static void stopListening() {
        if (!_listening) {
            return;
        }
        _listening = false;
        if (Build.VERSION.SDK_INT < 21) {
            ConnectivityChangeReceiver.unregister();
            return;
        }
        ConnectivityNetworkCallback.unregister();
    }

    private static void updateListeningStatus() {
        Set<IConnectivityListener> set;
        if (!_webappMonitoring && ((set = _listeners) == null || set.isEmpty())) {
            ConnectivityMonitor.stopListening();
            return;
        }
        ConnectivityMonitor.startListening();
    }

}

