/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.text.TextUtils
 *  com.ironsource.adapters.ironsource.IronSourceBannerListener
 *  com.ironsource.adapters.supersonicads.SupersonicConfig
 *  com.ironsource.mediationsdk.AdapterUtils
 *  com.ironsource.mediationsdk.logger.IronLog
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.sdk.d
 *  com.ironsource.mediationsdk.sdk.f
 *  com.ironsource.mediationsdk.services.a
 *  com.ironsource.sdk.utils.SDKUtils
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.adapters.ironsource;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.adapters.ironsource.IronSourceBannerListener;
import com.ironsource.adapters.ironsource.IronSourceInterstitialListener;
import com.ironsource.adapters.ironsource.IronSourceRewardedVideoListener;
import com.ironsource.adapters.ironsource.nativeAd.IronSourceNativeAdAdapter;
import com.ironsource.adapters.supersonicads.SupersonicConfig;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdAdapterInterface;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.e;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.sdk.f;
import com.ironsource.mediationsdk.services.MediationServices;
import com.ironsource.mediationsdk.services.a;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.z;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.b;
import com.ironsource.sdk.c;
import com.ironsource.sdk.j.d;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class IronSourceAdapter
extends AbstractAdapter
implements ContextProvider.a,
f,
com.ironsource.sdk.j.e {
    public static final String IRONSOURCE_BIDDING_TOKEN_KEY = "token";
    public static final String IRONSOURCE_ONE_FLOW_KEY = "isOneFlow";
    private static final int IS_LOAD_EXCEPTION = 1000;
    private static final int IS_SHOW_EXCEPTION = 1001;
    private static final int RV_LOAD_EXCEPTION = 1002;
    private static final int RV_SHOW_EXCEPTION = 1003;
    private static final String VERSION = "7.5.2";
    private static AtomicBoolean mDidInitSdk = new AtomicBoolean(false);
    public final String ADM_KEY = "adm";
    private final String DEMAND_SOURCE_NAME = "demandSourceName";
    private final String DYNAMIC_CONTROLLER_CONFIG = "controllerConfig";
    private final String DYNAMIC_CONTROLLER_DEBUG_MODE = "debugMode";
    private final String DYNAMIC_CONTROLLER_URL = "controllerUrl";
    private final String LWS_SUPPORT_STATE = "isSupportedLWS";
    private final String OW_CLIENT_SIDE_CALLBACKS = "useClientSideCallbacks";
    private final String OW_PLACEMENT_ID = "placementId";
    private final String SDK_PLUGIN_TYPE = "SDKPluginType";
    private final String SESSION_ID = "sessionid";
    final ConcurrentHashMap<String, BannerSmashListener> mDemandSourceToBNSmash = new ConcurrentHashMap();
    ConcurrentHashMap<String, ArrayList<b>> mDemandSourceToBnAd = new ConcurrentHashMap();
    ConcurrentHashMap<String, b> mDemandSourceToISAd = new ConcurrentHashMap();
    ConcurrentHashMap<String, InterstitialSmashListener> mDemandSourceToISSmash = new ConcurrentHashMap();
    ConcurrentHashMap<String, b> mDemandSourceToRvAd = new ConcurrentHashMap();
    ConcurrentHashMap<String, RewardedVideoSmashListener> mDemandSourceToRvSmash = new ConcurrentHashMap();
    private com.ironsource.mediationsdk.sdk.d mOfferwallListener;
    private final a sessionDepthService = MediationServices.getProvider().getSessionDepthService();

    private IronSourceAdapter(String string) {
        super(string);
        this.setNativeAdAdapter((NativeAdAdapterInterface)((Object)new IronSourceNativeAdAdapter(this)));
        ContextProvider.getInstance().registerLifeCycleListener(this);
    }

    /*
     * Enabled aggressive block sorting
     */
    private com.ironsource.sdk.a convertBannerSize(Context context, ISBannerSize iSBannerSize) {
        String string = iSBannerSize.getDescription();
        string.hashCode();
        int n = string.hashCode();
        int n2 = -1;
        switch (n) {
            default: {
                break;
            }
            case 1999208305: {
                if (!string.equals((Object)"CUSTOM")) break;
                n2 = 4;
                break;
            }
            case 1951953708: {
                if (!string.equals((Object)"BANNER")) break;
                n2 = 3;
                break;
            }
            case 79011241: {
                if (!string.equals((Object)"SMART")) break;
                n2 = 2;
                break;
            }
            case 72205083: {
                if (!string.equals((Object)"LARGE")) break;
                n2 = 1;
                break;
            }
            case -387072689: {
                if (!string.equals((Object)"RECTANGLE")) break;
                n2 = 0;
            }
        }
        int n3 = 90;
        int n4 = 320;
        switch (n2) {
            default: {
                return null;
            }
            case 4: {
                int n5 = iSBannerSize.getHeight();
                if (n5 != 50 && n5 != n3) {
                    return null;
                }
                n3 = n5;
                return new com.ironsource.sdk.a(AdapterUtils.dpToPixels((Context)context, (int)n4), AdapterUtils.dpToPixels((Context)context, (int)n3), string);
            }
            case 2: {
                boolean bl = AdapterUtils.isLargeScreen((Context)context);
                if (bl) {
                    n4 = 728;
                }
                if (bl) {
                    return new com.ironsource.sdk.a(AdapterUtils.dpToPixels((Context)context, (int)n4), AdapterUtils.dpToPixels((Context)context, (int)n3), string);
                }
            }
            case 3: {
                n3 = 50;
                return new com.ironsource.sdk.a(AdapterUtils.dpToPixels((Context)context, (int)n4), AdapterUtils.dpToPixels((Context)context, (int)n3), string);
            }
            case 0: {
                n4 = 300;
                n3 = 250;
            }
            case 1: 
        }
        return new com.ironsource.sdk.a(AdapterUtils.dpToPixels((Context)context, (int)n4), AdapterUtils.dpToPixels((Context)context, (int)n3), string);
    }

    private b createBannerAdInstance(String string, com.ironsource.sdk.a a2, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        IronLog ironLog = IronLog.ADAPTER_API;
        StringBuilder stringBuilder = new StringBuilder("creating banner ad instance for ");
        stringBuilder.append(string);
        ironLog.verbose(stringBuilder.toString());
        IronSourceBannerListener ironSourceBannerListener = new IronSourceBannerListener(this, bannerSmashListener, string);
        boolean bl = jSONObject.optBoolean(IRONSOURCE_ONE_FLOW_KEY);
        boolean bl2 = jSONObject.optInt("instanceType", 2) == 2;
        c c2 = new c(string, (com.ironsource.sdk.j.a)ironSourceBannerListener);
        c2.d = this.getInitParams();
        c2.b = bl2;
        c2.e = bl;
        c2.c = a2;
        return c2.a();
    }

    private HashMap<String, String> createBannerLoadParams(JSONObject jSONObject, String string) {
        HashMap hashMap = new HashMap();
        if (string != null) {
            e.a();
            hashMap.put((Object)"adm", (Object)e.c(string));
            hashMap.put((Object)IRONSOURCE_ONE_FLOW_KEY, (Object)String.valueOf((boolean)jSONObject.optBoolean(IRONSOURCE_ONE_FLOW_KEY)));
            e.a();
            hashMap.putAll(e.b(string));
        }
        return hashMap;
    }

    private HashMap<String, String> getOfferwallExtraParams() {
        HashMap<String, String> hashMap = this.getInitParams();
        hashMap.put((Object)"useClientSideCallbacks", (Object)String.valueOf((boolean)SupersonicConfig.getConfigObj().getClientSideCallbacks()));
        Map map = SupersonicConfig.getConfigObj().getOfferwallCustomParams();
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        return hashMap;
    }

    private b getRewardedVideoAdInstance(String string, boolean bl, boolean bl2, RewardedVideoSmashListener rewardedVideoSmashListener) {
        b b2 = (b)this.mDemandSourceToRvAd.get((Object)string);
        if (b2 == null) {
            IronLog ironLog = IronLog.ADAPTER_API;
            StringBuilder stringBuilder = new StringBuilder("creating ad instance for ");
            stringBuilder.append(string);
            stringBuilder.append(" isDemandOnly=");
            stringBuilder.append(bl);
            stringBuilder.append(" isBidder=");
            stringBuilder.append(bl2);
            ironLog.verbose(stringBuilder.toString());
            c c2 = new c(string, new IronSourceRewardedVideoListener(rewardedVideoSmashListener, string, bl));
            c2.d = this.getInitParams();
            c2.a = true;
            c2.b = bl2;
            b2 = c2.a();
            this.mDemandSourceToRvAd.put((Object)string, (Object)b2);
        }
        return b2;
    }

    private void initInterstitialInternal(String string, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener, String string2) {
        this.initSDK(string, jSONObject);
        this.mDemandSourceToISSmash.put((Object)string2, (Object)interstitialSmashListener);
        interstitialSmashListener.onInterstitialInitSuccess();
    }

    private void initRewardedVideoInternal(String string, JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener, String string2) {
        this.initSDK(string, jSONObject);
        this.mDemandSourceToRvSmash.put((Object)string2, (Object)rewardedVideoSmashListener);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void loadBannerInternal(Activity activity, ISBannerSize iSBannerSize, JSONObject jSONObject, BannerSmashListener bannerSmashListener, String string) {
        String string2 = this.getDemandSourceName(jSONObject);
        IronLog ironLog = IronLog.ADAPTER_API;
        StringBuilder stringBuilder = new StringBuilder("demandSourceName: ");
        stringBuilder.append(string2);
        ironLog.verbose(stringBuilder.toString());
        try {
            com.ironsource.sdk.a a2 = this.convertBannerSize(ContextProvider.getInstance().getApplicationContext(), iSBannerSize);
            if (a2 == null) {
                bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.unsupportedBannerSize(this.getProviderName()));
                return;
            }
            HashMap<String, String> hashMap = this.createBannerLoadParams(jSONObject, string);
            this.printInstanceExtraParams((Map<String, String>)hashMap);
            IronSourceNetwork.loadAdView(activity, this.createBannerAdInstance(string2, a2, jSONObject, bannerSmashListener), hashMap);
            return;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder2 = new StringBuilder("Banner Load Fail, ");
            stringBuilder2.append(this.getProviderName());
            stringBuilder2.append(" - ");
            stringBuilder2.append(exception.getMessage());
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(stringBuilder2.toString()));
            return;
        }
    }

    private void loadInterstitialAdInternal(String string, String string2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        b b2;
        HashMap hashMap = new HashMap();
        if (string2 != null) {
            e.a();
            hashMap.put((Object)"adm", (Object)e.c(string2));
            e.a();
            hashMap.putAll(e.b(string2));
        }
        if ((b2 = (b)this.mDemandSourceToISAd.get((Object)string)) == null) {
            boolean bl = jSONObject.optBoolean(IRONSOURCE_ONE_FLOW_KEY);
            boolean bl2 = jSONObject.optInt("instanceType", 2) == 2;
            IronLog ironLog = IronLog.ADAPTER_API;
            StringBuilder stringBuilder = new StringBuilder("creating ad instance for ");
            stringBuilder.append(string);
            stringBuilder.append(" isBidder=");
            stringBuilder.append(bl2);
            ironLog.verbose(stringBuilder.toString());
            c c2 = new c(string, new IronSourceInterstitialListener(interstitialSmashListener, string));
            c2.d = this.getInitParams();
            c2.e = bl;
            c2.b = bl2;
            b2 = c2.a();
            this.mDemandSourceToISAd.put((Object)string, (Object)b2);
        }
        this.printInstanceExtraParams((Map<String, String>)hashMap);
        IronLog ironLog = IronLog.ADAPTER_API;
        StringBuilder stringBuilder = new StringBuilder("demandSourceName=");
        stringBuilder.append(b2.c);
        ironLog.verbose(stringBuilder.toString());
        IronSourceNetwork.loadAd(b2, (Map<String, String>)hashMap);
    }

    private void loadRewardedVideoAdInternal(String string, String string2, boolean bl, boolean bl2, RewardedVideoSmashListener rewardedVideoSmashListener) {
        HashMap hashMap = new HashMap();
        if (string2 != null) {
            e.a();
            hashMap.put((Object)"adm", (Object)e.c(string2));
            e.a();
            hashMap.putAll(e.b(string2));
        }
        b b2 = this.getRewardedVideoAdInstance(string, bl, bl2, rewardedVideoSmashListener);
        this.printInstanceExtraParams((Map<String, String>)hashMap);
        IronLog ironLog = IronLog.ADAPTER_API;
        StringBuilder stringBuilder = new StringBuilder("demandSourceName=");
        stringBuilder.append(b2.c);
        ironLog.verbose(stringBuilder.toString());
        IronSourceNetwork.loadAd(b2, (Map<String, String>)hashMap);
    }

    private void printInstanceExtraParams(Map<String, String> map) {
        if (map != null && map.size() > 0) {
            IronLog.ADAPTER_API.verbose("instance extra params:");
            for (String string : map.keySet()) {
                IronLog ironLog = IronLog.ADAPTER_API;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("=");
                stringBuilder.append((String)map.get((Object)string));
                ironLog.verbose(stringBuilder.toString());
            }
        }
    }

    private void showAdInternal(b b2, IronSource.AD_UNIT aD_UNIT) {
        int n = this.sessionDepthService.a(aD_UNIT);
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"sessionDepth", (Object)String.valueOf((int)n));
        IronLog ironLog = IronLog.ADAPTER_API;
        StringBuilder stringBuilder = new StringBuilder("demandSourceName=");
        stringBuilder.append(b2.c);
        stringBuilder.append(" showParams=");
        stringBuilder.append((Object)hashMap);
        ironLog.verbose(stringBuilder.toString());
        IronSourceNetwork.showAd(ContextProvider.getInstance().getCurrentActiveActivity(), b2, (Map<String, String>)hashMap);
    }

    public static IronSourceAdapter startAdapter(String string) {
        return new IronSourceAdapter(string);
    }

    @Override
    public void destroyBanner(JSONObject jSONObject) {
        String string = this.getDemandSourceName(jSONObject);
        IronLog ironLog = IronLog.ADAPTER_API;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(": destroyBanner()");
        ironLog.verbose(stringBuilder.toString());
        ArrayList arrayList = (ArrayList)this.mDemandSourceToBnAd.get((Object)string);
        if (arrayList != null) {
            try {
                Iterator iterator = arrayList.iterator();
                while (iterator.hasNext()) {
                    IronSourceNetwork.destroyAd((b)iterator.next());
                }
                this.mDemandSourceToBnAd.remove((Object)string);
                return;
            }
            catch (Exception exception) {
                IronLog ironLog2 = IronLog.ADAPTER_API;
                StringBuilder stringBuilder2 = new StringBuilder("destroyBanner failed: ");
                stringBuilder2.append(exception.getMessage());
                ironLog2.verbose(stringBuilder2.toString());
            }
        }
    }

    @Override
    public void earlyInit(String string, String string2, JSONObject jSONObject) {
        if (z.a().g != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.getDemandSourceName(jSONObject));
            stringBuilder.append(": earlyInit");
            IronSourceUtils.sendAutomationLog(stringBuilder.toString());
            this.initSDK(z.a().g, jSONObject);
            return;
        }
        IronLog.ADAPTER_API.error("Appkey is null for early init");
    }

    @Override
    public Map<String, Object> getBannerBiddingData(JSONObject jSONObject, JSONObject jSONObject2) {
        return this.getBiddingData();
    }

    public Map<String, Object> getBiddingData() {
        IronLog.ADAPTER_API.verbose();
        HashMap hashMap = new HashMap();
        String string = IronSourceNetwork.getToken(ContextProvider.getInstance().getApplicationContext());
        if (string == null) {
            IronLog.ADAPTER_API.error("bidding token is null");
            string = "";
        }
        hashMap.put((Object)IRONSOURCE_BIDDING_TOKEN_KEY, (Object)string);
        return hashMap;
    }

    @Override
    public String getCoreSDKVersion() {
        return SDKUtils.getSDKVersion();
    }

    public String getDemandSourceName(JSONObject jSONObject) {
        if (!TextUtils.isEmpty((CharSequence)jSONObject.optString("demandSourceName"))) {
            return jSONObject.optString("demandSourceName");
        }
        return this.getProviderName();
    }

    public HashMap<String, String> getInitParams() {
        HashMap hashMap = new HashMap();
        String string = this.getPluginType();
        if (!TextUtils.isEmpty((CharSequence)string)) {
            hashMap.put((Object)"SDKPluginType", (Object)string);
        }
        if (!TextUtils.isEmpty((CharSequence)z.a().m)) {
            hashMap.put((Object)"sessionid", (Object)z.a().m);
        }
        return hashMap;
    }

    @Override
    public Map<String, Object> getInterstitialBiddingData(JSONObject jSONObject, JSONObject jSONObject2) {
        return this.getBiddingData();
    }

    @Override
    public LoadWhileShowSupportState getLoadWhileShowSupportState(JSONObject jSONObject) {
        LoadWhileShowSupportState loadWhileShowSupportState = this.mLWSSupportState;
        if (jSONObject != null && jSONObject.optBoolean("isSupportedLWS")) {
            loadWhileShowSupportState = LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_INSTANCE;
        }
        return loadWhileShowSupportState;
    }

    public void getOfferwallCredits() {
        IronLog ironLog = IronLog.ADAPTER_API;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getProviderName());
        stringBuilder.append(" getOfferwallCredits");
        ironLog.verbose(stringBuilder.toString());
        try {
            IronSourceNetwork.getOfferWallCredits(this);
            return;
        }
        catch (Exception exception) {
            IronLog ironLog2 = IronLog.ADAPTER_API;
            StringBuilder stringBuilder2 = new StringBuilder("exception ");
            stringBuilder2.append(exception.getMessage());
            ironLog2.error(stringBuilder2.toString());
            return;
        }
    }

    @Override
    public JSONObject getPlayerBiddingData() {
        JSONObject jSONObject;
        IronLog.ADAPTER_API.verbose();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject = IronSourceNetwork.getRawToken(ContextProvider.getInstance().getApplicationContext());
        }
        catch (Exception exception) {
            IronLog ironLog = IronLog.ADAPTER_API;
            StringBuilder stringBuilder = new StringBuilder("getRawToken exception: ");
            stringBuilder.append(exception.getLocalizedMessage());
            ironLog.error(stringBuilder.toString());
            jSONObject = null;
        }
        if (jSONObject != null) {
            return jSONObject;
        }
        IronLog.ADAPTER_API.error("Player's bidding token is null");
        return jSONObject2;
    }

    @Override
    public Map<String, Object> getRewardedVideoBiddingData(JSONObject jSONObject, JSONObject jSONObject2) {
        return this.getBiddingData();
    }

    @Override
    public String getVersion() {
        return VERSION;
    }

    @Override
    public void initAndLoadRewardedVideo(String string, String string2, JSONObject jSONObject, JSONObject jSONObject2, RewardedVideoSmashListener rewardedVideoSmashListener) {
        String string3 = this.getDemandSourceName(jSONObject);
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(": demandSourceName=");
        stringBuilder.append(string3);
        ironLog.verbose(stringBuilder.toString());
        this.initRewardedVideoInternal(string, jSONObject, rewardedVideoSmashListener, string3);
        this.loadRewardedVideo(jSONObject, jSONObject2, rewardedVideoSmashListener);
    }

    @Override
    public void initBannerForBidding(String string, String string2, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        String string3 = this.getDemandSourceName(jSONObject);
        IronLog ironLog = IronLog.ADAPTER_API;
        StringBuilder stringBuilder = new StringBuilder("demandSourceName: ");
        stringBuilder.append(string3);
        ironLog.verbose(stringBuilder.toString());
        this.initSDK(string, jSONObject);
        this.mDemandSourceToBNSmash.put((Object)string3, (Object)bannerSmashListener);
        bannerSmashListener.onBannerInitSuccess();
    }

    @Override
    public void initInterstitial(String string, String string2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        String string3 = this.getDemandSourceName(jSONObject);
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(": demandSourceName=");
        stringBuilder.append(string3);
        ironLog.verbose(stringBuilder.toString());
        this.initInterstitialInternal(string, jSONObject, interstitialSmashListener, string3);
    }

    @Override
    public void initInterstitialForBidding(String string, String string2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        String string3 = this.getDemandSourceName(jSONObject);
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(": demandSourceName=");
        stringBuilder.append(string3);
        ironLog.verbose(stringBuilder.toString());
        this.initInterstitialInternal(string, jSONObject, interstitialSmashListener, string3);
    }

    public void initOfferwall(String string, String string2, JSONObject jSONObject) {
        this.initSDK(string, jSONObject);
        IronLog.ADAPTER_API.verbose(":initOfferwall");
        IronSourceAdapter.postOnUIThread(new Runnable(){

            public void run() {
                try {
                    IronSourceNetwork.initOfferWall((Map<String, String>)IronSourceAdapter.this.getOfferwallExtraParams(), IronSourceAdapter.this);
                    return;
                }
                catch (Exception exception) {
                    IronLog ironLog = IronLog.ADAPTER_API;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(IronSourceAdapter.this.getProviderName());
                    stringBuilder.append(":initOfferwall ");
                    stringBuilder.append((Object)exception);
                    ironLog.error(stringBuilder.toString());
                    com.ironsource.mediationsdk.sdk.d d2 = IronSourceAdapter.this.mOfferwallListener;
                    StringBuilder stringBuilder2 = new StringBuilder("Adapter initialization failure - ");
                    stringBuilder2.append(IronSourceAdapter.this.getProviderName());
                    stringBuilder2.append(" - ");
                    stringBuilder2.append(exception.getMessage());
                    d2.a(false, ErrorBuilder.buildInitFailedError(stringBuilder2.toString(), "Offerwall"));
                    return;
                }
            }
        });
    }

    @Override
    public void initRewardedVideoForDemandOnly(String string, String string2, JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        String string3 = this.getDemandSourceName(jSONObject);
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(": demandSourceName=");
        stringBuilder.append(string3);
        ironLog.verbose(stringBuilder.toString());
        this.initRewardedVideoInternal(string, jSONObject, rewardedVideoSmashListener, string3);
    }

    @Override
    public void initRewardedVideoWithCallback(String string, String string2, JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        String string3 = this.getDemandSourceName(jSONObject);
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(": demandSourceName=");
        stringBuilder.append(string3);
        ironLog.verbose(stringBuilder.toString());
        this.initRewardedVideoInternal(string, jSONObject, rewardedVideoSmashListener, string3);
        rewardedVideoSmashListener.onRewardedVideoInitSuccess();
    }

    public void initSDK(String string, JSONObject jSONObject) {
        if (mDidInitSdk.compareAndSet(false, true)) {
            String string2 = IronSourceUtils.getMediationUserId();
            int n2 = jSONObject.optInt("debugMode", 0);
            if (this.isAdaptersDebugEnabled()) {
                n2 = 3;
            }
            IronLog ironLog = IronLog.ADAPTER_API;
            StringBuilder stringBuilder = new StringBuilder("setting debug mode to ");
            stringBuilder.append(n2);
            ironLog.verbose(stringBuilder.toString());
            SDKUtils.setDebugMode((int)n2);
            SDKUtils.setControllerUrl((String)jSONObject.optString("controllerUrl"));
            IronLog ironLog2 = IronLog.ADAPTER_API;
            StringBuilder stringBuilder2 = new StringBuilder("IronSourceNetwork setting controller url to ");
            stringBuilder2.append(jSONObject.optString("controllerUrl"));
            ironLog2.verbose(stringBuilder2.toString());
            JSONObject jSONObject2 = jSONObject.optJSONObject("controllerConfig");
            String string3 = jSONObject2 != null ? jSONObject2.toString() : "";
            SDKUtils.setControllerConfig((String)string3);
            IronLog ironLog3 = IronLog.ADAPTER_API;
            StringBuilder stringBuilder3 = new StringBuilder("IronSourceNetwork setting controller config to ");
            stringBuilder3.append(string3);
            ironLog3.verbose(stringBuilder3.toString());
            HashMap<String, String> hashMap = this.getInitParams();
            String string4 = z.a().g;
            IronLog ironLog4 = IronLog.ADAPTER_API;
            StringBuilder stringBuilder4 = new StringBuilder("with appKey=");
            stringBuilder4.append(string4);
            stringBuilder4.append(" userId=");
            stringBuilder4.append(string2);
            stringBuilder4.append(" parameters ");
            stringBuilder4.append(hashMap);
            ironLog4.verbose(stringBuilder4.toString());
            IronSourceNetwork.setInitListener(new d(){

                @Override
                public void onFail(com.ironsource.sdk.g.e e2) {
                    IronLog ironLog = IronLog.ADAPTER_API;
                    StringBuilder stringBuilder = new StringBuilder("OnNetworkSDKInitListener fail - code:");
                    stringBuilder.append(e2.b);
                    stringBuilder.append(" message:");
                    stringBuilder.append(e2.a);
                    ironLog.verbose(stringBuilder.toString());
                }

                @Override
                public void onSuccess() {
                    IronLog.ADAPTER_API.verbose("OnNetworkSDKInitListener success");
                }
            });
            IronSourceNetwork.initSDK(ContextProvider.getInstance().getApplicationContext(), string4, string2, hashMap);
        }
    }

    @Override
    public boolean isInterstitialReady(JSONObject jSONObject) {
        b b2 = (b)this.mDemandSourceToISAd.get((Object)this.getDemandSourceName(jSONObject));
        return b2 != null && IronSourceNetwork.isAdAvailableForInstance(b2);
    }

    public boolean isOfferwallAvailable() {
        return true;
    }

    @Override
    public boolean isRewardedVideoAvailable(JSONObject jSONObject) {
        b b2 = (b)this.mDemandSourceToRvAd.get((Object)this.getDemandSourceName(jSONObject));
        return b2 != null && IronSourceNetwork.isAdAvailableForInstance(b2);
    }

    @Override
    public boolean isUsingActivityBeforeImpression(IronSource.AD_UNIT aD_UNIT) {
        return false;
    }

    @Override
    public void loadBannerForBidding(JSONObject jSONObject, JSONObject jSONObject2, String string, IronSourceBannerLayout ironSourceBannerLayout, BannerSmashListener bannerSmashListener) {
        if (ironSourceBannerLayout != null) {
            this.loadBannerInternal(ironSourceBannerLayout.getActivity(), ironSourceBannerLayout.getSize(), jSONObject, bannerSmashListener, string);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder("Banner Load Fail, ");
        stringBuilder.append(this.getProviderName());
        stringBuilder.append(" - banner is null");
        bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(stringBuilder.toString()));
    }

    @Override
    public void loadBannerForDemandOnlyForBidding(JSONObject jSONObject, String string, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, BannerSmashListener bannerSmashListener) {
        if (iSDemandOnlyBannerLayout != null) {
            this.loadBannerInternal(iSDemandOnlyBannerLayout.getActivity(), iSDemandOnlyBannerLayout.getSize(), jSONObject, bannerSmashListener, string);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder("Banner Load Fail, ");
        stringBuilder.append(this.getProviderName());
        stringBuilder.append(" - banner is null");
        bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(stringBuilder.toString()));
    }

    @Override
    public void loadInterstitial(JSONObject jSONObject, JSONObject jSONObject2, InterstitialSmashListener interstitialSmashListener) {
        String string = this.getDemandSourceName(jSONObject);
        IronLog.ADAPTER_API.verbose(string);
        try {
            this.loadInterstitialAdInternal(string, null, jSONObject, interstitialSmashListener);
            return;
        }
        catch (Exception exception) {
            IronLog ironLog = IronLog.ADAPTER_API;
            StringBuilder stringBuilder = new StringBuilder("exception ");
            stringBuilder.append(exception.getMessage());
            ironLog.error(stringBuilder.toString());
            interstitialSmashListener.onInterstitialAdLoadFailed(new IronSourceError(1000, exception.getMessage()));
            return;
        }
    }

    @Override
    public void loadInterstitialForBidding(JSONObject jSONObject, JSONObject jSONObject2, String string, InterstitialSmashListener interstitialSmashListener) {
        String string2 = this.getDemandSourceName(jSONObject);
        IronLog.ADAPTER_API.verbose(string2);
        try {
            this.loadInterstitialAdInternal(string2, string, jSONObject, interstitialSmashListener);
            return;
        }
        catch (Exception exception) {
            IronLog ironLog = IronLog.ADAPTER_API;
            StringBuilder stringBuilder = new StringBuilder("for bidding exception ");
            stringBuilder.append(exception.getMessage());
            ironLog.error(stringBuilder.toString());
            interstitialSmashListener.onInterstitialAdLoadFailed(new IronSourceError(1000, exception.getMessage()));
            return;
        }
    }

    @Override
    public void loadRewardedVideo(JSONObject jSONObject, JSONObject jSONObject2, RewardedVideoSmashListener rewardedVideoSmashListener) {
        String string = this.getDemandSourceName(jSONObject);
        IronLog.ADAPTER_API.verbose(string);
        try {
            this.loadRewardedVideoAdInternal(string, null, false, false, rewardedVideoSmashListener);
            return;
        }
        catch (Exception exception) {
            IronLog ironLog = IronLog.ADAPTER_API;
            StringBuilder stringBuilder = new StringBuilder("exception ");
            stringBuilder.append(exception.getMessage());
            ironLog.error(stringBuilder.toString());
            RewardedVideoSmashListener rewardedVideoSmashListener2 = (RewardedVideoSmashListener)this.mDemandSourceToRvSmash.get((Object)string);
            if (rewardedVideoSmashListener2 != null) {
                IronLog ironLog2 = IronLog.ADAPTER_API;
                StringBuilder stringBuilder2 = new StringBuilder("exception ");
                stringBuilder2.append(exception.getMessage());
                ironLog2.error(stringBuilder2.toString());
                rewardedVideoSmashListener2.onRewardedVideoLoadFailed(new IronSourceError(1002, exception.getMessage()));
                rewardedVideoSmashListener2.onRewardedVideoAvailabilityChanged(false);
            }
            return;
        }
    }

    @Override
    public void loadRewardedVideoForBidding(JSONObject jSONObject, JSONObject jSONObject2, String string, RewardedVideoSmashListener rewardedVideoSmashListener) {
        String string2 = this.getDemandSourceName(jSONObject);
        IronLog.ADAPTER_API.verbose(string2);
        try {
            this.loadRewardedVideoAdInternal(string2, string, false, true, rewardedVideoSmashListener);
            return;
        }
        catch (Exception exception) {
            IronLog ironLog = IronLog.ADAPTER_API;
            StringBuilder stringBuilder = new StringBuilder("exception ");
            stringBuilder.append(exception.getMessage());
            ironLog.error(stringBuilder.toString());
            rewardedVideoSmashListener.onRewardedVideoLoadFailed(new IronSourceError(1002, exception.getMessage()));
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
    }

    @Override
    public void loadRewardedVideoForDemandOnly(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        String string = this.getDemandSourceName(jSONObject);
        IronLog.ADAPTER_API.verbose(string);
        try {
            this.loadRewardedVideoAdInternal(string, null, true, false, rewardedVideoSmashListener);
            return;
        }
        catch (Exception exception) {
            IronLog ironLog = IronLog.ADAPTER_API;
            StringBuilder stringBuilder = new StringBuilder("exception ");
            stringBuilder.append(exception.getMessage());
            ironLog.error(stringBuilder.toString());
            rewardedVideoSmashListener.onRewardedVideoLoadFailed(new IronSourceError(1002, exception.getMessage()));
            return;
        }
    }

    @Override
    public void loadRewardedVideoForDemandOnlyForBidding(JSONObject jSONObject, String string, RewardedVideoSmashListener rewardedVideoSmashListener) {
        String string2 = this.getDemandSourceName(jSONObject);
        IronLog.ADAPTER_API.verbose(string2);
        try {
            this.loadRewardedVideoAdInternal(string2, string, true, true, rewardedVideoSmashListener);
            return;
        }
        catch (Exception exception) {
            IronLog ironLog = IronLog.ADAPTER_API;
            StringBuilder stringBuilder = new StringBuilder("exception ");
            stringBuilder.append(exception.getMessage());
            ironLog.error(stringBuilder.toString());
            rewardedVideoSmashListener.onRewardedVideoLoadFailed(new IronSourceError(1002, exception.getMessage()));
            return;
        }
    }

    @Override
    public void onGetOWCreditsFailed(String string) {
        IronLog.ADAPTER_CALLBACK.verbose(this.getProviderName());
        if (this.mOfferwallListener != null) {
            IronSourceError ironSourceError = ErrorBuilder.buildGenericError(string);
            this.mOfferwallListener.onGetOfferwallCreditsFailed(ironSourceError);
        }
    }

    @Override
    public void onOWAdClosed() {
        IronLog.ADAPTER_CALLBACK.verbose(this.getProviderName());
        com.ironsource.mediationsdk.sdk.d d2 = this.mOfferwallListener;
        if (d2 != null) {
            d2.onOfferwallClosed();
        }
    }

    @Override
    public boolean onOWAdCredited(int n2, int n3, boolean bl) {
        IronLog.ADAPTER_CALLBACK.verbose(this.getProviderName());
        com.ironsource.mediationsdk.sdk.d d2 = this.mOfferwallListener;
        return d2 != null && d2.onOfferwallAdCredited(n2, n3, bl);
    }

    @Override
    public void onOWShowFail(String string) {
        IronLog.ADAPTER_CALLBACK.verbose(this.getProviderName());
        if (this.mOfferwallListener != null) {
            IronSourceError ironSourceError = ErrorBuilder.buildGenericError(string);
            this.mOfferwallListener.onOfferwallShowFailed(ironSourceError);
        }
    }

    @Override
    public void onOWShowSuccess(String string) {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        StringBuilder stringBuilder = new StringBuilder("onOWShowSuccess(placementId:");
        stringBuilder.append(string);
        stringBuilder.append(")");
        ironLog.verbose(stringBuilder.toString());
        com.ironsource.mediationsdk.sdk.d d2 = this.mOfferwallListener;
        if (d2 != null) {
            d2.onOfferwallOpened();
        }
    }

    @Override
    public void onOfferwallEventNotificationReceived(String string, JSONObject jSONObject) {
        if (jSONObject != null) {
            IronLog.ADAPTER_CALLBACK.verbose(this.getProviderName());
        }
    }

    @Override
    public void onOfferwallInitFail(String string) {
        IronLog.ADAPTER_CALLBACK.verbose(this.getProviderName());
        if (this.mOfferwallListener != null) {
            IronSourceError ironSourceError = ErrorBuilder.buildGenericError(string);
            this.mOfferwallListener.a(false, ironSourceError);
        }
    }

    @Override
    public void onOfferwallInitSuccess() {
        IronLog.ADAPTER_CALLBACK.verbose(this.getProviderName());
        com.ironsource.mediationsdk.sdk.d d2 = this.mOfferwallListener;
        if (d2 != null) {
            d2.onOfferwallAvailable(true);
        }
    }

    @Override
    public void onPause(Activity activity) {
        IronLog.ADAPTER_API.verbose("IronSourceNetwork.onPause");
        IronSourceNetwork.onPause(activity);
    }

    @Override
    public void onResume(Activity activity) {
        IronLog.ADAPTER_API.verbose("IronSourceNetwork.onResume");
        IronSourceNetwork.onResume(activity);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void setConsent(boolean bl) {
        IronLog ironLog = IronLog.ADAPTER_API;
        StringBuilder stringBuilder = new StringBuilder("(");
        String string = bl ? "true" : "false";
        stringBuilder.append(string);
        stringBuilder.append(")");
        ironLog.verbose(stringBuilder.toString());
        JSONObject jSONObject = new JSONObject();
        String string2 = bl ? "1" : "0";
        try {
            jSONObject.put("consent", (Object)string2);
        }
        catch (JSONException jSONException) {
            IronLog ironLog2 = IronLog.ADAPTER_API;
            StringBuilder stringBuilder2 = new StringBuilder("exception ");
            stringBuilder2.append(jSONException.getMessage());
            ironLog2.error(stringBuilder2.toString());
            return;
        }
        IronSourceNetwork.updateMetadata(jSONObject);
    }

    public void setInternalOfferwallListener(com.ironsource.mediationsdk.sdk.d d2) {
        this.mOfferwallListener = d2;
    }

    @Override
    public void setMetaData(String string, List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        String string2 = (String)list.get(0);
        if (!mDidInitSdk.get()) {
            IronLog ironLog = IronLog.ADAPTER_API;
            StringBuilder stringBuilder = new StringBuilder("key=");
            stringBuilder.append(string);
            stringBuilder.append(", value=");
            stringBuilder.append(string2);
            ironLog.verbose(stringBuilder.toString());
            if (!MetaDataUtils.isValidCCPAMetaData(string, string2)) {
                IronLog.ADAPTER_API.verbose("MetaData not valid");
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(string, (Object)string2);
                IronSourceNetwork.updateMetadata(jSONObject);
                return;
            }
            catch (JSONException jSONException) {
                IronLog ironLog2 = IronLog.ADAPTER_API;
                StringBuilder stringBuilder2 = new StringBuilder("error - ");
                stringBuilder2.append((Object)jSONException);
                ironLog2.error(stringBuilder2.toString());
                jSONException.printStackTrace();
            }
        }
    }

    @Override
    public void showInterstitial(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        String string = this.getDemandSourceName(jSONObject);
        IronLog.ADAPTER_API.verbose(string);
        try {
            this.showAdInternal((b)this.mDemandSourceToISAd.get((Object)string), IronSource.AD_UNIT.INTERSTITIAL);
            return;
        }
        catch (Exception exception) {
            IronLog ironLog = IronLog.ADAPTER_API;
            StringBuilder stringBuilder = new StringBuilder("exception ");
            stringBuilder.append(exception.getMessage());
            ironLog.error(stringBuilder.toString());
            interstitialSmashListener.onInterstitialAdShowFailed(new IronSourceError(1001, exception.getMessage()));
            return;
        }
    }

    public void showOfferwall(String string, JSONObject jSONObject) {
        IronLog ironLog = IronLog.ADAPTER_API;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getProviderName());
        stringBuilder.append(" showOfferWall");
        ironLog.verbose(stringBuilder.toString());
        try {
            HashMap<String, String> hashMap = this.getOfferwallExtraParams();
            hashMap.put((Object)"placementId", (Object)string);
            IronSourceNetwork.showOfferWall(ContextProvider.getInstance().getCurrentActiveActivity(), hashMap);
            return;
        }
        catch (Exception exception) {
            IronLog ironLog2 = IronLog.ADAPTER_API;
            StringBuilder stringBuilder2 = new StringBuilder("exception ");
            stringBuilder2.append(exception.getMessage());
            ironLog2.error(stringBuilder2.toString());
            return;
        }
    }

    @Override
    public void showRewardedVideo(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        try {
            this.showAdInternal((b)this.mDemandSourceToRvAd.get((Object)this.getDemandSourceName(jSONObject)), IronSource.AD_UNIT.REWARDED_VIDEO);
            return;
        }
        catch (Exception exception) {
            IronLog ironLog = IronLog.ADAPTER_API;
            StringBuilder stringBuilder = new StringBuilder("exception ");
            stringBuilder.append(exception.getMessage());
            ironLog.error(stringBuilder.toString());
            rewardedVideoSmashListener.onRewardedVideoAdShowFailed(new IronSourceError(1003, exception.getMessage()));
            return;
        }
    }

}

