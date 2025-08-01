/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.mediation.adapter.listeners.MaxAdapterListener
 *  java.lang.Object
 */
package com.applovin.mediation.adapter.listeners;

import android.os.Bundle;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;

public interface MaxInterstitialAdapterListener
extends MaxAdapterListener {
    public void onInterstitialAdClicked();

    public void onInterstitialAdClicked(Bundle var1);

    public void onInterstitialAdDisplayFailed(MaxAdapterError var1);

    public void onInterstitialAdDisplayFailed(MaxAdapterError var1, Bundle var2);

    public void onInterstitialAdDisplayed();

    public void onInterstitialAdDisplayed(Bundle var1);

    public void onInterstitialAdHidden();

    public void onInterstitialAdHidden(Bundle var1);

    public void onInterstitialAdLoadFailed(MaxAdapterError var1);

    public void onInterstitialAdLoaded();

    public void onInterstitialAdLoaded(Bundle var1);
}

