/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.net.Uri
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.widget.Button
 *  android.widget.FrameLayout
 *  android.widget.ImageView
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxReward
 *  com.applovin.mediation.adapter.MaxAdViewAdapter
 *  com.applovin.mediation.adapter.MaxAdapter
 *  com.applovin.mediation.adapter.MaxAdapter$InitializationStatus
 *  com.applovin.mediation.adapter.MaxAdapter$OnCompletionListener
 *  com.applovin.mediation.adapter.MaxAdapterError
 *  com.applovin.mediation.adapter.MaxInterstitialAdapter
 *  com.applovin.mediation.adapter.MaxRewardedAdapter
 *  com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
 *  com.applovin.mediation.adapter.parameters.MaxAdapterParameters
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters
 *  com.applovin.mediation.adapters.MediationAdapterBase
 *  com.applovin.mediation.nativeAds.MaxNativeAd
 *  com.applovin.mediation.nativeAds.MaxNativeAd$Builder
 *  com.applovin.mediation.nativeAds.MaxNativeAd$MaxNativeAdImage
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.vungle.ads.AdConfig
 *  com.vungle.ads.BannerAd
 *  com.vungle.ads.BannerAdListener
 *  com.vungle.ads.BannerAdSize
 *  com.vungle.ads.BannerView
 *  com.vungle.ads.BaseAd
 *  com.vungle.ads.BaseAdListener
 *  com.vungle.ads.BuildConfig
 *  com.vungle.ads.InitializationListener
 *  com.vungle.ads.InterstitialAd
 *  com.vungle.ads.InterstitialAdListener
 *  com.vungle.ads.NativeAd
 *  com.vungle.ads.NativeAdListener
 *  com.vungle.ads.RewardedAd
 *  com.vungle.ads.RewardedAdListener
 *  com.vungle.ads.VungleAds
 *  com.vungle.ads.VungleAds$WrapperFramework
 *  com.vungle.ads.VungleError
 *  com.vungle.ads.VunglePrivacySettings
 *  dalvik.annotation.MethodParameters
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.mediation.adapters;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BannerAd;
import com.vungle.ads.BannerAdListener;
import com.vungle.ads.BannerAdSize;
import com.vungle.ads.BannerView;
import com.vungle.ads.BaseAd;
import com.vungle.ads.BaseAdListener;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.InterstitialAd;
import com.vungle.ads.InterstitialAdListener;
import com.vungle.ads.NativeAd;
import com.vungle.ads.NativeAdListener;
import com.vungle.ads.RewardedAd;
import com.vungle.ads.RewardedAdListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
import com.vungle.ads.VunglePrivacySettings;
import com.vungle.ads.internal.ui.view.MediaView;
import dalvik.annotation.MethodParameters;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class VungleMediationAdapter
extends MediationAdapterBase
implements MaxSignalProvider,
MaxInterstitialAdapter,
MaxRewardedAdapter,
MaxAdViewAdapter {
    private static MaxAdapter.InitializationStatus initializationStatus;
    private static final AtomicBoolean initialized;
    private InterstitialAd appOpenAd;
    private BannerAd bannerAd;
    private InterstitialAd interstitialAd;
    private NativeAd nativeAd;
    private RewardedAd rewardedAd;

    static {
        initialized = new AtomicBoolean();
    }

    @MethodParameters(accessFlags={16}, names={"sdk"})
    public VungleMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    @MethodParameters(accessFlags={16}, names={"maxNativeAdView"})
    private List<View> getClickableViews(MaxNativeAdView maxNativeAdView) {
        Object object;
        ArrayList arrayList = new ArrayList(6);
        if (maxNativeAdView.getTitleTextView() != null) {
            arrayList.add((Object)maxNativeAdView.getTitleTextView());
        }
        if (maxNativeAdView.getAdvertiserTextView() != null) {
            arrayList.add((Object)maxNativeAdView.getAdvertiserTextView());
        }
        if (maxNativeAdView.getBodyTextView() != null) {
            arrayList.add((Object)maxNativeAdView.getBodyTextView());
        }
        if (maxNativeAdView.getCallToActionButton() != null) {
            arrayList.add((Object)maxNativeAdView.getCallToActionButton());
        }
        if (maxNativeAdView.getIconImageView() != null) {
            arrayList.add((Object)maxNativeAdView.getIconImageView());
        }
        if ((object = AppLovinSdk.VERSION_CODE >= 11000000 ? maxNativeAdView.getMediaContentViewGroup() : maxNativeAdView.getMediaContentView()) != null) {
            arrayList.add(object);
        }
        return arrayList;
    }

    @MethodParameters(accessFlags={0}, names={"activity"})
    private Context getContext(Activity activity) {
        if (activity != null) {
            return activity.getApplicationContext();
        }
        return this.getApplicationContext();
    }

    @MethodParameters(accessFlags={16}, names={"vungleError"})
    private static MaxAdapterError toMaxError(VungleError vungleError) {
        int n2 = vungleError.getCode();
        MaxAdapterError maxAdapterError = MaxAdapterError.UNSPECIFIED;
        switch (n2) {
            default: {
                break;
            }
            case 10047: {
                maxAdapterError = MaxAdapterError.TIMEOUT;
                break;
            }
            case 10031: 
            case 10032: {
                maxAdapterError = MaxAdapterError.WEBVIEW_ERROR;
                break;
            }
            case 10014: {
                maxAdapterError = MaxAdapterError.SERVER_ERROR;
                break;
            }
            case 10011: 
            case 10020: 
            case 10024: 
            case 10033: 
            case 10038: {
                maxAdapterError = MaxAdapterError.NO_CONNECTION;
                break;
            }
            case 10009: {
                maxAdapterError = MaxAdapterError.NOT_INITIALIZED;
                break;
            }
            case 10008: 
            case 10015: 
            case 10042: {
                maxAdapterError = MaxAdapterError.INVALID_LOAD_STATE;
                break;
            }
            case 10001: {
                maxAdapterError = MaxAdapterError.NO_FILL;
                break;
            }
            case 304: {
                maxAdapterError = MaxAdapterError.AD_EXPIRED;
                break;
            }
            case 113: 
            case 130: 
            case 3001: 
            case 10010: 
            case 10040: 
            case 10041: {
                maxAdapterError = MaxAdapterError.INTERNAL_ERROR;
                break;
            }
            case 2: 
            case 10003: 
            case 10013: 
            case 10019: 
            case 10028: 
            case 10034: 
            case 10035: 
            case 10045: {
                maxAdapterError = MaxAdapterError.INVALID_CONFIGURATION;
                break;
            }
            case 0: {
                maxAdapterError = MaxAdapterError.UNSPECIFIED;
            }
        }
        return new MaxAdapterError(maxAdapterError.getErrorCode(), maxAdapterError.getErrorMessage(), n2, vungleError.getLocalizedMessage());
    }

    @MethodParameters(accessFlags={16}, names={"parameters"})
    private void updateUserPrivacySettings(MaxAdapterParameters maxAdapterParameters) {
        Boolean bl;
        Boolean bl2;
        Boolean bl3 = maxAdapterParameters.hasUserConsent();
        if (bl3 != null) {
            VunglePrivacySettings.setGDPRStatus((boolean)bl3, (String)"");
        }
        if ((bl = maxAdapterParameters.isDoNotSell()) != null) {
            VunglePrivacySettings.setCCPAStatus((boolean)(true ^ bl));
        }
        if ((bl2 = maxAdapterParameters.isAgeRestrictedUser()) != null) {
            VunglePrivacySettings.setCOPPAStatus((boolean)bl2);
        }
    }

    @MethodParameters(accessFlags={16}, names={"adFormat"})
    private static BannerAdSize vungleAdSize(MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.BANNER) {
            return BannerAdSize.BANNER;
        }
        if (maxAdFormat == MaxAdFormat.LEADER) {
            return BannerAdSize.BANNER_LEADERBOARD;
        }
        if (maxAdFormat == MaxAdFormat.MREC) {
            return BannerAdSize.VUNGLE_MREC;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unsupported ad view ad format: ");
        stringBuilder.append(maxAdFormat.getLabel());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "callback"})
    @Override
    public void collectSignal(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, MaxSignalCollectionListener maxSignalCollectionListener) {
        this.log("Collecting signal...");
        this.updateUserPrivacySettings((MaxAdapterParameters)maxAdapterSignalCollectionParameters);
        maxSignalCollectionListener.onSignalCollected(VungleAds.getBiddingToken((Context)this.getContext(activity)));
    }

    public String getAdapterVersion() {
        return "7.0.0.0";
    }

    public String getSdkVersion() {
        return this.getVersionString(BuildConfig.class, "VERSION_NAME");
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "onCompletionListener"})
    public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, final MaxAdapter.OnCompletionListener onCompletionListener) {
        this.updateUserPrivacySettings(maxAdapterInitializationParameters);
        if (initialized.compareAndSet(false, true)) {
            String string = maxAdapterInitializationParameters.getServerParameters().getString("app_id", null);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Initializing Vungle SDK with app id: ");
            stringBuilder.append(string);
            stringBuilder.append("...");
            this.log(stringBuilder.toString());
            initializationStatus = MaxAdapter.InitializationStatus.INITIALIZING;
            VungleAds.setIntegrationName((VungleAds.WrapperFramework)VungleAds.WrapperFramework.max, (String)this.getAdapterVersion());
            VungleAds.init((Context)this.getContext(activity), (String)string, (InitializationListener)new InitializationListener(){

                @MethodParameters(accessFlags={16}, names={"vungleError"})
                public void onError(VungleError vungleError) {
                    VungleMediationAdapter.this.log("Vungle SDK failed to initialize with error: ", (Throwable)vungleError);
                    VungleMediationAdapter.initializationStatus = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
                    onCompletionListener.onCompletion(initializationStatus, vungleError.getErrorMessage());
                }

                public void onSuccess() {
                    VungleMediationAdapter.this.log("Vungle SDK initialized");
                    VungleMediationAdapter.initializationStatus = MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS;
                    onCompletionListener.onCompletion(initializationStatus, null);
                }
            });
            return;
        }
        this.log("Vungle SDK already initialized");
        onCompletionListener.onCompletion(initializationStatus, null);
    }

    @MethodParameters(accessFlags={16, 16, 16, 16}, names={"parameters", "adFormat", "activity", "listener"})
    public void loadAdViewAd(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity, MaxAdViewAdapterListener maxAdViewAdapterListener) {
        BannerAd bannerAd;
        String string = maxAdapterResponseParameters.getBidResponse();
        String string2 = maxAdFormat.getLabel();
        String string3 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        Context context = this.getContext(activity);
        boolean bl = AppLovinSdkUtils.isValidString((String)string);
        boolean bl2 = maxAdapterResponseParameters.getServerParameters().getBoolean("is_native");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string4 = "";
        String string5 = bl ? "bidding " : string4;
        stringBuilder.append(string5);
        if (bl2) {
            string4 = "native ";
        }
        stringBuilder.append(string4);
        stringBuilder.append(string2);
        stringBuilder.append(" ad for placement: ");
        stringBuilder.append(string3);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        if (!VungleAds.isInitialized()) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Vungle SDK not successfully initialized: failing ");
            stringBuilder2.append(string2);
            stringBuilder2.append(" ad load...");
            this.log(stringBuilder2.toString());
            maxAdViewAdapterListener.onAdViewAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
            return;
        }
        this.updateUserPrivacySettings((MaxAdapterParameters)maxAdapterResponseParameters);
        if (bl2) {
            NativeAd nativeAd;
            NativeAdViewListener nativeAdViewListener = new NativeAdViewListener(maxAdapterResponseParameters, maxAdFormat, context, maxAdViewAdapterListener);
            this.nativeAd = nativeAd = new NativeAd((Context)activity, string3);
            nativeAd.setAdListener((BaseAdListener)nativeAdViewListener);
            this.nativeAd.load(string);
            return;
        }
        this.bannerAd = bannerAd = new BannerAd(context, string3, VungleMediationAdapter.vungleAdSize(maxAdFormat));
        bannerAd.setAdListener((BaseAdListener)new AdViewAdListener(string2, maxAdViewAdapterListener));
        this.bannerAd.load(string);
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void loadAppOpenAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxAppOpenAdapterListener maxAppOpenAdapterListener) {
        InterstitialAd interstitialAd;
        String string = maxAdapterResponseParameters.getBidResponse();
        boolean bl = AppLovinSdkUtils.isValidString((String)string);
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string3 = bl ? "bidding " : "";
        stringBuilder.append(string3);
        stringBuilder.append("app open ad for placement: ");
        stringBuilder.append(string2);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        if (!VungleAds.isInitialized()) {
            this.log("Vungle SDK not successfully initialized: failing app open ad load...");
            maxAppOpenAdapterListener.onAppOpenAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
            return;
        }
        this.updateUserPrivacySettings((MaxAdapterParameters)maxAdapterResponseParameters);
        this.appOpenAd = interstitialAd = new InterstitialAd(this.getContext(activity), string2, new AdConfig());
        interstitialAd.setAdListener((BaseAdListener)new AppOpenAdListener(maxAppOpenAdapterListener));
        this.appOpenAd.load(string);
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void loadInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        InterstitialAd interstitialAd;
        String string = maxAdapterResponseParameters.getBidResponse();
        boolean bl = AppLovinSdkUtils.isValidString((String)string);
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string3 = bl ? "bidding " : "";
        stringBuilder.append(string3);
        stringBuilder.append("interstitial ad for placement: ");
        stringBuilder.append(string2);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        if (!VungleAds.isInitialized()) {
            this.log("Vungle SDK not successfully initialized: failing interstitial ad load...");
            maxInterstitialAdapterListener.onInterstitialAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
            return;
        }
        this.updateUserPrivacySettings((MaxAdapterParameters)maxAdapterResponseParameters);
        this.interstitialAd = interstitialAd = new InterstitialAd(this.getContext(activity), string2, new AdConfig());
        interstitialAd.setAdListener((BaseAdListener)new InterstitialListener(maxInterstitialAdapterListener));
        this.interstitialAd.load(string);
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void loadNativeAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxNativeAdAdapterListener maxNativeAdAdapterListener) {
        NativeAd nativeAd;
        String string = maxAdapterResponseParameters.getBidResponse();
        boolean bl = AppLovinSdkUtils.isValidString((String)string);
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string3 = bl ? "bidding " : "";
        stringBuilder.append(string3);
        stringBuilder.append("native ad for placement: ");
        stringBuilder.append(string2);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        if (!VungleAds.isInitialized()) {
            this.log("Vungle SDK not successfully initialized: failing interstitial ad load...");
            maxNativeAdAdapterListener.onNativeAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
            return;
        }
        this.updateUserPrivacySettings((MaxAdapterParameters)maxAdapterResponseParameters);
        this.nativeAd = nativeAd = new NativeAd((Context)activity, string2);
        nativeAd.setAdListener((BaseAdListener)new NativeListener(maxAdapterResponseParameters, this.getContext(activity), maxNativeAdAdapterListener));
        this.nativeAd.load(string);
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void loadRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        RewardedAd rewardedAd;
        String string = maxAdapterResponseParameters.getBidResponse();
        boolean bl = AppLovinSdkUtils.isValidString((String)string);
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string3 = bl ? "bidding " : "";
        stringBuilder.append(string3);
        stringBuilder.append("rewarded ad for placement: ");
        stringBuilder.append(string2);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        if (!VungleAds.isInitialized()) {
            this.log("Vungle SDK not successfully initialized: failing rewarded ad load...");
            maxRewardedAdapterListener.onRewardedAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
            return;
        }
        this.updateUserPrivacySettings((MaxAdapterParameters)maxAdapterResponseParameters);
        this.rewardedAd = rewardedAd = new RewardedAd(this.getContext(activity), string2, new AdConfig());
        rewardedAd.setAdListener((BaseAdListener)new RewardedListener(maxRewardedAdapterListener));
        this.rewardedAd.load(string);
    }

    public void onDestroy() {
        InterstitialAd interstitialAd;
        RewardedAd rewardedAd;
        InterstitialAd interstitialAd2;
        NativeAd nativeAd;
        BannerAd bannerAd = this.bannerAd;
        if (bannerAd != null) {
            bannerAd.setAdListener(null);
            this.bannerAd.finishAd();
            this.bannerAd = null;
        }
        if ((nativeAd = this.nativeAd) != null) {
            nativeAd.setAdListener(null);
            this.nativeAd.unregisterView();
            this.nativeAd = null;
        }
        if ((interstitialAd2 = this.interstitialAd) != null) {
            interstitialAd2.setAdListener(null);
            this.interstitialAd = null;
        }
        if ((rewardedAd = this.rewardedAd) != null) {
            rewardedAd.setAdListener(null);
            this.rewardedAd = null;
        }
        if ((interstitialAd = this.appOpenAd) != null) {
            interstitialAd.setAdListener(null);
            this.appOpenAd = null;
        }
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void showAppOpenAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxAppOpenAdapterListener maxAppOpenAdapterListener) {
        InterstitialAd interstitialAd = this.appOpenAd;
        if (interstitialAd != null && interstitialAd.canPlayAd().booleanValue()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Showing app open ad for placement: ");
            stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
            stringBuilder.append("...");
            this.log(stringBuilder.toString());
            this.appOpenAd.play();
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("App open ad is not ready: ");
        stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        maxAppOpenAdapterListener.onAppOpenAdDisplayFailed(new MaxAdapterError(-4205, "Ad Display Failed", 0, "App open ad is not ready"));
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void showInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        InterstitialAd interstitialAd = this.interstitialAd;
        if (interstitialAd != null && interstitialAd.canPlayAd().booleanValue()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Showing interstitial ad for placement: ");
            stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
            stringBuilder.append("...");
            this.log(stringBuilder.toString());
            this.interstitialAd.play();
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Interstitial ad is not ready: ");
        stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        maxInterstitialAdapterListener.onInterstitialAdDisplayFailed(new MaxAdapterError(-4205, "Ad Display Failed", 0, "Interstitial ad is not ready"));
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void showRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        RewardedAd rewardedAd = this.rewardedAd;
        if (rewardedAd != null && rewardedAd.canPlayAd().booleanValue()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Showing rewarded ad for placement: ");
            stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
            stringBuilder.append("...");
            this.log(stringBuilder.toString());
            this.configureReward(maxAdapterResponseParameters);
            this.rewardedAd.play();
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Rewarded ad is not ready: ");
        stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        maxRewardedAdapterListener.onRewardedAdDisplayFailed(new MaxAdapterError(-4205, "Ad Display Failed", 0, "Rewarded ad is not ready"));
    }

    private class AdViewAdListener
    implements BannerAdListener {
        private final String adFormatLabel;
        private final MaxAdViewAdapterListener listener;

        @MethodParameters(accessFlags={4112, 16, 16}, names={"this$0", "adFormatLabel", "listener"})
        AdViewAdListener(String string, MaxAdViewAdapterListener maxAdViewAdapterListener) {
            this.adFormatLabel = string;
            this.listener = maxAdViewAdapterListener;
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdClicked(BaseAd baseAd) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormatLabel);
            stringBuilder.append(" ad clicked");
            vungleMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdClicked();
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdEnd(BaseAd baseAd) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormatLabel);
            stringBuilder.append(" ad hidden");
            vungleMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdHidden();
        }

        @MethodParameters(accessFlags={16, 16}, names={"baseAd", "vungleError"})
        public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
            MaxAdapterError maxAdapterError = VungleMediationAdapter.toMaxError(vungleError);
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormatLabel);
            stringBuilder.append(" ad failed to load with error: ");
            stringBuilder.append((Object)maxAdapterError);
            vungleMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdLoadFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16, 16}, names={"baseAd", "vungleError"})
        public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
            MaxAdapterError maxAdapterError = VungleMediationAdapter.toMaxError(vungleError);
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormatLabel);
            stringBuilder.append(" ad display failed with error: ");
            stringBuilder.append((Object)maxAdapterError);
            vungleMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdDisplayFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdImpression(BaseAd baseAd) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormatLabel);
            stringBuilder.append(" ad displayed");
            vungleMediationAdapter.log(stringBuilder.toString());
            String string = baseAd.getCreativeId();
            if (AppLovinSdk.VERSION_CODE >= 9150000 && AppLovinSdkUtils.isValidString((String)string)) {
                Bundle bundle = new Bundle(1);
                bundle.putString("creative_id", string);
                this.listener.onAdViewAdDisplayed(bundle);
                return;
            }
            this.listener.onAdViewAdDisplayed();
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdLeftApplication(BaseAd baseAd) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormatLabel);
            stringBuilder.append(" ad left application");
            vungleMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdLoaded(BaseAd baseAd) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Showing ");
            stringBuilder.append(this.adFormatLabel);
            stringBuilder.append(" ad for placement: ");
            stringBuilder.append(baseAd.getPlacementId());
            stringBuilder.append("...");
            vungleMediationAdapter.log(stringBuilder.toString());
            if (VungleMediationAdapter.this.bannerAd != null) {
                RelativeLayout relativeLayout = new RelativeLayout(VungleMediationAdapter.this.getContext(null)){

                    protected void onAttachedToWindow() {
                        super.onAttachedToWindow();
                        BannerView bannerView = VungleMediationAdapter.this.bannerAd.getBannerView();
                        if (bannerView != null) {
                            if (bannerView.getParent() != null) {
                                ((ViewGroup)bannerView.getParent()).removeView((View)bannerView);
                            }
                            bannerView.setGravity(17);
                            this.addView((View)bannerView);
                        }
                    }

                    protected void onMeasure(int n2, int n3) {
                        if (!true) {
                            this.setMeasuredDimension(0, 0);
                            return;
                        }
                        super.onMeasure(n2, n3);
                    }
                };
                this.listener.onAdViewAdLoaded((View)relativeLayout);
            }
            VungleMediationAdapter vungleMediationAdapter2 = VungleMediationAdapter.this;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.adFormatLabel);
            stringBuilder2.append(" ad loaded");
            vungleMediationAdapter2.log(stringBuilder2.toString());
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdStart(BaseAd baseAd) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormatLabel);
            stringBuilder.append(" ad started");
            vungleMediationAdapter.log(stringBuilder.toString());
        }

    }

    private class AppOpenAdListener
    implements InterstitialAdListener {
        private final MaxAppOpenAdapterListener listener;

        @MethodParameters(accessFlags={4112, 16}, names={"this$0", "listener"})
        AppOpenAdListener(MaxAppOpenAdapterListener maxAppOpenAdapterListener) {
            this.listener = maxAppOpenAdapterListener;
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdClicked(BaseAd baseAd) {
            VungleMediationAdapter.this.log("App Open ad clicked");
            this.listener.onAppOpenAdClicked();
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdEnd(BaseAd baseAd) {
            VungleMediationAdapter.this.log("App Open ad hidden");
            this.listener.onAppOpenAdHidden();
        }

        @MethodParameters(accessFlags={16, 16}, names={"baseAd", "vungleError"})
        public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
            MaxAdapterError maxAdapterError = VungleMediationAdapter.toMaxError(vungleError);
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("App Open ad failed to load with error: ");
            stringBuilder.append((Object)maxAdapterError);
            vungleMediationAdapter.log(stringBuilder.toString());
            this.listener.onAppOpenAdLoadFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16, 16}, names={"baseAd", "vungleError"})
        public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
            MaxAdapterError maxAdapterError = VungleMediationAdapter.toMaxError(vungleError);
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("App Open ad failed to display with error: ");
            stringBuilder.append((Object)maxAdapterError);
            vungleMediationAdapter.log(stringBuilder.toString());
            this.listener.onAppOpenAdDisplayFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdImpression(BaseAd baseAd) {
            VungleMediationAdapter.this.log("App Open ad displayed");
            String string = baseAd.getCreativeId();
            if (AppLovinSdkUtils.isValidString((String)string)) {
                Bundle bundle = new Bundle(1);
                bundle.putString("creative_id", string);
                this.listener.onAppOpenAdDisplayed(bundle);
                return;
            }
            this.listener.onAppOpenAdDisplayed();
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdLeftApplication(BaseAd baseAd) {
            VungleMediationAdapter.this.log("App Open ad left application");
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdLoaded(BaseAd baseAd) {
            VungleMediationAdapter.this.log("App Open ad loaded");
            this.listener.onAppOpenAdLoaded();
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdStart(BaseAd baseAd) {
            VungleMediationAdapter.this.log("App Open ad started");
        }
    }

    private class InterstitialListener
    implements InterstitialAdListener {
        private final MaxInterstitialAdapterListener listener;

        @MethodParameters(accessFlags={4112, 16}, names={"this$0", "listener"})
        InterstitialListener(MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
            this.listener = maxInterstitialAdapterListener;
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdClicked(BaseAd baseAd) {
            VungleMediationAdapter.this.log("Interstitial ad clicked");
            this.listener.onInterstitialAdClicked();
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdEnd(BaseAd baseAd) {
            VungleMediationAdapter.this.log("Interstitial ad hidden");
            this.listener.onInterstitialAdHidden();
        }

        @MethodParameters(accessFlags={16, 16}, names={"baseAd", "vungleError"})
        public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
            MaxAdapterError maxAdapterError = VungleMediationAdapter.toMaxError(vungleError);
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad failed to load with error: ");
            stringBuilder.append((Object)maxAdapterError);
            vungleMediationAdapter.log(stringBuilder.toString());
            this.listener.onInterstitialAdLoadFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16, 16}, names={"baseAd", "vungleError"})
        public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
            MaxAdapterError maxAdapterError = VungleMediationAdapter.toMaxError(vungleError);
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad failed to display with error: ");
            stringBuilder.append((Object)maxAdapterError);
            vungleMediationAdapter.log(stringBuilder.toString());
            this.listener.onInterstitialAdDisplayFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdImpression(BaseAd baseAd) {
            VungleMediationAdapter.this.log("Interstitial ad displayed");
            String string = baseAd.getCreativeId();
            if (AppLovinSdkUtils.isValidString((String)string)) {
                Bundle bundle = new Bundle(1);
                bundle.putString("creative_id", string);
                this.listener.onInterstitialAdDisplayed(bundle);
                return;
            }
            this.listener.onInterstitialAdDisplayed();
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdLeftApplication(BaseAd baseAd) {
            VungleMediationAdapter.this.log("Interstitial ad left application");
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdLoaded(BaseAd baseAd) {
            VungleMediationAdapter.this.log("Interstitial ad loaded");
            this.listener.onInterstitialAdLoaded();
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdStart(BaseAd baseAd) {
            VungleMediationAdapter.this.log("Interstitial ad started");
        }
    }

    private class MaxVungleNativeAd
    extends MaxNativeAd {
        @MethodParameters(accessFlags={4112, 16}, names={"this$0", "builder"})
        public MaxVungleNativeAd(MaxNativeAd.Builder builder) {
            super(builder);
        }

        @MethodParameters(accessFlags={16}, names={"maxNativeAdView"})
        public void prepareViewForInteraction(MaxNativeAdView maxNativeAdView) {
            ViewGroup viewGroup;
            NativeAd nativeAd = VungleMediationAdapter.this.nativeAd;
            if (nativeAd == null) {
                VungleMediationAdapter.this.e("Failed to register native ad views: native ad is null.");
                return;
            }
            if (!nativeAd.canPlayAd().booleanValue()) {
                VungleMediationAdapter.this.e("Failed to play native ad or native ad is registered.");
                return;
            }
            View view = this.getMediaView();
            if (view == null) {
                VungleMediationAdapter.this.e("Failed to register native ad views: mediaView is null.");
                return;
            }
            if (view.getParent() != null) {
                ((ViewGroup)view.getParent()).removeView(view);
            }
            if ((viewGroup = maxNativeAdView.getMediaContentViewGroup()) != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(view);
            }
            nativeAd.registerViewForInteraction((FrameLayout)maxNativeAdView, (MediaView)view, maxNativeAdView.getIconImageView(), (Collection)VungleMediationAdapter.this.getClickableViews(maxNativeAdView));
        }
    }

    private class NativeAdViewListener
    implements NativeAdListener {
        private final MaxAdFormat adFormat;
        private final Context applicationContext;
        private final MaxAdViewAdapterListener listener;
        private final Bundle serverParameters;

        @MethodParameters(accessFlags={4112, 16, 16, 16, 16}, names={"this$0", "parameters", "adFormat", "applicationContext", "listener"})
        NativeAdViewListener(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Context context, MaxAdViewAdapterListener maxAdViewAdapterListener) {
            this.serverParameters = maxAdapterResponseParameters.getServerParameters();
            this.adFormat = maxAdFormat;
            this.applicationContext = context;
            this.listener = maxAdViewAdapterListener;
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdClicked(BaseAd baseAd) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad clicked with placement id: ");
            stringBuilder.append(baseAd.getPlacementId());
            vungleMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdClicked();
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdEnd(BaseAd baseAd) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad end with placement id: ");
            stringBuilder.append(baseAd.getPlacementId());
            vungleMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16, 16}, names={"baseAd", "vungleError"})
        public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
            MaxAdapterError maxAdapterError = VungleMediationAdapter.toMaxError(vungleError);
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad failed to load with error ");
            stringBuilder.append((Object)maxAdapterError);
            stringBuilder.append(" with placement id: ");
            stringBuilder.append(baseAd.getPlacementId());
            vungleMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdLoadFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16, 16}, names={"baseAd", "vungleError"})
        public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad failed to play with error ");
            stringBuilder.append((Object)VungleMediationAdapter.toMaxError(vungleError));
            stringBuilder.append(" with placement id: ");
            stringBuilder.append(baseAd.getPlacementId());
            vungleMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdImpression(BaseAd baseAd) {
            Bundle bundle;
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad shown with placement id: ");
            stringBuilder.append(baseAd.getPlacementId());
            vungleMediationAdapter.log(stringBuilder.toString());
            String string = baseAd.getCreativeId();
            if (AppLovinSdkUtils.isValidString((String)string)) {
                bundle = new Bundle(1);
                bundle.putString("creative_id", string);
            } else {
                bundle = null;
            }
            this.listener.onAdViewAdDisplayed(bundle);
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdLeftApplication(BaseAd baseAd) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad left application with placement id: ");
            stringBuilder.append(baseAd.getPlacementId());
            vungleMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        public void onAdLoaded(BaseAd baseAd) {
            if (VungleMediationAdapter.this.nativeAd != null && VungleMediationAdapter.this.nativeAd == baseAd) {
                MaxNativeAdView maxNativeAdView;
                if (TextUtils.isEmpty((CharSequence)VungleMediationAdapter.this.nativeAd.getAdTitle())) {
                    VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Native ");
                    stringBuilder.append(this.adFormat.getLabel());
                    stringBuilder.append(" ad (");
                    stringBuilder.append((Object)VungleMediationAdapter.this.nativeAd);
                    stringBuilder.append(") does not have required assets.");
                    vungleMediationAdapter.e(stringBuilder.toString());
                    this.listener.onAdViewAdLoadFailed(new MaxAdapterError(-5400, "Missing Native Ad Assets"));
                    return;
                }
                VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Native ");
                stringBuilder.append(this.adFormat.getLabel());
                stringBuilder.append(" ad loaded: ");
                stringBuilder.append(VungleMediationAdapter.this.nativeAd.getPlacementId());
                vungleMediationAdapter.log(stringBuilder.toString());
                MediaView mediaView = new MediaView(this.applicationContext);
                String string = VungleMediationAdapter.this.nativeAd.getAppIcon();
                MaxNativeAd.Builder builder = new MaxNativeAd.Builder().setAdFormat(this.adFormat).setTitle(VungleMediationAdapter.this.nativeAd.getAdTitle()).setAdvertiser(VungleMediationAdapter.this.nativeAd.getAdSponsoredText()).setBody(VungleMediationAdapter.this.nativeAd.getAdBodyText()).setCallToAction(VungleMediationAdapter.this.nativeAd.getAdCallToActionText()).setIcon(new MaxNativeAd.MaxNativeAdImage(Uri.parse((String)string))).setMediaView((View)mediaView);
                MaxVungleNativeAd maxVungleNativeAd = new MaxVungleNativeAd(builder);
                String string2 = BundleUtils.getString("template", "", this.serverParameters);
                if (string2.contains((CharSequence)"vertical")) {
                    if (string2.equals((Object)"vertical")) {
                        String string3 = this.adFormat == MaxAdFormat.LEADER ? "vertical_leader_template" : "vertical_media_banner_template";
                        maxNativeAdView = new MaxNativeAdView((MaxNativeAd)maxVungleNativeAd, string3, this.applicationContext);
                    } else {
                        maxNativeAdView = new MaxNativeAdView((MaxNativeAd)maxVungleNativeAd, string2, this.applicationContext);
                    }
                } else {
                    if (!AppLovinSdkUtils.isValidString((String)string2)) {
                        string2 = "media_banner_template";
                    }
                    maxNativeAdView = new MaxNativeAdView((MaxNativeAd)maxVungleNativeAd, string2, this.applicationContext);
                }
                maxVungleNativeAd.prepareViewForInteraction(maxNativeAdView);
                this.listener.onAdViewAdLoaded((View)maxNativeAdView);
                return;
            }
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad failed to load: no fill");
            vungleMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdLoadFailed(MaxAdapterError.NO_FILL);
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdStart(BaseAd baseAd) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad start with placement id: ");
            stringBuilder.append(baseAd.getPlacementId());
            vungleMediationAdapter.log(stringBuilder.toString());
        }
    }

    private class NativeListener
    implements NativeAdListener {
        private final Context applicationContext;
        private final MaxNativeAdAdapterListener listener;
        private final Bundle serverParameters;

        @MethodParameters(accessFlags={4112, 16, 16, 16}, names={"this$0", "parameters", "applicationContext", "listener"})
        NativeListener(MaxAdapterResponseParameters maxAdapterResponseParameters, Context context, MaxNativeAdAdapterListener maxNativeAdAdapterListener) {
            this.serverParameters = maxAdapterResponseParameters.getServerParameters();
            this.applicationContext = context;
            this.listener = maxNativeAdAdapterListener;
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdClicked(BaseAd baseAd) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad clicked with placement id: ");
            stringBuilder.append(baseAd.getPlacementId());
            vungleMediationAdapter.log(stringBuilder.toString());
            this.listener.onNativeAdClicked();
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdEnd(BaseAd baseAd) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad end with placement id: ");
            stringBuilder.append(baseAd.getPlacementId());
            vungleMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16, 16}, names={"baseAd", "vungleError"})
        public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
            MaxAdapterError maxAdapterError = VungleMediationAdapter.toMaxError(vungleError);
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad failed to load with error ");
            stringBuilder.append((Object)maxAdapterError);
            stringBuilder.append(" with placement id: ");
            stringBuilder.append(baseAd.getPlacementId());
            vungleMediationAdapter.log(stringBuilder.toString());
            this.listener.onNativeAdLoadFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16, 16}, names={"baseAd", "vungleError"})
        public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad failed to play with error ");
            stringBuilder.append((Object)VungleMediationAdapter.toMaxError(vungleError));
            stringBuilder.append(" with placement id: ");
            stringBuilder.append(baseAd.getPlacementId());
            vungleMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdImpression(BaseAd baseAd) {
            Bundle bundle;
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad shown with placement id: ");
            stringBuilder.append(baseAd.getPlacementId());
            vungleMediationAdapter.log(stringBuilder.toString());
            String string = baseAd.getCreativeId();
            if (AppLovinSdkUtils.isValidString((String)string)) {
                bundle = new Bundle(1);
                bundle.putString("creative_id", string);
            } else {
                bundle = null;
            }
            this.listener.onNativeAdDisplayed(bundle);
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdLeftApplication(BaseAd baseAd) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad left application with placement id: ");
            stringBuilder.append(baseAd.getPlacementId());
            vungleMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        public void onAdLoaded(BaseAd baseAd) {
            if (VungleMediationAdapter.this.nativeAd != null && VungleMediationAdapter.this.nativeAd == baseAd) {
                if (AppLovinSdkUtils.isValidString((String)BundleUtils.getString("template", "", this.serverParameters)) && TextUtils.isEmpty((CharSequence)VungleMediationAdapter.this.nativeAd.getAdTitle())) {
                    VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Native ad (");
                    stringBuilder.append((Object)VungleMediationAdapter.this.nativeAd);
                    stringBuilder.append(") does not have required assets.");
                    vungleMediationAdapter.e(stringBuilder.toString());
                    this.listener.onNativeAdLoadFailed(new MaxAdapterError(-5400, "Missing Native Ad Assets"));
                    return;
                }
                VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Native ad loaded: ");
                stringBuilder.append(VungleMediationAdapter.this.nativeAd.getPlacementId());
                vungleMediationAdapter.log(stringBuilder.toString());
                MediaView mediaView = new MediaView(this.applicationContext);
                String string = VungleMediationAdapter.this.nativeAd.getAppIcon();
                MaxNativeAd.Builder builder = new MaxNativeAd.Builder().setAdFormat(MaxAdFormat.NATIVE).setTitle(VungleMediationAdapter.this.nativeAd.getAdTitle()).setAdvertiser(VungleMediationAdapter.this.nativeAd.getAdSponsoredText()).setBody(VungleMediationAdapter.this.nativeAd.getAdBodyText()).setCallToAction(VungleMediationAdapter.this.nativeAd.getAdCallToActionText()).setIcon(new MaxNativeAd.MaxNativeAdImage(Uri.parse((String)string))).setMediaView((View)mediaView);
                MaxVungleNativeAd maxVungleNativeAd = new MaxVungleNativeAd(builder);
                this.listener.onNativeAdLoaded((MaxNativeAd)maxVungleNativeAd, null);
                return;
            }
            VungleMediationAdapter.this.log("Native ad failed to load: no fill");
            this.listener.onNativeAdLoadFailed(MaxAdapterError.NO_FILL);
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdStart(BaseAd baseAd) {
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad start with placement id: ");
            stringBuilder.append(baseAd.getPlacementId());
            vungleMediationAdapter.log(stringBuilder.toString());
        }
    }

    private class RewardedListener
    implements RewardedAdListener {
        private boolean hasGrantedReward;
        private final MaxRewardedAdapterListener listener;

        @MethodParameters(accessFlags={4112, 16}, names={"this$0", "listener"})
        RewardedListener(MaxRewardedAdapterListener maxRewardedAdapterListener) {
            this.listener = maxRewardedAdapterListener;
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdClicked(BaseAd baseAd) {
            VungleMediationAdapter.this.log("Rewarded ad clicked");
            this.listener.onRewardedAdClicked();
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdEnd(BaseAd baseAd) {
            VungleMediationAdapter.this.log("Rewarded ad video completed");
            this.listener.onRewardedAdVideoCompleted();
            if (this.hasGrantedReward || VungleMediationAdapter.this.shouldAlwaysRewardUser()) {
                MaxReward maxReward = VungleMediationAdapter.this.getReward();
                VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded user with reward: ");
                stringBuilder.append((Object)maxReward);
                vungleMediationAdapter.log(stringBuilder.toString());
                this.listener.onUserRewarded(maxReward);
            }
            VungleMediationAdapter.this.log("Rewarded ad hidden");
            this.listener.onRewardedAdHidden();
        }

        @MethodParameters(accessFlags={16, 16}, names={"baseAd", "vungleError"})
        public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
            MaxAdapterError maxAdapterError = VungleMediationAdapter.toMaxError(vungleError);
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad failed to load with error: ");
            stringBuilder.append((Object)maxAdapterError);
            vungleMediationAdapter.log(stringBuilder.toString());
            this.listener.onRewardedAdLoadFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16, 16}, names={"baseAd", "vungleError"})
        public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
            MaxAdapterError maxAdapterError = VungleMediationAdapter.toMaxError(vungleError);
            VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad failed to display with error: ");
            stringBuilder.append((Object)maxAdapterError);
            vungleMediationAdapter.log(stringBuilder.toString());
            this.listener.onRewardedAdDisplayFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdImpression(BaseAd baseAd) {
            VungleMediationAdapter.this.log("Rewarded ad displayed");
            String string = baseAd.getCreativeId();
            if (AppLovinSdkUtils.isValidString((String)string)) {
                Bundle bundle = new Bundle(1);
                bundle.putString("creative_id", string);
                this.listener.onRewardedAdDisplayed(bundle);
            } else {
                this.listener.onRewardedAdDisplayed();
            }
            this.listener.onRewardedAdVideoStarted();
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdLeftApplication(BaseAd baseAd) {
            VungleMediationAdapter.this.log("Rewarded ad left application");
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdLoaded(BaseAd baseAd) {
            VungleMediationAdapter.this.log("Rewarded ad loaded");
            this.listener.onRewardedAdLoaded();
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdRewarded(BaseAd baseAd) {
            VungleMediationAdapter.this.log("User was rewarded");
            this.hasGrantedReward = true;
        }

        @MethodParameters(accessFlags={16}, names={"baseAd"})
        public void onAdStart(BaseAd baseAd) {
            VungleMediationAdapter.this.log("Rewarded ad started");
        }
    }

}

