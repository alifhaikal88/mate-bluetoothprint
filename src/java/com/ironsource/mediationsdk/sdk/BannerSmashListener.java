/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  java.lang.Object
 */
package com.ironsource.mediationsdk.sdk;

import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.logger.IronSourceError;

public interface BannerSmashListener {
    public void onBannerAdClicked();

    public void onBannerAdLeftApplication();

    public void onBannerAdLoadFailed(IronSourceError var1);

    public void onBannerAdLoaded(View var1, FrameLayout.LayoutParams var2);

    public void onBannerAdScreenDismissed();

    public void onBannerAdScreenPresented();

    public void onBannerAdShown();

    public void onBannerInitFailed(IronSourceError var1);

    public void onBannerInitSuccess();
}

