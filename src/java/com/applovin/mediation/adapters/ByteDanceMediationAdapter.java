/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.pm.ApplicationInfo
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.view.View
 *  android.view.ViewGroup
 *  android.widget.Button
 *  android.widget.FrameLayout
 *  android.widget.ImageView
 *  android.widget.TextView
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinSdkUtils$Size
 *  dalvik.annotation.MethodParameters
 *  java.io.InputStream
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.net.URL
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.Callable
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.Future
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.mediation.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.StringUtils;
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
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import dalvik.annotation.MethodParameters;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class ByteDanceMediationAdapter
extends MediationAdapterBase
implements MaxSignalProvider,
MaxInterstitialAdapter,
MaxRewardedAdapter,
MaxAdViewAdapter {
    private static final int ABNORMAL_MATERIAL_DATA_ERROR = 104;
    private static final int ADSLOT_EMPTY = 40004;
    private static final int ADSLOT_ID_ERROR = 40006;
    private static final int ADSLOT_SIZE_EMPTY = 40005;
    private static final int AD_DATA_ERROR = -4;
    private static final int APP_EMPTY = 40002;
    private static final int BANNER_AD_LOAD_IMAGE_ERROR = -5;
    private static final int CONTENT_TYPE = 40000;
    private static final int DEFAULT_IMAGE_TASK_TIMEOUT_SECONDS = 10;
    private static final int ERROR_ACCESS_METHOD_API_SDK = 40017;
    private static final int ERROR_ACCESS_METHOD_PASS = 40012;
    private static final int ERROR_ADTYPE_DIFFER = 40019;
    private static final int ERROR_AD_TYPE = 40011;
    private static final int ERROR_APK_SIGN_CHECK_ERROR = 40021;
    private static final int ERROR_CODE_ADCOUNT_ERROR = 40007;
    private static final int ERROR_CODE_CLICK_EVENT_ERROR = 60002;
    private static final int ERROR_IMAGE_SIZE = 40008;
    private static final int ERROR_MEDIA_ID = 40009;
    private static final int ERROR_MEDIA_TYPE = 40010;
    private static final int ERROR_NEW_REGISTER_LIMIT = 40020;
    private static final int ERROR_ORIGIN_AD_ERROR = 40022;
    private static final int ERROR_PACKAGE_NAME = 40018;
    private static final int ERROR_REDIRECT = 40014;
    private static final int ERROR_REQUEST_INVALID = 40015;
    private static final int ERROR_SLOT_ID_APP_ID_DIFFER = 40016;
    private static final int ERROR_SPLASH_AD_TYPE = 40013;
    private static final int ERROR_TEMPLATE_METHODS = 40029;
    private static final int ERROR_UNION_OS_ERROR = 40023;
    private static final int ERROR_UNION_SDK_NOT_INSTALLED = 40025;
    private static final int ERROR_UNION_SDK_TOO_OLD = 40024;
    private static final int ERROR_VERIFY_REWARD = 60007;
    private static final int FAIL_PARSE_RENDERING_RESULT_DATA_ERROR = 101;
    private static final int FREQUENT_CALL_ERROR = -8;
    private static final int INSERT_AD_LOAD_IMAGE_ERROR = -6;
    private static final int INVALID_MAIN_TEMPLATE_ERROR = 102;
    private static final int INVALID_TEMPLATE_DIFFERENCE_ERROR = 103;
    private static final int NET_ERROR = -2;
    private static final int NO_AD = 20001;
    private static final int NO_AD_PARSE = -3;
    private static final int OK = 20000;
    private static final int PARSE_FAIL = -1;
    private static final int RENDERING_ERROR = 106;
    private static final int RENDERING_TIMEOUT_ERROR = 107;
    private static final int REQUEST_BODY_ERROR = -9;
    private static final int REQUEST_PB_ERROR = 40001;
    private static final int ROR_CODE_SHOW_EVENT_ERROR = 60001;
    private static final int SPLASH_AD_LOAD_IMAGE_ERROR = -7;
    private static final int SPLASH_CACHE_EXPIRED_ERROR = -11;
    private static final int SPLASH_CACHE_PARSE_ERROR = -10;
    private static final int SPLASH_NOT_HAVE_CACHE_ERROR = -12;
    private static final int SYS_ERROR = 50001;
    private static final int TEMPLATE_DATA_PARSING_ERROR = 105;
    private static final int WAP_EMPTY = 40003;
    private static final ExecutorService executor;
    private static final AtomicBoolean initialized;
    private static MaxAdapter.InitializationStatus status;
    private PAGBannerAd adViewAd;
    private PAGAppOpenAd appOpenAd;
    private AppOpenAdListener appOpenAdListener;
    private PAGInterstitialAd interstitialAd;
    private InterstitialAdListener interstitialAdListener;
    private PAGNativeAd nativeAd;
    private NativeAdListener nativeAdListener;
    private PAGRewardedAd rewardedAd;
    private RewardedAdListener rewardedAdListener;

    static {
        initialized = new AtomicBoolean();
        executor = Executors.newCachedThreadPool();
    }

    @MethodParameters(accessFlags={16}, names={"sdk"})
    public ByteDanceMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    @MethodParameters(accessFlags={0, 0}, names={"serverParameters", "isInitializing"})
    private String createAdConfigData(Bundle bundle, Boolean bl) {
        if (bl.booleanValue()) {
            Object[] arrobject = new Object[]{this.getAdapterVersion()};
            return String.format((String)"[{\"name\":\"mediation\",\"value\":\"MAX\"},{\"name\":\"adapter_version\",\"value\":\"%s\"}]", (Object[])arrobject);
        }
        Object[] arrobject = new Object[]{this.getAdapterVersion(), BundleUtils.getString("event_id", bundle)};
        return String.format((String)"[{\"name\":\"mediation\",\"value\":\"MAX\"},{\"name\":\"adapter_version\",\"value\":\"%s\"},{\"name\":\"hybrid_id\",\"value\":\"%s\"}]", (Object[])arrobject);
    }

    @MethodParameters(accessFlags={16, 16}, names={"imageUrl", "resources"})
    private Callable<Drawable> createDrawableTask(final String string2, final Resources resources) {
        return new Callable<Drawable>(){

            public Drawable call() throws Exception {
                Bitmap bitmap = BitmapFactory.decodeStream((InputStream)new URL(string2).openStream());
                return new BitmapDrawable(resources, bitmap);
            }
        };
    }

    @MethodParameters(accessFlags={0}, names={"activity"})
    private Context getContext(Activity activity) {
        if (activity != null) {
            return activity.getApplicationContext();
        }
        return this.getApplicationContext();
    }

    /*
     * Exception decompiling
     */
    @MethodParameters(accessFlags={16, 16}, names={"byteDanceErrorCode", "byteDanceErrorMessage"})
    private static MaxAdapterError toMaxError(int var0, String var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
        // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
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

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "callback"})
    @Override
    public void collectSignal(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, MaxSignalCollectionListener maxSignalCollectionListener) {
        this.log("Collecting signal...");
        maxSignalCollectionListener.onSignalCollected(PAGSdk.getBiddingToken());
    }

    @Override
    public String getAdapterVersion() {
        return "5.5.0.9.0";
    }

    @Override
    public String getSdkVersion() {
        return PAGSdk.getSDKVersion();
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "onCompletionListener"})
    @Override
    public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, final MaxAdapter.OnCompletionListener onCompletionListener) {
        if (initialized.compareAndSet(false, true)) {
            Boolean bl;
            Boolean bl2;
            status = MaxAdapter.InitializationStatus.INITIALIZING;
            Bundle bundle = maxAdapterInitializationParameters.getServerParameters();
            String string2 = bundle.getString("app_id");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Initializing SDK with app id: ");
            stringBuilder.append(string2);
            stringBuilder.append("...");
            this.log(stringBuilder.toString());
            PAGConfig.Builder builder = new PAGConfig.Builder();
            builder.setUserData(this.createAdConfigData(bundle, true));
            Boolean bl3 = maxAdapterInitializationParameters.hasUserConsent();
            if (bl3 != null) {
                builder.setGDPRConsent((int)bl3.booleanValue());
            }
            if ((bl = maxAdapterInitializationParameters.isAgeRestrictedUser()) != null) {
                builder.setChildDirected((int)bl.booleanValue());
            }
            if ((bl2 = maxAdapterInitializationParameters.isDoNotSell()) != null) {
                builder.setDoNotSell((int)bl2.booleanValue());
            }
            PAGConfig pAGConfig = builder.appId(string2).debugLog(maxAdapterInitializationParameters.isTesting()).supportMultiProcess(false).build();
            PAGSdk.init(this.getContext(activity), pAGConfig, new PAGSdk.PAGInitCallback(){

                @MethodParameters(accessFlags={0, 0}, names={"code", "msg"})
                @Override
                public void fail(int n2, String string2) {
                    ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("SDK failed to initialize with code: ");
                    stringBuilder.append(n2);
                    stringBuilder.append(" and message: ");
                    stringBuilder.append(string2);
                    byteDanceMediationAdapter.log(stringBuilder.toString());
                    status = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
                    onCompletionListener.onCompletion(status, string2);
                }

                @Override
                public void success() {
                    ByteDanceMediationAdapter.this.log("SDK initialized");
                    status = MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS;
                    onCompletionListener.onCompletion(status, null);
                }
            });
            return;
        }
        this.log("attempted initialization already - marking initialization as completed");
        onCompletionListener.onCompletion(status, null);
    }

    @MethodParameters(accessFlags={16, 16, 16, 16}, names={"parameters", "adFormat", "activity", "listener"})
    @Override
    public void loadAdViewAd(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity, MaxAdViewAdapterListener maxAdViewAdapterListener) {
        boolean bl = maxAdapterResponseParameters.getServerParameters().getBoolean("is_native");
        String string2 = maxAdapterResponseParameters.getBidResponse();
        String string3 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        boolean bl2 = AppLovinSdkUtils.isValidString((String)string2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string4 = "";
        String string5 = bl2 ? "bidding " : string4;
        stringBuilder.append(string5);
        if (bl) {
            string4 = "native ";
        }
        stringBuilder.append(string4);
        stringBuilder.append(maxAdFormat.getLabel());
        stringBuilder.append(" ad for code id \"");
        stringBuilder.append(string3);
        stringBuilder.append("\"...");
        this.log(stringBuilder.toString());
        PAGConfig.setUserData(this.createAdConfigData(maxAdapterResponseParameters.getServerParameters(), false));
        if (bl) {
            PAGNativeRequest pAGNativeRequest = new PAGNativeRequest();
            if (bl2) {
                pAGNativeRequest.setAdString(string2);
            }
            NativeAdViewListener nativeAdViewListener = new NativeAdViewListener(maxAdapterResponseParameters, maxAdFormat, activity, maxAdViewAdapterListener);
            PAGNativeAd.loadAd(string3, pAGNativeRequest, nativeAdViewListener);
            return;
        }
        AppLovinSdkUtils.Size size = maxAdFormat.getSize();
        PAGBannerRequest pAGBannerRequest = new PAGBannerRequest(new PAGBannerSize(size.getWidth(), size.getHeight()));
        if (bl2) {
            pAGBannerRequest.setAdString(string2);
        }
        PAGBannerAd.loadAd(string3, pAGBannerRequest, new AdViewListener(string3, maxAdFormat, maxAdViewAdapterListener));
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    @Override
    public void loadAppOpenAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxAppOpenAdapterListener maxAppOpenAdapterListener) {
        AppOpenAdListener appOpenAdListener;
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        String string3 = maxAdapterResponseParameters.getBidResponse();
        boolean bl = AppLovinSdkUtils.isValidString((String)string3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string4 = bl ? "bidding " : "";
        stringBuilder.append(string4);
        stringBuilder.append("app open ad for code id \"");
        stringBuilder.append(string2);
        stringBuilder.append("\"...");
        this.log(stringBuilder.toString());
        PAGConfig.setUserData(this.createAdConfigData(maxAdapterResponseParameters.getServerParameters(), false));
        int n2 = this.getContext((Activity)activity).getApplicationInfo().icon;
        if (n2 <= 0) {
            this.log("App icon resource id could not be found");
        } else {
            PAGConfig.setAppIconId(n2);
        }
        PAGAppOpenRequest pAGAppOpenRequest = new PAGAppOpenRequest();
        if (bl) {
            pAGAppOpenRequest.setAdString(string3);
        }
        this.appOpenAdListener = appOpenAdListener = new AppOpenAdListener(string2, maxAppOpenAdapterListener);
        PAGAppOpenAd.loadAd(string2, pAGAppOpenRequest, appOpenAdListener);
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    @Override
    public void loadInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        InterstitialAdListener interstitialAdListener;
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        String string3 = maxAdapterResponseParameters.getBidResponse();
        boolean bl = AppLovinSdkUtils.isValidString((String)string3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string4 = bl ? "bidding " : "";
        stringBuilder.append(string4);
        stringBuilder.append("interstitial ad for code id \"");
        stringBuilder.append(string2);
        stringBuilder.append("\"...");
        this.log(stringBuilder.toString());
        PAGConfig.setUserData(this.createAdConfigData(maxAdapterResponseParameters.getServerParameters(), false));
        PAGInterstitialRequest pAGInterstitialRequest = new PAGInterstitialRequest();
        if (bl) {
            pAGInterstitialRequest.setAdString(string3);
        }
        this.interstitialAdListener = interstitialAdListener = new InterstitialAdListener(string2, maxInterstitialAdapterListener);
        PAGInterstitialAd.loadAd(string2, pAGInterstitialRequest, interstitialAdListener);
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    @Override
    public void loadNativeAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxNativeAdAdapterListener maxNativeAdAdapterListener) {
        NativeAdListener nativeAdListener;
        String string2 = maxAdapterResponseParameters.getBidResponse();
        boolean bl = AppLovinSdkUtils.isValidString((String)string2);
        String string3 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string4 = bl ? "bidding " : "";
        stringBuilder.append(string4);
        stringBuilder.append("native ad for code id \"");
        stringBuilder.append(string3);
        stringBuilder.append("\"...");
        this.log(stringBuilder.toString());
        PAGConfig.setUserData(this.createAdConfigData(maxAdapterResponseParameters.getServerParameters(), false));
        if (AppLovinSdk.VERSION_CODE < 11010000) {
            this.log("Failing ad load for AppLovin SDK < 11.1.0 which requires an Activity context");
            maxNativeAdAdapterListener.onNativeAdLoadFailed(MaxAdapterError.UNSPECIFIED);
            return;
        }
        PAGNativeRequest pAGNativeRequest = new PAGNativeRequest();
        if (bl) {
            pAGNativeRequest.setAdString(string2);
        }
        this.nativeAdListener = nativeAdListener = new NativeAdListener(maxAdapterResponseParameters, this.getContext(activity), maxNativeAdAdapterListener);
        PAGNativeAd.loadAd(string3, pAGNativeRequest, nativeAdListener);
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    @Override
    public void loadRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        RewardedAdListener rewardedAdListener;
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        String string3 = maxAdapterResponseParameters.getBidResponse();
        boolean bl = AppLovinSdkUtils.isValidString((String)string3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string4 = bl ? "bidding " : "";
        stringBuilder.append(string4);
        stringBuilder.append("rewarded ad for code id \"");
        stringBuilder.append(string2);
        stringBuilder.append("\"...");
        this.log(stringBuilder.toString());
        PAGConfig.setUserData(this.createAdConfigData(maxAdapterResponseParameters.getServerParameters(), false));
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"user_id", (Object)this.getWrappingSdk().getUserIdentifier());
        PAGRewardedRequest pAGRewardedRequest = new PAGRewardedRequest();
        pAGRewardedRequest.setExtraInfo((Map<String, Object>)hashMap);
        if (bl) {
            pAGRewardedRequest.setAdString(string3);
        }
        this.rewardedAdListener = rewardedAdListener = new RewardedAdListener(string2, maxRewardedAdapterListener);
        PAGRewardedAd.loadAd(string2, pAGRewardedRequest, rewardedAdListener);
    }

    @Override
    public void onDestroy() {
        this.interstitialAdListener = null;
        this.interstitialAd = null;
        this.appOpenAdListener = null;
        this.appOpenAd = null;
        this.rewardedAdListener = null;
        this.rewardedAd = null;
        PAGBannerAd pAGBannerAd = this.adViewAd;
        if (pAGBannerAd != null) {
            pAGBannerAd.destroy();
            this.adViewAd = null;
        }
        this.nativeAd = null;
        this.nativeAdListener = null;
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    @Override
    public void showAppOpenAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxAppOpenAdapterListener maxAppOpenAdapterListener) {
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing app open ad for code id \"");
        stringBuilder.append(string2);
        stringBuilder.append("\"...");
        this.log(stringBuilder.toString());
        this.appOpenAd.setAdInteractionListener(this.appOpenAdListener);
        this.appOpenAd.show(activity);
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    @Override
    public void showInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing interstitial ad for code id \"");
        stringBuilder.append(string2);
        stringBuilder.append("\"...");
        this.log(stringBuilder.toString());
        this.interstitialAd.setAdInteractionListener(this.interstitialAdListener);
        this.interstitialAd.show(activity);
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    @Override
    public void showRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing rewarded ad for code id \"");
        stringBuilder.append(string2);
        stringBuilder.append("\"...");
        this.log(stringBuilder.toString());
        this.configureReward(maxAdapterResponseParameters);
        this.rewardedAd.setAdInteractionListener(this.rewardedAdListener);
        this.rewardedAd.show(activity);
    }

    private class AdViewListener
    implements PAGBannerAdLoadListener,
    PAGBannerAdInteractionListener {
        private final MaxAdFormat adFormat;
        private final String codeId;
        private final MaxAdViewAdapterListener listener;

        @MethodParameters(accessFlags={4112, 16, 16, 16}, names={"this$0", "codeId", "adFormat", "listener"})
        AdViewListener(String string2, MaxAdFormat maxAdFormat, MaxAdViewAdapterListener maxAdViewAdapterListener) {
            this.codeId = string2;
            this.adFormat = maxAdFormat;
            this.listener = maxAdViewAdapterListener;
        }

        @Override
        public void onAdClicked() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad clicked: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdClicked();
        }

        @Override
        public void onAdDismissed() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad hidden: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdHidden();
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        @Override
        public void onAdLoaded(PAGBannerAd pAGBannerAd) {
            if (pAGBannerAd == null) {
                ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.adFormat.getLabel());
                stringBuilder.append(" ad(");
                stringBuilder.append(this.codeId);
                stringBuilder.append(") NO FILL'd");
                byteDanceMediationAdapter.log(stringBuilder.toString());
                this.listener.onAdViewAdLoadFailed(MaxAdapterError.NO_FILL);
                return;
            }
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad (");
            stringBuilder.append(this.codeId);
            stringBuilder.append(") loaded");
            byteDanceMediationAdapter.log(stringBuilder.toString());
            ByteDanceMediationAdapter.this.adViewAd = pAGBannerAd;
            ByteDanceMediationAdapter.this.adViewAd.setAdInteractionListener(this);
            this.listener.onAdViewAdLoaded(pAGBannerAd.getBannerView());
        }

        @Override
        public void onAdShowed() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad displayed: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdDisplayed();
        }

        @MethodParameters(accessFlags={16, 16}, names={"code", "message"})
        @Override
        public void onError(int n2, String string2) {
            MaxAdapterError maxAdapterError = ByteDanceMediationAdapter.toMaxError(n2, string2);
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad (");
            stringBuilder.append(this.codeId);
            stringBuilder.append(") failed to load with error: ");
            stringBuilder.append((Object)maxAdapterError);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdLoadFailed(maxAdapterError);
        }
    }

    private class AppOpenAdListener
    implements PAGAppOpenAdLoadListener,
    PAGAppOpenAdInteractionListener {
        private final String codeId;
        private final MaxAppOpenAdapterListener listener;

        @MethodParameters(accessFlags={4112, 16, 16}, names={"this$0", "codeId", "listener"})
        AppOpenAdListener(String string2, MaxAppOpenAdapterListener maxAppOpenAdapterListener) {
            this.codeId = string2;
            this.listener = maxAppOpenAdapterListener;
        }

        @Override
        public void onAdClicked() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("App open ad clicked: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAppOpenAdClicked();
        }

        @Override
        public void onAdDismissed() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("App open ad hidden: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAppOpenAdHidden();
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        @Override
        public void onAdLoaded(PAGAppOpenAd pAGAppOpenAd) {
            if (pAGAppOpenAd == null) {
                ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("App open ad(");
                stringBuilder.append(this.codeId);
                stringBuilder.append(") NO FILL'd");
                byteDanceMediationAdapter.log(stringBuilder.toString());
                this.listener.onAppOpenAdLoadFailed(MaxAdapterError.NO_FILL);
                return;
            }
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("App open ad loaded: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            ByteDanceMediationAdapter.this.appOpenAd = pAGAppOpenAd;
            this.listener.onAppOpenAdLoaded();
        }

        @Override
        public void onAdShowed() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("App open ad displayed: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAppOpenAdDisplayed();
        }

        @MethodParameters(accessFlags={16, 16}, names={"code", "message"})
        @Override
        public void onError(int n2, String string2) {
            MaxAdapterError maxAdapterError = ByteDanceMediationAdapter.toMaxError(n2, string2);
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("App open ad (");
            stringBuilder.append(this.codeId);
            stringBuilder.append(") failed to load with error: ");
            stringBuilder.append((Object)maxAdapterError);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAppOpenAdLoadFailed(maxAdapterError);
        }
    }

    private class InterstitialAdListener
    implements PAGInterstitialAdLoadListener,
    PAGInterstitialAdInteractionListener {
        private final String codeId;
        private final MaxInterstitialAdapterListener listener;

        @MethodParameters(accessFlags={4112, 16, 16}, names={"this$0", "codeId", "listener"})
        InterstitialAdListener(String string2, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
            this.codeId = string2;
            this.listener = maxInterstitialAdapterListener;
        }

        @Override
        public void onAdClicked() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad clicked: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onInterstitialAdClicked();
        }

        @Override
        public void onAdDismissed() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad hidden: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onInterstitialAdHidden();
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        @Override
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            if (pAGInterstitialAd == null) {
                ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Interstitial ad(");
                stringBuilder.append(this.codeId);
                stringBuilder.append(") NO FILL'd");
                byteDanceMediationAdapter.log(stringBuilder.toString());
                this.listener.onInterstitialAdLoadFailed(MaxAdapterError.NO_FILL);
                return;
            }
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad loaded: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            ByteDanceMediationAdapter.this.interstitialAd = pAGInterstitialAd;
            this.listener.onInterstitialAdLoaded();
        }

        @Override
        public void onAdShowed() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad displayed: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onInterstitialAdDisplayed();
        }

        @MethodParameters(accessFlags={16, 16}, names={"code", "message"})
        @Override
        public void onError(int n2, String string2) {
            MaxAdapterError maxAdapterError = ByteDanceMediationAdapter.toMaxError(n2, string2);
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad (");
            stringBuilder.append(this.codeId);
            stringBuilder.append(") failed to load with error: ");
            stringBuilder.append((Object)maxAdapterError);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onInterstitialAdLoadFailed(maxAdapterError);
        }
    }

    private class MaxByteDanceNativeAd
    extends MaxNativeAd {
        @MethodParameters(accessFlags={4112, 16}, names={"this$0", "builder"})
        public MaxByteDanceNativeAd(MaxNativeAd.Builder builder) {
            super(builder);
        }

        @MethodParameters(accessFlags={16, 16}, names={"clickableViews", "container"})
        @Override
        public boolean prepareForInteraction(List<View> list, ViewGroup viewGroup) {
            PAGNativeAd pAGNativeAd = ByteDanceMediationAdapter.this.nativeAd;
            if (pAGNativeAd == null) {
                ByteDanceMediationAdapter.this.e("Failed to register native ad view for interaction. Native ad is null");
                return false;
            }
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Preparing views for interaction: ");
            stringBuilder.append(list);
            stringBuilder.append(" with container: ");
            stringBuilder.append((Object)viewGroup);
            byteDanceMediationAdapter.d(stringBuilder.toString());
            pAGNativeAd.registerViewForInteraction(viewGroup, list, null, null, ByteDanceMediationAdapter.this.nativeAdListener);
            return true;
        }

        @MethodParameters(accessFlags={16}, names={"maxNativeAdView"})
        @Override
        public void prepareViewForInteraction(MaxNativeAdView maxNativeAdView) {
            ArrayList arrayList = new ArrayList(4);
            if (AppLovinSdkUtils.isValidString((String)this.getTitle()) && maxNativeAdView.getTitleTextView() != null) {
                arrayList.add((Object)maxNativeAdView.getTitleTextView());
            }
            if (AppLovinSdkUtils.isValidString((String)this.getBody()) && maxNativeAdView.getBodyTextView() != null) {
                arrayList.add((Object)maxNativeAdView.getBodyTextView());
            }
            if (this.getIcon() != null && maxNativeAdView.getIconImageView() != null) {
                arrayList.add((Object)maxNativeAdView.getIconImageView());
            }
            if (this.getMediaView() != null && maxNativeAdView.getMediaContentViewGroup() != null) {
                arrayList.add((Object)maxNativeAdView.getMediaContentViewGroup());
            }
            this.prepareForInteraction((List<View>)arrayList, (ViewGroup)maxNativeAdView);
        }
    }

    private class NativeAdListener
    implements PAGNativeAdLoadListener,
    PAGNativeAdInteractionListener,
    PAGVideoAdListener {
        final String codeId;
        final Context context;
        final MaxNativeAdAdapterListener listener;
        final Bundle serverParameters;

        @MethodParameters(accessFlags={4112, 16, 16, 16}, names={"this$0", "parameters", "context", "listener"})
        NativeAdListener(MaxAdapterResponseParameters maxAdapterResponseParameters, Context context, MaxNativeAdAdapterListener maxNativeAdAdapterListener) {
            this.codeId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
            this.serverParameters = maxAdapterResponseParameters.getServerParameters();
            this.context = context;
            this.listener = maxNativeAdAdapterListener;
        }

        @Override
        public void onAdClicked() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad clicked: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onNativeAdClicked();
        }

        @Override
        public void onAdDismissed() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad hidden: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        @Override
        public void onAdLoaded(PAGNativeAd pAGNativeAd) {
            if (pAGNativeAd == null) {
                ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Native ad(");
                stringBuilder.append(this.codeId);
                stringBuilder.append(") NO FILL'd");
                byteDanceMediationAdapter.log(stringBuilder.toString());
                this.listener.onNativeAdLoadFailed(MaxAdapterError.NO_FILL);
                return;
            }
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad loaded: ");
            stringBuilder.append(this.codeId);
            stringBuilder.append(". Preparing assets...");
            byteDanceMediationAdapter.log(stringBuilder.toString());
            final PAGNativeAdData pAGNativeAdData = pAGNativeAd.getNativeAdData();
            ByteDanceMediationAdapter.this.nativeAd = pAGNativeAd;
            if (AppLovinSdkUtils.isValidString((String)BundleUtils.getString("template", "", this.serverParameters)) && TextUtils.isEmpty((CharSequence)pAGNativeAdData.getTitle())) {
                ByteDanceMediationAdapter byteDanceMediationAdapter2 = ByteDanceMediationAdapter.this;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Native ad (");
                stringBuilder2.append((Object)pAGNativeAd);
                stringBuilder2.append(") does not have required assets.");
                byteDanceMediationAdapter2.e(stringBuilder2.toString());
                this.listener.onNativeAdLoadFailed(new MaxAdapterError(-5400, "Missing Native Ad Assets"));
                return;
            }
            ByteDanceMediationAdapter.this.getCachingExecutorService().execute(new Runnable(){

                public void run() {
                    Drawable drawable2;
                    block6 : {
                        Future<Drawable> future;
                        if (pAGNativeAdData.getIcon() != null && StringUtils.isValidString(pAGNativeAdData.getIcon().getImageUrl())) {
                            String string2 = pAGNativeAdData.getIcon().getImageUrl();
                            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Adding native ad icon (");
                            stringBuilder.append(string2);
                            stringBuilder.append(") to queue to be fetched");
                            byteDanceMediationAdapter.log(stringBuilder.toString());
                            future = ByteDanceMediationAdapter.this.createDrawableFuture(string2, NativeAdListener.this.context.getResources());
                        } else {
                            future = null;
                        }
                        int n2 = BundleUtils.getInt("image_task_timeout_seconds", 10, NativeAdListener.this.serverParameters);
                        if (future != null) {
                            long l2 = n2;
                            try {
                                drawable2 = (Drawable)future.get(l2, TimeUnit.SECONDS);
                                break block6;
                            }
                            catch (Throwable throwable) {
                                ByteDanceMediationAdapter.this.e("Image fetching tasks failed", throwable);
                            }
                        }
                        drawable2 = null;
                    }
                    final MaxNativeAd.MaxNativeAdImage maxNativeAdImage = null;
                    if (drawable2 != null) {
                        maxNativeAdImage = new MaxNativeAd.MaxNativeAdImage(drawable2);
                    }
                    AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                        public void run() {
                            ByteDanceMediationAdapter.this.log("Creating native ad with assets");
                            MaxNativeAd.Builder builder = new MaxNativeAd.Builder().setAdFormat(MaxAdFormat.NATIVE).setTitle(pAGNativeAdData.getTitle()).setBody(pAGNativeAdData.getDescription()).setCallToAction(pAGNativeAdData.getButtonText()).setIcon(maxNativeAdImage).setOptionsView(pAGNativeAdData.getAdLogoView()).setMediaView((View)pAGNativeAdData.getMediaView());
                            MaxByteDanceNativeAd maxByteDanceNativeAd = new MaxByteDanceNativeAd(builder);
                            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Native ad fully loaded: ");
                            stringBuilder.append(NativeAdListener.this.codeId);
                            byteDanceMediationAdapter.log(stringBuilder.toString());
                            NativeAdListener.this.listener.onNativeAdLoaded(maxByteDanceNativeAd, null);
                        }
                    });
                }

            });
        }

        @Override
        public void onAdShowed() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad displayed: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onNativeAdDisplayed(null);
        }

        @MethodParameters(accessFlags={16, 16}, names={"code", "message"})
        @Override
        public void onError(int n2, String string2) {
            MaxAdapterError maxAdapterError = ByteDanceMediationAdapter.toMaxError(n2, string2);
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad (");
            stringBuilder.append(this.codeId);
            stringBuilder.append(") failed to load with error: ");
            stringBuilder.append((Object)maxAdapterError);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onNativeAdLoadFailed(maxAdapterError);
        }

        @Override
        public void onVideoAdComplete() {
            ByteDanceMediationAdapter.this.log("Native ad video completed");
        }

        @Override
        public void onVideoAdPaused() {
            ByteDanceMediationAdapter.this.log("Native ad video paused");
        }

        @Override
        public void onVideoAdPlay() {
            ByteDanceMediationAdapter.this.log("Native ad video started playing");
        }

        @Override
        public void onVideoError() {
            ByteDanceMediationAdapter.this.log("Native ad video error");
        }

    }

    private class NativeAdViewListener
    implements PAGNativeAdLoadListener,
    PAGNativeAdInteractionListener,
    PAGVideoAdListener {
        final WeakReference<Activity> activityRef;
        final MaxAdFormat adFormat;
        final String codeId;
        final MaxAdViewAdapterListener listener;
        final Bundle serverParameters;

        @MethodParameters(accessFlags={4112, 16, 16, 16, 16}, names={"this$0", "parameters", "adFormat", "activity", "listener"})
        NativeAdViewListener(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity, MaxAdViewAdapterListener maxAdViewAdapterListener) {
            this.codeId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
            this.serverParameters = maxAdapterResponseParameters.getServerParameters();
            this.adFormat = maxAdFormat;
            this.activityRef = new WeakReference((Object)activity);
            this.listener = maxAdViewAdapterListener;
        }

        @Override
        public void onAdClicked() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad clicked: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdClicked();
        }

        @Override
        public void onAdDismissed() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad hidden: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdHidden();
        }

        @MethodParameters(accessFlags={16}, names={"nativeAdViewAd"})
        @Override
        public void onAdLoaded(final PAGNativeAd pAGNativeAd) {
            if (pAGNativeAd == null) {
                ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Native ");
                stringBuilder.append(this.adFormat.getLabel());
                stringBuilder.append("ad(");
                stringBuilder.append(this.codeId);
                stringBuilder.append(") NO FILL'd");
                byteDanceMediationAdapter.log(stringBuilder.toString());
                this.listener.onAdViewAdLoadFailed(MaxAdapterError.NO_FILL);
                return;
            }
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad loaded: ");
            stringBuilder.append(this.codeId);
            stringBuilder.append(". Preparing assets...");
            byteDanceMediationAdapter.log(stringBuilder.toString());
            final PAGNativeAdData pAGNativeAdData = pAGNativeAd.getNativeAdData();
            final ExecutorService executorService = AppLovinSdk.VERSION_CODE >= 11000000 ? ByteDanceMediationAdapter.this.getCachingExecutorService() : executor;
            final Activity activity = (Activity)this.activityRef.get();
            final Context context = ByteDanceMediationAdapter.this.getContext(activity);
            Runnable runnable = new Runnable(){

                public void run() {
                    Drawable drawable2;
                    block6 : {
                        Future future;
                        Resources resources = context.getResources();
                        if (pAGNativeAdData.getIcon() != null && StringUtils.isValidString(pAGNativeAdData.getIcon().getImageUrl())) {
                            String string2 = pAGNativeAdData.getIcon().getImageUrl();
                            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Adding native ad icon (");
                            stringBuilder.append(string2);
                            stringBuilder.append(") to queue to be fetched");
                            byteDanceMediationAdapter.log(stringBuilder.toString());
                            future = AppLovinSdk.VERSION_CODE >= 11000000 ? ByteDanceMediationAdapter.this.createDrawableFuture(string2, resources) : executorService.submit(ByteDanceMediationAdapter.this.createDrawableTask(string2, resources));
                        } else {
                            future = null;
                        }
                        int n2 = BundleUtils.getInt("image_task_timeout_seconds", 10, NativeAdViewListener.this.serverParameters);
                        if (future != null) {
                            long l2 = n2;
                            try {
                                drawable2 = (Drawable)future.get(l2, TimeUnit.SECONDS);
                                break block6;
                            }
                            catch (Throwable throwable) {
                                ByteDanceMediationAdapter.this.e("Image fetching tasks failed", throwable);
                            }
                        }
                        drawable2 = null;
                    }
                    final MaxNativeAd.MaxNativeAdImage maxNativeAdImage = null;
                    if (drawable2 != null) {
                        maxNativeAdImage = new MaxNativeAd.MaxNativeAdImage(drawable2);
                    }
                    AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                        public void run() {
                            ByteDanceMediationAdapter.this.log("Creating native ad with assets");
                            MaxNativeAd maxNativeAd = new MaxNativeAd.Builder().setAdFormat(NativeAdViewListener.this.adFormat).setTitle(pAGNativeAdData.getTitle()).setBody(pAGNativeAdData.getDescription()).setCallToAction(pAGNativeAdData.getButtonText()).setIcon(maxNativeAdImage).setOptionsView(pAGNativeAdData.getAdLogoView()).setMediaView((View)pAGNativeAdData.getMediaView()).build();
                            String string2 = BundleUtils.getString("template", "", NativeAdViewListener.this.serverParameters);
                            if (string2.contains((CharSequence)"vertical") && AppLovinSdk.VERSION_CODE < 9140500) {
                                ByteDanceMediationAdapter.this.log("Vertical native banners are only supported on MAX SDK 9.14.5 and above. Default horizontal native template will be used.");
                            }
                            MaxNativeAdView maxNativeAdView = AppLovinSdk.VERSION_CODE >= 11010000 ? new MaxNativeAdView(maxNativeAd, string2, context) : new MaxNativeAdView(maxNativeAd, string2, activity);
                            ArrayList arrayList = new ArrayList(4);
                            if (AppLovinSdkUtils.isValidString((String)maxNativeAd.getTitle()) && maxNativeAdView.getTitleTextView() != null) {
                                arrayList.add((Object)maxNativeAdView.getTitleTextView());
                            }
                            if (AppLovinSdkUtils.isValidString((String)maxNativeAd.getBody()) && maxNativeAdView.getBodyTextView() != null) {
                                arrayList.add((Object)maxNativeAdView.getBodyTextView());
                            }
                            if (maxNativeAd.getIcon() != null && maxNativeAdView.getIconImageView() != null) {
                                arrayList.add((Object)maxNativeAdView.getIconImageView());
                            }
                            Object object = AppLovinSdk.VERSION_CODE >= 11000000 ? maxNativeAdView.getMediaContentViewGroup() : maxNativeAdView.getMediaContentView();
                            if (maxNativeAd.getMediaView() != null && object != null) {
                                arrayList.add(object);
                            }
                            ArrayList arrayList2 = new ArrayList();
                            if (AppLovinSdkUtils.isValidString((String)maxNativeAd.getCallToAction()) && maxNativeAdView.getCallToActionButton() != null) {
                                arrayList2.add((Object)maxNativeAdView.getCallToActionButton());
                            }
                            PAGNativeAd pAGNativeAd = pAGNativeAd;
                            NativeAdViewListener nativeAdViewListener = NativeAdViewListener.this;
                            pAGNativeAd.registerViewForInteraction((ViewGroup)maxNativeAdView, (List<View>)arrayList, (List<View>)arrayList2, null, nativeAdViewListener);
                            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Native ");
                            stringBuilder.append(NativeAdViewListener.this.adFormat.getLabel());
                            stringBuilder.append(" ad fully loaded: ");
                            stringBuilder.append(NativeAdViewListener.this.codeId);
                            byteDanceMediationAdapter.log(stringBuilder.toString());
                            NativeAdViewListener.this.listener.onAdViewAdLoaded((View)maxNativeAdView);
                        }
                    });
                }

            };
            executorService.execute(runnable);
        }

        @Override
        public void onAdShowed() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad displayed: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdDisplayed();
        }

        @MethodParameters(accessFlags={16, 16}, names={"code", "message"})
        @Override
        public void onError(int n2, String string2) {
            MaxAdapterError maxAdapterError = ByteDanceMediationAdapter.toMaxError(n2, string2);
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad (");
            stringBuilder.append(this.codeId);
            stringBuilder.append(") failed to load with error: ");
            stringBuilder.append((Object)maxAdapterError);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdLoadFailed(maxAdapterError);
        }

        @Override
        public void onVideoAdComplete() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad video completed");
            byteDanceMediationAdapter.log(stringBuilder.toString());
        }

        @Override
        public void onVideoAdPaused() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad video paused");
            byteDanceMediationAdapter.log(stringBuilder.toString());
        }

        @Override
        public void onVideoAdPlay() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad video loaded");
            byteDanceMediationAdapter.log(stringBuilder.toString());
        }

        @Override
        public void onVideoError() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad video error");
            byteDanceMediationAdapter.log(stringBuilder.toString());
        }

    }

    private class RewardedAdListener
    implements PAGRewardedAdLoadListener,
    PAGRewardedAdInteractionListener {
        private final String codeId;
        private boolean hasGrantedReward;
        private final MaxRewardedAdapterListener listener;

        @MethodParameters(accessFlags={4112, 16, 16}, names={"this$0", "codeId", "listener"})
        RewardedAdListener(String string2, MaxRewardedAdapterListener maxRewardedAdapterListener) {
            this.codeId = string2;
            this.listener = maxRewardedAdapterListener;
        }

        @Override
        public void onAdClicked() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad clicked: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onRewardedAdClicked();
        }

        @Override
        public void onAdDismissed() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad hidden: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onRewardedAdVideoCompleted();
            if (this.hasGrantedReward || ByteDanceMediationAdapter.this.shouldAlwaysRewardUser()) {
                MaxReward maxReward = ByteDanceMediationAdapter.this.getReward();
                ByteDanceMediationAdapter byteDanceMediationAdapter2 = ByteDanceMediationAdapter.this;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Rewarded user with reward: ");
                stringBuilder2.append((Object)maxReward);
                byteDanceMediationAdapter2.log(stringBuilder2.toString());
                this.listener.onUserRewarded(maxReward);
            }
            this.listener.onRewardedAdHidden();
        }

        @MethodParameters(accessFlags={16}, names={"ad"})
        @Override
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            if (pAGRewardedAd == null) {
                ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded ad(");
                stringBuilder.append(this.codeId);
                stringBuilder.append(") NO FILL'd");
                byteDanceMediationAdapter.log(stringBuilder.toString());
                this.listener.onRewardedAdLoadFailed(MaxAdapterError.NO_FILL);
                return;
            }
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad loaded: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            ByteDanceMediationAdapter.this.rewardedAd = pAGRewardedAd;
            this.listener.onRewardedAdLoaded();
        }

        @Override
        public void onAdShowed() {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad displayed: ");
            stringBuilder.append(this.codeId);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onRewardedAdDisplayed();
            this.listener.onRewardedAdVideoStarted();
        }

        @MethodParameters(accessFlags={16, 16}, names={"code", "message"})
        @Override
        public void onError(int n2, String string2) {
            MaxAdapterError maxAdapterError = ByteDanceMediationAdapter.toMaxError(n2, string2);
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad (");
            stringBuilder.append(this.codeId);
            stringBuilder.append(") failed to load with error: ");
            stringBuilder.append((Object)maxAdapterError);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.listener.onRewardedAdLoadFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16}, names={"rewardItem"})
        @Override
        public void onUserEarnedReward(PAGRewardItem pAGRewardItem) {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded user with reward: ");
            stringBuilder.append(pAGRewardItem.getRewardAmount());
            stringBuilder.append(" ");
            stringBuilder.append(pAGRewardItem.getRewardName());
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.hasGrantedReward = true;
        }

        @MethodParameters(accessFlags={16, 16}, names={"code", "message"})
        @Override
        public void onUserEarnedRewardFail(int n2, String string2) {
            ByteDanceMediationAdapter byteDanceMediationAdapter = ByteDanceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to reward user with error: ");
            stringBuilder.append(n2);
            stringBuilder.append(" ");
            stringBuilder.append(string2);
            byteDanceMediationAdapter.log(stringBuilder.toString());
            this.hasGrantedReward = false;
        }
    }

}

