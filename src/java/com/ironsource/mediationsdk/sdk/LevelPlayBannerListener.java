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

public interface LevelPlayBannerListener {
    public void onAdClicked(AdInfo var1);

    public void onAdLeftApplication(AdInfo var1);

    public void onAdLoadFailed(IronSourceError var1);

    public void onAdLoaded(AdInfo var1);

    public void onAdScreenDismissed(AdInfo var1);

    public void onAdScreenPresented(AdInfo var1);
}

