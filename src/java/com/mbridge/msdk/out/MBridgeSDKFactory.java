/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.system.a
 *  java.lang.Class
 *  java.lang.Object
 */
package com.mbridge.msdk.out;

import com.mbridge.msdk.system.a;

public class MBridgeSDKFactory {
    private static volatile a instance;

    private MBridgeSDKFactory() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static a getMBridgeSDK() {
        if (instance != null) return instance;
        Class<MBridgeSDKFactory> class_ = MBridgeSDKFactory.class;
        synchronized (MBridgeSDKFactory.class) {
            if (instance != null) return instance;
            instance = new a();
            // ** MonitorExit[var1] (shouldn't be in output)
            return instance;
        }
    }
}

