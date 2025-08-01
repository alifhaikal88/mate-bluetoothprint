/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Bundle
 *  android.view.View
 *  com.applovin.adview.AppLovinAdView
 *  com.applovin.adview.AppLovinAdViewDisplayErrorCode
 *  com.applovin.adview.AppLovinAdViewEventListener
 *  com.applovin.impl.sdk.AppLovinError
 *  com.applovin.impl.sdk.ad.i
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.adapter.MaxAdapterError
 *  com.applovin.mediation.adapters.AppLovinMediationAdapter
 *  com.applovin.sdk.AppLovinAd
 *  com.applovin.sdk.AppLovinAdClickListener
 *  com.applovin.sdk.AppLovinAdDisplayListener
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.safedk.android.internal.special.SpecialsBridge
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.mediation.adapters;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.i;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapters.AppLovinMediationAdapter;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.internal.special.SpecialsBridge;

public class AppLovinAdapterAdViewListener
implements AppLovinAdViewEventListener,
i,
AppLovinAdClickListener,
AppLovinAdDisplayListener {
    private final MaxAdFormat adFormat;
    private final MaxAdViewAdapterListener listener;
    private final AppLovinMediationAdapter parentAdapter;

    public AppLovinAdapterAdViewListener(AppLovinMediationAdapter appLovinMediationAdapter, MaxAdFormat maxAdFormat, MaxAdViewAdapterListener maxAdViewAdapterListener) {
        this.parentAdapter = appLovinMediationAdapter;
        this.adFormat = maxAdFormat;
        this.listener = maxAdViewAdapterListener;
    }

    public void adClicked(AppLovinAd appLovinAd) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.adFormat.getLabel());
        stringBuilder.append(" ad clicked");
        appLovinMediationAdapter.log(stringBuilder.toString());
        this.listener.onAdViewAdClicked(AppLovinMediationAdapter.getExtraInfo((AppLovinAd)appLovinAd));
    }

    public void adClosedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.adFormat.getLabel());
        stringBuilder.append(" ad collapsed");
        appLovinMediationAdapter.log(stringBuilder.toString());
        this.listener.onAdViewAdCollapsed();
    }

    public void adDisplayed(AppLovinAd appLovinAd) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.adFormat.getLabel());
        stringBuilder.append(" ad shown");
        appLovinMediationAdapter.log(stringBuilder.toString());
        this.listener.onAdViewAdDisplayed();
    }

    public void adFailedToDisplay(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, AppLovinAdViewDisplayErrorCode appLovinAdViewDisplayErrorCode) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.adFormat.getLabel());
        stringBuilder.append(" failed to display with error code: ");
        stringBuilder.append((Object)appLovinAdViewDisplayErrorCode);
        appLovinMediationAdapter.log(stringBuilder.toString());
        this.listener.onAdViewAdDisplayFailed(MaxAdapterError.UNSPECIFIED);
    }

    public void adHidden(AppLovinAd appLovinAd) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.adFormat.getLabel());
        stringBuilder.append(" ad hidden");
        appLovinMediationAdapter.log(stringBuilder.toString());
        this.listener.onAdViewAdHidden(AppLovinMediationAdapter.getExtraInfo((AppLovinAd)appLovinAd));
    }

    public void adLeftApplication(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.adFormat.getLabel());
        stringBuilder.append(" ad left application");
        appLovinMediationAdapter.log(stringBuilder.toString());
    }

    public void adOpenedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.adFormat.getLabel());
        stringBuilder.append(" ad expanded");
        appLovinMediationAdapter.log(stringBuilder.toString());
        this.listener.onAdViewAdExpanded();
    }

    public void adReceived(final AppLovinAd appLovinAd) {
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.adFormat.getLabel());
        stringBuilder.append(" ad loaded");
        appLovinMediationAdapter.log(stringBuilder.toString());
        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

            public void run() {
                AppLovinAdapterAdViewListener.access$000((AppLovinAdapterAdViewListener)AppLovinAdapterAdViewListener.this).loadedAdView = new AppLovinAdView(AppLovinAdapterAdViewListener.this.parentAdapter.getWrappingSdk(), appLovinAd.getSize(), AppLovinAdapterAdViewListener.this.parentAdapter.getApplicationContext());
                AppLovinAdapterAdViewListener.access$000((AppLovinAdapterAdViewListener)AppLovinAdapterAdViewListener.this).loadedAdView.setAdDisplayListener((AppLovinAdDisplayListener)AppLovinAdapterAdViewListener.this);
                AppLovinAdapterAdViewListener.access$000((AppLovinAdapterAdViewListener)AppLovinAdapterAdViewListener.this).loadedAdView.setAdClickListener((AppLovinAdClickListener)AppLovinAdapterAdViewListener.this);
                AppLovinAdapterAdViewListener.access$000((AppLovinAdapterAdViewListener)AppLovinAdapterAdViewListener.this).loadedAdView.setAdViewEventListener((AppLovinAdViewEventListener)AppLovinAdapterAdViewListener.this);
                AppLovinAdapterAdViewListener.this.listener.onAdViewAdLoaded((View)AppLovinAdapterAdViewListener.access$000((AppLovinAdapterAdViewListener)AppLovinAdapterAdViewListener.this).loadedAdView);
                SpecialsBridge.appLovinAdViewRenderAd((AppLovinAdView)AppLovinAdapterAdViewListener.access$000((AppLovinAdapterAdViewListener)AppLovinAdapterAdViewListener.this).loadedAdView, (AppLovinAd)appLovinAd);
            }
        });
    }

    public void failedToReceiveAd(int n2) {
        this.failedToReceiveAdV2(new AppLovinError(n2, ""));
    }

    public void failedToReceiveAdV2(AppLovinError appLovinError) {
        MaxAdapterError maxAdapterError = AppLovinMediationAdapter.toMaxError((AppLovinError)appLovinError);
        AppLovinMediationAdapter appLovinMediationAdapter = this.parentAdapter;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.adFormat.getLabel());
        stringBuilder.append(" ad failed to load with error: ");
        stringBuilder.append((Object)maxAdapterError);
        appLovinMediationAdapter.log(stringBuilder.toString());
        this.listener.onAdViewAdLoadFailed(maxAdapterError);
    }

}

