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
 *  android.widget.ImageView
 *  android.widget.TextView
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.mbridge.msdk.interstitialvideo.out.InterstitialVideoListener
 *  com.mbridge.msdk.mbbid.out.BidConstants
 *  com.mbridge.msdk.nativex.view.MBMediaView
 *  com.mbridge.msdk.out.BannerSize
 *  com.mbridge.msdk.out.Campaign
 *  com.mbridge.msdk.out.Frame
 *  com.mbridge.msdk.out.MBBidNativeHandler
 *  com.mbridge.msdk.out.NativeListener
 *  com.mbridge.msdk.system.a
 *  com.mbridge.msdk.video.bt.module.b.g
 *  com.mbridge.msdk.widget.MBAdChoice
 *  dalvik.annotation.MethodParameters
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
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
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.mediation.adapters.MediationAdapterRouter;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.interstitialvideo.out.InterstitialVideoListener;
import com.mbridge.msdk.interstitialvideo.out.MBBidInterstitialVideoHandler;
import com.mbridge.msdk.interstitialvideo.out.MBInterstitialVideoHandler;
import com.mbridge.msdk.mbbid.out.BidConstants;
import com.mbridge.msdk.mbbid.out.BidManager;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBBidNativeHandler;
import com.mbridge.msdk.out.MBBidRewardVideoHandler;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.out.OnMBMediaViewListener;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.out.RewardVideoListener;
import com.mbridge.msdk.system.a;
import com.mbridge.msdk.video.bt.module.b.g;
import com.mbridge.msdk.widget.MBAdChoice;
import dalvik.annotation.MethodParameters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class MintegralMediationAdapter
extends MediationAdapterBase
implements MaxInterstitialAdapter,
MaxRewardedAdapter,
MaxAdViewAdapter,
MaxSignalProvider {
    private static final String APP_ID_PARAMETER = "app_id";
    private static final String APP_KEY_PARAMETER = "app_key";
    private static final String BAD_REQUEST = "request parameter is null";
    private static final int DEFAULT_IMAGE_TASK_TIMEOUT_SECONDS = 5;
    private static final String EXCEPTION_APP_ID_EMPTY = "EXCEPTION_APP_ID_EMPTY";
    private static final String EXCEPTION_APP_NOT_FOUND = "EXCEPTION_APP_NOT_FOUND";
    private static final String EXCEPTION_IV_RECALLNET_INVALIDATE = "EXCEPTION_IV_RECALLNET_INVALIDATE";
    private static final String EXCEPTION_RETURN_EMPTY = "EXCEPTION_RETURN_EMPTY";
    private static final String EXCEPTION_SIGN_ERROR = "EXCEPTION_SIGN_ERROR";
    private static final String EXCEPTION_TIMEOUT = "EXCEPTION_TIMEOUT";
    private static final String EXCEPTION_UNIT_ADTYPE_ERROR = "EXCEPTION_UNIT_ADTYPE_ERROR";
    private static final String EXCEPTION_UNIT_ID_EMPTY = "EXCEPTION_UNIT_ID_EMPTY";
    private static final String EXCEPTION_UNIT_NOT_FOUND = "EXCEPTION_UNIT_NOT_FOUND";
    private static final String EXCEPTION_UNIT_NOT_FOUND_IN_APP = "EXCEPTION_UNIT_NOT_FOUND_IN_APP";
    private static final String NETWORK_ERROR = "network exception";
    private static final String NETWORK_IO_ERROR = "Network error,I/O exception";
    private static final String NOT_INITIALIZED = "init error";
    private static final String NO_FILL_1 = "no ads available can show";
    private static final String NO_FILL_2 = "no ads available";
    private static final String NO_FILL_3 = "no server ads available";
    private static final String NO_FILL_4 = "no ads source";
    private static final String NO_FILL_5 = "load no ad";
    private static final String TIMEOUT = "load timeout";
    private static final String UNIT_ID_EMPTY = "UnitId is null";
    private static final ExecutorService executor;
    private static final AtomicBoolean initialized;
    private static final Map<String, MBBidInterstitialVideoHandler> mbBidInterstitialVideoHandlers;
    private static final Map<String, MBBidRewardVideoHandler> mbBidRewardVideoHandlers;
    private static final Map<String, MBInterstitialVideoHandler> mbInterstitialVideoHandlers;
    private static final Map<String, MBRewardVideoHandler> mbRewardVideoHandlers;
    private static final MintegralMediationAdapterRouter router;
    private static String sSdkVersion;
    private List<View> clickableViews;
    private MBBannerView mbBannerView;
    private MBBidInterstitialVideoHandler mbBidInterstitialVideoHandler;
    private MBBidNativeHandler mbBidNativeAdViewHandler;
    private MBBidNativeHandler mbBidNativeHandler;
    private MBBidRewardVideoHandler mbBidRewardVideoHandler;
    private MBInterstitialVideoHandler mbInterstitialVideoHandler;
    private MBRewardVideoHandler mbRewardVideoHandler;
    private String mbUnitId;
    private MaxNativeAd nativeAd;
    private Campaign nativeAdCampaign;
    private ViewGroup nativeAdContainer;

    static {
        initialized = new AtomicBoolean();
        executor = Executors.newCachedThreadPool();
        mbInterstitialVideoHandlers = new HashMap();
        mbBidInterstitialVideoHandlers = new HashMap();
        mbRewardVideoHandlers = new HashMap();
        mbBidRewardVideoHandlers = new HashMap();
        router = (MintegralMediationAdapterRouter)MediationAdapterRouter.getSharedInstance(MintegralMediationAdapterRouter.class);
    }

    @MethodParameters(accessFlags={16}, names={"sdk"})
    public MintegralMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"maxNativeAd", "templateName", "context"})
    private MaxNativeAdView createMaxNativeAdViewWithNativeAd(MaxNativeAd maxNativeAd, String string2, Context context) {
        if (string2.contains((CharSequence)"vertical")) {
            if (AppLovinSdk.VERSION_CODE < 9140500) {
                this.log("Vertical native banners are only supported on MAX SDK 9.14.5 and above. Default horizontal native template will be used.");
            }
            if (string2.equals((Object)"vertical")) {
                String string3 = maxNativeAd.getFormat() == MaxAdFormat.LEADER ? "vertical_leader_template" : "vertical_media_banner_template";
                return new MaxNativeAdView(maxNativeAd, string3, context);
            }
            return new MaxNativeAdView(maxNativeAd, string2, context);
        }
        if (AppLovinSdk.VERSION_CODE < 9140500) {
            if (!AppLovinSdkUtils.isValidString((String)string2)) {
                string2 = "no_body_banner_template";
            }
            return new MaxNativeAdView(maxNativeAd, string2, context);
        }
        if (!AppLovinSdkUtils.isValidString((String)string2)) {
            string2 = "media_banner_template";
        }
        return new MaxNativeAdView(maxNativeAd, string2, context);
    }

    @MethodParameters(accessFlags={16}, names={"maxNativeAdView"})
    private List<View> getClickableViews(MaxNativeAdView maxNativeAdView) {
        if (AppLovinSdk.VERSION_CODE < 11050300) {
            ArrayList arrayList = new ArrayList(5);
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
            return arrayList;
        }
        return maxNativeAdView.getClickableViews();
    }

    @MethodParameters(accessFlags={0}, names={"activity"})
    private Context getContext(Activity activity) {
        if (activity != null) {
            return activity.getApplicationContext();
        }
        return this.getApplicationContext();
    }

    private ExecutorService getExecutorServiceToUse() {
        if (AppLovinSdk.VERSION_CODE >= 11000000) {
            return this.getCachingExecutorService();
        }
        return executor;
    }

    @MethodParameters(accessFlags={16}, names={"adFormat"})
    private BannerSize toBannerSize(MaxAdFormat maxAdFormat) {
        if (maxAdFormat != MaxAdFormat.BANNER && maxAdFormat != MaxAdFormat.LEADER) {
            if (maxAdFormat == MaxAdFormat.MREC) {
                return new BannerSize(2, 0, 0);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unsupported ad format: ");
            stringBuilder.append((Object)maxAdFormat);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        return new BannerSize(3, 0, 0);
    }

    @MethodParameters(accessFlags={16}, names={"mintegralError"})
    private static MaxAdapterError toMaxError(String string2) {
        MaxAdapterError maxAdapterError = !NOT_INITIALIZED.equals((Object)string2) && !string2.contains((CharSequence)EXCEPTION_IV_RECALLNET_INVALIDATE) ? (!(string2.contains((CharSequence)NO_FILL_1) || string2.contains((CharSequence)NO_FILL_2) || string2.contains((CharSequence)NO_FILL_3) || string2.contains((CharSequence)NO_FILL_4) || string2.contains((CharSequence)NO_FILL_5) || string2.contains((CharSequence)EXCEPTION_RETURN_EMPTY)) ? (!NETWORK_ERROR.equalsIgnoreCase(string2) && !string2.contains((CharSequence)NETWORK_IO_ERROR) ? (BAD_REQUEST.equalsIgnoreCase(string2) ? MaxAdapterError.BAD_REQUEST : (!TIMEOUT.equalsIgnoreCase(string2) && !string2.contains((CharSequence)EXCEPTION_TIMEOUT) ? (!(string2.contains((CharSequence)EXCEPTION_SIGN_ERROR) || string2.contains((CharSequence)EXCEPTION_UNIT_NOT_FOUND) || string2.contains((CharSequence)EXCEPTION_UNIT_ID_EMPTY) || string2.contains((CharSequence)EXCEPTION_UNIT_NOT_FOUND_IN_APP) || string2.contains((CharSequence)EXCEPTION_UNIT_ADTYPE_ERROR) || string2.contains((CharSequence)EXCEPTION_APP_ID_EMPTY) || string2.contains((CharSequence)EXCEPTION_APP_NOT_FOUND) || string2.contains((CharSequence)UNIT_ID_EMPTY)) ? MaxAdapterError.UNSPECIFIED : MaxAdapterError.INVALID_CONFIGURATION) : MaxAdapterError.TIMEOUT)) : MaxAdapterError.NO_CONNECTION) : MaxAdapterError.NO_FILL) : MaxAdapterError.NOT_INITIALIZED;
        return new MaxAdapterError(maxAdapterError.getErrorCode(), maxAdapterError.getErrorMessage(), 0, string2);
    }

    @MethodParameters(accessFlags={16}, names={"adFormat"})
    private static String toMintegralAdType(MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.INTERSTITIAL) {
            return BidConstants.BID_FILTER_VALUE_AD_TYPE_INTERSTITIAL_VIDEO;
        }
        if (maxAdFormat == MaxAdFormat.REWARDED) {
            return BidConstants.BID_FILTER_VALUE_AD_TYPE_REWARD_VIDEO;
        }
        if (maxAdFormat == MaxAdFormat.APP_OPEN) {
            return BidConstants.BID_FILTER_VALUE_AD_TYPE_SPLASH;
        }
        if (maxAdFormat != MaxAdFormat.BANNER && maxAdFormat != MaxAdFormat.LEADER && maxAdFormat != MaxAdFormat.MREC) {
            if (maxAdFormat == MaxAdFormat.NATIVE) {
                return BidConstants.BID_FILTER_VALUE_AD_TYPE_NATIVE;
            }
            return "-1";
        }
        return BidConstants.BID_FILTER_VALUE_AD_TYPE_BANNER;
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "callback"})
    @Override
    public void collectSignal(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, MaxSignalCollectionListener maxSignalCollectionListener) {
        String string2;
        this.log("Collecting signal...");
        String string3 = maxAdapterSignalCollectionParameters.getAdUnitId();
        if (AppLovinSdkUtils.isValidString((String)string3)) {
            Bundle bundle = BundleUtils.getBundle("credentials", Bundle.EMPTY, maxAdapterSignalCollectionParameters.getServerParameters());
            Bundle bundle2 = BundleUtils.getBundle(string3, Bundle.EMPTY, bundle);
            HashMap hashMap = new HashMap(3);
            hashMap.put((Object)BidConstants.BID_FILTER_KEY_PLACEMENT_ID, (Object)BundleUtils.getString("placement_id", "", bundle2));
            hashMap.put((Object)BidConstants.BID_FILTER_KEY_UNIT_ID, (Object)BundleUtils.getString("ad_unit_id", "", bundle2));
            hashMap.put((Object)BidConstants.BID_FILTER_KEY_AD_TYPE, (Object)MintegralMediationAdapter.toMintegralAdType(maxAdapterSignalCollectionParameters.getAdFormat()));
            string2 = BidManager.getBuyerUid(this.getContext(activity), (Map<String, String>)hashMap);
        } else {
            string2 = BidManager.getBuyerUid(this.getContext(activity));
        }
        maxSignalCollectionListener.onSignalCollected(string2);
    }

    @Override
    public String getAdapterVersion() {
        return "16.5.41.0";
    }

    @Override
    public String getSdkVersion() {
        if (sSdkVersion == null) {
            sSdkVersion = this.getVersionString(MBConfiguration.class, "SDK_VERSION");
        }
        return sSdkVersion;
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "onCompletionListener"})
    @Override
    public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, MaxAdapter.OnCompletionListener onCompletionListener) {
        MBridgeConstans.DEBUG = maxAdapterInitializationParameters.isTesting();
        if (initialized.compareAndSet(false, true)) {
            Boolean bl;
            Boolean bl2;
            String string2 = maxAdapterInitializationParameters.getServerParameters().getString(APP_ID_PARAMETER);
            String string3 = maxAdapterInitializationParameters.getServerParameters().getString(APP_KEY_PARAMETER);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Initializing Mintegral SDK with app id: ");
            stringBuilder.append(string2);
            stringBuilder.append(" and app key: ");
            stringBuilder.append(string3);
            stringBuilder.append("...");
            this.log(stringBuilder.toString());
            a a2 = MBridgeSDKFactory.getMBridgeSDK();
            Context context = this.getContext(activity);
            Boolean bl3 = maxAdapterInitializationParameters.hasUserConsent();
            if (bl3 != null) {
                int n2 = bl3.booleanValue();
                a2.setUserPrivateInfoType(context, "authority_all_info", n2);
                a2.setConsentStatus(context, n2);
            }
            if ((bl = maxAdapterInitializationParameters.isDoNotSell()) != null && bl.booleanValue()) {
                a2.setDoNotTrackStatus(context, true);
            }
            if ((bl2 = maxAdapterInitializationParameters.isAgeRestrictedUser()) != null) {
                a2.setCoppaStatus(context, bl2);
            }
            a2.init(a2.getMBConfigurationMap(string2, string3), context);
        }
        onCompletionListener.onCompletion(MaxAdapter.InitializationStatus.DOES_NOT_APPLY, null);
    }

    @MethodParameters(accessFlags={16, 16, 16, 16}, names={"parameters", "adFormat", "activity", "listener"})
    @Override
    public void loadAdViewAd(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity, final MaxAdViewAdapterListener maxAdViewAdapterListener) {
        MBBannerView mBBannerView;
        this.mbUnitId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        String string2 = BundleUtils.getString("placement_id", maxAdapterResponseParameters.getServerParameters());
        boolean bl = maxAdapterResponseParameters.getServerParameters().getBoolean("is_native");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading");
        String string3 = bl ? " native " : " ";
        stringBuilder.append(string3);
        stringBuilder.append(maxAdFormat.getLabel());
        stringBuilder.append(" AdView ad for placement: ");
        stringBuilder.append(string2);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        if (bl) {
            MBBidNativeHandler mBBidNativeHandler;
            Map map = MBBidNativeHandler.getNativeProperties((String)string2, (String)this.mbUnitId);
            map.put((Object)"ad_num", (Object)1);
            map.put((Object)"videoSupport", (Object)true);
            NativeAdViewListener nativeAdViewListener = new NativeAdViewListener(maxAdapterResponseParameters, maxAdFormat, this.getContext(activity), maxAdViewAdapterListener);
            this.mbBidNativeAdViewHandler = mBBidNativeHandler = new MBBidNativeHandler(map, this.getContext(activity));
            mBBidNativeHandler.setAdListener((NativeListener.NativeAdListener)nativeAdViewListener);
            this.mbBidNativeAdViewHandler.bidLoad(maxAdapterResponseParameters.getBidResponse());
            return;
        }
        this.mbBannerView = mBBannerView = new MBBannerView(this.getContext(activity));
        mBBannerView.init(this.toBannerSize(maxAdFormat), string2, this.mbUnitId);
        this.mbBannerView.setAllowShowCloseBtn(false);
        this.mbBannerView.setRefreshTime(0);
        this.mbBannerView.setBannerAdListener(new BannerAdListener(){

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            @Override
            public void closeFullScreen(MBridgeIds mBridgeIds) {
                MintegralMediationAdapter.this.log("Banner ad collapsed");
                maxAdViewAdapterListener.onAdViewAdCollapsed();
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            @Override
            public void onClick(MBridgeIds mBridgeIds) {
                MintegralMediationAdapter.this.log("Banner ad clicked");
                maxAdViewAdapterListener.onAdViewAdClicked();
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            @Override
            public void onCloseBanner(MBridgeIds mBridgeIds) {
                MintegralMediationAdapter.this.log("Banner ad closed");
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            @Override
            public void onLeaveApp(MBridgeIds mBridgeIds) {
                MintegralMediationAdapter.this.log("Banner ad will leave application");
            }

            @MethodParameters(accessFlags={16, 0}, names={"mBridgeIds", "msg"})
            @Override
            public void onLoadFailed(MBridgeIds mBridgeIds, String string2) {
                MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Banner ad failed to load: ");
                stringBuilder.append(string2);
                stringBuilder.append(" for: ");
                stringBuilder.append((Object)mBridgeIds);
                mintegralMediationAdapter.log(stringBuilder.toString());
                maxAdViewAdapterListener.onAdViewAdLoadFailed(MintegralMediationAdapter.toMaxError(string2));
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            @Override
            public void onLoadSuccessed(MBridgeIds mBridgeIds) {
                MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Banner ad loaded for: ");
                stringBuilder.append((Object)mBridgeIds);
                mintegralMediationAdapter.log(stringBuilder.toString());
                if (AppLovinSdk.VERSION_CODE >= 9150000 && AppLovinSdkUtils.isValidString((String)MintegralMediationAdapter.this.mbBannerView.getRequestId())) {
                    Bundle bundle = new Bundle(1);
                    bundle.putString("creative_id", MintegralMediationAdapter.this.mbBannerView.getRequestId());
                    maxAdViewAdapterListener.onAdViewAdLoaded((View)MintegralMediationAdapter.this.mbBannerView, bundle);
                    return;
                }
                maxAdViewAdapterListener.onAdViewAdLoaded((View)MintegralMediationAdapter.this.mbBannerView);
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            @Override
            public void onLogImpression(MBridgeIds mBridgeIds) {
                MintegralMediationAdapter.this.log("Banner ad displayed");
                maxAdViewAdapterListener.onAdViewAdDisplayed();
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            @Override
            public void showFullScreen(MBridgeIds mBridgeIds) {
                MintegralMediationAdapter.this.log("Banner ad expanded");
                maxAdViewAdapterListener.onAdViewAdExpanded();
            }
        });
        if (AppLovinSdkUtils.isValidString((String)maxAdapterResponseParameters.getBidResponse())) {
            this.mbBannerView.loadFromBid(maxAdapterResponseParameters.getBidResponse());
            return;
        }
        this.mbBannerView.load();
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    @Override
    public void loadInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        boolean bl = maxAdapterResponseParameters.getServerParameters().containsKey("is_muted");
        int n2 = maxAdapterResponseParameters.getServerParameters().getBoolean("is_muted") ? 1 : 2;
        this.mbUnitId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        String string2 = BundleUtils.getString("placement_id", maxAdapterResponseParameters.getServerParameters());
        MintegralMediationAdapterRouter mintegralMediationAdapterRouter = router;
        mintegralMediationAdapterRouter.addInterstitialAdapter(this, maxInterstitialAdapterListener, this.mbUnitId);
        if (!TextUtils.isEmpty((CharSequence)maxAdapterResponseParameters.getBidResponse())) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Loading bidding interstitial ad for unit id: ");
            stringBuilder.append(this.mbUnitId);
            stringBuilder.append(" and placement id: ");
            stringBuilder.append(string2);
            stringBuilder.append("...");
            this.log(stringBuilder.toString());
            Map<String, MBBidInterstitialVideoHandler> map = mbBidInterstitialVideoHandlers;
            if (map.containsKey((Object)this.mbUnitId)) {
                this.mbBidInterstitialVideoHandler = (MBBidInterstitialVideoHandler)map.get((Object)this.mbUnitId);
            } else {
                MBBidInterstitialVideoHandler mBBidInterstitialVideoHandler;
                this.mbBidInterstitialVideoHandler = mBBidInterstitialVideoHandler = new MBBidInterstitialVideoHandler((Context)activity, string2, this.mbUnitId);
                map.put((Object)this.mbUnitId, (Object)mBBidInterstitialVideoHandler);
            }
            this.mbBidInterstitialVideoHandler.setInterstitialVideoListener(mintegralMediationAdapterRouter.getInterstitialListener());
            if (bl) {
                this.mbBidInterstitialVideoHandler.playVideoMute(n2);
            }
            this.mbBidInterstitialVideoHandler.loadFromBid(maxAdapterResponseParameters.getBidResponse());
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading mediated interstitial ad for unit id: ");
        stringBuilder.append(this.mbUnitId);
        stringBuilder.append(" and placement id: ");
        stringBuilder.append(string2);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        Map<String, MBInterstitialVideoHandler> map = mbInterstitialVideoHandlers;
        if (map.containsKey((Object)this.mbUnitId)) {
            this.mbInterstitialVideoHandler = (MBInterstitialVideoHandler)map.get((Object)this.mbUnitId);
        } else {
            MBInterstitialVideoHandler mBInterstitialVideoHandler;
            this.mbInterstitialVideoHandler = mBInterstitialVideoHandler = new MBInterstitialVideoHandler((Context)activity, string2, this.mbUnitId);
            map.put((Object)this.mbUnitId, (Object)mBInterstitialVideoHandler);
        }
        this.mbInterstitialVideoHandler.setInterstitialVideoListener(mintegralMediationAdapterRouter.getInterstitialListener());
        if (this.mbInterstitialVideoHandler.isReady()) {
            this.log("A mediated interstitial ad is ready already");
            if (AppLovinSdk.VERSION_CODE >= 9150000 && !TextUtils.isEmpty((CharSequence)this.mbInterstitialVideoHandler.getRequestId())) {
                Bundle bundle = new Bundle(1);
                bundle.putString("creative_id", this.mbInterstitialVideoHandler.getRequestId());
                mintegralMediationAdapterRouter.onAdLoaded(this.mbUnitId, bundle);
                return;
            }
            mintegralMediationAdapterRouter.onAdLoaded(this.mbUnitId);
            return;
        }
        if (bl) {
            this.mbInterstitialVideoHandler.playVideoMute(n2);
        }
        this.mbInterstitialVideoHandler.load();
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    @Override
    public void loadNativeAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxNativeAdAdapterListener maxNativeAdAdapterListener) {
        MBBidNativeHandler mBBidNativeHandler;
        this.mbUnitId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        String string2 = BundleUtils.getString("placement_id", maxAdapterResponseParameters.getServerParameters());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading bidding native ad for unit id: ");
        stringBuilder.append(this.mbUnitId);
        stringBuilder.append(" and placement id: ");
        stringBuilder.append(string2);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        Map map = MBBidNativeHandler.getNativeProperties((String)string2, (String)this.mbUnitId);
        map.put((Object)"ad_num", (Object)1);
        map.put((Object)"videoSupport", (Object)true);
        NativeAdListener nativeAdListener = new NativeAdListener(maxAdapterResponseParameters, this.getContext(activity), maxNativeAdAdapterListener);
        this.mbBidNativeHandler = mBBidNativeHandler = new MBBidNativeHandler(map, this.getContext(activity));
        mBBidNativeHandler.setAdListener((NativeListener.NativeAdListener)nativeAdListener);
        this.mbBidNativeHandler.bidLoad(maxAdapterResponseParameters.getBidResponse());
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    @Override
    public void loadRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        boolean bl = maxAdapterResponseParameters.getServerParameters().containsKey("is_muted");
        int n2 = maxAdapterResponseParameters.getServerParameters().getBoolean("is_muted") ? 1 : 2;
        this.mbUnitId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        String string2 = BundleUtils.getString("placement_id", maxAdapterResponseParameters.getServerParameters());
        MintegralMediationAdapterRouter mintegralMediationAdapterRouter = router;
        mintegralMediationAdapterRouter.addRewardedAdapter(this, maxRewardedAdapterListener, this.mbUnitId);
        if (!TextUtils.isEmpty((CharSequence)maxAdapterResponseParameters.getBidResponse())) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Loading bidding rewarded ad for unit id: ");
            stringBuilder.append(this.mbUnitId);
            stringBuilder.append(" and placement id: ");
            stringBuilder.append(string2);
            stringBuilder.append("...");
            this.log(stringBuilder.toString());
            Map<String, MBBidRewardVideoHandler> map = mbBidRewardVideoHandlers;
            if (map.containsKey((Object)this.mbUnitId)) {
                this.mbBidRewardVideoHandler = (MBBidRewardVideoHandler)map.get((Object)this.mbUnitId);
            } else {
                MBBidRewardVideoHandler mBBidRewardVideoHandler;
                this.mbBidRewardVideoHandler = mBBidRewardVideoHandler = new MBBidRewardVideoHandler((Context)activity, string2, this.mbUnitId);
                map.put((Object)this.mbUnitId, (Object)mBBidRewardVideoHandler);
            }
            this.mbBidRewardVideoHandler.setRewardVideoListener(mintegralMediationAdapterRouter.getRewardedListener());
            if (bl) {
                this.mbBidRewardVideoHandler.playVideoMute(n2);
            }
            this.mbBidRewardVideoHandler.loadFromBid(maxAdapterResponseParameters.getBidResponse());
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading mediated rewarded ad for unit id: ");
        stringBuilder.append(this.mbUnitId);
        stringBuilder.append(" and placement id: ");
        stringBuilder.append(string2);
        stringBuilder.append("...");
        this.log(stringBuilder.toString());
        Map<String, MBRewardVideoHandler> map = mbRewardVideoHandlers;
        if (map.containsKey((Object)this.mbUnitId)) {
            this.mbRewardVideoHandler = (MBRewardVideoHandler)map.get((Object)this.mbUnitId);
        } else {
            MBRewardVideoHandler mBRewardVideoHandler;
            this.mbRewardVideoHandler = mBRewardVideoHandler = new MBRewardVideoHandler((Context)activity, string2, this.mbUnitId);
            map.put((Object)this.mbUnitId, (Object)mBRewardVideoHandler);
        }
        this.mbRewardVideoHandler.setRewardVideoListener(mintegralMediationAdapterRouter.getRewardedListener());
        if (this.mbRewardVideoHandler.isReady()) {
            this.log("A mediated rewarded ad is ready already");
            if (AppLovinSdk.VERSION_CODE >= 9150000 && !TextUtils.isEmpty((CharSequence)this.mbRewardVideoHandler.getRequestId())) {
                Bundle bundle = new Bundle(1);
                bundle.putString("creative_id", this.mbRewardVideoHandler.getRequestId());
                mintegralMediationAdapterRouter.onAdLoaded(this.mbUnitId, bundle);
                return;
            }
            mintegralMediationAdapterRouter.onAdLoaded(this.mbUnitId);
            return;
        }
        if (bl) {
            this.mbRewardVideoHandler.playVideoMute(n2);
        }
        this.mbRewardVideoHandler.load();
    }

    @Override
    public void onDestroy() {
        MBBannerView mBBannerView;
        MaxNativeAd maxNativeAd;
        MBBidInterstitialVideoHandler mBBidInterstitialVideoHandler;
        MBBidNativeHandler mBBidNativeHandler;
        MBBidNativeHandler mBBidNativeHandler2;
        MBBidRewardVideoHandler mBBidRewardVideoHandler;
        MBRewardVideoHandler mBRewardVideoHandler;
        MBInterstitialVideoHandler mBInterstitialVideoHandler = this.mbInterstitialVideoHandler;
        if (mBInterstitialVideoHandler != null) {
            mBInterstitialVideoHandler.setInterstitialVideoListener(null);
            this.mbInterstitialVideoHandler = null;
        }
        if ((mBBidInterstitialVideoHandler = this.mbBidInterstitialVideoHandler) != null) {
            mBBidInterstitialVideoHandler.setInterstitialVideoListener(null);
            this.mbBidInterstitialVideoHandler = null;
        }
        if ((mBRewardVideoHandler = this.mbRewardVideoHandler) != null) {
            mBRewardVideoHandler.setRewardVideoListener(null);
            this.mbRewardVideoHandler = null;
        }
        if ((mBBidRewardVideoHandler = this.mbBidRewardVideoHandler) != null) {
            mBBidRewardVideoHandler.setRewardVideoListener(null);
            this.mbBidRewardVideoHandler = null;
        }
        if ((mBBannerView = this.mbBannerView) != null) {
            mBBannerView.release();
            this.mbBannerView = null;
        }
        if ((mBBidNativeHandler = this.mbBidNativeHandler) != null) {
            mBBidNativeHandler.unregisterView((View)this.nativeAdContainer, this.clickableViews, this.nativeAdCampaign);
            this.mbBidNativeHandler.bidRelease();
            this.mbBidNativeHandler.setAdListener(null);
            this.mbBidNativeHandler = null;
        }
        if ((mBBidNativeHandler2 = this.mbBidNativeAdViewHandler) != null) {
            mBBidNativeHandler2.unregisterView((View)this.nativeAdContainer, this.clickableViews, this.nativeAdCampaign);
            this.mbBidNativeAdViewHandler.bidRelease();
            this.mbBidNativeAdViewHandler.setAdListener(null);
            this.mbBidNativeAdViewHandler = null;
        }
        if ((maxNativeAd = this.nativeAd) != null) {
            if (maxNativeAd.getMediaView() instanceof MBMediaView) {
                ((MBMediaView)this.nativeAd.getMediaView()).destory();
            }
            this.nativeAd = null;
        }
        this.nativeAdCampaign = null;
        router.removeAdapter(this, this.mbUnitId);
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    @Override
    public void showInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        MintegralMediationAdapterRouter mintegralMediationAdapterRouter = router;
        mintegralMediationAdapterRouter.addShowingAdapter(this);
        MBBidInterstitialVideoHandler mBBidInterstitialVideoHandler = this.mbBidInterstitialVideoHandler;
        if (mBBidInterstitialVideoHandler != null && mBBidInterstitialVideoHandler.isBidReady()) {
            this.log("Showing bidding interstitial...");
            this.mbBidInterstitialVideoHandler.showFromBid();
            return;
        }
        MBInterstitialVideoHandler mBInterstitialVideoHandler = this.mbInterstitialVideoHandler;
        if (mBInterstitialVideoHandler != null && mBInterstitialVideoHandler.isReady()) {
            this.log("Showing mediated interstitial...");
            this.mbInterstitialVideoHandler.show();
            return;
        }
        this.log("Unable to show interstitial - no ad loaded...");
        mintegralMediationAdapterRouter.onAdDisplayFailed(this.mbUnitId, new MaxAdapterError(-4205, "Ad Display Failed", 0, "Interstitial ad not ready"));
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    @Override
    public void showRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        MintegralMediationAdapterRouter mintegralMediationAdapterRouter = router;
        mintegralMediationAdapterRouter.addShowingAdapter(this);
        this.configureReward(maxAdapterResponseParameters);
        Bundle bundle = maxAdapterResponseParameters.getServerParameters();
        String string2 = bundle.getString("reward_id", "");
        String string3 = bundle.getString("user_id", "");
        MBBidRewardVideoHandler mBBidRewardVideoHandler = this.mbBidRewardVideoHandler;
        if (mBBidRewardVideoHandler != null && mBBidRewardVideoHandler.isBidReady()) {
            this.log("Showing bidding rewarded ad...");
            this.mbBidRewardVideoHandler.showFromBid(string2, string3);
            return;
        }
        MBRewardVideoHandler mBRewardVideoHandler = this.mbRewardVideoHandler;
        if (mBRewardVideoHandler != null && mBRewardVideoHandler.isReady()) {
            this.log("Showing mediated rewarded ad...");
            this.mbRewardVideoHandler.show(string2, string3);
            return;
        }
        this.log("Unable to show rewarded ad - no ad loaded...");
        mintegralMediationAdapterRouter.onAdDisplayFailed(this.mbUnitId, new MaxAdapterError(-4205, "Ad Display Failed", 0, "Rewarded ad not ready"));
    }

    private class MaxMintegralNativeAd
    extends MaxNativeAd {
        @MethodParameters(accessFlags={4112, 16}, names={"this$0", "builder"})
        public MaxMintegralNativeAd(MaxNativeAd.Builder builder) {
            super(builder);
        }

        @MethodParameters(accessFlags={16, 16}, names={"clickableViews", "container"})
        @Override
        public boolean prepareForInteraction(List<View> list, ViewGroup viewGroup) {
            Campaign campaign = MintegralMediationAdapter.this.nativeAdCampaign;
            if (campaign == null) {
                MintegralMediationAdapter.this.e("Failed to register native ad views: native ad is null.");
                return false;
            }
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Preparing views for interaction: ");
            stringBuilder.append(list);
            stringBuilder.append(" with container: ");
            stringBuilder.append((Object)viewGroup);
            mintegralMediationAdapter.d(stringBuilder.toString());
            if (this.getFormat() == MaxAdFormat.NATIVE) {
                if (MintegralMediationAdapter.this.mbBidNativeHandler != null) {
                    MintegralMediationAdapter.this.mbBidNativeHandler.registerView((View)viewGroup, list, campaign);
                } else {
                    MintegralMediationAdapter.this.e("Failed to register native ad views: mbBidNativeHandler is null.");
                }
            } else if (MintegralMediationAdapter.this.mbBidNativeAdViewHandler != null) {
                MintegralMediationAdapter.this.mbBidNativeAdViewHandler.registerView((View)viewGroup, list, campaign);
            } else {
                MintegralMediationAdapter.this.e("Failed to register native ad views: mbBidNativeAdViewHandler is null.");
            }
            MintegralMediationAdapter.this.nativeAdContainer = viewGroup;
            MintegralMediationAdapter.this.clickableViews = list;
            return true;
        }

        @MethodParameters(accessFlags={16}, names={"maxNativeAdView"})
        @Override
        public void prepareViewForInteraction(MaxNativeAdView maxNativeAdView) {
            this.prepareForInteraction((List<View>)MintegralMediationAdapter.this.getClickableViews(maxNativeAdView), (ViewGroup)maxNativeAdView);
        }
    }

    private static class MintegralMediationAdapterRouter
    extends MediationAdapterRouter {
        private final InterstitialVideoListener interstitialVideoListener = new InterstitialVideoListener(){

            @MethodParameters(accessFlags={16, 0}, names={"mBridgeIds", "rewardInfo"})
            public void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
                MintegralMediationAdapterRouter.this.log("Interstitial hidden");
                MintegralMediationAdapterRouter.this.onAdHidden(mBridgeIds.getUnitId());
            }

            @MethodParameters(accessFlags={16, 0}, names={"mBridgeIds", "rewardInfo"})
            public void onAdCloseWithIVReward(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
                MintegralMediationAdapterRouter.this.log("Interstitial with reward hidden");
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            public void onAdShow(MBridgeIds mBridgeIds) {
                MintegralMediationAdapterRouter.this.log("Interstitial displayed");
                MintegralMediationAdapterRouter.this.onAdDisplayed(mBridgeIds.getUnitId());
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            public void onEndcardShow(MBridgeIds mBridgeIds) {
                MintegralMediationAdapterRouter.this.log("Interstitial endcard shown");
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            public void onLoadSuccess(MBridgeIds mBridgeIds) {
                MintegralMediationAdapterRouter mintegralMediationAdapterRouter = MintegralMediationAdapterRouter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Interstitial successfully loaded but video still needs to be downloaded for: ");
                stringBuilder.append((Object)mBridgeIds);
                mintegralMediationAdapterRouter.log(stringBuilder.toString());
            }

            @MethodParameters(accessFlags={16, 0}, names={"mBridgeIds", "errorMsg"})
            public void onShowFail(MBridgeIds mBridgeIds, String string2) {
                MaxAdapterError maxAdapterError = new MaxAdapterError(-4205, "Ad Display Failed", 0, string2);
                MintegralMediationAdapterRouter mintegralMediationAdapterRouter = MintegralMediationAdapterRouter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Interstitial failed to show: ");
                stringBuilder.append((Object)maxAdapterError);
                mintegralMediationAdapterRouter.log(stringBuilder.toString());
                MintegralMediationAdapterRouter.this.onAdDisplayFailed(mBridgeIds.getUnitId(), maxAdapterError);
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            public void onVideoAdClicked(MBridgeIds mBridgeIds) {
                MintegralMediationAdapterRouter.this.log("Interstitial clicked");
                MintegralMediationAdapterRouter.this.onAdClicked(mBridgeIds.getUnitId());
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            public void onVideoComplete(MBridgeIds mBridgeIds) {
                MintegralMediationAdapterRouter.this.log("Interstitial video completed");
            }

            @MethodParameters(accessFlags={16, 0}, names={"mBridgeIds", "errorMsg"})
            public void onVideoLoadFail(MBridgeIds mBridgeIds, String string2) {
                MintegralMediationAdapterRouter mintegralMediationAdapterRouter = MintegralMediationAdapterRouter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Interstitial failed to load: ");
                stringBuilder.append(string2);
                stringBuilder.append(" for: ");
                stringBuilder.append((Object)mBridgeIds);
                mintegralMediationAdapterRouter.log(stringBuilder.toString());
                MintegralMediationAdapterRouter.this.onAdLoadFailed(mBridgeIds.getUnitId(), MintegralMediationAdapter.toMaxError(string2));
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            public void onVideoLoadSuccess(MBridgeIds mBridgeIds) {
                MintegralMediationAdapterRouter mintegralMediationAdapterRouter = MintegralMediationAdapterRouter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Interstitial successfully loaded and video has been downloaded for: ");
                stringBuilder.append((Object)mBridgeIds);
                mintegralMediationAdapterRouter.log(stringBuilder.toString());
                String string2 = mBridgeIds.getUnitId();
                MBInterstitialVideoHandler mBInterstitialVideoHandler = (MBInterstitialVideoHandler)mbInterstitialVideoHandlers.get((Object)string2);
                MBBidInterstitialVideoHandler mBBidInterstitialVideoHandler = (MBBidInterstitialVideoHandler)mbBidInterstitialVideoHandlers.get((Object)string2);
                String string3 = mBBidInterstitialVideoHandler != null ? mBBidInterstitialVideoHandler.getRequestId() : mBInterstitialVideoHandler.getRequestId();
                if (AppLovinSdk.VERSION_CODE >= 9150000 && !TextUtils.isEmpty((CharSequence)string3)) {
                    Bundle bundle = new Bundle(1);
                    bundle.putString("creative_id", string3);
                    MintegralMediationAdapterRouter.this.onAdLoaded(string2, bundle);
                    return;
                }
                MintegralMediationAdapterRouter.this.onAdLoaded(string2);
            }
        };
        private final RewardVideoListener rewardVideoListener = new RewardVideoListener(){

            @MethodParameters(accessFlags={16, 0}, names={"mBridgeIds", "rewardInfo"})
            @Override
            public void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
                MintegralMediationAdapterRouter.this.log("Rewarded ad hidden");
                String string2 = mBridgeIds.getUnitId();
                if (rewardInfo.isCompleteView()) {
                    MintegralMediationAdapterRouter.this.onRewardedAdVideoCompleted(string2);
                    MintegralMediationAdapterRouter mintegralMediationAdapterRouter = MintegralMediationAdapterRouter.this;
                    mintegralMediationAdapterRouter.onUserRewarded(string2, mintegralMediationAdapterRouter.getReward(string2));
                } else if (MintegralMediationAdapterRouter.this.shouldAlwaysRewardUser(string2)) {
                    MintegralMediationAdapterRouter mintegralMediationAdapterRouter = MintegralMediationAdapterRouter.this;
                    mintegralMediationAdapterRouter.onUserRewarded(string2, mintegralMediationAdapterRouter.getReward(string2));
                }
                MintegralMediationAdapterRouter.this.onAdHidden(string2);
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            @Override
            public void onAdShow(MBridgeIds mBridgeIds) {
                MintegralMediationAdapterRouter.this.log("Rewarded ad displayed");
                String string2 = mBridgeIds.getUnitId();
                MintegralMediationAdapterRouter.this.onAdDisplayed(string2);
                MintegralMediationAdapterRouter.this.onRewardedAdVideoStarted(string2);
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            @Override
            public void onEndcardShow(MBridgeIds mBridgeIds) {
                MintegralMediationAdapterRouter.this.log("Rewarded ad endcard shown");
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            @Override
            public void onLoadSuccess(MBridgeIds mBridgeIds) {
                MintegralMediationAdapterRouter mintegralMediationAdapterRouter = MintegralMediationAdapterRouter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded ad successfully loaded but video still needs to be downloaded for: ");
                stringBuilder.append((Object)mBridgeIds);
                mintegralMediationAdapterRouter.log(stringBuilder.toString());
            }

            @MethodParameters(accessFlags={16, 0}, names={"mBridgeIds", "errorMsg"})
            @Override
            public void onShowFail(MBridgeIds mBridgeIds, String string2) {
                MaxAdapterError maxAdapterError = new MaxAdapterError(-4205, "Ad Display Failed", 0, string2);
                MintegralMediationAdapterRouter mintegralMediationAdapterRouter = MintegralMediationAdapterRouter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded ad failed to show: ");
                stringBuilder.append((Object)maxAdapterError);
                mintegralMediationAdapterRouter.log(stringBuilder.toString());
                MintegralMediationAdapterRouter.this.onAdDisplayFailed(mBridgeIds.getUnitId(), maxAdapterError);
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            @Override
            public void onVideoAdClicked(MBridgeIds mBridgeIds) {
                MintegralMediationAdapterRouter.this.log("Rewarded ad clicked");
                MintegralMediationAdapterRouter.this.onAdClicked(mBridgeIds.getUnitId());
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            @Override
            public void onVideoComplete(MBridgeIds mBridgeIds) {
                MintegralMediationAdapterRouter.this.log("Rewarded ad video completed");
            }

            @MethodParameters(accessFlags={16, 0}, names={"mBridgeIds", "errorMsg"})
            @Override
            public void onVideoLoadFail(MBridgeIds mBridgeIds, String string2) {
                MintegralMediationAdapterRouter mintegralMediationAdapterRouter = MintegralMediationAdapterRouter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded ad failed to load: ");
                stringBuilder.append(string2);
                stringBuilder.append(" for: ");
                stringBuilder.append((Object)mBridgeIds);
                mintegralMediationAdapterRouter.log(stringBuilder.toString());
                MintegralMediationAdapterRouter.this.onAdLoadFailed(mBridgeIds.getUnitId(), MintegralMediationAdapter.toMaxError(string2));
            }

            @MethodParameters(accessFlags={16}, names={"mBridgeIds"})
            @Override
            public void onVideoLoadSuccess(MBridgeIds mBridgeIds) {
                MintegralMediationAdapterRouter mintegralMediationAdapterRouter = MintegralMediationAdapterRouter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded ad successfully loaded and video has been downloaded for: ");
                stringBuilder.append((Object)mBridgeIds);
                mintegralMediationAdapterRouter.log(stringBuilder.toString());
                String string2 = mBridgeIds.getUnitId();
                MBRewardVideoHandler mBRewardVideoHandler = (MBRewardVideoHandler)mbRewardVideoHandlers.get((Object)string2);
                MBBidRewardVideoHandler mBBidRewardVideoHandler = (MBBidRewardVideoHandler)mbBidRewardVideoHandlers.get((Object)string2);
                String string3 = mBBidRewardVideoHandler != null ? mBBidRewardVideoHandler.getRequestId() : mBRewardVideoHandler.getRequestId();
                if (AppLovinSdk.VERSION_CODE >= 9150000 && !TextUtils.isEmpty((CharSequence)string3)) {
                    Bundle bundle = new Bundle(1);
                    bundle.putString("creative_id", string3);
                    MintegralMediationAdapterRouter.this.onAdLoaded(string2, bundle);
                    return;
                }
                MintegralMediationAdapterRouter.this.onAdLoaded(string2);
            }
        };

        private MintegralMediationAdapterRouter() {
        }

        InterstitialVideoListener getInterstitialListener() {
            return this.interstitialVideoListener;
        }

        RewardVideoListener getRewardedListener() {
            return this.rewardVideoListener;
        }

        @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "onCompletionListener"})
        @Override
        void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, MaxAdapter.OnCompletionListener onCompletionListener) {
        }

    }

    private class NativeAdListener
    implements NativeListener.NativeAdListener,
    OnMBMediaViewListener {
        private final Context context;
        private final MaxNativeAdAdapterListener listener;
        private final MaxAdapterResponseParameters parameters;
        private final String placementId;
        private final String unitId;

        @MethodParameters(accessFlags={4112, 16, 16, 16}, names={"this$0", "parameters", "context", "listener"})
        NativeAdListener(MaxAdapterResponseParameters maxAdapterResponseParameters, Context context, MaxNativeAdAdapterListener maxNativeAdAdapterListener) {
            this.parameters = maxAdapterResponseParameters;
            this.context = context;
            this.listener = maxNativeAdAdapterListener;
            this.unitId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
            this.placementId = BundleUtils.getString("placement_id", maxAdapterResponseParameters.getServerParameters());
        }

        @MethodParameters(accessFlags={16}, names={"campaign"})
        private void processNativeAd(final Campaign campaign) {
            MintegralMediationAdapter.this.getExecutorServiceToUse().submit(new Runnable(){

                /*
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public void run() {
                    String string2 = campaign.getIconUrl();
                    String string3 = campaign.getImageUrl();
                    Future<Drawable> future = MintegralMediationAdapter.this.createDrawableFuture(string2, NativeAdListener.this.context.getResources());
                    final MaxNativeAd.MaxNativeAdImage maxNativeAdImage = new MaxNativeAd.MaxNativeAdImage(Uri.parse((String)string3));
                    final MaxNativeAd.MaxNativeAdImage maxNativeAdImage2 = null;
                    try {
                        Drawable drawable2 = (Drawable)future.get((long)BundleUtils.getInt("image_task_timeout_seconds", 5, NativeAdListener.this.parameters.getServerParameters()), TimeUnit.SECONDS);
                        maxNativeAdImage2 = null;
                        if (drawable2 != null) {
                            MaxNativeAd.MaxNativeAdImage maxNativeAdImage3;
                            maxNativeAdImage2 = maxNativeAdImage3 = new MaxNativeAd.MaxNativeAdImage(drawable2);
                        }
                    }
                    catch (Throwable throwable) {
                        MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Failed to fetch icon image from URL: ");
                        stringBuilder.append(string2);
                        mintegralMediationAdapter.log(stringBuilder.toString(), throwable);
                    }
                    AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                        public void run() {
                            MBMediaView mBMediaView = new MBMediaView(NativeAdListener.this.context);
                            mBMediaView.setNativeAd(campaign);
                            mBMediaView.setOnMediaViewListener((OnMBMediaViewListener)NativeAdListener.this);
                            MBAdChoice mBAdChoice = new MBAdChoice(NativeAdListener.this.context);
                            mBAdChoice.setCampaign(campaign);
                            MaxNativeAd.Builder builder = new MaxNativeAd.Builder().setAdFormat(MaxAdFormat.NATIVE).setTitle(campaign.getAppName()).setBody(campaign.getAppDesc()).setCallToAction(campaign.getAdCall()).setIcon(maxNativeAdImage2).setOptionsView((View)mBAdChoice).setMediaView((View)mBMediaView);
                            if (AppLovinSdk.VERSION_CODE >= 11040399) {
                                builder.setMainImage(maxNativeAdImage);
                            }
                            if (AppLovinSdk.VERSION_CODE >= 11070000) {
                                builder.setStarRating(campaign.getRating());
                            }
                            MintegralMediationAdapter.this.nativeAd = new MaxMintegralNativeAd(builder);
                            NativeAdListener.this.listener.onNativeAdLoaded(MintegralMediationAdapter.this.nativeAd, null);
                        }
                    });
                }

            });
        }

        @MethodParameters(accessFlags={16}, names={"campaign"})
        @Override
        public void onAdClick(Campaign campaign) {
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad clicked for unit id: ");
            stringBuilder.append(this.unitId);
            stringBuilder.append(" placement id: ");
            stringBuilder.append(this.placementId);
            mintegralMediationAdapter.log(stringBuilder.toString());
            this.listener.onNativeAdClicked();
        }

        @MethodParameters(accessFlags={16}, names={"list"})
        @Override
        public void onAdFramesLoaded(List<Frame> list) {
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad frames loaded for unit id: ");
            stringBuilder.append(this.unitId);
            stringBuilder.append(" placement id: ");
            stringBuilder.append(this.placementId);
            mintegralMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16}, names={"message"})
        @Override
        public void onAdLoadError(String string2) {
            MaxAdapterError maxAdapterError = MintegralMediationAdapter.toMaxError(string2);
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad failed to load for unit id: ");
            stringBuilder.append(this.unitId);
            stringBuilder.append(" placement id: ");
            stringBuilder.append(this.placementId);
            stringBuilder.append(" with error: ");
            stringBuilder.append((Object)maxAdapterError);
            mintegralMediationAdapter.log(stringBuilder.toString());
            this.listener.onNativeAdLoadFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16, 16}, names={"campaigns", "templates"})
        @Override
        public void onAdLoaded(List<Campaign> list, int n2) {
            if (list != null && !list.isEmpty()) {
                Campaign campaign = (Campaign)list.get(0);
                if (AppLovinSdkUtils.isValidString((String)BundleUtils.getString("template", "", this.parameters.getServerParameters())) && TextUtils.isEmpty((CharSequence)campaign.getAppName())) {
                    MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Native ad failed to load for unit id: ");
                    stringBuilder.append(this.unitId);
                    stringBuilder.append(" placement id: ");
                    stringBuilder.append(this.placementId);
                    stringBuilder.append(" with error: missing required assets");
                    mintegralMediationAdapter.log(stringBuilder.toString());
                    this.listener.onNativeAdLoadFailed(new MaxAdapterError(-5400, "Missing Native Ad Assets"));
                    return;
                }
                MintegralMediationAdapter.this.nativeAdCampaign = campaign;
                MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Native ad loaded for unit id: ");
                stringBuilder.append(this.unitId);
                stringBuilder.append(" placement id: ");
                stringBuilder.append(this.placementId);
                mintegralMediationAdapter.log(stringBuilder.toString());
                this.processNativeAd(campaign);
                return;
            }
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad failed to load for unit id: ");
            stringBuilder.append(this.unitId);
            stringBuilder.append(" placement id: ");
            stringBuilder.append(this.placementId);
            stringBuilder.append(" with error: no fill");
            mintegralMediationAdapter.log(stringBuilder.toString());
            this.listener.onNativeAdLoadFailed(MaxAdapterError.NO_FILL);
        }

        @Override
        public void onEnterFullscreen() {
            MintegralMediationAdapter.this.log("Media view entered fullscreen");
        }

        @Override
        public void onExitFullscreen() {
            MintegralMediationAdapter.this.log("Media view exited fullscreen");
        }

        @MethodParameters(accessFlags={16, 16}, names={"campaign", "url"})
        @Override
        public void onFinishRedirection(Campaign campaign, String string2) {
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Media view finished redirection with url: ");
            stringBuilder.append(string2);
            mintegralMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16}, names={"adSourceType"})
        @Override
        public void onLoggingImpression(int n2) {
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ad shown for unit id: ");
            stringBuilder.append(this.unitId);
            stringBuilder.append(" placement id: ");
            stringBuilder.append(this.placementId);
            mintegralMediationAdapter.log(stringBuilder.toString());
            this.listener.onNativeAdDisplayed(null);
        }

        @MethodParameters(accessFlags={16, 16}, names={"campaign", "url"})
        @Override
        public void onRedirectionFailed(Campaign campaign, String string2) {
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Media view redirection failed with url: ");
            stringBuilder.append(string2);
            mintegralMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16, 16}, names={"campaign", "url"})
        @Override
        public void onStartRedirection(Campaign campaign, String string2) {
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Media view started redirection with url: ");
            stringBuilder.append(string2);
            mintegralMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16}, names={"campaign"})
        @Override
        public void onVideoAdClicked(Campaign campaign) {
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Media view clicked for unit id: ");
            stringBuilder.append(this.unitId);
            stringBuilder.append(" placement id: ");
            stringBuilder.append(this.placementId);
            mintegralMediationAdapter.log(stringBuilder.toString());
            this.listener.onNativeAdClicked();
        }

        @Override
        public void onVideoStart() {
            MintegralMediationAdapter.this.log("Media view video started");
        }

    }

    private class NativeAdViewListener
    implements NativeListener.NativeAdListener,
    OnMBMediaViewListener {
        private final MaxAdFormat adFormat;
        private final Context context;
        private final MaxAdViewAdapterListener listener;
        private final String placementId;
        private final Bundle serverParameters;
        private final String unitId;

        @MethodParameters(accessFlags={4112, 16, 16, 16, 16}, names={"this$0", "parameters", "adFormat", "context", "listener"})
        NativeAdViewListener(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Context context, MaxAdViewAdapterListener maxAdViewAdapterListener) {
            this.serverParameters = maxAdapterResponseParameters.getServerParameters();
            this.adFormat = maxAdFormat;
            this.context = context;
            this.listener = maxAdViewAdapterListener;
            this.unitId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
            this.placementId = BundleUtils.getString("placement_id", maxAdapterResponseParameters.getServerParameters());
        }

        @MethodParameters(accessFlags={16}, names={"campaign"})
        @Override
        public void onAdClick(Campaign campaign) {
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad clicked for unit id: ");
            stringBuilder.append(this.unitId);
            stringBuilder.append(" placement id: ");
            stringBuilder.append(this.placementId);
            mintegralMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdClicked();
        }

        @MethodParameters(accessFlags={16}, names={"list"})
        @Override
        public void onAdFramesLoaded(List<Frame> list) {
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad frames loaded for unit id: ");
            stringBuilder.append(this.unitId);
            stringBuilder.append(" placement id: ");
            stringBuilder.append(this.placementId);
            mintegralMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16}, names={"message"})
        @Override
        public void onAdLoadError(String string2) {
            MaxAdapterError maxAdapterError = MintegralMediationAdapter.toMaxError(string2);
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad failed to load for unit id: ");
            stringBuilder.append(this.unitId);
            stringBuilder.append(" placement id: ");
            stringBuilder.append(this.placementId);
            stringBuilder.append(" with error: ");
            stringBuilder.append((Object)maxAdapterError);
            mintegralMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdLoadFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16, 16}, names={"campaigns", "templates"})
        @Override
        public void onAdLoaded(List<Campaign> list, int n2) {
            if (list != null && !list.isEmpty()) {
                final Campaign campaign = (Campaign)list.get(0);
                if (TextUtils.isEmpty((CharSequence)campaign.getAppName())) {
                    MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Native ");
                    stringBuilder.append(this.adFormat.getLabel());
                    stringBuilder.append(" ad failed to load for unit id: ");
                    stringBuilder.append(this.unitId);
                    stringBuilder.append(" placement id: ");
                    stringBuilder.append(this.placementId);
                    stringBuilder.append(" with error: missing required assets");
                    mintegralMediationAdapter.log(stringBuilder.toString());
                    this.listener.onAdViewAdLoadFailed(new MaxAdapterError(-5400, "Missing Native Ad Assets"));
                    return;
                }
                MintegralMediationAdapter.this.nativeAdCampaign = campaign;
                MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Native ");
                stringBuilder.append(this.adFormat.getLabel());
                stringBuilder.append(" ad loaded for unit id: ");
                stringBuilder.append(this.unitId);
                stringBuilder.append(" placement id: ");
                stringBuilder.append(this.placementId);
                mintegralMediationAdapter.log(stringBuilder.toString());
                MintegralMediationAdapter.this.getExecutorServiceToUse().submit(new Runnable(){

                    /*
                     * Enabled aggressive block sorting
                     * Enabled unnecessary exception pruning
                     * Enabled aggressive exception aggregation
                     */
                    public void run() {
                        String string2 = campaign.getIconUrl();
                        String string3 = campaign.getImageUrl();
                        Future<Drawable> future = MintegralMediationAdapter.this.createDrawableFuture(string2, NativeAdViewListener.this.context.getResources());
                        new MaxNativeAd.MaxNativeAdImage(Uri.parse((String)string3));
                        final MaxNativeAd.MaxNativeAdImage maxNativeAdImage = null;
                        try {
                            Drawable drawable2 = (Drawable)future.get((long)BundleUtils.getInt("image_task_timeout_seconds", 5, NativeAdViewListener.this.serverParameters), TimeUnit.SECONDS);
                            maxNativeAdImage = null;
                            if (drawable2 != null) {
                                MaxNativeAd.MaxNativeAdImage maxNativeAdImage2;
                                maxNativeAdImage = maxNativeAdImage2 = new MaxNativeAd.MaxNativeAdImage(drawable2);
                            }
                        }
                        catch (Throwable throwable) {
                            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Failed to fetch icon image from URL: ");
                            stringBuilder.append(string2);
                            mintegralMediationAdapter.log(stringBuilder.toString(), throwable);
                        }
                        AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                            public void run() {
                                MBMediaView mBMediaView = new MBMediaView(NativeAdViewListener.this.context);
                                mBMediaView.setNativeAd(campaign);
                                mBMediaView.setOnMediaViewListener((OnMBMediaViewListener)NativeAdViewListener.this);
                                MBAdChoice mBAdChoice = new MBAdChoice(NativeAdViewListener.this.context);
                                mBAdChoice.setCampaign(campaign);
                                MaxNativeAd.Builder builder = new MaxNativeAd.Builder().setAdFormat(NativeAdViewListener.this.adFormat).setTitle(campaign.getAppName()).setBody(campaign.getAppDesc()).setCallToAction(campaign.getAdCall()).setIcon(maxNativeAdImage).setOptionsView((View)mBAdChoice).setMediaView((View)mBMediaView);
                                MintegralMediationAdapter.this.nativeAd = new MaxMintegralNativeAd(builder);
                                String string2 = BundleUtils.getString("template", "", NativeAdViewListener.this.serverParameters);
                                MaxNativeAdView maxNativeAdView = MintegralMediationAdapter.this.createMaxNativeAdViewWithNativeAd(MintegralMediationAdapter.this.nativeAd, string2, NativeAdViewListener.this.context);
                                MintegralMediationAdapter.this.nativeAd.prepareForInteraction((List<View>)MintegralMediationAdapter.this.getClickableViews(maxNativeAdView), (ViewGroup)maxNativeAdView);
                                NativeAdViewListener.this.listener.onAdViewAdLoaded((View)maxNativeAdView);
                            }
                        });
                    }

                });
                return;
            }
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad failed to load for unit id: ");
            stringBuilder.append(this.unitId);
            stringBuilder.append(" placement id: ");
            stringBuilder.append(this.placementId);
            stringBuilder.append(" with error: no fill");
            mintegralMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdLoadFailed(MaxAdapterError.NO_FILL);
        }

        @Override
        public void onEnterFullscreen() {
            MintegralMediationAdapter.this.log("Media view entered fullscreen");
        }

        @Override
        public void onExitFullscreen() {
            MintegralMediationAdapter.this.log("Media view exited fullscreen");
        }

        @MethodParameters(accessFlags={16, 16}, names={"campaign", "url"})
        @Override
        public void onFinishRedirection(Campaign campaign, String string2) {
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Media view finished redirection with url: ");
            stringBuilder.append(string2);
            mintegralMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16}, names={"adSourceType"})
        @Override
        public void onLoggingImpression(int n2) {
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Native ");
            stringBuilder.append(this.adFormat.getLabel());
            stringBuilder.append(" ad shown for unit id: ");
            stringBuilder.append(this.unitId);
            stringBuilder.append(" placement id: ");
            stringBuilder.append(this.placementId);
            mintegralMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdDisplayed(null);
        }

        @MethodParameters(accessFlags={16, 16}, names={"campaign", "url"})
        @Override
        public void onRedirectionFailed(Campaign campaign, String string2) {
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Media view redirection failed with url: ");
            stringBuilder.append(string2);
            mintegralMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16, 16}, names={"campaign", "url"})
        @Override
        public void onStartRedirection(Campaign campaign, String string2) {
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Media view started redirection with url: ");
            stringBuilder.append(string2);
            mintegralMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={16}, names={"campaign"})
        @Override
        public void onVideoAdClicked(Campaign campaign) {
            MintegralMediationAdapter mintegralMediationAdapter = MintegralMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Media view clicked for unit id: ");
            stringBuilder.append(this.unitId);
            stringBuilder.append(" placement id: ");
            stringBuilder.append(this.placementId);
            mintegralMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdClicked();
        }

        @Override
        public void onVideoStart() {
            MintegralMediationAdapter.this.log("Media view video started");
        }

    }

}

