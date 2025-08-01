/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.bidding.BiddingDataCallback
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.sdk.BannerAdapterInterface
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.INetworkInitCallbackListener;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdAdapterInterface;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.AdUnitAdapterInterface;
import com.ironsource.mediationsdk.sdk.BannerAdapterInterface;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.sdk.InterstitialAdapterInterface;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.sdk.ReleaseMemoryAdapterInterface;
import com.ironsource.mediationsdk.sdk.RewardedVideoAdapterInterface;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.z;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public abstract class AbstractAdapter
implements NativeAdAdapterInterface,
BannerAdapterInterface,
InterstitialAdapterInterface,
RewardedVideoAdapterInterface {
    private static Boolean mAdapterDebug;
    private final Map<IronSource.AD_UNIT, AdUnitAdapterInterface> mAdUnitAdapters = new HashMap();
    protected LoadWhileShowSupportState mLWSSupportState = LoadWhileShowSupportState.NONE;
    private String mPluginType;
    private final String mProviderName;

    public AbstractAdapter(String string) {
        this.mProviderName = string;
    }

    private BannerAdapterInterface getBannerAdapter() {
        return (BannerAdapterInterface)this.mAdUnitAdapters.get((Object)IronSource.AD_UNIT.BANNER);
    }

    private InterstitialAdapterInterface getInterstitialAdapter() {
        return (InterstitialAdapterInterface)this.mAdUnitAdapters.get((Object)IronSource.AD_UNIT.INTERSTITIAL);
    }

    private NativeAdAdapterInterface getNativeAdAdapter() {
        return (NativeAdAdapterInterface)this.mAdUnitAdapters.get((Object)IronSource.AD_UNIT.NATIVE_AD);
    }

    private RewardedVideoAdapterInterface getRewardedVideoAdapter() {
        return (RewardedVideoAdapterInterface)this.mAdUnitAdapters.get((Object)IronSource.AD_UNIT.REWARDED_VIDEO);
    }

    public static void postBackgroundThread(Runnable runnable) {
        IronSourceThreadManager.INSTANCE.postAdapterBackgroundTask(runnable);
    }

    public static void postOnUIThread(Runnable runnable) {
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(runnable);
    }

    public void collectBannerBiddingData(JSONObject jSONObject, JSONObject jSONObject2, BiddingDataCallback biddingDataCallback) {
        BannerAdapterInterface bannerAdapterInterface = this.getBannerAdapter();
        if (bannerAdapterInterface != null) {
            bannerAdapterInterface.collectBannerBiddingData(jSONObject, jSONObject2, biddingDataCallback);
            return;
        }
        Map<String, Object> map = this.getBannerBiddingData(jSONObject, jSONObject2);
        if (map != null) {
            biddingDataCallback.onSuccess(map);
            return;
        }
        biddingDataCallback.onFailure("bidding data map is null");
    }

    @Override
    public void collectInterstitialBiddingData(JSONObject jSONObject, JSONObject jSONObject2, BiddingDataCallback biddingDataCallback) {
        InterstitialAdapterInterface interstitialAdapterInterface = this.getInterstitialAdapter();
        if (interstitialAdapterInterface != null) {
            interstitialAdapterInterface.collectInterstitialBiddingData(jSONObject, jSONObject2, biddingDataCallback);
            return;
        }
        Map<String, Object> map = this.getInterstitialBiddingData(jSONObject, jSONObject2);
        if (map != null) {
            biddingDataCallback.onSuccess(map);
            return;
        }
        biddingDataCallback.onFailure("bidding data map is null");
    }

    @Override
    public void collectNativeAdBiddingData(JSONObject jSONObject, JSONObject jSONObject2, BiddingDataCallback biddingDataCallback) {
        NativeAdAdapterInterface nativeAdAdapterInterface = this.getNativeAdAdapter();
        if (nativeAdAdapterInterface != null) {
            nativeAdAdapterInterface.collectNativeAdBiddingData(jSONObject, jSONObject2, biddingDataCallback);
            return;
        }
        Map<String, Object> map = this.getNativeAdBiddingData(jSONObject, jSONObject2);
        if (map != null) {
            biddingDataCallback.onSuccess(map);
            return;
        }
        biddingDataCallback.onFailure("bidding data map is null");
    }

    @Override
    public void collectRewardedVideoBiddingData(JSONObject jSONObject, JSONObject jSONObject2, BiddingDataCallback biddingDataCallback) {
        RewardedVideoAdapterInterface rewardedVideoAdapterInterface = this.getRewardedVideoAdapter();
        if (rewardedVideoAdapterInterface != null) {
            rewardedVideoAdapterInterface.collectRewardedVideoBiddingData(jSONObject, jSONObject2, biddingDataCallback);
            return;
        }
        Map<String, Object> map = this.getRewardedVideoBiddingData(jSONObject, jSONObject2);
        if (map != null) {
            biddingDataCallback.onSuccess(map);
            return;
        }
        biddingDataCallback.onFailure("bidding data map is null");
    }

    public void destroyBanner(JSONObject jSONObject) {
        BannerAdapterInterface bannerAdapterInterface = this.getBannerAdapter();
        if (bannerAdapterInterface != null) {
            bannerAdapterInterface.destroyBanner(jSONObject);
        }
    }

    @Override
    public void destroyNativeAd(JSONObject jSONObject) {
        NativeAdAdapterInterface nativeAdAdapterInterface = this.getNativeAdAdapter();
        if (nativeAdAdapterInterface != null) {
            nativeAdAdapterInterface.destroyNativeAd(jSONObject);
        }
    }

    public void earlyInit(String string, String string2, JSONObject jSONObject) {
    }

    public Map<String, Object> getBannerBiddingData(JSONObject jSONObject, JSONObject jSONObject2) {
        BannerAdapterInterface bannerAdapterInterface = this.getBannerAdapter();
        if (bannerAdapterInterface != null) {
            return bannerAdapterInterface.getBannerBiddingData(jSONObject, jSONObject2);
        }
        return null;
    }

    public abstract String getCoreSDKVersion();

    public String getDynamicUserId() {
        return z.a().i;
    }

    @Override
    public Map<String, Object> getInterstitialBiddingData(JSONObject jSONObject, JSONObject jSONObject2) {
        InterstitialAdapterInterface interstitialAdapterInterface = this.getInterstitialAdapter();
        if (interstitialAdapterInterface != null) {
            return interstitialAdapterInterface.getInterstitialBiddingData(jSONObject, jSONObject2);
        }
        return null;
    }

    public LoadWhileShowSupportState getLoadWhileShowSupportState(JSONObject jSONObject) {
        return this.mLWSSupportState;
    }

    @Override
    public Map<String, Object> getNativeAdBiddingData(JSONObject jSONObject, JSONObject jSONObject2) {
        NativeAdAdapterInterface nativeAdAdapterInterface = this.getNativeAdAdapter();
        if (nativeAdAdapterInterface != null) {
            return nativeAdAdapterInterface.getNativeAdBiddingData(jSONObject, jSONObject2);
        }
        return null;
    }

    public JSONObject getPlayerBiddingData() {
        return null;
    }

    public String getPluginType() {
        return this.mPluginType;
    }

    public String getProviderName() {
        return this.mProviderName;
    }

    @Override
    public Map<String, Object> getRewardedVideoBiddingData(JSONObject jSONObject, JSONObject jSONObject2) {
        RewardedVideoAdapterInterface rewardedVideoAdapterInterface = this.getRewardedVideoAdapter();
        if (rewardedVideoAdapterInterface != null) {
            return rewardedVideoAdapterInterface.getRewardedVideoBiddingData(jSONObject, jSONObject2);
        }
        return null;
    }

    public abstract String getVersion();

    @Override
    public void initAndLoadRewardedVideo(String string, String string2, JSONObject jSONObject, JSONObject jSONObject2, RewardedVideoSmashListener rewardedVideoSmashListener) {
        RewardedVideoAdapterInterface rewardedVideoAdapterInterface = this.getRewardedVideoAdapter();
        if (rewardedVideoAdapterInterface != null) {
            rewardedVideoAdapterInterface.initAndLoadRewardedVideo(string, string2, jSONObject, jSONObject2, rewardedVideoSmashListener);
            return;
        }
        if (rewardedVideoSmashListener != null) {
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
        }
    }

    public void initBannerForBidding(String string, String string2, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        BannerAdapterInterface bannerAdapterInterface = this.getBannerAdapter();
        if (bannerAdapterInterface != null) {
            bannerAdapterInterface.initBannerForBidding(string, string2, jSONObject, bannerSmashListener);
            return;
        }
        if (bannerSmashListener != null) {
            bannerSmashListener.onBannerInitFailed(new IronSourceError(510, "method not implemented"));
        }
    }

    public void initBanners(String string, String string2, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        BannerAdapterInterface bannerAdapterInterface = this.getBannerAdapter();
        if (bannerAdapterInterface != null) {
            bannerAdapterInterface.initBanners(string, string2, jSONObject, bannerSmashListener);
            return;
        }
        if (bannerSmashListener != null) {
            bannerSmashListener.onBannerInitFailed(new IronSourceError(510, "method not implemented"));
        }
    }

    @Override
    public void initInterstitial(String string, String string2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        InterstitialAdapterInterface interstitialAdapterInterface = this.getInterstitialAdapter();
        if (interstitialAdapterInterface != null) {
            interstitialAdapterInterface.initInterstitial(string, string2, jSONObject, interstitialSmashListener);
            return;
        }
        if (interstitialSmashListener != null) {
            interstitialSmashListener.onInterstitialInitFailed(new IronSourceError(510, "method not implemented"));
        }
    }

    @Override
    public void initInterstitialForBidding(String string, String string2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        InterstitialAdapterInterface interstitialAdapterInterface = this.getInterstitialAdapter();
        if (interstitialAdapterInterface != null) {
            interstitialAdapterInterface.initInterstitialForBidding(string, string2, jSONObject, interstitialSmashListener);
            return;
        }
        if (interstitialSmashListener != null) {
            interstitialSmashListener.onInterstitialInitFailed(new IronSourceError(510, "method not implemented"));
        }
    }

    @Override
    public void initNativeAdForBidding(String string, String string2, JSONObject jSONObject, NativeAdSmashListener nativeAdSmashListener) {
        NativeAdAdapterInterface nativeAdAdapterInterface = this.getNativeAdAdapter();
        if (nativeAdAdapterInterface != null) {
            nativeAdAdapterInterface.initNativeAdForBidding(string, string2, jSONObject, nativeAdSmashListener);
        }
    }

    @Override
    public void initNativeAds(String string, String string2, JSONObject jSONObject, NativeAdSmashListener nativeAdSmashListener) {
        NativeAdAdapterInterface nativeAdAdapterInterface = this.getNativeAdAdapter();
        if (nativeAdAdapterInterface != null) {
            nativeAdAdapterInterface.initNativeAds(string, string2, jSONObject, nativeAdSmashListener);
        }
    }

    @Override
    public void initRewardedVideoForDemandOnly(String string, String string2, JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        RewardedVideoAdapterInterface rewardedVideoAdapterInterface = this.getRewardedVideoAdapter();
        if (rewardedVideoAdapterInterface != null) {
            rewardedVideoAdapterInterface.initRewardedVideoForDemandOnly(string, string2, jSONObject, rewardedVideoSmashListener);
        }
    }

    @Override
    public void initRewardedVideoWithCallback(String string, String string2, JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        RewardedVideoAdapterInterface rewardedVideoAdapterInterface = this.getRewardedVideoAdapter();
        if (rewardedVideoAdapterInterface != null) {
            rewardedVideoAdapterInterface.initRewardedVideoWithCallback(string, string2, jSONObject, rewardedVideoSmashListener);
            return;
        }
        if (rewardedVideoSmashListener != null) {
            rewardedVideoSmashListener.onRewardedVideoInitFailed(new IronSourceError(510, "method not implemented"));
        }
    }

    protected boolean isAdaptersDebugEnabled() {
        Boolean bl = mAdapterDebug;
        return bl != null && bl != false;
    }

    @Override
    public boolean isInterstitialReady(JSONObject jSONObject) {
        InterstitialAdapterInterface interstitialAdapterInterface = this.getInterstitialAdapter();
        if (interstitialAdapterInterface != null) {
            return interstitialAdapterInterface.isInterstitialReady(jSONObject);
        }
        return false;
    }

    @Override
    public boolean isRewardedVideoAvailable(JSONObject jSONObject) {
        RewardedVideoAdapterInterface rewardedVideoAdapterInterface = this.getRewardedVideoAdapter();
        if (rewardedVideoAdapterInterface != null) {
            return rewardedVideoAdapterInterface.isRewardedVideoAvailable(jSONObject);
        }
        return false;
    }

    public boolean isUsingActivityBeforeImpression(IronSource.AD_UNIT aD_UNIT) {
        return true;
    }

    public void loadBanner(JSONObject jSONObject, JSONObject jSONObject2, IronSourceBannerLayout ironSourceBannerLayout, BannerSmashListener bannerSmashListener) {
        BannerAdapterInterface bannerAdapterInterface = this.getBannerAdapter();
        if (bannerAdapterInterface != null) {
            bannerAdapterInterface.loadBanner(jSONObject, jSONObject2, ironSourceBannerLayout, bannerSmashListener);
        }
    }

    public void loadBannerForBidding(JSONObject jSONObject, JSONObject jSONObject2, String string, IronSourceBannerLayout ironSourceBannerLayout, BannerSmashListener bannerSmashListener) {
        BannerAdapterInterface bannerAdapterInterface = this.getBannerAdapter();
        if (bannerAdapterInterface != null) {
            bannerAdapterInterface.loadBannerForBidding(jSONObject, jSONObject2, string, ironSourceBannerLayout, bannerSmashListener);
        }
    }

    public void loadBannerForDemandOnlyForBidding(JSONObject jSONObject, String string, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, BannerSmashListener bannerSmashListener) {
        BannerAdapterInterface bannerAdapterInterface = this.getBannerAdapter();
        if (bannerAdapterInterface != null) {
            bannerAdapterInterface.loadBannerForDemandOnlyForBidding(jSONObject, string, iSDemandOnlyBannerLayout, bannerSmashListener);
        }
    }

    @Override
    public void loadInterstitial(JSONObject jSONObject, JSONObject jSONObject2, InterstitialSmashListener interstitialSmashListener) {
        InterstitialAdapterInterface interstitialAdapterInterface = this.getInterstitialAdapter();
        if (interstitialAdapterInterface != null) {
            interstitialAdapterInterface.loadInterstitial(jSONObject, jSONObject2, interstitialSmashListener);
        }
    }

    @Override
    public void loadInterstitialForBidding(JSONObject jSONObject, JSONObject jSONObject2, String string, InterstitialSmashListener interstitialSmashListener) {
        InterstitialAdapterInterface interstitialAdapterInterface = this.getInterstitialAdapter();
        if (interstitialAdapterInterface != null) {
            interstitialAdapterInterface.loadInterstitialForBidding(jSONObject, jSONObject2, string, interstitialSmashListener);
        }
    }

    @Override
    public void loadNativeAd(JSONObject jSONObject, JSONObject jSONObject2, NativeAdSmashListener nativeAdSmashListener) {
        NativeAdAdapterInterface nativeAdAdapterInterface = this.getNativeAdAdapter();
        if (nativeAdAdapterInterface != null) {
            nativeAdAdapterInterface.loadNativeAd(jSONObject, jSONObject2, nativeAdSmashListener);
        }
    }

    @Override
    public void loadNativeAdForBidding(JSONObject jSONObject, JSONObject jSONObject2, String string, NativeAdSmashListener nativeAdSmashListener) {
        NativeAdAdapterInterface nativeAdAdapterInterface = this.getNativeAdAdapter();
        if (nativeAdAdapterInterface != null) {
            nativeAdAdapterInterface.loadNativeAdForBidding(jSONObject, jSONObject2, string, nativeAdSmashListener);
        }
    }

    @Override
    public void loadRewardedVideo(JSONObject jSONObject, JSONObject jSONObject2, RewardedVideoSmashListener rewardedVideoSmashListener) {
        RewardedVideoAdapterInterface rewardedVideoAdapterInterface = this.getRewardedVideoAdapter();
        if (rewardedVideoAdapterInterface != null) {
            rewardedVideoAdapterInterface.loadRewardedVideo(jSONObject, jSONObject2, rewardedVideoSmashListener);
        }
    }

    @Override
    public void loadRewardedVideoForBidding(JSONObject jSONObject, JSONObject jSONObject2, String string, RewardedVideoSmashListener rewardedVideoSmashListener) {
        RewardedVideoAdapterInterface rewardedVideoAdapterInterface = this.getRewardedVideoAdapter();
        if (rewardedVideoAdapterInterface != null) {
            rewardedVideoAdapterInterface.loadRewardedVideoForBidding(jSONObject, jSONObject2, string, rewardedVideoSmashListener);
        }
    }

    @Override
    public void loadRewardedVideoForDemandOnly(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        RewardedVideoAdapterInterface rewardedVideoAdapterInterface = this.getRewardedVideoAdapter();
        if (rewardedVideoAdapterInterface != null) {
            rewardedVideoAdapterInterface.loadRewardedVideoForDemandOnly(jSONObject, rewardedVideoSmashListener);
        }
    }

    @Override
    public void loadRewardedVideoForDemandOnlyForBidding(JSONObject jSONObject, String string, RewardedVideoSmashListener rewardedVideoSmashListener) {
        RewardedVideoAdapterInterface rewardedVideoAdapterInterface = this.getRewardedVideoAdapter();
        if (rewardedVideoAdapterInterface != null) {
            rewardedVideoAdapterInterface.loadRewardedVideoForDemandOnlyForBidding(jSONObject, string, rewardedVideoSmashListener);
        }
    }

    @Override
    public void onNetworkInitCallbackFailed(String string) {
        Iterator iterator = this.mAdUnitAdapters.values().iterator();
        while (iterator.hasNext()) {
            ((INetworkInitCallbackListener)iterator.next()).onNetworkInitCallbackFailed(string);
        }
    }

    @Override
    public void onNetworkInitCallbackSuccess() {
        Iterator iterator = this.mAdUnitAdapters.values().iterator();
        while (iterator.hasNext()) {
            ((INetworkInitCallbackListener)iterator.next()).onNetworkInitCallbackSuccess();
        }
    }

    @Override
    public void releaseMemory(IronSource.AD_UNIT aD_UNIT, JSONObject jSONObject) {
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder("adUnit = ");
        stringBuilder.append((Object)((Object)aD_UNIT));
        ironLog.verbose(stringBuilder.toString());
        ReleaseMemoryAdapterInterface releaseMemoryAdapterInterface = (ReleaseMemoryAdapterInterface)this.mAdUnitAdapters.get((Object)((Object)aD_UNIT));
        if (releaseMemoryAdapterInterface == null) {
            IronLog ironLog2 = IronLog.INTERNAL;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append((Object)((Object)aD_UNIT));
            stringBuilder2.append(" adapter is null");
            ironLog2.verbose(stringBuilder2.toString());
            return;
        }
        releaseMemoryAdapterInterface.releaseMemory(aD_UNIT, jSONObject);
    }

    protected void setAdapterDebug(Boolean bl) {
        mAdapterDebug = bl;
    }

    protected void setBannerAdapter(BannerAdapterInterface bannerAdapterInterface) {
        this.mAdUnitAdapters.put((Object)((Object)IronSource.AD_UNIT.BANNER), (Object)bannerAdapterInterface);
    }

    protected void setConsent(boolean bl) {
    }

    protected void setInterstitialAdapter(InterstitialAdapterInterface interstitialAdapterInterface) {
        this.mAdUnitAdapters.put((Object)((Object)IronSource.AD_UNIT.INTERSTITIAL), (Object)interstitialAdapterInterface);
    }

    protected void setMetaData(String string, List<String> list) {
    }

    protected void setNativeAdAdapter(NativeAdAdapterInterface nativeAdAdapterInterface) {
        this.mAdUnitAdapters.put((Object)((Object)IronSource.AD_UNIT.NATIVE_AD), (Object)nativeAdAdapterInterface);
    }

    public void setPluginData(String string) {
        this.mPluginType = string;
    }

    protected void setRewardedVideoAdapter(RewardedVideoAdapterInterface rewardedVideoAdapterInterface) {
        this.mAdUnitAdapters.put((Object)((Object)IronSource.AD_UNIT.REWARDED_VIDEO), (Object)rewardedVideoAdapterInterface);
    }

    @Override
    public void showInterstitial(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        InterstitialAdapterInterface interstitialAdapterInterface = this.getInterstitialAdapter();
        if (interstitialAdapterInterface != null) {
            interstitialAdapterInterface.showInterstitial(jSONObject, interstitialSmashListener);
        }
    }

    @Override
    public void showRewardedVideo(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        RewardedVideoAdapterInterface rewardedVideoAdapterInterface = this.getRewardedVideoAdapter();
        if (rewardedVideoAdapterInterface != null) {
            rewardedVideoAdapterInterface.showRewardedVideo(jSONObject, rewardedVideoSmashListener);
        }
    }
}

