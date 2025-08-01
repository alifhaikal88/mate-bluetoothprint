/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.out.MBridgeIds
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.out;

import com.mbridge.msdk.out.MBridgeIds;

public interface InterstitialListener {
    public void onInterstitialAdClick(MBridgeIds var1);

    public void onInterstitialClosed(MBridgeIds var1);

    public void onInterstitialLoadFail(MBridgeIds var1, String var2);

    public void onInterstitialLoadSuccess(MBridgeIds var1);

    public void onInterstitialShowFail(MBridgeIds var1, String var2);

    public void onInterstitialShowSuccess(MBridgeIds var1);
}

