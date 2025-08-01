/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.content.pm.PackageManager
 *  android.net.ConnectivityManager
 *  android.net.NetworkInfo
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.Timer
 *  java.util.TimerTask
 */
package com.splunk.mint;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.splunk.mint.Logger;
import com.splunk.mint.Mint;
import com.splunk.mint.Properties;
import java.util.Timer;
import java.util.TimerTask;

public class AutoFlushManager {
    private static AutoFlushManager autoFlushManager;
    private TimerTask checkNetworkTask;
    private long lastFlushTime;
    private NetworkChangeReceiver networkChangeReceiver;
    private Timer timer;

    private AutoFlushManager() {
        block3 : {
            this.networkChangeReceiver = new NetworkChangeReceiver();
            this.lastFlushTime = 0L;
            this.timer = new Timer();
            this.checkNetworkTask = new TimerTask(){

                public void run() {
                    AutoFlushManager.this.flushIfNeeded();
                }
            };
            try {
                Application application = Mint.getApplication();
                if (application.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", Properties.APP_PACKAGE) == 0) {
                    this.scheduleTimerTask();
                    application.registerReceiver((BroadcastReceiver)this.networkChangeReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    return;
                }
            }
            catch (Exception exception) {
                if (!Mint.DEBUG) break block3;
                Logger.logWarning("Can not register Network Change Receiver.");
                exception.printStackTrace();
            }
        }
    }

    private boolean checkNetwork() {
        return Properties.hecEnabled || this.isConnected() != false;
    }

    private void flushIfNeeded() {
        long l = System.currentTimeMillis();
        if (this.isNeedAutoFlush(l)) {
            this.lastFlushTime = l;
            Mint.flush();
        }
    }

    static void initialize() {
        Class<AutoFlushManager> class_ = AutoFlushManager.class;
        synchronized (AutoFlushManager.class) {
            if (autoFlushManager == null) {
                if (Mint.getApplication() != null) {
                    autoFlushManager = new AutoFlushManager();
                } else if (Mint.DEBUG) {
                    Logger.logWarning("Can not initial AutoFlushManager, application is null.");
                }
            }
            // ** MonitorExit[var1] (shouldn't be in output)
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Boolean isConnected() {
        try {
            NetworkInfo networkInfo = ((ConnectivityManager)Mint.getApplication().getSystemService("connectivity")).getActiveNetworkInfo();
            boolean bl = networkInfo != null && networkInfo.isConnected();
            return bl;
        }
        catch (Exception exception) {
            if (!Mint.DEBUG) return false;
            Logger.logWarning("Can not get Network info.");
            exception.printStackTrace();
            return false;
        }
    }

    private boolean isNeedAutoFlush(Long l) {
        return l - this.lastFlushTime >= (long)(-100 + Properties.autoFlushInterval) && this.checkNetwork();
    }

    private void scheduleTimerTask() {
        try {
            this.timer.scheduleAtFixedRate(this.checkNetworkTask, (long)Properties.autoFlushInterval, (long)Properties.autoFlushInterval);
            return;
        }
        catch (Exception exception) {
            if (Mint.DEBUG) {
                exception.printStackTrace();
            }
            return;
        }
    }

    class NetworkChangeReceiver
    extends BroadcastReceiver {
        NetworkChangeReceiver() {
        }

        public void onReceive(Context context, Intent intent) {
            AutoFlushManager.this.flushIfNeeded();
        }
    }

}

