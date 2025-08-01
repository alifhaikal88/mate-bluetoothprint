/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.ConfigurationReader
 *  com.unity3d.services.core.configuration.InitRequestType
 *  com.unity3d.services.core.configuration.PrivacyConfigStorage
 *  com.unity3d.services.core.device.Storage
 *  com.unity3d.services.core.device.StorageManager
 *  com.unity3d.services.core.device.StorageManager$StorageType
 *  com.unity3d.services.core.device.reader.DeviceInfoReaderExtended
 *  com.unity3d.services.core.device.reader.DeviceInfoReaderFilterProvider
 *  com.unity3d.services.core.device.reader.DeviceInfoReaderWithAuid
 *  com.unity3d.services.core.device.reader.DeviceInfoReaderWithFilter
 *  com.unity3d.services.core.device.reader.DeviceInfoReaderWithLifecycle
 *  com.unity3d.services.core.device.reader.DeviceInfoReaderWithMetrics
 *  com.unity3d.services.core.device.reader.DeviceInfoReaderWithRequestType
 *  com.unity3d.services.core.device.reader.DeviceInfoReaderWithSessionId
 *  com.unity3d.services.core.device.reader.DeviceInfoReaderWithStorageInfo
 *  com.unity3d.services.core.device.reader.IDeviceInfoReader
 *  com.unity3d.services.core.device.reader.MinimalDeviceInfoReader
 *  com.unity3d.services.core.device.reader.pii.PiiDataProvider
 *  com.unity3d.services.core.lifecycle.CachedLifecycle
 *  com.unity3d.services.core.lifecycle.LifecycleCache
 *  com.unity3d.services.core.misc.IJsonStorageReader
 *  com.unity3d.services.core.misc.JsonFlattenerRules
 *  com.unity3d.services.core.misc.JsonStorageAggregator
 *  com.unity3d.services.core.misc.Utilities
 *  com.unity3d.services.core.properties.Session
 *  com.unity3d.services.core.properties.Session$Default
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.List
 */
package com.unity3d.services.core.device.reader.builder;

import com.unity3d.services.core.configuration.ConfigurationReader;
import com.unity3d.services.core.configuration.InitRequestType;
import com.unity3d.services.core.configuration.PrivacyConfigStorage;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.device.reader.DeviceInfoReaderExtended;
import com.unity3d.services.core.device.reader.DeviceInfoReaderFilterProvider;
import com.unity3d.services.core.device.reader.DeviceInfoReaderWithAuid;
import com.unity3d.services.core.device.reader.DeviceInfoReaderWithFilter;
import com.unity3d.services.core.device.reader.DeviceInfoReaderWithLifecycle;
import com.unity3d.services.core.device.reader.DeviceInfoReaderWithMetrics;
import com.unity3d.services.core.device.reader.DeviceInfoReaderWithPrivacy;
import com.unity3d.services.core.device.reader.DeviceInfoReaderWithRequestType;
import com.unity3d.services.core.device.reader.DeviceInfoReaderWithSessionId;
import com.unity3d.services.core.device.reader.DeviceInfoReaderWithStorageInfo;
import com.unity3d.services.core.device.reader.IDeviceInfoReader;
import com.unity3d.services.core.device.reader.IGameSessionIdReader;
import com.unity3d.services.core.device.reader.MinimalDeviceInfoReader;
import com.unity3d.services.core.device.reader.pii.PiiDataProvider;
import com.unity3d.services.core.device.reader.pii.PiiTrackingStatusReader;
import com.unity3d.services.core.lifecycle.CachedLifecycle;
import com.unity3d.services.core.lifecycle.LifecycleCache;
import com.unity3d.services.core.misc.IJsonStorageReader;
import com.unity3d.services.core.misc.JsonFlattenerRules;
import com.unity3d.services.core.misc.JsonStorageAggregator;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.properties.Session;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class DeviceInfoReaderBuilder {
    private final ConfigurationReader _configurationReader;
    private final IGameSessionIdReader _gameSessionIdReader;
    private final PrivacyConfigStorage _privacyConfigStorage;

    public DeviceInfoReaderBuilder(ConfigurationReader configurationReader, PrivacyConfigStorage privacyConfigStorage, IGameSessionIdReader iGameSessionIdReader) {
        this._configurationReader = configurationReader;
        this._privacyConfigStorage = privacyConfigStorage;
        this._gameSessionIdReader = iGameSessionIdReader;
    }

    private JsonFlattenerRules getTsiRequestStorageRules() {
        return new JsonFlattenerRules(Arrays.asList((Object[])new String[]{"privacy", "gdpr", "framework", "adapter", "mediation", "unity", "pipl", "configuration", "user", "unifiedconfig"}), Collections.singletonList((Object)"value"), Arrays.asList((Object[])new String[]{"ts", "exclude", "pii", "nonBehavioral", "nonbehavioral"}));
    }

    public IDeviceInfoReader build() {
        Storage storage = StorageManager.getStorage((StorageManager.StorageType)StorageManager.StorageType.PRIVATE);
        Storage storage2 = StorageManager.getStorage((StorageManager.StorageType)StorageManager.StorageType.PUBLIC);
        JsonStorageAggregator jsonStorageAggregator = new JsonStorageAggregator(Arrays.asList((Object[])new IJsonStorageReader[]{storage2, storage}));
        DeviceInfoReaderFilterProvider deviceInfoReaderFilterProvider = new DeviceInfoReaderFilterProvider((IJsonStorageReader)storage);
        DeviceInfoReaderWithStorageInfo deviceInfoReaderWithStorageInfo = new DeviceInfoReaderWithStorageInfo((IDeviceInfoReader)new DeviceInfoReaderWithLifecycle((IDeviceInfoReader)new DeviceInfoReaderExtended((IDeviceInfoReader)new DeviceInfoReaderWithAuid((IDeviceInfoReader)new DeviceInfoReaderWithSessionId(this.buildWithRequestType(InitRequestType.TOKEN), (Session)Session.Default))), CachedLifecycle.getLifecycleListener()), this.getTsiRequestStorageRules(), new IJsonStorageReader[]{storage, storage2});
        PiiTrackingStatusReader piiTrackingStatusReader = new PiiTrackingStatusReader((IJsonStorageReader)jsonStorageAggregator);
        return new DeviceInfoReaderWithMetrics((IDeviceInfoReader)new DeviceInfoReaderWithFilter((IDeviceInfoReader)new DeviceInfoReaderWithPrivacy((IDeviceInfoReader)deviceInfoReaderWithStorageInfo, this._privacyConfigStorage, new PiiDataProvider(), piiTrackingStatusReader), deviceInfoReaderFilterProvider.getFilterList()), (SDKMetricsSender)Utilities.getService(SDKMetricsSender.class));
    }

    protected IDeviceInfoReader buildWithRequestType(InitRequestType initRequestType) {
        return new DeviceInfoReaderWithRequestType((IDeviceInfoReader)new MinimalDeviceInfoReader(this._gameSessionIdReader), initRequestType);
    }
}

