/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  java.lang.Object
 */
package com.applovin.mediation.adapter.listeners;

import android.os.Bundle;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.nativeAds.MaxNativeAd;

public interface MaxNativeAdAdapterListener
extends MaxAdapterListener {
    public void onNativeAdClicked();

    public void onNativeAdClicked(Bundle var1);

    public void onNativeAdDisplayed(Bundle var1);

    public void onNativeAdLoadFailed(MaxAdapterError var1);

    public void onNativeAdLoaded(MaxNativeAd var1, Bundle var2);
}

