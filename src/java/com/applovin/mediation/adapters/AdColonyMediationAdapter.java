/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.content.Context
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.view.View
 *  com.adcolony.sdk.AdColonyAppOptions
 *  com.adcolony.sdk.AdColonyInterstitialListener
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.sdk.AppLovinSdk
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.mediation.adapters;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyAdSize;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.AdColonyAdViewListener;
import com.adcolony.sdk.AdColonyAppOptions;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.AdColonyInterstitialListener;
import com.adcolony.sdk.AdColonyReward;
import com.adcolony.sdk.AdColonyRewardListener;
import com.adcolony.sdk.AdColonySignalsListener;
import com.adcolony.sdk.AdColonyZone;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.sdk.AppLovinSdk;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

public class AdColonyMediationAdapter
extends MediationAdapterBase
implements MaxSignalProvider,
MaxInterstitialAdapter,
MaxRewardedAdapter,
MaxAdViewAdapter {
    private static final AtomicBoolean initialized = new AtomicBoolean();
    private static MaxAdapter.InitializationStatus status;
    private AdColonyAdView loadedAdViewAd;
    private AdColonyInterstitial loadedInterstitialAd;
    private AdColonyInterstitial loadedRewardedAd;

    public AdColonyMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    private AdColonyAppOptions getOptions(MaxAdapterParameters maxAdapterParameters) {
        String string2;
        Boolean bl;
        Bundle bundle = maxAdapterParameters.getServerParameters();
        AdColonyAppOptions adColonyAppOptions = new AdColonyAppOptions();
        adColonyAppOptions.setTestModeEnabled(maxAdapterParameters.isTesting());
        adColonyAppOptions.setMediationNetwork("AppLovin", AppLovinSdk.VERSION);
        Boolean bl2 = this.getPrivacySetting("hasUserConsent", maxAdapterParameters);
        String string3 = "1";
        if (bl2 != null) {
            String string4 = bl2 != false ? string3 : "0";
            adColonyAppOptions.setPrivacyConsentString("GDPR", string4);
        }
        if (AppLovinSdk.VERSION_CODE >= 91100) {
            Boolean bl3 = this.getPrivacySetting("isDoNotSell", maxAdapterParameters);
            if (bl3 != null) {
                adColonyAppOptions.setPrivacyFrameworkRequired("CCPA", true);
                if (bl3.booleanValue()) {
                    string3 = "0";
                }
                adColonyAppOptions.setPrivacyConsentString("CCPA", string3);
            } else {
                adColonyAppOptions.setPrivacyFrameworkRequired("CCPA", false);
            }
        }
        if ((bl = this.getPrivacySetting("isAgeRestrictedUser", maxAdapterParameters)) != null) {
            adColonyAppOptions.setPrivacyFrameworkRequired("COPPA", bl.booleanValue());
        }
        if (maxAdapterParameters instanceof MaxAdapterResponseParameters && !TextUtils.isEmpty((CharSequence)(string2 = ((MaxAdapterResponseParameters)maxAdapterParameters).getBidResponse()))) {
            adColonyAppOptions.setOption("adm", string2);
        }
        if (bundle.containsKey("app_orientation")) {
            adColonyAppOptions.setAppOrientation(bundle.getInt("app_orientation"));
        }
        if (bundle.containsKey("app_version")) {
            adColonyAppOptions.setAppVersion(bundle.getString("app_version"));
        }
        if (bundle.containsKey("keep_screen_on")) {
            adColonyAppOptions.setKeepScreenOn(bundle.getBoolean("keep_screen_on"));
        }
        if (bundle.containsKey("multi_window_enabled")) {
            adColonyAppOptions.setMultiWindowEnabled(bundle.getBoolean("multi_window_enabled"));
        }
        if (bundle.containsKey("origin_store")) {
            adColonyAppOptions.setOriginStore(bundle.getString("origin_store"));
        }
        if (bundle.containsKey("requested_ad_orientation")) {
            adColonyAppOptions.setRequestedAdOrientation(bundle.getInt("requested_ad_orientation"));
        }
        if (bundle.containsKey("plugin") && bundle.containsKey("plugin_version")) {
            adColonyAppOptions.setPlugin(bundle.getString("plugin"), bundle.getString("plugin_version"));
        }
        if (bundle.containsKey("user_id")) {
            adColonyAppOptions.setUserID(bundle.getString("user_id"));
        }
        return adColonyAppOptions;
    }

    private Boolean getPrivacySetting(String string2, MaxAdapterParameters maxAdapterParameters) {
        try {
            Boolean bl = (Boolean)maxAdapterParameters.getClass().getMethod(string2, new Class[0]).invoke((Object)maxAdapterParameters, new Object[0]);
            return bl;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error getting privacy setting ");
            stringBuilder.append(string2);
            stringBuilder.append(" with exception: ");
            this.log(stringBuilder.toString(), exception);
            if (AppLovinSdk.VERSION_CODE >= 9140000) {
                return null;
            }
            return false;
        }
    }

    private boolean isAdColonyConfigured() {
        return true ^ AdColony.getSDKVersion().isEmpty();
    }

    private AdColonyAdSize sizeFromAdFormat(MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.BANNER) {
            return AdColonyAdSize.BANNER;
        }
        if (maxAdFormat == MaxAdFormat.LEADER) {
            return AdColonyAdSize.LEADERBOARD;
        }
        if (maxAdFormat == MaxAdFormat.MREC) {
            return AdColonyAdSize.MEDIUM_RECTANGLE;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid ad format: ");
        stringBuilder.append((Object)maxAdFormat);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    @Override
    public void collectSignal(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, final MaxSignalCollectionListener maxSignalCollectionListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Collecting signal for ");
        stringBuilder.append((Object)maxAdapterSignalCollectionParameters.getAdFormat());
        stringBuilder.append(" ad...");
        this.log(stringBuilder.toString());
        AdColony.setAppOptions(this.getOptions(maxAdapterSignalCollectionParameters));
        AdColony.collectSignals(new AdColonySignalsListener(){

            @Override
            public void onFailure() {
                AdColonyMediationAdapter.this.log("Signal collection failed");
                maxSignalCollectionListener.onSignalCollectionFailed("AdColony has not yet been configured or there was an error parsing data");
            }

            @Override
            public void onSuccess(String string2) {
                AdColonyMediationAdapter.this.log("Signal collection successful");
                maxSignalCollectionListener.onSignalCollected(string2);
            }
        });
    }

    @Override
    public String getAdapterVersion() {
        return "4.8.0.4";
    }

    @Override
    public String getSdkVersion() {
        return AdColony.getSDKVersion();
    }

    @Override
    public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, MaxAdapter.OnCompletionListener onCompletionListener) {
        if (initialized.compareAndSet(false, true)) {
            status = MaxAdapter.InitializationStatus.INITIALIZING;
            String string2 = maxAdapterInitializationParameters.getServerParameters().getString("app_id");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Initializing AdColony SDK with app id: ");
            stringBuilder.append(string2);
            stringBuilder.append("...");
            this.log(stringBuilder.toString());
            AdColonyAppOptions adColonyAppOptions = this.getOptions(maxAdapterInitializationParameters);
            Application application = activity != null ? activity.getApplication() : (Application)this.getApplicationContext();
            MaxAdapter.InitializationStatus initializationStatus = AdColony.configure(application, adColonyAppOptions, string2) ? MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS : MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
            status = initializationStatus;
        }
        onCompletionListener.onCompletion(status, null);
    }

    @Override
    public void loadAdViewAd(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity, MaxAdViewAdapterListener maxAdViewAdapterListener) {
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        String string3 = maxAdapterResponseParameters.getBidResponse();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string4 = TextUtils.isEmpty((CharSequence)string3) ? "bidding " : "";
        stringBuilder.append(string4);
        stringBuilder.append(maxAdFormat.getLabel());
        stringBuilder.append(" ad for zone id ");
        stringBuilder.append(string2);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        if (!this.isAdColonyConfigured()) {
            this.log("AdColony SDK is not initialized");
            maxAdViewAdapterListener.onAdViewAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
            return;
        }
        AdColony.setAppOptions(this.getOptions(maxAdapterResponseParameters));
        AdColony.requestAdView(string2, new AdViewAdListener(maxAdFormat, maxAdViewAdapterListener), this.sizeFromAdFormat(maxAdFormat));
    }

    @Override
    public void loadInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        String string3 = maxAdapterResponseParameters.getBidResponse();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string4 = TextUtils.isEmpty((CharSequence)string3) ? "bidding " : "";
        stringBuilder.append(string4);
        stringBuilder.append(" interstitial ad for zone id ");
        stringBuilder.append(string2);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        if (!this.isAdColonyConfigured()) {
            this.log("AdColony SDK is not initialized");
            maxInterstitialAdapterListener.onInterstitialAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
            return;
        }
        AdColony.setAppOptions(this.getOptions(maxAdapterResponseParameters));
        AdColony.requestInterstitial(string2, new InterstitialListener(maxInterstitialAdapterListener));
    }

    @Override
    public void loadRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        String string3 = maxAdapterResponseParameters.getBidResponse();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string4 = TextUtils.isEmpty((CharSequence)string3) ? "bidding " : "";
        stringBuilder.append(string4);
        stringBuilder.append(" rewarded ad for zone id ");
        stringBuilder.append(string2);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        if (!this.isAdColonyConfigured()) {
            this.log("AdColony SDK is not initialized");
            maxRewardedAdapterListener.onRewardedAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
            return;
        }
        AdColony.setAppOptions(this.getOptions(maxAdapterResponseParameters));
        RewardedAdListener rewardedAdListener = new RewardedAdListener(maxRewardedAdapterListener);
        AdColony.setRewardListener(rewardedAdListener);
        AdColony.requestInterstitial(string2, rewardedAdListener);
    }

    @Override
    public void onDestroy() {
        AdColonyAdView adColonyAdView;
        AdColonyInterstitial adColonyInterstitial;
        AdColonyInterstitial adColonyInterstitial2 = this.loadedInterstitialAd;
        if (adColonyInterstitial2 != null) {
            adColonyInterstitial2.destroy();
            this.loadedInterstitialAd = null;
        }
        if ((adColonyInterstitial = this.loadedRewardedAd) != null) {
            adColonyInterstitial.destroy();
            this.loadedRewardedAd = null;
        }
        if ((adColonyAdView = this.loadedAdViewAd) != null) {
            adColonyAdView.destroy();
            this.loadedAdViewAd = null;
        }
    }

    @Override
    public void showInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        this.log("Showing interstitial ad...");
        AdColonyInterstitial adColonyInterstitial = this.loadedInterstitialAd;
        if (adColonyInterstitial == null) {
            this.log("Interstitial ad not ready");
            maxInterstitialAdapterListener.onInterstitialAdDisplayFailed(new MaxAdapterError(-4205, "Ad Display Failed", 0, "Interstitial ad not ready"));
            return;
        }
        if (adColonyInterstitial.isExpired()) {
            this.log("Interstitial ad is expired");
            maxInterstitialAdapterListener.onInterstitialAdDisplayFailed(MaxAdapterError.AD_EXPIRED);
            return;
        }
        if (!this.loadedInterstitialAd.show()) {
            this.log("Interstitial ad failed to display");
            maxInterstitialAdapterListener.onInterstitialAdDisplayFailed(new MaxAdapterError(-4205, "Ad Display Failed", 0, "Interstitial ad failed to display"));
        }
    }

    @Override
    public void showRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        this.log("Showing rewarded ad...");
        AdColonyInterstitial adColonyInterstitial = this.loadedRewardedAd;
        if (adColonyInterstitial == null) {
            this.log("Rewarded ad not ready");
            maxRewardedAdapterListener.onRewardedAdDisplayFailed(new MaxAdapterError(-4205, "Ad Display Failed", 0, "Rewarded ad not ready"));
            return;
        }
        if (adColonyInterstitial.isExpired()) {
            this.log("Rewarded ad is expired");
            maxRewardedAdapterListener.onRewardedAdDisplayFailed(MaxAdapterError.AD_EXPIRED);
            return;
        }
        this.configureReward(maxAdapterResponseParameters);
        if (!this.loadedRewardedAd.show()) {
            this.log("Rewarded ad failed to display");
            maxRewardedAdapterListener.onRewardedAdDisplayFailed(new MaxAdapterError(-4205, "Ad Display Failed"));
        }
    }

    private class AdViewAdListener
    extends AdColonyAdViewListener {
        private final MaxAdFormat adFormat;
        private final MaxAdViewAdapterListener listener;

        AdViewAdListener(MaxAdFormat maxAdFormat, MaxAdViewAdapterListener maxAdViewAdapterListener) {
            this.listener = maxAdViewAdapterListener;
            this.adFormat = maxAdFormat;
        }

        @Override
        public void onClicked(AdColonyAdView adColonyAdView) {
            AdColonyMediationAdapter adColonyMediationAdapter = AdColonyMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad clicked");
            adColonyMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdClicked();
        }

        @Override
        public void onLeftApplication(AdColonyAdView adColonyAdView) {
            AdColonyMediationAdapter adColonyMediationAdapter = AdColonyMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad left application");
            adColonyMediationAdapter.log(stringBuilder.toString());
        }

        @Override
        public void onRequestFilled(AdColonyAdView adColonyAdView) {
            AdColonyMediationAdapter adColonyMediationAdapter = AdColonyMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad loaded");
            adColonyMediationAdapter.log(stringBuilder.toString());
            AdColonyMediationAdapter.this.loadedAdViewAd = adColonyAdView;
            this.listener.onAdViewAdLoaded((View)AdColonyMediationAdapter.this.loadedAdViewAd);
        }

        @Override
        public void onRequestNotFilled(AdColonyZone adColonyZone) {
            AdColonyMediationAdapter adColonyMediationAdapter = AdColonyMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad failed to fill for zone: ");
            stringBuilder.append(adColonyZone.getZoneID());
            adColonyMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdLoadFailed(MaxAdapterError.NO_FILL);
        }

        @Override
        public void onShow(AdColonyAdView adColonyAdView) {
            AdColonyMediationAdapter adColonyMediationAdapter = AdColonyMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad shown");
            adColonyMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdDisplayed();
        }
    }

    private class InterstitialListener
    extends AdColonyInterstitialListener {
        private final MaxInterstitialAdapterListener listener;

        InterstitialListener(MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
            this.listener = maxInterstitialAdapterListener;
        }

        public void onClicked(AdColonyInterstitial adColonyInterstitial) {
            AdColonyMediationAdapter.this.log("Interstitial clicked");
            this.listener.onInterstitialAdClicked();
        }

        public void onClosed(AdColonyInterstitial adColonyInterstitial) {
            AdColonyMediationAdapter.this.log("Interstitial hidden");
            this.listener.onInterstitialAdHidden();
        }

        public void onExpiring(AdColonyInterstitial adColonyInterstitial) {
            AdColonyMediationAdapter adColonyMediationAdapter = AdColonyMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial expiring: ");
            stringBuilder.append(adColonyInterstitial.getZoneID());
            adColonyMediationAdapter.log(stringBuilder.toString());
        }

        public void onLeftApplication(AdColonyInterstitial adColonyInterstitial) {
            AdColonyMediationAdapter.this.log("Interstitial left application");
        }

        public void onOpened(AdColonyInterstitial adColonyInterstitial) {
            AdColonyMediationAdapter.this.log("Interstitial shown");
            this.listener.onInterstitialAdDisplayed();
        }

        public void onRequestFilled(AdColonyInterstitial adColonyInterstitial) {
            AdColonyMediationAdapter.this.log("Interstitial loaded");
            AdColonyMediationAdapter.this.loadedInterstitialAd = adColonyInterstitial;
            this.listener.onInterstitialAdLoaded();
        }

        public void onRequestNotFilled(AdColonyZone adColonyZone) {
            AdColonyMediationAdapter adColonyMediationAdapter = AdColonyMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial failed to fill for zone: ");
            stringBuilder.append(adColonyZone.getZoneID());
            adColonyMediationAdapter.log(stringBuilder.toString());
            this.listener.onInterstitialAdLoadFailed(MaxAdapterError.NO_FILL);
        }
    }

    private class RewardedAdListener
    extends AdColonyInterstitialListener
    implements AdColonyRewardListener {
        private boolean hasGrantedReward;
        private final MaxRewardedAdapterListener listener;

        RewardedAdListener(MaxRewardedAdapterListener maxRewardedAdapterListener) {
            this.listener = maxRewardedAdapterListener;
        }

        public void onClicked(AdColonyInterstitial adColonyInterstitial) {
            AdColonyMediationAdapter.this.log("Rewarded ad clicked");
            this.listener.onRewardedAdClicked();
        }

        public void onClosed(AdColonyInterstitial adColonyInterstitial) {
            this.listener.onRewardedAdVideoCompleted();
            if (this.hasGrantedReward || AdColonyMediationAdapter.this.shouldAlwaysRewardUser()) {
                MaxReward maxReward = AdColonyMediationAdapter.this.getReward();
                AdColonyMediationAdapter adColonyMediationAdapter = AdColonyMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded user with reward: ");
                stringBuilder.append((Object)maxReward);
                adColonyMediationAdapter.log(stringBuilder.toString());
                this.listener.onUserRewarded(maxReward);
            }
            AdColonyMediationAdapter.this.log("Rewarded ad hidden");
            this.listener.onRewardedAdHidden();
        }

        public void onExpiring(AdColonyInterstitial adColonyInterstitial) {
            AdColonyMediationAdapter adColonyMediationAdapter = AdColonyMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad expiring: ");
            stringBuilder.append(adColonyInterstitial.getZoneID());
            adColonyMediationAdapter.log(stringBuilder.toString());
        }

        public void onLeftApplication(AdColonyInterstitial adColonyInterstitial) {
            AdColonyMediationAdapter.this.log("Rewarded ad left application");
        }

        public void onOpened(AdColonyInterstitial adColonyInterstitial) {
            AdColonyMediationAdapter.this.log("Rewarded ad shown");
            this.listener.onRewardedAdDisplayed();
            this.listener.onRewardedAdVideoStarted();
        }

        public void onRequestFilled(AdColonyInterstitial adColonyInterstitial) {
            AdColonyMediationAdapter.this.log("Rewarded ad loaded");
            AdColonyMediationAdapter.this.loadedRewardedAd = adColonyInterstitial;
            this.listener.onRewardedAdLoaded();
        }

        public void onRequestNotFilled(AdColonyZone adColonyZone) {
            AdColonyMediationAdapter adColonyMediationAdapter = AdColonyMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad failed to fill for zone: ");
            stringBuilder.append(adColonyZone.getZoneID());
            adColonyMediationAdapter.log(stringBuilder.toString());
            this.listener.onRewardedAdLoadFailed(MaxAdapterError.NO_FILL);
        }

        @Override
        public void onReward(AdColonyReward adColonyReward) {
            if (adColonyReward.success()) {
                AdColonyMediationAdapter.this.log("Rewarded ad granted reward");
                this.hasGrantedReward = true;
                return;
            }
            AdColonyMediationAdapter.this.log("Rewarded ad did not grant reward");
        }
    }

}

