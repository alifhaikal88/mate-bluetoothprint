/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.ViewGroup
 *  androidx.lifecycle.Lifecycle
 *  com.applovin.sdk.AppLovinAd
 *  com.applovin.sdk.AppLovinAdClickListener
 *  com.applovin.sdk.AppLovinAdDisplayListener
 *  com.applovin.sdk.AppLovinAdLoadListener
 *  com.applovin.sdk.AppLovinAdVideoPlaybackListener
 *  java.lang.Object
 */
package com.applovin.adview;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;

public interface AppLovinInterstitialAdDialog {
    public void setAdClickListener(AppLovinAdClickListener var1);

    public void setAdDisplayListener(AppLovinAdDisplayListener var1);

    public void setAdLoadListener(AppLovinAdLoadListener var1);

    public void setAdVideoPlaybackListener(AppLovinAdVideoPlaybackListener var1);

    public void show();

    public void showAndRender(AppLovinAd var1);

    public void showAndRender(AppLovinAd var1, ViewGroup var2, Lifecycle var3);
}

