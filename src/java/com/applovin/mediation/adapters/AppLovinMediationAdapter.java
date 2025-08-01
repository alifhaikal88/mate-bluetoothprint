/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.view.ViewGroup
 *  androidx.lifecycle.Lifecycle
 *  com.applovin.adview.AppLovinAdView
 *  com.applovin.adview.AppLovinIncentivizedInterstitial
 *  com.applovin.adview.AppLovinInterstitialAd
 *  com.applovin.adview.AppLovinInterstitialAdDialog
 *  com.applovin.impl.adview.AppLovinAppOpenAd
 *  com.applovin.impl.adview.AppLovinRewardedInterstitialAd
 *  com.applovin.impl.sdk.AppLovinError
 *  com.applovin.impl.sdk.ad.i
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAdService
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.adapter.MaxAdapter
 *  com.applovin.mediation.adapter.MaxAdapter$InitializationStatus
 *  com.applovin.mediation.adapter.MaxAdapter$OnCompletionListener
 *  com.applovin.mediation.adapter.MaxAppOpenAdapter
 *  com.applovin.mediation.adapter.MaxInterstitialAdapter
 *  com.applovin.mediation.adapter.MaxRewardedAdapter
 *  com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter
 *  com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters
 *  com.applovin.mediation.adapters.AppLovinAdapterAppOpenListener
 *  com.applovin.mediation.adapters.AppLovinAdapterInterstitialListener
 *  com.applovin.mediation.adapters.AppLovinAdapterNativeListener
 *  com.applovin.mediation.adapters.AppLovinAdapterRewardedInterstitialListener
 *  com.applovin.mediation.adapters.AppLovinAdapterRewardedListener
 *  com.applovin.sdk.AppLovinAdClickListener
 *  com.applovin.sdk.AppLovinAdDisplayListener
 *  com.applovin.sdk.AppLovinAdRewardListener
 *  com.applovin.sdk.AppLovinAdService
 *  com.applovin.sdk.AppLovinAdType
 *  com.applovin.sdk.AppLovinAdVideoPlaybackListener
 *  com.applovin.sdk.AppLovinSdk
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.mediation.adapters;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.adview.AppLovinAppOpenAd;
import com.applovin.impl.adview.AppLovinRewardedInterstitialAd;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.i;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdService;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.AppLovinAdapterAdViewListener;
import com.applovin.mediation.adapters.AppLovinAdapterAppOpenListener;
import com.applovin.mediation.adapters.AppLovinAdapterInterstitialListener;
import com.applovin.mediation.adapters.AppLovinAdapterNativeListener;
import com.applovin.mediation.adapters.AppLovinAdapterRewardedInterstitialListener;
import com.applovin.mediation.adapters.AppLovinAdapterRewardedListener;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;

public class AppLovinMediationAdapter
extends MediationAdapterBase
implements MaxAdViewAdapter,
MaxAppOpenAdapter,
MaxInterstitialAdapter,
MaxRewardedAdapter,
MaxRewardedInterstitialAdapter,
MaxSignalProvider {
    protected AppLovinAdView loadedAdView;
    protected AppLovinAd loadedAppOpenAd;
    protected AppLovinAd loadedInterstitialAd;
    protected AppLovinNativeAd loadedNativeAd;
    protected AppLovinAd loadedRewardedAd;
    protected AppLovinAd loadedRewardedInterstitialAd;

    public AppLovinMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    protected static Bundle getExtraInfo(AppLovinAd appLovinAd) {
        Bundle bundle = new Bundle(1);
        bundle.putBundle("ad_values", ((AppLovinAdImpl)appLovinAd).getMAXAdValues());
        return bundle;
    }

    private void loadFullscreenAd(String string2, MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Object object) {
        if (StringUtils.isValidString(maxAdapterResponseParameters.getBidResponse())) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Loading bidding ");
            stringBuilder.append(maxAdFormat.getLabel());
            stringBuilder.append(" ad...");
            this.log(stringBuilder.toString());
            this.getWrappingSdk().getAdService().loadNextAdForAdToken(maxAdapterResponseParameters.getBidResponse(), (AppLovinAdLoadListener)((i)object));
            return;
        }
        if (StringUtils.isValidString(maxAdapterResponseParameters.getThirdPartyAdPlacementId())) {
            String string3 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Loading mediated ");
            stringBuilder.append(maxAdFormat.getLabel());
            stringBuilder.append(" ad: ");
            stringBuilder.append(string3);
            stringBuilder.append("...");
            this.log(stringBuilder.toString());
            this.getWrappingSdk().getAdService().loadNextAdForZoneId(string3, (AppLovinAdLoadListener)((i)object));
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading mediated ");
        stringBuilder.append(maxAdFormat.getLabel());
        stringBuilder.append(" ad...");
        this.log(stringBuilder.toString());
        this.getWrappingSdk().getAdService().loadNextAdForZoneId(string2, (AppLovinAdLoadListener)((i)object));
    }

    protected static MaxAdapterError toMaxError(AppLovinError appLovinError) {
        MaxAdapterError maxAdapterError = appLovinError.getCode() == -1009 ? MaxAdapterError.NO_CONNECTION : (appLovinError.getCode() == 204 ? MaxAdapterError.NO_FILL : (appLovinError.getCode() == -1 ? MaxAdapterError.INTERNAL_ERROR : (appLovinError.getCode() >= 500 ? MaxAdapterError.SERVER_ERROR : MaxAdapterError.UNSPECIFIED)));
        return new MaxAdapterError(maxAdapterError.getCode(), maxAdapterError.getErrorMessage(), appLovinError.getCode(), appLovinError.getMessage());
    }

    @Override
    public void collectSignal(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, MaxSignalCollectionListener maxSignalCollectionListener) {
        this.log("Collecting signal...");
        maxSignalCollectionListener.onSignalCollected(this.getWrappingSdk().getAdService().getBidToken());
    }

    public String getAdapterVersion() {
        return this.getSdkVersion();
    }

    public String getSdkVersion() {
        return AppLovinSdk.VERSION;
    }

    public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, MaxAdapter.OnCompletionListener onCompletionListener) {
        onCompletionListener.onCompletion(MaxAdapter.InitializationStatus.DOES_NOT_APPLY, null);
    }

    @Override
    public void loadAdViewAd(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity, MaxAdViewAdapterListener maxAdViewAdapterListener) {
        AppLovinAdSize appLovinAdSize;
        AppLovinAdapterAdViewListener appLovinAdapterAdViewListener = new AppLovinAdapterAdViewListener(this, maxAdFormat, maxAdViewAdapterListener);
        if (StringUtils.isValidString(maxAdapterResponseParameters.getBidResponse())) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Loading bidding ");
            stringBuilder.append(maxAdFormat.getLabel());
            stringBuilder.append(" ad...");
            this.log(stringBuilder.toString());
            this.getWrappingSdk().getAdService().loadNextAdForAdToken(maxAdapterResponseParameters.getBidResponse(), (AppLovinAdLoadListener)((Object)appLovinAdapterAdViewListener));
            return;
        }
        if (StringUtils.isValidString(maxAdapterResponseParameters.getThirdPartyAdPlacementId())) {
            String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Loading mediated ");
            stringBuilder.append(maxAdFormat.getLabel());
            stringBuilder.append(" ad: ");
            stringBuilder.append(string2);
            stringBuilder.append("...");
            this.log(stringBuilder.toString());
            this.getWrappingSdk().getAdService().loadNextAdForZoneId(string2, (AppLovinAdLoadListener)((Object)appLovinAdapterAdViewListener));
            return;
        }
        if (maxAdFormat == MaxAdFormat.BANNER) {
            appLovinAdSize = AppLovinAdSize.BANNER;
        } else if (maxAdFormat == MaxAdFormat.MREC) {
            appLovinAdSize = AppLovinAdSize.MREC;
        } else {
            MaxAdFormat maxAdFormat2 = MaxAdFormat.LEADER;
            appLovinAdSize = null;
            if (maxAdFormat == maxAdFormat2) {
                appLovinAdSize = AppLovinAdSize.LEADER;
            }
        }
        if (appLovinAdSize != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Loading regular ");
            stringBuilder.append(maxAdFormat.getLabel());
            stringBuilder.append(" ad...");
            this.log(stringBuilder.toString());
            this.getWrappingSdk().getAdService().loadNextAd(appLovinAdSize, (AppLovinAdLoadListener)((Object)appLovinAdapterAdViewListener));
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to load ad for format: ");
        stringBuilder.append((Object)maxAdFormat);
        this.log(stringBuilder.toString());
        maxAdViewAdapterListener.onAdViewAdLoadFailed(MaxAdapterError.INTERNAL_ERROR);
    }

    @Override
    public void loadAppOpenAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxAppOpenAdapterListener maxAppOpenAdapterListener) {
        this.loadFullscreenAd("inter_appopen", maxAdapterResponseParameters, MaxAdFormat.APP_OPEN, (Object)new AppLovinAdapterAppOpenListener(this, maxAppOpenAdapterListener));
    }

    public void loadInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        this.loadFullscreenAd("inter_regular", maxAdapterResponseParameters, MaxAdFormat.INTERSTITIAL, (Object)new AppLovinAdapterInterstitialListener(this, maxInterstitialAdapterListener));
    }

    @Override
    public void loadNativeAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxNativeAdAdapterListener maxNativeAdAdapterListener) {
        if (TextUtils.isEmpty((CharSequence)maxAdapterResponseParameters.getBidResponse())) {
            maxNativeAdAdapterListener.onNativeAdLoadFailed(MaxAdapterError.INVALID_CONFIGURATION);
            return;
        }
        this.d("Loading bidding native ad...");
        this.getWrappingSdk().a().w().loadNextAdForAdToken(maxAdapterResponseParameters.getBidResponse(), (AppLovinNativeAdLoadListener)new AppLovinAdapterNativeListener(maxAdapterResponseParameters, this, maxNativeAdAdapterListener));
    }

    public void loadRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        AppLovinAdapterRewardedListener appLovinAdapterRewardedListener = new AppLovinAdapterRewardedListener(this, maxRewardedAdapterListener);
        this.loadFullscreenAd("inter_videoa", maxAdapterResponseParameters, MaxAdFormat.REWARDED, (Object)appLovinAdapterRewardedListener);
    }

    public void loadRewardedInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedInterstitialAdapterListener maxRewardedInterstitialAdapterListener) {
        AppLovinAdapterRewardedInterstitialListener appLovinAdapterRewardedInterstitialListener = new AppLovinAdapterRewardedInterstitialListener(this, maxRewardedInterstitialAdapterListener);
        this.loadFullscreenAd("inter_autorew", maxAdapterResponseParameters, MaxAdFormat.REWARDED_INTERSTITIAL, (Object)appLovinAdapterRewardedInterstitialListener);
    }

    public void onDestroy() {
        AppLovinNativeAd appLovinNativeAd;
        this.loadedInterstitialAd = null;
        this.loadedAppOpenAd = null;
        this.loadedRewardedAd = null;
        this.loadedRewardedInterstitialAd = null;
        AppLovinAdView appLovinAdView = this.loadedAdView;
        if (appLovinAdView != null) {
            appLovinAdView.destroy();
            this.loadedAdView = null;
        }
        if ((appLovinNativeAd = this.loadedNativeAd) instanceof AppLovinNativeAdImpl) {
            ((AppLovinNativeAdImpl)appLovinNativeAd).destroy();
            this.loadedNativeAd = null;
        }
    }

    @Override
    public void showAppOpenAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxAppOpenAdapterListener maxAppOpenAdapterListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing app open ad: ");
        stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        AppLovinAppOpenAd appLovinAppOpenAd = new AppLovinAppOpenAd(this.getWrappingSdk());
        AppLovinAdapterAppOpenListener appLovinAdapterAppOpenListener = new AppLovinAdapterAppOpenListener(this, maxAppOpenAdapterListener);
        appLovinAppOpenAd.setAdDisplayListener((AppLovinAdDisplayListener)appLovinAdapterAppOpenListener);
        appLovinAppOpenAd.setAdClickListener((AppLovinAdClickListener)appLovinAdapterAppOpenListener);
        appLovinAppOpenAd.show(this.loadedAppOpenAd);
    }

    public void showInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing interstitial: ");
        stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialog = AppLovinInterstitialAd.create((AppLovinSdk)this.getWrappingSdk(), (Context)activity);
        AppLovinAdapterInterstitialListener appLovinAdapterInterstitialListener = new AppLovinAdapterInterstitialListener(this, maxInterstitialAdapterListener);
        appLovinInterstitialAdDialog.setAdDisplayListener((AppLovinAdDisplayListener)appLovinAdapterInterstitialListener);
        appLovinInterstitialAdDialog.setAdClickListener((AppLovinAdClickListener)appLovinAdapterInterstitialListener);
        appLovinInterstitialAdDialog.showAndRender(this.loadedInterstitialAd);
    }

    @Override
    public void showInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing interstitial ad view: ");
        stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialog = AppLovinInterstitialAd.create((AppLovinSdk)this.getWrappingSdk(), (Context)activity);
        AppLovinAdapterInterstitialListener appLovinAdapterInterstitialListener = new AppLovinAdapterInterstitialListener(this, maxInterstitialAdapterListener);
        appLovinInterstitialAdDialog.setAdDisplayListener((AppLovinAdDisplayListener)appLovinAdapterInterstitialListener);
        appLovinInterstitialAdDialog.setAdClickListener((AppLovinAdClickListener)appLovinAdapterInterstitialListener);
        appLovinInterstitialAdDialog.showAndRender(this.loadedInterstitialAd, viewGroup, lifecycle);
    }

    public void showRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing rewarded ad: ");
        stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        this.configureReward(maxAdapterResponseParameters);
        AppLovinIncentivizedInterstitial appLovinIncentivizedInterstitial = AppLovinIncentivizedInterstitial.create((AppLovinSdk)this.getWrappingSdk());
        AppLovinAdapterRewardedListener appLovinAdapterRewardedListener = new AppLovinAdapterRewardedListener(this, maxRewardedAdapterListener);
        appLovinIncentivizedInterstitial.show(this.loadedRewardedAd, (Context)activity, (AppLovinAdRewardListener)appLovinAdapterRewardedListener, (AppLovinAdVideoPlaybackListener)appLovinAdapterRewardedListener, (AppLovinAdDisplayListener)appLovinAdapterRewardedListener, (AppLovinAdClickListener)appLovinAdapterRewardedListener);
    }

    @Override
    public void showRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing rewarded ad view: ");
        stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        this.configureReward(maxAdapterResponseParameters);
        AppLovinIncentivizedInterstitial appLovinIncentivizedInterstitial = AppLovinIncentivizedInterstitial.create((AppLovinSdk)this.getWrappingSdk());
        AppLovinAdapterRewardedListener appLovinAdapterRewardedListener = new AppLovinAdapterRewardedListener(this, maxRewardedAdapterListener);
        appLovinIncentivizedInterstitial.show(this.loadedRewardedAd, viewGroup, lifecycle, (Context)activity, (AppLovinAdRewardListener)appLovinAdapterRewardedListener, (AppLovinAdVideoPlaybackListener)appLovinAdapterRewardedListener, (AppLovinAdDisplayListener)appLovinAdapterRewardedListener, (AppLovinAdClickListener)appLovinAdapterRewardedListener);
    }

    public void showRewardedInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedInterstitialAdapterListener maxRewardedInterstitialAdapterListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing rewarded interstitial ad: ");
        stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        AppLovinAdapterRewardedInterstitialListener appLovinAdapterRewardedInterstitialListener = new AppLovinAdapterRewardedInterstitialListener(this, maxRewardedInterstitialAdapterListener);
        if (this.loadedRewardedInterstitialAd.getType() == AppLovinAdType.AUTO_INCENTIVIZED) {
            this.configureReward(maxAdapterResponseParameters);
            AppLovinRewardedInterstitialAd appLovinRewardedInterstitialAd = new AppLovinRewardedInterstitialAd(this.getWrappingSdk());
            appLovinRewardedInterstitialAd.setAdDisplayListener((AppLovinAdDisplayListener)appLovinAdapterRewardedInterstitialListener);
            appLovinRewardedInterstitialAd.setAdClickListener((AppLovinAdClickListener)appLovinAdapterRewardedInterstitialListener);
            appLovinRewardedInterstitialAd.setAdVideoPlaybackListener((AppLovinAdVideoPlaybackListener)appLovinAdapterRewardedInterstitialListener);
            appLovinRewardedInterstitialAd.show(this.loadedRewardedInterstitialAd, (Context)activity, (AppLovinAdRewardListener)appLovinAdapterRewardedInterstitialListener);
            return;
        }
        this.log("Rewarded interstitial is regular interstitial");
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialog = AppLovinInterstitialAd.create((AppLovinSdk)this.getWrappingSdk(), (Context)activity);
        appLovinInterstitialAdDialog.setAdDisplayListener((AppLovinAdDisplayListener)appLovinAdapterRewardedInterstitialListener);
        appLovinInterstitialAdDialog.setAdClickListener((AppLovinAdClickListener)appLovinAdapterRewardedInterstitialListener);
        appLovinInterstitialAdDialog.setAdVideoPlaybackListener((AppLovinAdVideoPlaybackListener)appLovinAdapterRewardedInterstitialListener);
        appLovinInterstitialAdDialog.showAndRender(this.loadedRewardedInterstitialAd);
    }
}

