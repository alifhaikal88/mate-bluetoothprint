/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.ConnectivityManager
 *  android.net.NetworkInfo
 *  android.net.NetworkInfo$State
 *  android.util.Log
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bytedance.sdk.component.f.d;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

public class e {
    public static boolean a(Context context) {
        block7 : {
            ConnectivityManager connectivityManager;
            block6 : {
                connectivityManager = (ConnectivityManager)context.getSystemService("connectivity");
                if (connectivityManager != null) break block6;
                return false;
            }
            NetworkInfo[] arrnetworkInfo = connectivityManager.getAllNetworkInfo();
            if (arrnetworkInfo == null) break block7;
            int n2 = arrnetworkInfo.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                block8 : {
                    try {
                        NetworkInfo.State state;
                        NetworkInfo.State state2;
                        NetworkInfo networkInfo = arrnetworkInfo[i2];
                        if (networkInfo.getState() == NetworkInfo.State.CONNECTED || (state2 = networkInfo.getState()) == (state = NetworkInfo.State.CONNECTING)) break block8;
                    }
                    catch (Throwable throwable) {
                        Log.e((String)"ignored", (String)throwable.toString());
                        break;
                    }
                    continue;
                }
                return true;
            }
        }
        return false;
    }
}

