/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.Placement
 *  java.lang.Deprecated
 *  java.lang.Object
 */
package com.ironsource.mediationsdk.sdk;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;

@Deprecated
public interface RewardedVideoListener {
    @Deprecated
    public void onRewardedVideoAdClicked(Placement var1);

    @Deprecated
    public void onRewardedVideoAdClosed();

    @Deprecated
    public void onRewardedVideoAdEnded();

    @Deprecated
    public void onRewardedVideoAdOpened();

    @Deprecated
    public void onRewardedVideoAdRewarded(Placement var1);

    @Deprecated
    public void onRewardedVideoAdShowFailed(IronSourceError var1);

    @Deprecated
    public void onRewardedVideoAdStarted();

    @Deprecated
    public void onRewardedVideoAvailabilityChanged(boolean var1);
}

