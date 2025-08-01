/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.sdk.RewardedVideoListener
 *  java.lang.Deprecated
 *  java.lang.Object
 */
package com.ironsource.mediationsdk.sdk;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.RewardedVideoListener;

@Deprecated
public interface RewardedVideoManualListener
extends RewardedVideoListener {
    @Deprecated
    public void onRewardedVideoAdLoadFailed(IronSourceError var1);

    @Deprecated
    public void onRewardedVideoAdReady();
}

