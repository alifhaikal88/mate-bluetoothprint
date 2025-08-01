/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.os.Bundle
 *  android.view.View
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.adapter.MaxAdapter
 *  com.applovin.mediation.adapter.MaxAdapter$InitializationStatus
 *  com.applovin.mediation.adapter.MaxAdapter$OnCompletionListener
 *  com.applovin.mediation.adapter.MaxInterstitialAdapter
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.unity3d.ads.IUnityAdsInitializationListener
 *  com.unity3d.ads.IUnityAdsLoadListener
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsInitializationError
 *  com.unity3d.ads.UnityAds$UnityAdsLoadError
 *  com.unity3d.ads.UnityAds$UnityAdsShowCompletionState
 *  com.unity3d.ads.UnityAds$UnityAdsShowError
 *  com.unity3d.ads.UnityAdsLoadOptions
 *  com.unity3d.ads.UnityAdsShowOptions
 *  com.unity3d.ads.metadata.MediationMetaData
 *  com.unity3d.ads.metadata.MetaData
 *  com.unity3d.services.banners.BannerErrorCode
 *  com.unity3d.services.banners.BannerErrorInfo
 *  com.unity3d.services.banners.UnityBannerSize
 *  dalvik.annotation.MethodParameters
 *  java.lang.Boolean
 *  java.lang.IllegalArgumentException
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.UUID
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.mediation.adapters;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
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
import com.applovin.sdk.AppLovinSdkUtils;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.ads.metadata.MetaData;
import com.unity3d.services.banners.BannerErrorCode;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;
import dalvik.annotation.MethodParameters;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

public class UnityAdsMediationAdapter
extends MediationAdapterBase
implements MaxSignalProvider,
MaxInterstitialAdapter,
MaxRewardedAdapter,
MaxAdViewAdapter {
    private static MaxAdapter.InitializationStatus initializationStatus;
    private static final AtomicBoolean initialized;
    private BannerView bannerView;
    private String biddingAdId;

    static {
        initialized = new AtomicBoolean();
    }

    @MethodParameters(accessFlags={16}, names={"sdk"})
    public UnityAdsMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    @MethodParameters(accessFlags={16}, names={"parameters"})
    private UnityAdsLoadOptions createAdLoadOptions(MaxAdapterResponseParameters maxAdapterResponseParameters) {
        UnityAdsLoadOptions unityAdsLoadOptions = new UnityAdsLoadOptions();
        String string2 = maxAdapterResponseParameters.getBidResponse();
        if (AppLovinSdkUtils.isValidString((String)string2)) {
            unityAdsLoadOptions.setAdMarkup(string2);
        }
        if (AppLovinSdkUtils.isValidString((String)this.biddingAdId)) {
            unityAdsLoadOptions.setObjectId(this.biddingAdId);
        }
        return unityAdsLoadOptions;
    }

    private UnityAdsShowOptions createAdShowOptions() {
        UnityAdsShowOptions unityAdsShowOptions = new UnityAdsShowOptions();
        if (AppLovinSdkUtils.isValidString((String)this.biddingAdId)) {
            unityAdsShowOptions.setObjectId(this.biddingAdId);
        }
        return unityAdsShowOptions;
    }

    @MethodParameters(accessFlags={0}, names={"activity"})
    private Context getContext(Activity activity) {
        if (activity != null) {
            return activity.getApplicationContext();
        }
        return this.getApplicationContext();
    }

    @MethodParameters(accessFlags={16, 16}, names={"loadError", "errorMessage"})
    private static MaxAdapterError toMaxError(UnityAds.UnityAdsLoadError unityAdsLoadError, String string2) {
        MaxAdapterError maxAdapterError = MaxAdapterError.UNSPECIFIED;
        int n2 = 8.$SwitchMap$com$unity3d$ads$UnityAds$UnityAdsLoadError[unityAdsLoadError.ordinal()];
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 != 3) {
                    if (n2 != 4) {
                        if (n2 == 5) {
                            maxAdapterError = MaxAdapterError.TIMEOUT;
                        }
                    } else {
                        maxAdapterError = MaxAdapterError.NO_FILL;
                    }
                } else {
                    maxAdapterError = MaxAdapterError.INVALID_CONFIGURATION;
                }
            } else {
                maxAdapterError = MaxAdapterError.INTERNAL_ERROR;
            }
        } else {
            maxAdapterError = MaxAdapterError.NOT_INITIALIZED;
        }
        return new MaxAdapterError(maxAdapterError.getErrorCode(), maxAdapterError.getErrorMessage(), unityAdsLoadError.ordinal(), string2);
    }

    @MethodParameters(accessFlags={16, 16}, names={"showError", "errorMessage"})
    private static MaxAdapterError toMaxError(UnityAds.UnityAdsShowError unityAdsShowError, String string2) {
        MaxAdapterError maxAdapterError = MaxAdapterError.UNSPECIFIED;
        switch (8.$SwitchMap$com$unity3d$ads$UnityAds$UnityAdsShowError[unityAdsShowError.ordinal()]) {
            default: {
                break;
            }
            case 7: {
                maxAdapterError = MaxAdapterError.INTERNAL_ERROR;
                break;
            }
            case 6: {
                maxAdapterError = MaxAdapterError.INVALID_LOAD_STATE;
                break;
            }
            case 5: {
                maxAdapterError = MaxAdapterError.NO_CONNECTION;
                break;
            }
            case 4: {
                maxAdapterError = MaxAdapterError.INVALID_CONFIGURATION;
                break;
            }
            case 3: {
                maxAdapterError = MaxAdapterError.WEBVIEW_ERROR;
                break;
            }
            case 2: {
                maxAdapterError = MaxAdapterError.AD_NOT_READY;
                break;
            }
            case 1: {
                maxAdapterError = MaxAdapterError.NOT_INITIALIZED;
            }
        }
        return new MaxAdapterError(maxAdapterError.getErrorCode(), maxAdapterError.getErrorMessage(), unityAdsShowError.ordinal(), string2);
    }

    @MethodParameters(accessFlags={16}, names={"unityAdsBannerError"})
    private static MaxAdapterError toMaxError(BannerErrorInfo bannerErrorInfo) {
        MaxAdapterError maxAdapterError = bannerErrorInfo.errorCode == BannerErrorCode.NO_FILL ? MaxAdapterError.NO_FILL : (bannerErrorInfo.errorCode == BannerErrorCode.NATIVE_ERROR ? MaxAdapterError.INTERNAL_ERROR : (bannerErrorInfo.errorCode == BannerErrorCode.WEBVIEW_ERROR ? MaxAdapterError.WEBVIEW_ERROR : MaxAdapterError.UNSPECIFIED));
        return new MaxAdapterError(maxAdapterError.getErrorCode(), maxAdapterError.getErrorMessage(), bannerErrorInfo.errorCode.ordinal(), bannerErrorInfo.errorMessage);
    }

    @MethodParameters(accessFlags={16}, names={"adFormat"})
    private UnityBannerSize toUnityBannerSize(MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.BANNER) {
            return new UnityBannerSize(320, 50);
        }
        if (maxAdFormat == MaxAdFormat.LEADER) {
            return new UnityBannerSize(728, 90);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unsupported ad format: ");
        stringBuilder.append((Object)maxAdFormat);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    @MethodParameters(accessFlags={16, 16}, names={"parameters", "context"})
    private void updatePrivacyConsent(MaxAdapterParameters maxAdapterParameters, Context context) {
        Boolean bl;
        MetaData metaData = new MetaData(context);
        Boolean bl2 = maxAdapterParameters.hasUserConsent();
        if (bl2 != null) {
            metaData.set("gdpr.consent", (Object)bl2);
            metaData.commit();
        }
        if ((bl = maxAdapterParameters.isDoNotSell()) != null) {
            metaData.set("privacy.consent", (Object)(true ^ bl));
            metaData.commit();
        }
        metaData.set("privacy.mode", (Object)"mixed");
        metaData.commit();
        Boolean bl3 = maxAdapterParameters.isAgeRestrictedUser();
        if (bl3 != null) {
            metaData.set("user.nonbehavioral", (Object)bl3);
            metaData.commit();
        }
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "callback"})
    @Override
    public void collectSignal(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, final MaxSignalCollectionListener maxSignalCollectionListener) {
        this.log("Collecting signal...");
        this.updatePrivacyConsent(maxAdapterSignalCollectionParameters, activity.getApplicationContext());
        UnityAds.getToken((IUnityAdsTokenListener)new IUnityAdsTokenListener(){

            @MethodParameters(accessFlags={16}, names={"token"})
            @Override
            public void onUnityAdsTokenReady(String string2) {
                UnityAdsMediationAdapter.this.log("Collected signal");
                maxSignalCollectionListener.onSignalCollected(string2);
            }
        });
    }

    public String getAdapterVersion() {
        return "4.9.2.0";
    }

    public String getSdkVersion() {
        return UnityAds.getVersion();
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "onCompletionListener"})
    public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, final MaxAdapter.OnCompletionListener onCompletionListener) {
        Context context = this.getContext(activity);
        this.updatePrivacyConsent(maxAdapterInitializationParameters, context);
        if (initialized.compareAndSet(false, true)) {
            String string2 = maxAdapterInitializationParameters.getServerParameters().getString("game_id", null);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Initializing UnityAds SDK with game id: ");
            stringBuilder.append(string2);
            stringBuilder.append("...");
            this.log(stringBuilder.toString());
            initializationStatus = MaxAdapter.InitializationStatus.INITIALIZING;
            MediationMetaData mediationMetaData = new MediationMetaData(context);
            mediationMetaData.setName("MAX");
            mediationMetaData.setVersion(AppLovinSdk.VERSION);
            mediationMetaData.set("adapter_version", (Object)this.getAdapterVersion());
            mediationMetaData.commit();
            UnityAds.setDebugMode((boolean)maxAdapterInitializationParameters.isTesting());
            UnityAds.initialize((Context)context, (String)string2, (boolean)maxAdapterInitializationParameters.isTesting(), (IUnityAdsInitializationListener)new IUnityAdsInitializationListener(){

                public void onInitializationComplete() {
                    UnityAdsMediationAdapter.this.log("UnityAds SDK initialized");
                    UnityAdsMediationAdapter.initializationStatus = MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS;
                    onCompletionListener.onCompletion(MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS, null);
                }

                @MethodParameters(accessFlags={16, 16}, names={"error", "message"})
                public void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String string2) {
                    UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("UnityAds SDK failed to initialize with error: ");
                    stringBuilder.append(string2);
                    unityAdsMediationAdapter.log(stringBuilder.toString());
                    UnityAdsMediationAdapter.initializationStatus = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
                    onCompletionListener.onCompletion(MaxAdapter.InitializationStatus.INITIALIZED_FAILURE, string2);
                }
            });
            return;
        }
        this.log("UnityAds SDK already initialized");
        onCompletionListener.onCompletion(initializationStatus, null);
    }

    @MethodParameters(accessFlags={16, 16, 16, 16}, names={"parameters", "adFormat", "activity", "listener"})
    @Override
    public void loadAdViewAd(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity, final MaxAdViewAdapterListener maxAdViewAdapterListener) {
        BannerView bannerView;
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading banner ad for placement \"");
        stringBuilder.append(string2);
        stringBuilder.append("\"...");
        this.log(stringBuilder.toString());
        if (activity == null) {
            this.log("Banner ad load failed: Activity is null");
            maxAdViewAdapterListener.onAdViewAdLoadFailed(new MaxAdapterError(-5601, "Missing Activity"));
            return;
        }
        this.updatePrivacyConsent((MaxAdapterParameters)maxAdapterResponseParameters, activity.getApplicationContext());
        this.bannerView = bannerView = new BannerView(activity, string2, this.toUnityBannerSize(maxAdFormat));
        bannerView.setListener(new BannerView.IListener(){

            @MethodParameters(accessFlags={16}, names={"bannerAdView"})
            @Override
            public void onBannerClick(BannerView bannerView) {
                UnityAdsMediationAdapter.this.log("Banner ad clicked");
                maxAdViewAdapterListener.onAdViewAdClicked();
            }

            @MethodParameters(accessFlags={16, 16}, names={"bannerAdView", "errorInfo"})
            @Override
            public void onBannerFailedToLoad(BannerView bannerView, BannerErrorInfo bannerErrorInfo) {
                UnityAdsMediationAdapter.this.log("Banner ad failed to load");
                maxAdViewAdapterListener.onAdViewAdLoadFailed(UnityAdsMediationAdapter.toMaxError(bannerErrorInfo));
            }

            @MethodParameters(accessFlags={16}, names={"bannerView"})
            @Override
            public void onBannerLeftApplication(BannerView bannerView) {
                UnityAdsMediationAdapter.this.log("Banner ad left application");
            }

            @MethodParameters(accessFlags={16}, names={"bannerAdView"})
            @Override
            public void onBannerLoaded(BannerView bannerView) {
                UnityAdsMediationAdapter.this.log("Banner ad loaded");
                maxAdViewAdapterListener.onAdViewAdLoaded((View)bannerView);
            }

            @MethodParameters(accessFlags={16}, names={"bannerAdView"})
            @Override
            public void onBannerShown(BannerView bannerView) {
                UnityAdsMediationAdapter.this.log("Banner ad shown");
                maxAdViewAdapterListener.onAdViewAdDisplayed();
            }
        });
        this.bannerView.load();
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void loadInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, final MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string3 = AppLovinSdkUtils.isValidString((String)maxAdapterResponseParameters.getBidResponse()) ? "bidding " : "";
        stringBuilder.append(string3);
        stringBuilder.append("interstitial ad for placement \"");
        stringBuilder.append(string2);
        stringBuilder.append("\"...");
        this.log(stringBuilder.toString());
        this.updatePrivacyConsent((MaxAdapterParameters)maxAdapterResponseParameters, activity.getApplicationContext());
        this.biddingAdId = UUID.randomUUID().toString();
        UnityAds.load((String)string2, (UnityAdsLoadOptions)this.createAdLoadOptions(maxAdapterResponseParameters), (IUnityAdsLoadListener)new IUnityAdsLoadListener(){

            @MethodParameters(accessFlags={16}, names={"placementId"})
            public void onUnityAdsAdLoaded(String string2) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Interstitial placement \"");
                stringBuilder.append(string2);
                stringBuilder.append("\" loaded");
                unityAdsMediationAdapter.log(stringBuilder.toString());
                maxInterstitialAdapterListener.onInterstitialAdLoaded();
            }

            @MethodParameters(accessFlags={16, 16, 16}, names={"placementId", "error", "message"})
            public void onUnityAdsFailedToLoad(String string2, UnityAds.UnityAdsLoadError unityAdsLoadError, String string3) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Interstitial placement \"");
                stringBuilder.append(string2);
                stringBuilder.append("\" failed to load with error: ");
                stringBuilder.append((Object)unityAdsLoadError);
                stringBuilder.append(": ");
                stringBuilder.append(string3);
                unityAdsMediationAdapter.log(stringBuilder.toString());
                maxInterstitialAdapterListener.onInterstitialAdLoadFailed(UnityAdsMediationAdapter.toMaxError(unityAdsLoadError, string3));
            }
        });
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    @Override
    public void loadRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, final MaxRewardedAdapterListener maxRewardedAdapterListener) {
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string3 = AppLovinSdkUtils.isValidString((String)maxAdapterResponseParameters.getBidResponse()) ? "bidding " : "";
        stringBuilder.append(string3);
        stringBuilder.append("rewarded ad for placement \"");
        stringBuilder.append(string2);
        stringBuilder.append("\"...");
        this.log(stringBuilder.toString());
        this.updatePrivacyConsent((MaxAdapterParameters)maxAdapterResponseParameters, activity.getApplicationContext());
        this.biddingAdId = UUID.randomUUID().toString();
        UnityAds.load((String)string2, (UnityAdsLoadOptions)this.createAdLoadOptions(maxAdapterResponseParameters), (IUnityAdsLoadListener)new IUnityAdsLoadListener(){

            @MethodParameters(accessFlags={16}, names={"placementId"})
            public void onUnityAdsAdLoaded(String string2) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded ad placement \"");
                stringBuilder.append(string2);
                stringBuilder.append("\" loaded");
                unityAdsMediationAdapter.log(stringBuilder.toString());
                maxRewardedAdapterListener.onRewardedAdLoaded();
            }

            @MethodParameters(accessFlags={16, 16, 16}, names={"placementId", "error", "message"})
            public void onUnityAdsFailedToLoad(String string2, UnityAds.UnityAdsLoadError unityAdsLoadError, String string3) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded ad placement \"");
                stringBuilder.append(string2);
                stringBuilder.append("\" failed to load with error: ");
                stringBuilder.append((Object)unityAdsLoadError);
                stringBuilder.append(": ");
                stringBuilder.append(string3);
                unityAdsMediationAdapter.log(stringBuilder.toString());
                maxRewardedAdapterListener.onRewardedAdLoadFailed(UnityAdsMediationAdapter.toMaxError(unityAdsLoadError, string3));
            }
        });
    }

    public void onDestroy() {
        BannerView bannerView = this.bannerView;
        if (bannerView != null) {
            bannerView.destroy();
            this.bannerView = null;
        }
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void showInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, final MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing interstitial ad for placement \"");
        stringBuilder.append(string2);
        stringBuilder.append("\"...");
        this.log(stringBuilder.toString());
        UnityAds.show((Activity)activity, (String)string2, (UnityAdsShowOptions)this.createAdShowOptions(), (IUnityAdsShowListener)new IUnityAdsShowListener(){

            @MethodParameters(accessFlags={16}, names={"placementId"})
            @Override
            public void onUnityAdsShowClick(String string2) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Interstitial placement \"");
                stringBuilder.append(string2);
                stringBuilder.append("\" clicked");
                unityAdsMediationAdapter.log(stringBuilder.toString());
                maxInterstitialAdapterListener.onInterstitialAdClicked();
            }

            @MethodParameters(accessFlags={16, 16}, names={"placementId", "state"})
            @Override
            public void onUnityAdsShowComplete(String string2, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Interstitial placement \"");
                stringBuilder.append(string2);
                stringBuilder.append("\" hidden with completion state: ");
                stringBuilder.append((Object)unityAdsShowCompletionState);
                unityAdsMediationAdapter.log(stringBuilder.toString());
                maxInterstitialAdapterListener.onInterstitialAdHidden();
            }

            @MethodParameters(accessFlags={16, 16, 16}, names={"placementId", "error", "message"})
            @Override
            public void onUnityAdsShowFailure(String string2, UnityAds.UnityAdsShowError unityAdsShowError, String string3) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Interstitial placement \"");
                stringBuilder.append(string2);
                stringBuilder.append("\" failed to display with error: ");
                stringBuilder.append((Object)unityAdsShowError);
                stringBuilder.append(": ");
                stringBuilder.append(string3);
                unityAdsMediationAdapter.log(stringBuilder.toString());
                maxInterstitialAdapterListener.onInterstitialAdDisplayFailed(new MaxAdapterError(-4205, "Ad Display Failed", unityAdsShowError.ordinal(), string3));
            }

            @MethodParameters(accessFlags={16}, names={"placementId"})
            @Override
            public void onUnityAdsShowStart(String string2) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Interstitial placement \"");
                stringBuilder.append(string2);
                stringBuilder.append("\" displayed");
                unityAdsMediationAdapter.log(stringBuilder.toString());
                maxInterstitialAdapterListener.onInterstitialAdDisplayed();
            }
        });
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    @Override
    public void showRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, final MaxRewardedAdapterListener maxRewardedAdapterListener) {
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing rewarded ad for placement \"");
        stringBuilder.append(string2);
        stringBuilder.append("\"...");
        this.log(stringBuilder.toString());
        this.configureReward(maxAdapterResponseParameters);
        UnityAds.show((Activity)activity, (String)string2, (UnityAdsShowOptions)this.createAdShowOptions(), (IUnityAdsShowListener)new IUnityAdsShowListener(){

            @MethodParameters(accessFlags={16}, names={"placementId"})
            @Override
            public void onUnityAdsShowClick(String string2) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded ad placement \"");
                stringBuilder.append(string2);
                stringBuilder.append("\" clicked");
                unityAdsMediationAdapter.log(stringBuilder.toString());
                maxRewardedAdapterListener.onRewardedAdClicked();
            }

            @MethodParameters(accessFlags={16, 16}, names={"placementId", "state"})
            @Override
            public void onUnityAdsShowComplete(String string2, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded ad placement \"");
                stringBuilder.append(string2);
                stringBuilder.append("\" hidden with completion state: ");
                stringBuilder.append((Object)unityAdsShowCompletionState);
                unityAdsMediationAdapter.log(stringBuilder.toString());
                maxRewardedAdapterListener.onRewardedAdVideoCompleted();
                if (unityAdsShowCompletionState == UnityAds.UnityAdsShowCompletionState.COMPLETED || UnityAdsMediationAdapter.this.shouldAlwaysRewardUser()) {
                    maxRewardedAdapterListener.onUserRewarded(UnityAdsMediationAdapter.this.getReward());
                }
                maxRewardedAdapterListener.onRewardedAdHidden();
            }

            @MethodParameters(accessFlags={16, 16, 16}, names={"placementId", "error", "message"})
            @Override
            public void onUnityAdsShowFailure(String string2, UnityAds.UnityAdsShowError unityAdsShowError, String string3) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded ad placement \"");
                stringBuilder.append(string2);
                stringBuilder.append("\" failed to display with error: ");
                stringBuilder.append((Object)unityAdsShowError);
                stringBuilder.append(": ");
                stringBuilder.append(string3);
                unityAdsMediationAdapter.log(stringBuilder.toString());
                maxRewardedAdapterListener.onRewardedAdDisplayFailed(new MaxAdapterError(-4205, "Ad Display Failed", unityAdsShowError.ordinal(), string3));
            }

            @MethodParameters(accessFlags={16}, names={"placementId"})
            @Override
            public void onUnityAdsShowStart(String string2) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded ad placement \"");
                stringBuilder.append(string2);
                stringBuilder.append("\" displayed");
                unityAdsMediationAdapter.log(stringBuilder.toString());
                maxRewardedAdapterListener.onRewardedAdDisplayed();
                maxRewardedAdapterListener.onRewardedAdVideoStarted();
            }
        });
    }

}

