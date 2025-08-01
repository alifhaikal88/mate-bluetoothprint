/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.ConfigurationReader
 *  com.unity3d.services.core.configuration.InitRequestType
 *  com.unity3d.services.core.configuration.PrivacyConfigStorage
 *  com.unity3d.services.core.device.reader.DeviceInfoReaderCompressorWithMetrics
 *  com.unity3d.services.core.device.reader.IDeviceInfoDataCompressor
 *  com.unity3d.services.core.device.reader.IDeviceInfoReader
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 */
package com.unity3d.services.core.device.reader;

import com.unity3d.services.core.configuration.ConfigurationReader;
import com.unity3d.services.core.configuration.InitRequestType;
import com.unity3d.services.core.configuration.PrivacyConfigStorage;
import com.unity3d.services.core.device.reader.DeviceInfoReaderCompressor;
import com.unity3d.services.core.device.reader.DeviceInfoReaderCompressorWithMetrics;
import com.unity3d.services.core.device.reader.GameSessionIdReader;
import com.unity3d.services.core.device.reader.IDeviceInfoDataCompressor;
import com.unity3d.services.core.device.reader.IDeviceInfoDataContainer;
import com.unity3d.services.core.device.reader.IDeviceInfoReader;
import com.unity3d.services.core.device.reader.IGameSessionIdReader;
import com.unity3d.services.core.device.reader.builder.DeviceInfoReaderBuilder;
import com.unity3d.services.core.device.reader.builder.DeviceInfoReaderPrivacyBuilder;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;

public class DeviceInfoDataFactory {
    private final SDKMetricsSender _sdkMetricsSender;

    public DeviceInfoDataFactory(SDKMetricsSender sDKMetricsSender) {
        this._sdkMetricsSender = sDKMetricsSender;
    }

    private IDeviceInfoDataContainer getPrivacyDeviceInfoData() {
        PrivacyConfigStorage privacyConfigStorage = PrivacyConfigStorage.getInstance();
        return new DeviceInfoReaderCompressor(((DeviceInfoReaderBuilder)new DeviceInfoReaderPrivacyBuilder(new ConfigurationReader(), privacyConfigStorage, GameSessionIdReader.getInstance())).build());
    }

    private IDeviceInfoDataContainer getTokenDeviceInfoData() {
        PrivacyConfigStorage privacyConfigStorage = PrivacyConfigStorage.getInstance();
        return new DeviceInfoReaderCompressorWithMetrics((IDeviceInfoDataCompressor)new DeviceInfoReaderCompressor(new DeviceInfoReaderBuilder(new ConfigurationReader(), privacyConfigStorage, GameSessionIdReader.getInstance()).build()), this._sdkMetricsSender);
    }

    public IDeviceInfoDataContainer getDeviceInfoData(InitRequestType initRequestType) {
        int n2 = 1.$SwitchMap$com$unity3d$services$core$configuration$InitRequestType[initRequestType.ordinal()];
        if (n2 != 1) {
            if (n2 != 2) {
                return null;
            }
            return this.getPrivacyDeviceInfoData();
        }
        return this.getTokenDeviceInfoData();
    }

}

