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
public interface BannerListener {
    @Deprecated
    public void onBannerAdClicked();

    @Deprecated
    public void onBannerAdLeftApplication();

    @Deprecated
    public void onBannerAdLoadFailed(IronSourceError var1);

    @Deprecated
    public void onBannerAdLoaded();

    @Deprecated
    public void onBannerAdScreenDismissed();

    @Deprecated
    public void onBannerAdScreenPresented();
}

