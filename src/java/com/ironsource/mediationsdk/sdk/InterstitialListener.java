/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  java.lang.Deprecated
 *  java.lang.Object
 */
package com.ironsource.mediationsdk.sdk;

import com.ironsource.mediationsdk.logger.IronSourceError;

@Deprecated
public interface InterstitialListener {
    @Deprecated
    public void onInterstitialAdClicked();

    @Deprecated
    public void onInterstitialAdClosed();

    @Deprecated
    public void onInterstitialAdLoadFailed(IronSourceError var1);

    @Deprecated
    public void onInterstitialAdOpened();

    @Deprecated
    public void onInterstitialAdReady();

    @Deprecated
    public void onInterstitialAdShowFailed(IronSourceError var1);

    @Deprecated
    public void onInterstitialAdShowSucceeded();
}

