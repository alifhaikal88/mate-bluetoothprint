/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  java.lang.Object
 *  java.lang.String
 */
package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mediationsdk.logger.IronSourceError;

public interface ISDemandOnlyRewardedVideoListener {
    public void onRewardedVideoAdClicked(String var1);

    public void onRewardedVideoAdClosed(String var1);

    public void onRewardedVideoAdLoadFailed(String var1, IronSourceError var2);

    public void onRewardedVideoAdLoadSuccess(String var1);

    public void onRewardedVideoAdOpened(String var1);

    public void onRewardedVideoAdRewarded(String var1);

    public void onRewardedVideoAdShowFailed(String var1, IronSourceError var2);
}

