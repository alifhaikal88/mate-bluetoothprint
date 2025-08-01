/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.ConnectivityManager
 *  android.net.NetworkInfo
 *  android.net.NetworkInfo$State
 *  android.telephony.TelephonyManager
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.preload.geckox.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.bykv.vk.openvk.preload.geckox.h.b;

public final class h {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(Context context) {
        int n2;
        try {
            NetworkInfo.State state;
            ConnectivityManager connectivityManager = (ConnectivityManager)context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return "unknow";
            }
            NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
            if (networkInfo == null) return "unknow";
            if (!networkInfo.isAvailable()) {
                return "unknow";
            }
            NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(1);
            if (networkInfo2 != null && (state = networkInfo2.getState()) != null) {
                if (state == NetworkInfo.State.CONNECTED) return "WIFI";
                if (state == NetworkInfo.State.CONNECTING) {
                    return "WIFI";
                }
            }
            n2 = ((TelephonyManager)context.getSystemService("phone")).getNetworkType();
        }
        catch (Throwable throwable) {
            b.a("gecko-debug-tag", "getNetworkState:", throwable);
            return "null";
        }
        switch (n2) {
            default: {
                return "unknow";
            }
            case 13: {
                return "4G";
            }
            case 3: 
            case 5: 
            case 6: 
            case 8: 
            case 9: 
            case 10: 
            case 12: 
            case 14: 
            case 15: {
                return "3G";
            }
            case 1: 
            case 2: 
            case 4: 
            case 7: 
            case 11: 
        }
        return "2G";
    }
}

