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

public interface ISDemandOnlyBannerListener {
    public void onBannerAdClicked(String var1);

    public void onBannerAdLeftApplication(String var1);

    public void onBannerAdLoadFailed(String var1, IronSourceError var2);

    public void onBannerAdLoaded(String var1);

    public void onBannerAdShown(String var1);
}

