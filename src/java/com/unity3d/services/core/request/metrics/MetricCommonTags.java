/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.IExperiments
 *  com.unity3d.services.core.configuration.PrivacyConfigStorage
 *  com.unity3d.services.core.properties.SdkProperties
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.unity3d.services.core.request.metrics;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.IExperiments;
import com.unity3d.services.core.configuration.PrivacyConfig;
import com.unity3d.services.core.configuration.PrivacyConfigStatus;
import com.unity3d.services.core.configuration.PrivacyConfigStorage;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.IObserver;
import com.unity3d.services.core.properties.SdkProperties;
import java.util.HashMap;
import java.util.Map;

public class MetricCommonTags {
    private static final String METRIC_COMMON_TAG_CONFIG_SOURCE = "src";
    private static final String METRIC_COMMON_TAG_COUNTRY_ISO = "iso";
    private static final String METRIC_COMMON_TAG_MEDIATION_ADAPTER = "m_ad_ver";
    private static final String METRIC_COMMON_TAG_MEDIATION_NAME = "m_name";
    private static final String METRIC_COMMON_TAG_MEDIATION_VERSION = "m_ver";
    private static final String METRIC_COMMON_TAG_PLATFORM = "plt";
    public static final String METRIC_COMMON_TAG_PLATFORM_ANDROID = "android";
    private static final String METRIC_COMMON_TAG_PRIVACY_MODE = "prvc";
    private static final String METRIC_COMMON_TAG_SDK_VERSION = "sdk";
    private static final String METRIC_COMMON_TAG_SYSTEM_VERSION = "system";
    private static final String METRIC_COMMON_TAG_TEST_MODE = "tm";
    private String _configSrc;
    private final String _countryISO;
    private Map<String, String> _experiments;
    private String _mediationAdapter;
    private String _mediationName;
    private String _mediationVersion;
    private final String _platform;
    private String _privacyMode;
    private final IObserver<PrivacyConfig> _privacyObserver;
    private final String _sdkVersion;
    private final String _systemVersion;
    private final boolean _testMode;

    public MetricCommonTags() {
        IObserver<PrivacyConfig> iObserver;
        this._privacyObserver = iObserver = new IObserver<PrivacyConfig>(){

            @Override
            public void updated(PrivacyConfig privacyConfig) {
                MetricCommonTags.this._privacyMode = privacyConfig.getPrivacyStatus().toString().toLowerCase();
            }
        };
        this._countryISO = Device.getNetworkCountryISO();
        this._platform = METRIC_COMMON_TAG_PLATFORM_ANDROID;
        this._sdkVersion = SdkProperties.getVersionName();
        this._systemVersion = Device.getOsVersion();
        this._privacyMode = PrivacyConfigStorage.getInstance().getPrivacyConfig().getPrivacyStatus().toLowerCase();
        this._testMode = SdkProperties.isTestMode();
        PrivacyConfigStorage.getInstance().registerObserver((IObserver)iObserver);
    }

    private boolean mediationIsEmpty() {
        String string2 = this._mediationName;
        return string2 == null || string2.isEmpty();
        {
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void refreshMediationData() {
        Storage storage = StorageManager.getStorage(StorageManager.StorageType.PUBLIC);
        if (storage == null) return;
        try {
            if (!storage.initStorage()) return;
            this._mediationName = (String)storage.get("mediation.name.value");
            this._mediationVersion = (String)storage.get("mediation.version.value");
            this._mediationAdapter = (String)storage.get("mediation.adapter_version.value");
            return;
        }
        catch (Exception exception) {
            Object[] arrobject = new Object[]{exception.getLocalizedMessage()};
            DeviceLog.debug("Failed to refreshMediationData: %s", arrobject);
        }
    }

    public void shutdown() {
        PrivacyConfigStorage.getInstance().unregisterObserver(this._privacyObserver);
    }

    public Map<String, String> toMap() {
        Map<String, String> map;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        if (this.mediationIsEmpty()) {
            this.refreshMediationData();
        }
        HashMap hashMap = new HashMap();
        String string10 = this._countryISO;
        if (string10 != null) {
            hashMap.put((Object)METRIC_COMMON_TAG_COUNTRY_ISO, (Object)string10);
        }
        if ((string3 = this._platform) != null) {
            hashMap.put((Object)METRIC_COMMON_TAG_PLATFORM, (Object)string3);
        }
        if ((string7 = this._sdkVersion) != null) {
            hashMap.put((Object)METRIC_COMMON_TAG_SDK_VERSION, (Object)string7);
        }
        if ((string9 = this._systemVersion) != null) {
            hashMap.put((Object)METRIC_COMMON_TAG_SYSTEM_VERSION, (Object)string9);
        }
        if ((string2 = this._privacyMode) != null) {
            hashMap.put((Object)METRIC_COMMON_TAG_PRIVACY_MODE, (Object)string2);
        }
        if ((string8 = this._configSrc) != null) {
            hashMap.put((Object)METRIC_COMMON_TAG_CONFIG_SOURCE, (Object)string8);
        }
        if ((string6 = this._mediationName) != null) {
            hashMap.put((Object)METRIC_COMMON_TAG_MEDIATION_NAME, (Object)string6);
        }
        if ((string4 = this._mediationVersion) != null) {
            hashMap.put((Object)METRIC_COMMON_TAG_MEDIATION_VERSION, (Object)string4);
        }
        if ((string5 = this._mediationAdapter) != null) {
            hashMap.put((Object)METRIC_COMMON_TAG_MEDIATION_ADAPTER, (Object)string5);
        }
        if ((map = this._experiments) != null) {
            hashMap.putAll(map);
        }
        hashMap.put((Object)METRIC_COMMON_TAG_TEST_MODE, (Object)String.valueOf((boolean)this._testMode));
        return hashMap;
    }

    public void updateWithConfig(Configuration configuration) {
        this._configSrc = configuration.getSrc();
        if (configuration.getExperiments() != null) {
            this._experiments = configuration.getExperiments().getExperimentTags();
        }
    }

}

