/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.api.factory;

import android.util.Log;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;

public class SDKTypeConfig {
    private static ISDKTypeFactory a;

    public static ISDKTypeFactory getSdkTypeFactory() {
        Log.i((String)"SDKTypeConfig", (String)"getSdkTypeFactory: ");
        return a;
    }

    public static void setSdkTypeFactory(ISDKTypeFactory iSDKTypeFactory) {
        Log.i((String)"SDKTypeConfig", (String)"setSdkTypeFactory: ");
        a = iSDKTypeFactory;
    }
}

