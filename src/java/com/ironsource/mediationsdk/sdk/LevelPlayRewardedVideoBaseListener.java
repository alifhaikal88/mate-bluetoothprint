/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.model.Placement
 *  java.lang.Object
 */
package com.ironsource.mediationsdk.sdk;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;

public interface LevelPlayRewardedVideoBaseListener {
    public void onAdClicked(Placement var1, AdInfo var2);

    public void onAdClosed(AdInfo var1);

    public void onAdOpened(AdInfo var1);

    public void onAdRewarded(Placement var1, AdInfo var2);

    public void onAdShowFailed(IronSourceError var1, AdInfo var2);
}

