/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk;

public interface CustomEventInterstitialListener {
    public void onInterstitialClicked();

    public void onInterstitialDismissed();

    public void onInterstitialImpression();

    public void onInterstitialShowFail();

    public void onInterstitialShown();

    public void onLeaveApplication();
}

