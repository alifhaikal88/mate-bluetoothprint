/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.net.ConnectivityManager
 *  android.net.Network
 *  android.net.NetworkCapabilities
 *  android.net.NetworkInfo
 *  android.os.PowerManager
 *  com.mbridge.msdk.playercommon.exoplayer2.util.Util
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.annotation.Annotation
 */
package com.mbridge.msdk.playercommon.exoplayer2.scheduler;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.PowerManager;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.lang.annotation.Annotation;

public final class Requirements {
    private static final int DEVICE_CHARGING = 16;
    private static final int DEVICE_IDLE = 8;
    public static final int NETWORK_TYPE_ANY = 1;
    private static final int NETWORK_TYPE_MASK = 7;
    public static final int NETWORK_TYPE_METERED = 4;
    public static final int NETWORK_TYPE_NONE = 0;
    public static final int NETWORK_TYPE_NOT_ROAMING = 3;
    private static final String[] NETWORK_TYPE_STRINGS;
    public static final int NETWORK_TYPE_UNMETERED = 2;
    private static final String TAG = "Requirements";
    private final int requirements;

    public Requirements(int n2) {
        this.requirements = n2;
    }

    public Requirements(int n2, boolean bl, boolean bl2) {
        int n3 = bl ? 16 : 0;
        int n4 = n2 | n3;
        int n5 = 0;
        if (bl2) {
            n5 = 8;
        }
        this(n4 | n5);
    }

    private boolean checkChargingRequirement(Context context) {
        boolean bl = this.isChargingRequired();
        boolean bl2 = true;
        if (!bl) {
            return bl2;
        }
        Intent intent = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intent == null) {
            return false;
        }
        int n2 = intent.getIntExtra("status", -1);
        if (n2 != 2) {
            if (n2 == 5) {
                return bl2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private boolean checkIdleRequirement(Context context) {
        if (!this.isIdleRequired()) {
            return true;
        }
        PowerManager powerManager = (PowerManager)context.getSystemService("power");
        return Util.SDK_INT >= 23 ? !powerManager.isDeviceIdleMode() : (Util.SDK_INT >= 20 ? !powerManager.isInteractive() : !powerManager.isScreenOn());
    }

    private static boolean checkInternetConnectivity(ConnectivityManager connectivityManager) {
        boolean bl;
        block6 : {
            block5 : {
                if (Util.SDK_INT < 23) {
                    return true;
                }
                Network network = connectivityManager.getActiveNetwork();
                if (network == null) {
                    Requirements.logd("No active network.");
                    return false;
                }
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                if (networkCapabilities == null) break block5;
                boolean bl2 = networkCapabilities.hasCapability(16);
                bl = false;
                if (bl2) break block6;
            }
            bl = true;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Network capability validated: ");
        stringBuilder.append(bl);
        Requirements.logd(stringBuilder.toString());
        return bl ^ true;
    }

    private boolean checkNetworkRequirements(Context context) {
        int n2 = this.getRequiredNetworkType();
        if (n2 == 0) {
            return true;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager)context.getSystemService("connectivity");
        NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
        if (networkInfo != null && networkInfo.isConnected()) {
            if (!Requirements.checkInternetConnectivity(connectivityManager)) {
                return false;
            }
            if (n2 == 1) {
                return true;
            }
            if (n2 == 3) {
                boolean bl = networkInfo.isRoaming();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Roaming: ");
                stringBuilder.append(bl);
                Requirements.logd(stringBuilder.toString());
                return bl ^ true;
            }
            boolean bl = Requirements.isActiveNetworkMetered(connectivityManager, networkInfo);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Metered network: ");
            stringBuilder.append(bl);
            Requirements.logd(stringBuilder.toString());
            if (n2 == 2) {
                return bl ^ true;
            }
            if (n2 == 4) {
                return bl;
            }
            throw new IllegalStateException();
        }
        Requirements.logd("No network info or no connection.");
        return false;
    }

    private static boolean isActiveNetworkMetered(ConnectivityManager connectivityManager, NetworkInfo networkInfo) {
        if (Util.SDK_INT >= 16) {
            return connectivityManager.isActiveNetworkMetered();
        }
        int n2 = networkInfo.getType();
        return n2 != 1 && n2 != 7 && n2 != 9;
    }

    private static void logd(String string) {
    }

    public final boolean checkRequirements(Context context) {
        return this.checkNetworkRequirements(context) && this.checkChargingRequirement(context) && this.checkIdleRequirement(context);
    }

    public final int getRequiredNetworkType() {
        return 7 & this.requirements;
    }

    public final int getRequirementsData() {
        return this.requirements;
    }

    public final boolean isChargingRequired() {
        return (16 & this.requirements) != 0;
    }

    public final boolean isIdleRequired() {
        return (8 & this.requirements) != 0;
    }

    public final String toString() {
        return super.toString();
    }

    public static @interface NetworkType {
    }

}

