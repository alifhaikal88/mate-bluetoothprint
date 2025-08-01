/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.PackageManager
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsInitializationError
 *  com.unity3d.services.core.api.ClassDetection
 *  com.unity3d.services.core.api.Connectivity
 *  com.unity3d.services.core.api.Intent
 *  com.unity3d.services.core.api.Preferences
 *  com.unity3d.services.core.api.Request
 *  com.unity3d.services.core.api.Resolve
 *  com.unity3d.services.core.api.Sdk
 *  com.unity3d.services.core.cache.CacheThread
 *  com.unity3d.services.core.configuration.IExperiments
 *  com.unity3d.services.core.configuration.IModuleConfiguration
 *  com.unity3d.services.core.configuration.InitializationNotificationCenter
 *  com.unity3d.services.core.device.OpenAdvertisingId
 *  com.unity3d.services.core.device.VolumeChange
 *  com.unity3d.services.core.properties.SdkProperties
 *  java.lang.Class
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.unity3d.services.core.configuration;

import android.content.Context;
import android.content.pm.PackageManager;
import com.unity3d.ads.UnityAds;
import com.unity3d.services.core.api.Broadcast;
import com.unity3d.services.core.api.Cache;
import com.unity3d.services.core.api.ClassDetection;
import com.unity3d.services.core.api.Connectivity;
import com.unity3d.services.core.api.DeviceInfo;
import com.unity3d.services.core.api.Intent;
import com.unity3d.services.core.api.Lifecycle;
import com.unity3d.services.core.api.Permissions;
import com.unity3d.services.core.api.Preferences;
import com.unity3d.services.core.api.Request;
import com.unity3d.services.core.api.Resolve;
import com.unity3d.services.core.api.Sdk;
import com.unity3d.services.core.api.SensorInfo;
import com.unity3d.services.core.api.Storage;
import com.unity3d.services.core.broadcast.BroadcastMonitor;
import com.unity3d.services.core.cache.CacheThread;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.configuration.IExperiments;
import com.unity3d.services.core.configuration.IModuleConfiguration;
import com.unity3d.services.core.configuration.InitializationNotificationCenter;
import com.unity3d.services.core.connectivity.ConnectivityMonitor;
import com.unity3d.services.core.device.AdvertisingId;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.device.OpenAdvertisingId;
import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.device.VolumeChange;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import com.unity3d.services.core.request.WebRequestThread;
import com.unity3d.services.core.request.metrics.Metric;
import com.unity3d.services.core.request.metrics.SDKMetrics;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import java.util.ArrayList;
import java.util.List;

public class CoreModuleConfiguration
implements IModuleConfiguration {
    private void checkForPC(Configuration configuration, SDKMetricsSender sDKMetricsSender) {
        if (configuration.getExperiments().isPCCheckEnabled()) {
            Context context = ClientProperties.getApplicationContext();
            if (context == null) {
                return;
            }
            sDKMetricsSender.sendMetric(new Metric("native_device_is_pc", (int)context.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")));
        }
    }

    private void collectMetrics(Configuration configuration) {
        ArrayList arrayList = new ArrayList();
        int n2 = Device.hasX264Decoder();
        int n3 = Device.hasX265Decoder();
        int n4 = Device.hasAV1Decoder();
        arrayList.add((Object)new Metric("native_device_decoder_x264", n2));
        arrayList.add((Object)new Metric("native_device_decoder_x265", n3));
        arrayList.add((Object)new Metric("native_device_decoder_av1", n4));
        SDKMetricsSender sDKMetricsSender = (SDKMetricsSender)Utilities.getService(SDKMetricsSender.class);
        sDKMetricsSender.sendMetrics((List<Metric>)arrayList);
        this.checkForPC(configuration, sDKMetricsSender);
    }

    public Class[] getWebAppApiClassList() {
        return new Class[]{Broadcast.class, Cache.class, Connectivity.class, DeviceInfo.class, ClassDetection.class, Storage.class, Sdk.class, Request.class, Resolve.class, Intent.class, Lifecycle.class, Preferences.class, SensorInfo.class, Permissions.class};
    }

    public boolean initCompleteState(Configuration configuration) {
        SDKMetrics.setConfiguration(configuration);
        InitializationNotificationCenter.getInstance().triggerOnSdkInitialized();
        Utilities.runOnUiThread(new Runnable(){

            public void run() {
                SdkProperties.notifyInitializationComplete();
            }
        });
        this.collectMetrics(configuration);
        return true;
    }

    public boolean initErrorState(Configuration configuration, ErrorState errorState, final String string2) {
        UnityAds.UnityAdsInitializationError unityAdsInitializationError;
        SDKMetrics.setConfiguration(configuration);
        int n2 = 3.$SwitchMap$com$unity3d$services$core$configuration$ErrorState[errorState.ordinal()];
        if (n2 != 1) {
            if (n2 != 2) {
                unityAdsInitializationError = UnityAds.UnityAdsInitializationError.INTERNAL_ERROR;
                string2 = "Unity Ads failed to initialize due to internal error";
            } else {
                unityAdsInitializationError = UnityAds.UnityAdsInitializationError.AD_BLOCKER_DETECTED;
            }
        } else {
            unityAdsInitializationError = UnityAds.UnityAdsInitializationError.INTERNAL_ERROR;
        }
        InitializationNotificationCenter.getInstance().triggerOnSdkInitializationFailed(string2, errorState, 0);
        Utilities.runOnUiThread(new Runnable(){

            public void run() {
                SdkProperties.notifyInitializationFailed((UnityAds.UnityAdsInitializationError)unityAdsInitializationError, (String)string2);
            }
        });
        return true;
    }

    public boolean resetState(Configuration configuration) {
        BroadcastMonitor.getInstance().removeAllBroadcastListeners();
        CacheThread.cancel();
        WebRequestThread.cancel();
        ConnectivityMonitor.stopAll();
        StorageManager.init(ClientProperties.getApplicationContext());
        AdvertisingId.init(ClientProperties.getApplicationContext());
        OpenAdvertisingId.init((Context)ClientProperties.getApplicationContext());
        ((VolumeChange)Utilities.getService(VolumeChange.class)).clearAllListeners();
        return true;
    }

}

