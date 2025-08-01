/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsLoadError
 *  com.unity3d.ads.UnityAds$UnityAdsShowError
 *  java.lang.Long
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.unity3d.services.core.request.metrics;

import com.unity3d.ads.UnityAds;
import com.unity3d.services.core.request.metrics.AdOperationError;
import com.unity3d.services.core.request.metrics.Metric;
import java.util.HashMap;
import java.util.Map;

public class AdOperationMetric {
    private static final String AD_LOAD_FAIL = "native_load_time_failure";
    private static final String AD_LOAD_START = "native_load_started";
    private static final String AD_LOAD_SUCCESS = "native_load_time_success";
    private static final String AD_LOAD_TYPE = "type";
    private static final String AD_SHOW_FAIL = "native_show_time_failure";
    private static final String AD_SHOW_START = "native_show_started";
    private static final String AD_SHOW_SUCCESS = "native_show_time_success";
    private static final String AD_TYPE_BANNER = "banner";
    private static final String AD_TYPE_VIDEO = "video";
    public static final String INIT_STATE = "state";
    public static final String REASON = "reason";
    private static final String UNKNOWN = "unknown";

    private static HashMap<String, String> getTags(AdOperationError adOperationError, boolean bl, boolean bl2) {
        final String string = adOperationError == null ? UNKNOWN : adOperationError.toString();
        final String string2 = bl2 ? AD_TYPE_BANNER : AD_TYPE_VIDEO;
        return new HashMap<String, String>(){
            {
                if (val$isFailure) {
                    this.put((Object)AdOperationMetric.REASON, (Object)string3);
                }
                this.put((Object)AdOperationMetric.AD_LOAD_TYPE, (Object)string22);
            }
        };
    }

    private static AdOperationError mapUnityAdsLoadError(UnityAds.UnityAdsLoadError unityAdsLoadError) {
        int n = 2.$SwitchMap$com$unity3d$ads$UnityAds$UnityAdsLoadError[unityAdsLoadError.ordinal()];
        if (n != 1) {
            if (n != 2) {
                if (n != 3) {
                    if (n != 4) {
                        if (n != 5) {
                            return null;
                        }
                        return AdOperationError.timeout;
                    }
                    return AdOperationError.no_fill;
                }
                return AdOperationError.invalid;
            }
            return AdOperationError.internal;
        }
        return AdOperationError.init_failed;
    }

    private static AdOperationError mapUnityAdsShowError(UnityAds.UnityAdsShowError unityAdsShowError) {
        switch (2.$SwitchMap$com$unity3d$ads$UnityAds$UnityAdsShowError[unityAdsShowError.ordinal()]) {
            default: {
                return null;
            }
            case 7: {
                return AdOperationError.internal;
            }
            case 6: {
                return AdOperationError.already_showing;
            }
            case 5: {
                return AdOperationError.no_connection;
            }
            case 4: {
                return AdOperationError.invalid;
            }
            case 3: {
                return AdOperationError.player;
            }
            case 2: {
                return AdOperationError.not_ready;
            }
            case 1: 
        }
        return AdOperationError.init_failed;
    }

    public static Metric newAdLoadFailure(UnityAds.UnityAdsLoadError unityAdsLoadError, Long l, boolean bl) {
        return AdOperationMetric.newAdLoadFailure(AdOperationMetric.mapUnityAdsLoadError(unityAdsLoadError), l, bl);
    }

    public static Metric newAdLoadFailure(AdOperationError adOperationError, Long l, boolean bl) {
        return new Metric(AD_LOAD_FAIL, (Object)l, (Map<String, String>)AdOperationMetric.getTags(adOperationError, true, bl));
    }

    public static Metric newAdLoadStart() {
        return new Metric(AD_LOAD_START, null);
    }

    public static Metric newAdLoadSuccess(Long l, boolean bl) {
        return new Metric(AD_LOAD_SUCCESS, (Object)l, (Map<String, String>)AdOperationMetric.getTags(null, false, bl));
    }

    public static Metric newAdShowFailure(UnityAds.UnityAdsShowError unityAdsShowError, Long l) {
        return AdOperationMetric.newAdShowFailure(AdOperationMetric.mapUnityAdsShowError(unityAdsShowError), l);
    }

    public static Metric newAdShowFailure(AdOperationError adOperationError, Long l) {
        return new Metric(AD_SHOW_FAIL, (Object)l, (Map<String, String>)AdOperationMetric.getTags(adOperationError, true, false));
    }

    public static Metric newAdShowStart() {
        return new Metric(AD_SHOW_START, null);
    }

    public static Metric newAdShowSuccess(Long l) {
        return new Metric(AD_SHOW_SUCCESS, (Object)l);
    }

}

