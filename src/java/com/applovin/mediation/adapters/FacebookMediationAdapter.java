/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.drawable.Drawable
 *  android.net.Uri
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.widget.Button
 *  android.widget.FrameLayout
 *  android.widget.ImageView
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
 *  com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter
 *  com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener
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
 *  com.facebook.ads.Ad
 *  com.facebook.ads.AdError
 *  com.facebook.ads.AdExperienceType
 *  com.facebook.ads.AdListener
 *  com.facebook.ads.AdOptionsView
 *  com.facebook.ads.AdSettings
 *  com.facebook.ads.AdSize
 *  com.facebook.ads.AdView
 *  com.facebook.ads.AdView$AdViewLoadConfig
 *  com.facebook.ads.AdView$AdViewLoadConfigBuilder
 *  com.facebook.ads.AudienceNetworkAds
 *  com.facebook.ads.AudienceNetworkAds$InitListener
 *  com.facebook.ads.AudienceNetworkAds$InitResult
 *  com.facebook.ads.AudienceNetworkAds$InitSettingsBuilder
 *  com.facebook.ads.BidderTokenProvider
 *  com.facebook.ads.BuildConfig
 *  com.facebook.ads.InterstitialAd
 *  com.facebook.ads.InterstitialAd$InterstitialAdLoadConfigBuilder
 *  com.facebook.ads.InterstitialAd$InterstitialLoadAdConfig
 *  com.facebook.ads.InterstitialAdExtendedListener
 *  com.facebook.ads.InterstitialAdListener
 *  com.facebook.ads.MediaView
 *  com.facebook.ads.NativeAd
 *  com.facebook.ads.NativeAdBase
 *  com.facebook.ads.NativeAdBase$Image
 *  com.facebook.ads.NativeAdBase$NativeAdLoadConfigBuilder
 *  com.facebook.ads.NativeAdBase$NativeLoadAdConfig
 *  com.facebook.ads.NativeAdLayout
 *  com.facebook.ads.NativeAdListener
 *  com.facebook.ads.NativeAdView
 *  com.facebook.ads.NativeBannerAd
 *  com.facebook.ads.RewardedVideoAd
 *  com.facebook.ads.RewardedVideoAd$RewardedVideoAdLoadConfigBuilder
 *  com.facebook.ads.RewardedVideoAd$RewardedVideoLoadAdConfig
 *  com.facebook.ads.RewardedVideoAdExtendedListener
 *  com.facebook.ads.RewardedVideoAdListener
 *  dalvik.annotation.MethodParameters
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.mediation.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxRewardedInterstitialAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener;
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
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.AdSettings;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.BidderTokenProvider;
import com.facebook.ads.BuildConfig;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdExtendedListener;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeAdView;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdExtendedListener;
import com.facebook.ads.RewardedVideoAdListener;
import dalvik.annotation.MethodParameters;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class FacebookMediationAdapter
extends MediationAdapterBase
implements MaxInterstitialAdapter,
MaxRewardedInterstitialAdapter,
MaxRewardedAdapter,
MaxAdViewAdapter,
MaxSignalProvider {
    private static final AtomicBoolean INITIALIZED = new AtomicBoolean();
    private static MaxAdapter.InitializationStatus sStatus;
    private AdView mAdView;
    private InterstitialAd mInterstitialAd;
    private NativeAd mNativeAd;
    private NativeBannerAd mNativeBannerAd;
    private RewardedVideoAd mRewardedInterAd;
    private RewardedVideoAd mRewardedVideoAd;
    private final AtomicBoolean onInterstitialAdHiddenCalled = new AtomicBoolean();
    private final AtomicBoolean onRewardedAdHiddenCalled = new AtomicBoolean();
    private final AtomicBoolean onRewardedAdVideoCompletedCalled = new AtomicBoolean();

    @MethodParameters(accessFlags={16}, names={"sdk"})
    public FacebookMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"maxNativeAd", "templateName", "activity"})
    private MaxNativeAdView createMaxNativeAdView(MaxNativeAd maxNativeAd, String string, Activity activity) {
        if (AppLovinSdk.VERSION_CODE >= 11010000) {
            return new MaxNativeAdView(maxNativeAd, string, this.getApplicationContext());
        }
        return new MaxNativeAdView(maxNativeAd, string, activity);
    }

    @MethodParameters(accessFlags={0}, names={"activity"})
    private Context getContext(Activity activity) {
        if (activity != null) {
            return activity.getApplicationContext();
        }
        return this.getApplicationContext();
    }

    private String getMediationIdentifier() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("APPLOVIN_");
        stringBuilder.append(AppLovinSdk.VERSION);
        stringBuilder.append(":");
        stringBuilder.append(this.getAdapterVersion());
        return stringBuilder.toString();
    }

    @MethodParameters(accessFlags={16}, names={"adFormat"})
    private AdSize toAdSize(MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.BANNER) {
            return AdSize.BANNER_HEIGHT_50;
        }
        if (maxAdFormat == MaxAdFormat.LEADER) {
            return AdSize.BANNER_HEIGHT_90;
        }
        if (maxAdFormat == MaxAdFormat.MREC) {
            return AdSize.RECTANGLE_HEIGHT_250;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid ad format: ");
        stringBuilder.append((Object)maxAdFormat);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    /*
     * Exception decompiling
     */
    @MethodParameters(accessFlags={16}, names={"facebookError"})
    private static MaxAdapterError toMaxError(AdError var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:328)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:462)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    @MethodParameters(accessFlags={16}, names={"parameters"})
    private void updateAdSettings(MaxAdapterParameters maxAdapterParameters) {
        Boolean bl;
        String string;
        Bundle bundle = maxAdapterParameters.getServerParameters();
        if (bundle.containsKey("video_autoplay")) {
            AdSettings.setVideoAutoplay((boolean)bundle.getBoolean("video_autoplay"));
        }
        if ((bl = maxAdapterParameters.isAgeRestrictedUser()) != null) {
            AdSettings.setMixedAudience((boolean)bl);
        }
        if (!TextUtils.isEmpty((CharSequence)(string = bundle.getString("test_device_ids", null)))) {
            AdSettings.addTestDevices((Collection)Arrays.asList((Object[])string.split(",")));
        }
        AdSettings.setMediationService((String)this.getMediationIdentifier());
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "callback"})
    @Override
    public void collectSignal(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, MaxSignalCollectionListener maxSignalCollectionListener) {
        this.log("Collecting signal...");
        this.updateAdSettings((MaxAdapterParameters)maxAdapterSignalCollectionParameters);
        maxSignalCollectionListener.onSignalCollected(BidderTokenProvider.getBidderToken((Context)this.getContext(activity)));
    }

    public String getAdapterVersion() {
        return "6.16.0.2";
    }

    public String getSdkVersion() {
        return this.getVersionString(BuildConfig.class, "VERSION_NAME");
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "onCompletionListener"})
    public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, final MaxAdapter.OnCompletionListener onCompletionListener) {
        this.updateAdSettings(maxAdapterInitializationParameters);
        if (INITIALIZED.compareAndSet(false, true)) {
            sStatus = MaxAdapter.InitializationStatus.INITIALIZING;
            ArrayList arrayList = maxAdapterInitializationParameters.getServerParameters().getStringArrayList("placement_ids");
            AudienceNetworkAds.InitListener initListener = new AudienceNetworkAds.InitListener(){

                @MethodParameters(accessFlags={16}, names={"initResult"})
                public void onInitialized(AudienceNetworkAds.InitResult initResult) {
                    if (initResult.isSuccess()) {
                        FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Facebook SDK successfully finished initialization: ");
                        stringBuilder.append(initResult.getMessage());
                        facebookMediationAdapter.log(stringBuilder.toString());
                        sStatus = MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS;
                        onCompletionListener.onCompletion(sStatus, null);
                        return;
                    }
                    FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Facebook SDK failed to finished initialization: ");
                    stringBuilder.append(initResult.getMessage());
                    facebookMediationAdapter.log(stringBuilder.toString());
                    sStatus = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
                    onCompletionListener.onCompletion(sStatus, initResult.getMessage());
                }
            };
            if (maxAdapterInitializationParameters.isTesting()) {
                AdSettings.setDebugBuild((boolean)true);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Initializing Facebook SDK with placements: ");
            stringBuilder.append((Object)arrayList);
            this.log(stringBuilder.toString());
            AudienceNetworkAds.buildInitSettings((Context)this.getContext(activity)).withMediationService(this.getMediationIdentifier()).withPlacementIds((List)arrayList).withInitListener(initListener).initialize();
            return;
        }
        this.log("Facebook attempted initialization already - marking initialization as completed");
        onCompletionListener.onCompletion(sStatus, null);
    }

    @MethodParameters(accessFlags={16, 16, 16, 16}, names={"parameters", "adFormat", "activity", "listener"})
    public void loadAdViewAd(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity, MaxAdViewAdapterListener maxAdViewAdapterListener) {
        AdView adView;
        String string = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        boolean bl = maxAdapterResponseParameters.getServerParameters().getBoolean("is_native");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading");
        String string2 = bl ? " native " : " ";
        stringBuilder.append(string2);
        stringBuilder.append(maxAdFormat.getLabel());
        stringBuilder.append(" ad: ");
        stringBuilder.append(string);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        this.updateAdSettings((MaxAdapterParameters)maxAdapterResponseParameters);
        if (bl) {
            NativeAd nativeAd;
            this.mNativeAd = nativeAd = new NativeAd(this.getContext(activity), string);
            NativeAdBase.NativeAdLoadConfigBuilder nativeAdLoadConfigBuilder = nativeAd.buildLoadAdConfig();
            NativeAdViewListener nativeAdViewListener = new NativeAdViewListener(maxAdapterResponseParameters.getServerParameters(), maxAdFormat, activity, maxAdViewAdapterListener);
            nativeAd.loadAd(nativeAdLoadConfigBuilder.withAdListener((NativeAdListener)nativeAdViewListener).withBid(maxAdapterResponseParameters.getBidResponse()).build());
            return;
        }
        this.mAdView = adView = new AdView(this.getContext(activity), string, this.toAdSize(maxAdFormat));
        adView.loadAd(adView.buildLoadAdConfig().withAdListener((AdListener)new AdViewListener(maxAdFormat, maxAdViewAdapterListener)).withBid(maxAdapterResponseParameters.getBidResponse()).build());
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void loadInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        InterstitialAd interstitialAd;
        String string = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading interstitial ad: ");
        stringBuilder.append(string);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        this.updateAdSettings((MaxAdapterParameters)maxAdapterResponseParameters);
        this.mInterstitialAd = interstitialAd = new InterstitialAd(activity.getApplicationContext(), string);
        InterstitialAd.InterstitialAdLoadConfigBuilder interstitialAdLoadConfigBuilder = interstitialAd.buildLoadAdConfig().withAdListener((com.facebook.ads.InterstitialAdListener)new InterstitialAdListener(maxInterstitialAdapterListener));
        if (this.mInterstitialAd.isAdLoaded() && !this.mInterstitialAd.isAdInvalidated()) {
            this.log("An interstitial ad has been loaded already");
            maxInterstitialAdapterListener.onInterstitialAdLoaded();
            return;
        }
        this.log("Loading bidding interstitial ad...");
        this.mInterstitialAd.loadAd(interstitialAdLoadConfigBuilder.withBid(maxAdapterResponseParameters.getBidResponse()).build());
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void loadNativeAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxNativeAdAdapterListener maxNativeAdAdapterListener) {
        NativeAd nativeAd;
        boolean bl = BundleUtils.getBoolean("is_native_banner", maxAdapterResponseParameters.getServerParameters());
        String string = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading native ");
        String string2 = bl ? "banner " : "";
        stringBuilder.append(string2);
        stringBuilder.append("ad: ");
        stringBuilder.append(string);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        this.updateAdSettings((MaxAdapterParameters)maxAdapterResponseParameters);
        Context context = this.getContext(activity);
        if (bl) {
            NativeBannerAd nativeBannerAd;
            this.mNativeBannerAd = nativeBannerAd = new NativeBannerAd(context, string);
            nativeBannerAd.loadAd(nativeBannerAd.buildLoadAdConfig().withAdListener((NativeAdListener)new MaxNativeAdListener(maxAdapterResponseParameters.getServerParameters(), context, maxNativeAdAdapterListener)).withBid(maxAdapterResponseParameters.getBidResponse()).build());
            return;
        }
        this.mNativeAd = nativeAd = new NativeAd(context, string);
        nativeAd.loadAd(nativeAd.buildLoadAdConfig().withAdListener((NativeAdListener)new MaxNativeAdListener(maxAdapterResponseParameters.getServerParameters(), context, maxNativeAdAdapterListener)).withBid(maxAdapterResponseParameters.getBidResponse()).build());
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void loadRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        RewardedVideoAd rewardedVideoAd;
        String string = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading rewarded: ");
        stringBuilder.append(string);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        this.updateAdSettings((MaxAdapterParameters)maxAdapterResponseParameters);
        this.mRewardedVideoAd = rewardedVideoAd = new RewardedVideoAd(activity.getApplicationContext(), string);
        RewardedVideoAd.RewardedVideoAdLoadConfigBuilder rewardedVideoAdLoadConfigBuilder = rewardedVideoAd.buildLoadAdConfig().withAdListener((RewardedVideoAdListener)new RewardedAdListener(maxRewardedAdapterListener));
        if (this.mRewardedVideoAd.isAdLoaded() && !this.mRewardedVideoAd.isAdInvalidated()) {
            this.log("A rewarded ad has been loaded already");
            maxRewardedAdapterListener.onRewardedAdLoaded();
            return;
        }
        this.log("Loading bidding rewarded ad...");
        this.mRewardedVideoAd.loadAd(rewardedVideoAdLoadConfigBuilder.withBid(maxAdapterResponseParameters.getBidResponse()).build());
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void loadRewardedInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, final MaxRewardedInterstitialAdapterListener maxRewardedInterstitialAdapterListener) {
        RewardedVideoAd rewardedVideoAd;
        final String string = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading rewarded interstitial: ");
        stringBuilder.append(string);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        this.updateAdSettings((MaxAdapterParameters)maxAdapterResponseParameters);
        this.mRewardedInterAd = rewardedVideoAd = new RewardedVideoAd(activity.getApplicationContext(), string);
        RewardedVideoAd.RewardedVideoAdLoadConfigBuilder rewardedVideoAdLoadConfigBuilder = rewardedVideoAd.buildLoadAdConfig().withAdExperience(AdExperienceType.AD_EXPERIENCE_TYPE_REWARDED_INTERSTITIAL).withAdListener((RewardedVideoAdListener)new RewardedVideoAdExtendedListener(){
            private boolean hasGrantedReward;

            @MethodParameters(accessFlags={16}, names={"ad"})
            public void onAdClicked(Ad ad2) {
                FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded interstitial ad clicked: ");
                stringBuilder.append(string);
                facebookMediationAdapter.log(stringBuilder.toString());
                maxRewardedInterstitialAdapterListener.onRewardedInterstitialAdClicked();
            }

            @MethodParameters(accessFlags={16}, names={"ad"})
            public void onAdLoaded(Ad ad2) {
                FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded interstitial ad loaded: ");
                stringBuilder.append(string);
                facebookMediationAdapter.log(stringBuilder.toString());
                maxRewardedInterstitialAdapterListener.onRewardedInterstitialAdLoaded();
            }

            @MethodParameters(accessFlags={16, 16}, names={"ad", "adError"})
            public void onError(Ad ad2, AdError adError) {
                MaxAdapterError maxAdapterError = FacebookMediationAdapter.toMaxError(adError);
                FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded interstitial ad (");
                stringBuilder.append(string);
                stringBuilder.append(") failed to load with error: ");
                stringBuilder.append((Object)maxAdapterError);
                facebookMediationAdapter.log(stringBuilder.toString());
                maxRewardedInterstitialAdapterListener.onRewardedInterstitialAdLoadFailed(maxAdapterError);
            }

            @MethodParameters(accessFlags={16}, names={"ad"})
            public void onLoggingImpression(Ad ad2) {
                FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded interstitial ad logging impression: ");
                stringBuilder.append(string);
                facebookMediationAdapter.log(stringBuilder.toString());
                maxRewardedInterstitialAdapterListener.onRewardedInterstitialAdDisplayed();
                maxRewardedInterstitialAdapterListener.onRewardedInterstitialAdVideoStarted();
            }

            public void onRewardedVideoActivityDestroyed() {
                FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded interstitial ad Activity destroyed: ");
                stringBuilder.append(string);
                facebookMediationAdapter.log(stringBuilder.toString());
                if (FacebookMediationAdapter.this.onRewardedAdVideoCompletedCalled.compareAndSet(false, true)) {
                    maxRewardedInterstitialAdapterListener.onRewardedInterstitialAdVideoCompleted();
                }
                if (FacebookMediationAdapter.this.onRewardedAdHiddenCalled.compareAndSet(false, true)) {
                    maxRewardedInterstitialAdapterListener.onRewardedInterstitialAdHidden();
                }
            }

            public void onRewardedVideoClosed() {
                if (FacebookMediationAdapter.this.onRewardedAdHiddenCalled.compareAndSet(false, true)) {
                    if (this.hasGrantedReward || FacebookMediationAdapter.this.shouldAlwaysRewardUser()) {
                        MaxReward maxReward = FacebookMediationAdapter.this.getReward();
                        FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Rewarded user with reward: ");
                        stringBuilder.append((Object)maxReward);
                        facebookMediationAdapter.log(stringBuilder.toString());
                        maxRewardedInterstitialAdapterListener.onUserRewarded(maxReward);
                    }
                    FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Rewarded interstitial ad hidden: ");
                    stringBuilder.append(string);
                    facebookMediationAdapter.log(stringBuilder.toString());
                    maxRewardedInterstitialAdapterListener.onRewardedInterstitialAdHidden();
                    return;
                }
                FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded interstitial ad hidden: ");
                stringBuilder.append(string);
                facebookMediationAdapter.log(stringBuilder.toString());
            }

            public void onRewardedVideoCompleted() {
                FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded interstitial ad video completed: ");
                stringBuilder.append(string);
                facebookMediationAdapter.log(stringBuilder.toString());
                if (FacebookMediationAdapter.this.onRewardedAdVideoCompletedCalled.compareAndSet(false, true)) {
                    maxRewardedInterstitialAdapterListener.onRewardedInterstitialAdVideoCompleted();
                    this.hasGrantedReward = true;
                }
            }
        });
        if (this.mRewardedInterAd.isAdLoaded() && !this.mRewardedInterAd.isAdInvalidated()) {
            this.log("A rewarded interstitial ad has been loaded already");
            maxRewardedInterstitialAdapterListener.onRewardedInterstitialAdLoaded();
            return;
        }
        this.log("Loading bidding rewarded interstitial ad...");
        this.mRewardedInterAd.loadAd(rewardedVideoAdLoadConfigBuilder.withBid(maxAdapterResponseParameters.getBidResponse()).build());
    }

    public void onDestroy() {
        NativeAd nativeAd;
        RewardedVideoAd rewardedVideoAd;
        NativeBannerAd nativeBannerAd;
        RewardedVideoAd rewardedVideoAd2;
        AdView adView;
        InterstitialAd interstitialAd = this.mInterstitialAd;
        if (interstitialAd != null) {
            interstitialAd.destroy();
            this.mInterstitialAd = null;
        }
        if ((rewardedVideoAd = this.mRewardedVideoAd) != null) {
            rewardedVideoAd.destroy();
            this.mRewardedVideoAd = null;
        }
        if ((rewardedVideoAd2 = this.mRewardedInterAd) != null) {
            rewardedVideoAd2.destroy();
            this.mRewardedInterAd = null;
        }
        if ((adView = this.mAdView) != null) {
            adView.destroy();
            this.mAdView = null;
        }
        if ((nativeAd = this.mNativeAd) != null) {
            nativeAd.unregisterView();
            this.mNativeAd.destroy();
            this.mNativeAd = null;
        }
        if ((nativeBannerAd = this.mNativeBannerAd) != null) {
            nativeBannerAd.unregisterView();
            this.mNativeBannerAd.destroy();
            this.mNativeBannerAd = null;
        }
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void showInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing interstitial ad: ");
        stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        InterstitialAd interstitialAd = this.mInterstitialAd;
        if (interstitialAd != null && interstitialAd.isAdLoaded()) {
            if (!this.mInterstitialAd.isAdInvalidated()) {
                this.mInterstitialAd.show();
                return;
            }
            this.log("Unable to show interstitial - ad expired...");
            maxInterstitialAdapterListener.onInterstitialAdDisplayFailed(MaxAdapterError.AD_EXPIRED);
            return;
        }
        this.log("Unable to show interstitial - no ad loaded...");
        maxInterstitialAdapterListener.onInterstitialAdDisplayFailed(new MaxAdapterError(-4205, "Ad Display Failed", 0, "Interstitial ad not ready"));
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void showRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing rewarded ad: ");
        stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        RewardedVideoAd rewardedVideoAd = this.mRewardedVideoAd;
        if (rewardedVideoAd != null && rewardedVideoAd.isAdLoaded()) {
            if (!this.mRewardedVideoAd.isAdInvalidated()) {
                this.configureReward(maxAdapterResponseParameters);
                this.mRewardedVideoAd.show();
                return;
            }
            this.log("Unable to show rewarded ad - ad expired...");
            maxRewardedAdapterListener.onRewardedAdDisplayFailed(MaxAdapterError.AD_EXPIRED);
            return;
        }
        this.log("Unable to show rewarded ad - no ad loaded...");
        maxRewardedAdapterListener.onRewardedAdDisplayFailed(new MaxAdapterError(-4205, "Ad Display Failed", 0, "Rewarded ad not ready"));
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void showRewardedInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedInterstitialAdapterListener maxRewardedInterstitialAdapterListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing rewarded interstitial ad: ");
        stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        RewardedVideoAd rewardedVideoAd = this.mRewardedInterAd;
        if (rewardedVideoAd != null && rewardedVideoAd.isAdLoaded()) {
            if (!this.mRewardedInterAd.isAdInvalidated()) {
                this.configureReward(maxAdapterResponseParameters);
                this.mRewardedInterAd.show();
                return;
            }
            this.log("Unable to show rewarded interstitial ad - ad expired...");
            maxRewardedInterstitialAdapterListener.onRewardedInterstitialAdDisplayFailed(MaxAdapterError.AD_EXPIRED);
            return;
        }
        this.log("Unable to show rewarded interstitial ad - no ad loaded...");
        maxRewardedInterstitialAdapterListener.onRewardedInterstitialAdDisplayFailed(new MaxAdapterError(-4205, "Ad Display Failed", 0, "Rewarded Interstitial ad not ready"));
    }

    private class AdViewListener
    implements AdListener {
        final MaxAdFormat adFormat;
        final MaxAdViewAdapterListener listener;

        @MethodParameters(accessFlags={4112, 16, 16}, names={"this$0", "adFormat", "listener"})
        AdViewListener(MaxAdFormat maxAdFormat, MaxAdViewAdapterListener maxAdViewAdapterListener) {
            this.adFormat = maxAdFormat;
            this.listener = maxAdViewAdapterListener;
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        public void onAdClicked(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad clicked: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdClicked();
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        public void onAdLoaded(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad loaded: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdLoaded((View)FacebookMediationAdapter.this.mAdView);
        }

        @MethodParameters(accessFlags={16, 16}, names={"ad", "adError"})
        public void onError(Ad ad2, AdError adError) {
            MaxAdapterError maxAdapterError = FacebookMediationAdapter.toMaxError(adError);
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad (");
            stringBuilder.append(ad2.getPlacementId());
            stringBuilder.append(") failed to load with error (");
            stringBuilder.append((Object)maxAdapterError);
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdLoadFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        public void onLoggingImpression(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad displayed: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdDisplayed();
        }
    }

    private class InterstitialAdListener
    implements InterstitialAdExtendedListener {
        private final MaxInterstitialAdapterListener listener;

        @MethodParameters(accessFlags={4112, 16}, names={"this$0", "listener"})
        InterstitialAdListener(MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
            this.listener = maxInterstitialAdapterListener;
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        public void onAdClicked(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad clicked: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onInterstitialAdClicked();
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        public void onAdLoaded(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad loaded: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onInterstitialAdLoaded();
        }

        @MethodParameters(accessFlags={16, 16}, names={"ad", "adError"})
        public void onError(Ad ad2, AdError adError) {
            MaxAdapterError maxAdapterError = FacebookMediationAdapter.toMaxError(adError);
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad (");
            stringBuilder.append(ad2.getPlacementId());
            stringBuilder.append(") failed to load with error: ");
            stringBuilder.append((Object)maxAdapterError);
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onInterstitialAdLoadFailed(maxAdapterError);
        }

        public void onInterstitialActivityDestroyed() {
            FacebookMediationAdapter.this.log("Interstitial ad Activity destroyed");
            if (FacebookMediationAdapter.this.onInterstitialAdHiddenCalled.compareAndSet(false, true)) {
                this.listener.onInterstitialAdHidden();
            }
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        public void onInterstitialDismissed(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad hidden: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            if (FacebookMediationAdapter.this.onInterstitialAdHiddenCalled.compareAndSet(false, true)) {
                this.listener.onInterstitialAdHidden();
            }
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        public void onInterstitialDisplayed(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad displayed: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        public void onLoggingImpression(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad logging impression: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onInterstitialAdDisplayed();
        }

        public void onRewardedAdCompleted() {
        }

        public void onRewardedAdServerFailed() {
        }

        public void onRewardedAdServerSucceeded() {
        }
    }

    private class MaxFacebookNativeAd
    extends MaxNativeAd {
        @MethodParameters(accessFlags={4112, 16}, names={"this$0", "builder"})
        private MaxFacebookNativeAd(MaxNativeAd.Builder builder) {
            super(builder);
        }

        /*
         * Enabled aggressive block sorting
         */
        @MethodParameters(accessFlags={16, 16}, names={"clickableViews", "container"})
        public boolean prepareForInteraction(List<View> list, ViewGroup viewGroup) {
            ImageView imageView;
            void var3_5;
            block9 : {
                View view;
                if (FacebookMediationAdapter.this.mNativeAd != null) {
                    NativeAd nativeAd = FacebookMediationAdapter.this.mNativeAd;
                } else {
                    NativeBannerAd nativeBannerAd = FacebookMediationAdapter.this.mNativeBannerAd;
                }
                if (var3_5 == null) {
                    FacebookMediationAdapter.this.e("Failed to register native ad views: native ad is null.");
                    return false;
                }
                if (list.isEmpty()) {
                    FacebookMediationAdapter.this.e("No clickable views to prepare");
                    return false;
                }
                Iterator iterator = list.iterator();
                do {
                    boolean bl = iterator.hasNext();
                    imageView = null;
                    if (!bl) break block9;
                } while (!((view = (View)iterator.next()) instanceof ImageView));
                imageView = (ImageView)view;
            }
            if (this.getMediaView() != null) {
                list.add((Object)this.getMediaView());
            }
            if (!(var3_5 instanceof NativeBannerAd)) {
                ((NativeAd)var3_5).registerViewForInteraction((View)viewGroup, (MediaView)this.getMediaView(), imageView, list);
                return true;
            }
            if (imageView != null) {
                ((NativeBannerAd)var3_5).registerViewForInteraction((View)viewGroup, imageView, list);
                return true;
            }
            if (this.getMediaView() != null) {
                ((NativeBannerAd)var3_5).registerViewForInteraction((View)viewGroup, (ImageView)this.getMediaView(), list);
                return true;
            }
            FacebookMediationAdapter.this.e("Failed to register native ad view for interaction: icon image view and media view are null");
            return false;
        }

        @MethodParameters(accessFlags={16}, names={"maxNativeAdView"})
        public void prepareViewForInteraction(MaxNativeAdView maxNativeAdView) {
            ArrayList arrayList = new ArrayList(6);
            if (AppLovinSdkUtils.isValidString((String)this.getTitle()) && maxNativeAdView.getTitleTextView() != null) {
                arrayList.add((Object)maxNativeAdView.getTitleTextView());
            }
            if (AppLovinSdkUtils.isValidString((String)this.getAdvertiser()) && maxNativeAdView.getAdvertiserTextView() != null) {
                arrayList.add((Object)maxNativeAdView.getAdvertiserTextView());
            }
            if (AppLovinSdkUtils.isValidString((String)this.getBody()) && maxNativeAdView.getBodyTextView() != null) {
                arrayList.add((Object)maxNativeAdView.getBodyTextView());
            }
            if (AppLovinSdkUtils.isValidString((String)this.getCallToAction()) && maxNativeAdView.getCallToActionButton() != null) {
                arrayList.add((Object)maxNativeAdView.getCallToActionButton());
            }
            if (this.getIcon() != null && maxNativeAdView.getIconImageView() != null) {
                arrayList.add((Object)maxNativeAdView.getIconImageView());
            }
            if (this.getMediaView() != null && maxNativeAdView.getMediaContentViewGroup() != null) {
                arrayList.add((Object)maxNativeAdView.getMediaContentViewGroup());
            }
            if (arrayList.isEmpty()) {
                FacebookMediationAdapter.this.e("No clickable views to prepare");
                return;
            }
            this.prepareForInteraction((List<View>)arrayList, (ViewGroup)maxNativeAdView);
        }
    }

    private class MaxNativeAdListener
    implements NativeAdListener {
        final Context context;
        final MaxNativeAdAdapterListener listener;
        final Bundle serverParameters;

        @MethodParameters(accessFlags={4112, 16, 16, 16}, names={"this$0", "serverParameters", "context", "listener"})
        MaxNativeAdListener(Bundle bundle, Context context, MaxNativeAdAdapterListener maxNativeAdAdapterListener) {
            this.serverParameters = bundle;
            this.context = context;
            this.listener = maxNativeAdAdapterListener;
        }

        @MethodParameters(accessFlags={16, 16, 16, 16}, names={"nativeAd", "iconDrawable", "mediaView", "context"})
        private void handleNativeAdLoaded(NativeAdBase nativeAdBase, Drawable drawable2, MediaView mediaView, Context context) {
            MaxNativeAd.Builder builder;
            float f2;
            block3 : {
                int n2;
                float f3;
                block4 : {
                    block2 : {
                        boolean bl = nativeAdBase instanceof NativeAd;
                        MaxNativeAd.MaxNativeAdImage maxNativeAdImage = bl && nativeAdBase.getAdCoverImage() != null ? new MaxNativeAd.MaxNativeAdImage(Uri.parse((String)nativeAdBase.getAdCoverImage().getUrl())) : null;
                        builder = new MaxNativeAd.Builder().setAdFormat(MaxAdFormat.NATIVE).setTitle(nativeAdBase.getAdHeadline()).setAdvertiser(nativeAdBase.getAdvertiserName()).setBody(nativeAdBase.getAdBodyText()).setCallToAction(nativeAdBase.getAdCallToAction()).setIcon(new MaxNativeAd.MaxNativeAdImage(drawable2)).setOptionsView((View)new AdOptionsView(context, nativeAdBase, null));
                        if (bl && AppLovinSdk.VERSION_CODE >= 11040399) {
                            builder.setMainImage(maxNativeAdImage);
                        }
                        if (!(nativeAdBase instanceof NativeBannerAd)) break block2;
                        ImageView imageView = new ImageView(context);
                        imageView.setImageDrawable(drawable2);
                        builder.setMediaView((View)imageView);
                        f2 = 0.0f;
                        if (drawable2 == null) break block3;
                        f3 = drawable2.getIntrinsicWidth();
                        n2 = drawable2.getIntrinsicHeight();
                        break block4;
                    }
                    builder.setMediaView((View)mediaView);
                    f3 = mediaView.getMediaWidth();
                    n2 = mediaView.getMediaHeight();
                }
                f2 = f3 / (float)n2;
            }
            if (AppLovinSdk.VERSION_CODE >= 11040000) {
                builder.setMediaContentAspectRatio(f2);
            }
            MaxFacebookNativeAd maxFacebookNativeAd = new MaxFacebookNativeAd(builder);
            this.listener.onNativeAdLoaded((MaxNativeAd)maxFacebookNativeAd, null);
        }

        @MethodParameters(accessFlags={0}, names={"ad"})
        public void onAdClicked(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native clicked: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onNativeAdClicked();
        }

        @MethodParameters(accessFlags={0}, names={"ad"})
        public void onAdLoaded(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad loaded: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            Object object = FacebookMediationAdapter.this.mNativeAd != null ? FacebookMediationAdapter.this.mNativeAd : FacebookMediationAdapter.this.mNativeBannerAd;
            if (object != null && object == ad2) {
                if (object.isAdInvalidated()) {
                    FacebookMediationAdapter.this.log("Native ad failed to load: ad is no longer valid");
                    this.listener.onNativeAdLoadFailed(MaxAdapterError.AD_EXPIRED);
                    return;
                }
                if (AppLovinSdkUtils.isValidString((String)BundleUtils.getString("template", "", this.serverParameters)) && TextUtils.isEmpty((CharSequence)object.getAdHeadline())) {
                    FacebookMediationAdapter facebookMediationAdapter2 = FacebookMediationAdapter.this;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Native ad (");
                    stringBuilder2.append(object);
                    stringBuilder2.append(") does not have required assets.");
                    facebookMediationAdapter2.e(stringBuilder2.toString());
                    this.listener.onNativeAdLoadFailed(new MaxAdapterError(-5400, "Missing Native Ad Assets"));
                    return;
                }
                AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable((NativeAdBase)object){
                    final /* synthetic */ NativeAdBase val$nativeAd;
                    {
                        this.val$nativeAd = nativeAdBase;
                    }

                    public void run() {
                        final MediaView mediaView = new MediaView(MaxNativeAdListener.this.context);
                        Drawable drawable2 = this.val$nativeAd.getPreloadedIconViewDrawable();
                        final NativeAdBase.Image image = this.val$nativeAd.getAdIcon();
                        if (drawable2 != null) {
                            MaxNativeAdListener maxNativeAdListener = MaxNativeAdListener.this;
                            maxNativeAdListener.handleNativeAdLoaded(this.val$nativeAd, drawable2, mediaView, maxNativeAdListener.context);
                            return;
                        }
                        if (image != null) {
                            FacebookMediationAdapter.this.getCachingExecutorService().execute(new Runnable(){

                                public void run() {
                                    boolean bl = AppLovinSdkUtils.isValidString((String)image.getUrl());
                                    Drawable drawable2 = null;
                                    if (bl) {
                                        FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append("Adding native ad icon (");
                                        stringBuilder.append(image.getUrl());
                                        stringBuilder.append(") to queue to be fetched");
                                        facebookMediationAdapter.log(stringBuilder.toString());
                                        Future future = FacebookMediationAdapter.this.createDrawableFuture(image.getUrl(), MaxNativeAdListener.this.context.getResources());
                                        int n2 = BundleUtils.getInt("image_task_timeout_seconds", 10, MaxNativeAdListener.this.serverParameters);
                                        drawable2 = null;
                                        if (future != null) {
                                            long l2 = n2;
                                            try {
                                                Drawable drawable3;
                                                drawable2 = drawable3 = (Drawable)future.get(l2, TimeUnit.SECONDS);
                                            }
                                            catch (Throwable throwable) {
                                                FacebookMediationAdapter.this.e("Image fetching tasks failed", throwable);
                                            }
                                        }
                                    }
                                    MaxNativeAdListener.this.handleNativeAdLoaded(1.this.val$nativeAd, drawable2, mediaView, MaxNativeAdListener.this.context);
                                }
                            });
                            return;
                        }
                        FacebookMediationAdapter.this.log("No native ad icon (optional) available for the current creative.");
                        MaxNativeAdListener maxNativeAdListener = MaxNativeAdListener.this;
                        maxNativeAdListener.handleNativeAdLoaded(this.val$nativeAd, null, mediaView, maxNativeAdListener.context);
                    }

                });
                return;
            }
            FacebookMediationAdapter.this.log("Native ad failed to load: no fill");
            this.listener.onNativeAdLoadFailed(MaxAdapterError.NO_FILL);
        }

        @MethodParameters(accessFlags={0, 0}, names={"ad", "adError"})
        public void onError(Ad ad2, AdError adError) {
            MaxAdapterError maxAdapterError = FacebookMediationAdapter.toMaxError(adError);
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad (");
            stringBuilder.append(ad2.getPlacementId());
            stringBuilder.append(") failed to load with error (");
            stringBuilder.append((Object)maxAdapterError);
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onNativeAdLoadFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={0}, names={"ad"})
        public void onLoggingImpression(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native shown: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onNativeAdDisplayed(null);
        }

        @MethodParameters(accessFlags={0}, names={"ad"})
        public void onMediaDownloaded(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad successfully downloaded media: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
        }

    }

    private class NativeAdViewListener
    implements NativeAdListener {
        final WeakReference<Activity> activityRef;
        final MaxAdFormat adFormat;
        final MaxAdViewAdapterListener listener;
        final Bundle serverParameters;

        @MethodParameters(accessFlags={4112, 16, 16, 16, 16}, names={"this$0", "serverParameters", "adFormat", "activity", "listener"})
        NativeAdViewListener(Bundle bundle, MaxAdFormat maxAdFormat, Activity activity, MaxAdViewAdapterListener maxAdViewAdapterListener) {
            this.serverParameters = bundle;
            this.activityRef = new WeakReference((Object)activity);
            this.adFormat = maxAdFormat;
            this.listener = maxAdViewAdapterListener;
        }

        private void renderNativeAdView() {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    MaxNativeAdView maxNativeAdView;
                    Activity activity = (Activity)NativeAdViewListener.this.activityRef.get();
                    Context context = FacebookMediationAdapter.this.getContext(activity);
                    MediaView mediaView = new MediaView(context);
                    MediaView mediaView2 = new MediaView(context);
                    MaxNativeAd maxNativeAd = new MaxNativeAd.Builder().setAdFormat(NativeAdViewListener.this.adFormat).setTitle(FacebookMediationAdapter.this.mNativeAd.getAdHeadline()).setAdvertiser(FacebookMediationAdapter.this.mNativeAd.getAdvertiserName()).setBody(FacebookMediationAdapter.this.mNativeAd.getAdBodyText()).setCallToAction(FacebookMediationAdapter.this.mNativeAd.getAdCallToAction()).setIconView((View)mediaView).setOptionsView((View)new AdOptionsView(context, (NativeAdBase)FacebookMediationAdapter.this.mNativeAd, null)).setMediaView((View)mediaView2).build();
                    String string = BundleUtils.getString("template", "", NativeAdViewListener.this.serverParameters);
                    if (string.contains((CharSequence)"vertical")) {
                        if (AppLovinSdk.VERSION_CODE < 9140500) {
                            FacebookMediationAdapter.this.log("Vertical native banners are only supported on MAX SDK 9.14.5 and above. Default native template will be used.");
                        }
                        if (string.equals((Object)"vertical")) {
                            String string2 = NativeAdViewListener.this.adFormat == MaxAdFormat.LEADER ? "vertical_leader_template" : "vertical_media_banner_template";
                            maxNativeAdView = FacebookMediationAdapter.this.createMaxNativeAdView(maxNativeAd, string2, activity);
                        } else {
                            maxNativeAdView = FacebookMediationAdapter.this.createMaxNativeAdView(maxNativeAd, string, activity);
                        }
                    } else if (AppLovinSdk.VERSION_CODE < 9140500) {
                        FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
                        if (!AppLovinSdkUtils.isValidString((String)string)) {
                            string = "no_body_banner_template";
                        }
                        maxNativeAdView = facebookMediationAdapter.createMaxNativeAdView(maxNativeAd, string, activity);
                    } else {
                        FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
                        if (!AppLovinSdkUtils.isValidString((String)string)) {
                            string = "media_banner_template";
                        }
                        maxNativeAdView = facebookMediationAdapter.createMaxNativeAdView(maxNativeAd, string, activity);
                    }
                    ArrayList arrayList = new ArrayList(6);
                    if (AppLovinSdkUtils.isValidString((String)maxNativeAd.getTitle()) && maxNativeAdView.getTitleTextView() != null) {
                        arrayList.add((Object)maxNativeAdView.getTitleTextView());
                    }
                    if (AppLovinSdkUtils.isValidString((String)maxNativeAd.getAdvertiser()) && maxNativeAdView.getAdvertiserTextView() != null) {
                        arrayList.add((Object)maxNativeAdView.getAdvertiserTextView());
                    }
                    if (AppLovinSdkUtils.isValidString((String)maxNativeAd.getBody()) && maxNativeAdView.getBodyTextView() != null) {
                        arrayList.add((Object)maxNativeAdView.getBodyTextView());
                    }
                    if (AppLovinSdkUtils.isValidString((String)maxNativeAd.getCallToAction()) && maxNativeAdView.getCallToActionButton() != null) {
                        arrayList.add((Object)maxNativeAdView.getCallToActionButton());
                    }
                    if (maxNativeAd.getIconView() != null && maxNativeAdView.getIconContentView() != null) {
                        arrayList.add((Object)maxNativeAdView.getIconContentView());
                    }
                    Object object = AppLovinSdk.VERSION_CODE >= 11000000 ? maxNativeAdView.getMediaContentViewGroup() : maxNativeAdView.getMediaContentView();
                    if (maxNativeAd.getMediaView() != null && object != null) {
                        arrayList.add(object);
                    }
                    FacebookMediationAdapter.this.mNativeAd.registerViewForInteraction((View)maxNativeAdView, mediaView2, mediaView, (List)arrayList);
                    NativeAdViewListener.this.listener.onAdViewAdLoaded((View)maxNativeAdView);
                }
            });
        }

        @MethodParameters(accessFlags={0}, names={"ad"})
        public void onAdClicked(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" clicked: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdClicked();
        }

        @MethodParameters(accessFlags={0}, names={"ad"})
        public void onAdLoaded(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad loaded: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            if (FacebookMediationAdapter.this.mNativeAd != null && FacebookMediationAdapter.this.mNativeAd == ad2) {
                if (FacebookMediationAdapter.this.mNativeAd.isAdInvalidated()) {
                    FacebookMediationAdapter facebookMediationAdapter2 = FacebookMediationAdapter.this;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Native ");
                    stringBuilder2.append(this.adFormat.getLabel());
                    stringBuilder2.append(" ad failed to load: ad is no longer valid");
                    facebookMediationAdapter2.log(stringBuilder2.toString());
                    this.listener.onAdViewAdLoadFailed(MaxAdapterError.AD_EXPIRED);
                    return;
                }
                if (this.adFormat == MaxAdFormat.MREC) {
                    View view = NativeAdView.render((Context)FacebookMediationAdapter.this.getContext((Activity)this.activityRef.get()), (NativeAd)FacebookMediationAdapter.this.mNativeAd);
                    this.listener.onAdViewAdLoaded(view);
                    return;
                }
                this.renderNativeAdView();
                return;
            }
            FacebookMediationAdapter facebookMediationAdapter3 = FacebookMediationAdapter.this;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Native ");
            stringBuilder3.append(this.adFormat.getLabel());
            stringBuilder3.append(" ad failed to load: no fill");
            facebookMediationAdapter3.log(stringBuilder3.toString());
            this.listener.onAdViewAdLoadFailed(MaxAdapterError.NO_FILL);
        }

        @MethodParameters(accessFlags={0, 0}, names={"ad", "adError"})
        public void onError(Ad ad2, AdError adError) {
            MaxAdapterError maxAdapterError = FacebookMediationAdapter.toMaxError(adError);
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad (");
            stringBuilder.append(ad2.getPlacementId());
            stringBuilder.append(") failed to load with error: ");
            stringBuilder.append((Object)maxAdapterError);
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdLoadFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={0}, names={"ad"})
        public void onLoggingImpression(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" shown: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdDisplayed();
        }

        @MethodParameters(accessFlags={0}, names={"ad"})
        public void onMediaDownloaded(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" successfully downloaded media: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
        }

    }

    private class RewardedAdListener
    implements RewardedVideoAdExtendedListener {
        private boolean hasGrantedReward;
        private final MaxRewardedAdapterListener listener;

        @MethodParameters(accessFlags={4112, 16}, names={"this$0", "listener"})
        RewardedAdListener(MaxRewardedAdapterListener maxRewardedAdapterListener) {
            this.listener = maxRewardedAdapterListener;
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        public void onAdClicked(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad clicked: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onRewardedAdClicked();
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        public void onAdLoaded(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad loaded: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onRewardedAdLoaded();
        }

        @MethodParameters(accessFlags={16, 16}, names={"ad", "adError"})
        public void onError(Ad ad2, AdError adError) {
            MaxAdapterError maxAdapterError = FacebookMediationAdapter.toMaxError(adError);
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad (");
            stringBuilder.append(ad2.getPlacementId());
            stringBuilder.append(") failed to load with error (");
            stringBuilder.append((Object)maxAdapterError);
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onRewardedAdLoadFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        public void onLoggingImpression(Ad ad2) {
            FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad logging impression: ");
            stringBuilder.append(ad2.getPlacementId());
            facebookMediationAdapter.log(stringBuilder.toString());
            this.listener.onRewardedAdDisplayed();
            this.listener.onRewardedAdVideoStarted();
        }

        public void onRewardedVideoActivityDestroyed() {
            FacebookMediationAdapter.this.log("Rewarded ad Activity destroyed");
            if (FacebookMediationAdapter.this.onRewardedAdVideoCompletedCalled.compareAndSet(false, true)) {
                this.listener.onRewardedAdVideoCompleted();
            }
            if (FacebookMediationAdapter.this.onRewardedAdHiddenCalled.compareAndSet(false, true)) {
                this.listener.onRewardedAdHidden();
            }
        }

        public void onRewardedVideoClosed() {
            FacebookMediationAdapter.this.log("Rewarded ad hidden");
            if (FacebookMediationAdapter.this.onRewardedAdHiddenCalled.compareAndSet(false, true)) {
                if (this.hasGrantedReward || FacebookMediationAdapter.this.shouldAlwaysRewardUser()) {
                    MaxReward maxReward = FacebookMediationAdapter.this.getReward();
                    FacebookMediationAdapter facebookMediationAdapter = FacebookMediationAdapter.this;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Rewarded user with reward: ");
                    stringBuilder.append((Object)maxReward);
                    facebookMediationAdapter.log(stringBuilder.toString());
                    this.listener.onUserRewarded(maxReward);
                }
                this.listener.onRewardedAdHidden();
            }
        }

        public void onRewardedVideoCompleted() {
            FacebookMediationAdapter.this.log("Rewarded ad video completed");
            if (FacebookMediationAdapter.this.onRewardedAdVideoCompletedCalled.compareAndSet(false, true)) {
                this.listener.onRewardedAdVideoCompleted();
                this.hasGrantedReward = true;
            }
        }
    }

}

