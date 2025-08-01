/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  java.lang.Object
 */
package com.ironsource.mediationsdk.sdk;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;

public interface LevelPlayRewardedVideoManualListener
extends LevelPlayRewardedVideoBaseListener {
    public void onAdLoadFailed(IronSourceError var1);

    public void onAdReady(AdInfo var1);
}

