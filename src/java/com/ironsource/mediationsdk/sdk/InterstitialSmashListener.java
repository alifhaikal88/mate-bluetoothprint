/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  java.lang.Object
 */
package com.ironsource.mediationsdk.sdk;

import com.ironsource.mediationsdk.logger.IronSourceError;

public interface InterstitialSmashListener {
    public void onInterstitialAdClicked();

    public void onInterstitialAdClosed();

    public void onInterstitialAdLoadFailed(IronSourceError var1);

    public void onInterstitialAdOpened();

    public void onInterstitialAdReady();

    public void onInterstitialAdShowFailed(IronSourceError var1);

    public void onInterstitialAdShowSucceeded();

    public void onInterstitialAdVisible();

    public void onInterstitialInitFailed(IronSourceError var1);

    public void onInterstitialInitSuccess();
}

