/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.ironsource.mediationsdk.model.NetworkSettings
 *  com.ironsource.mediationsdk.model.p
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.ironsource.adapters.supersonicads;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.p;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public class SupersonicConfig {
    private static SupersonicConfig mInstance;
    private final String CLIENT_SIDE_CALLBACKS = "useClientSideCallbacks";
    private final String CUSTOM_PARAM_PREFIX = "custom_";
    private final String DYNAMIC_CONTROLLER_DEBUG_MODE = "debugMode";
    private final String DYNAMIC_CONTROLLER_URL = "controllerUrl";
    private Map<String, String> mOfferwallCustomParams;
    NetworkSettings mProviderSettings = new NetworkSettings(p.a().a("Mediation"));
    private Map<String, String> mRewardedVideoCustomParams;

    private SupersonicConfig() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private Map<String, String> convertCustomParams(Map<String, String> map) {
        HashMap hashMap = new HashMap();
        if (map == null) return hashMap;
        Set set = map.keySet();
        if (set == null) return hashMap;
        try {
            for (String string2 : set) {
                String string3;
                if (TextUtils.isEmpty((CharSequence)string2) || TextUtils.isEmpty((CharSequence)(string3 = (String)map.get((Object)string2)))) continue;
                StringBuilder stringBuilder = new StringBuilder("custom_");
                stringBuilder.append(string2);
                hashMap.put((Object)stringBuilder.toString(), (Object)string3);
            }
            return hashMap;
        }
        catch (Exception exception) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, ":convertCustomParams()", exception);
        }
        return hashMap;
    }

    public static SupersonicConfig getConfigObj() {
        if (mInstance == null) {
            mInstance = new SupersonicConfig();
        }
        return mInstance;
    }

    public boolean getClientSideCallbacks() {
        NetworkSettings networkSettings = this.mProviderSettings;
        boolean bl = false;
        if (networkSettings != null) {
            JSONObject jSONObject = networkSettings.getRewardedVideoSettings();
            bl = false;
            if (jSONObject != null) {
                boolean bl2 = this.mProviderSettings.getRewardedVideoSettings().has("useClientSideCallbacks");
                bl = false;
                if (bl2) {
                    bl = this.mProviderSettings.getRewardedVideoSettings().optBoolean("useClientSideCallbacks", false);
                }
            }
        }
        return bl;
    }

    public Map<String, String> getOfferwallCustomParams() {
        return this.mOfferwallCustomParams;
    }

    public void setClientSideCallbacks(boolean bl) {
        this.mProviderSettings.setRewardedVideoSettings("useClientSideCallbacks", (Object)String.valueOf((boolean)bl));
    }

    public void setCustomControllerUrl(String string2) {
        this.mProviderSettings.setRewardedVideoSettings("controllerUrl", (Object)string2);
        this.mProviderSettings.setInterstitialSettings("controllerUrl", (Object)string2);
        this.mProviderSettings.setBannerSettings("controllerUrl", (Object)string2);
        this.mProviderSettings.setNativeAdSettings("controllerUrl", (Object)string2);
    }

    public void setDebugMode(int n2) {
        this.mProviderSettings.setRewardedVideoSettings("debugMode", (Object)n2);
        this.mProviderSettings.setInterstitialSettings("debugMode", (Object)n2);
        this.mProviderSettings.setBannerSettings("debugMode", (Object)n2);
        this.mProviderSettings.setNativeAdSettings("debugMode", (Object)n2);
    }

    public void setOfferwallCustomParams(Map<String, String> map) {
        this.mOfferwallCustomParams = this.convertCustomParams(map);
    }

    public void setRewardedVideoCustomParams(Map<String, String> map) {
        this.mRewardedVideoCustomParams = this.convertCustomParams(map);
    }
}

