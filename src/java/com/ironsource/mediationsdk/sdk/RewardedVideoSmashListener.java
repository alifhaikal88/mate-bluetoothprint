/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  java.lang.Object
 */
package com.ironsource.mediationsdk.sdk;

import com.ironsource.mediationsdk.logger.IronSourceError;

public interface RewardedVideoSmashListener {
    public void onRewardedVideoAdClicked();

    public void onRewardedVideoAdClosed();

    public void onRewardedVideoAdEnded();

    public void onRewardedVideoAdOpened();

    public void onRewardedVideoAdRewarded();

    public void onRewardedVideoAdShowFailed(IronSourceError var1);

    public void onRewardedVideoAdStarted();

    public void onRewardedVideoAdVisible();

    public void onRewardedVideoAvailabilityChanged(boolean var1);

    public void onRewardedVideoInitFailed(IronSourceError var1);

    public void onRewardedVideoInitSuccess();

    public void onRewardedVideoLoadFailed(IronSourceError var1);

    public void onRewardedVideoLoadSuccess();
}

