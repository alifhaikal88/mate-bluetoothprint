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
 *  com.unity3d.services.core.device.reader.DeviceInfoReaderFilterProvider
 *  com.unity3d.services.core.device.reader.DeviceInfoReaderWithBehavioralFlag
 *  com.unity3d.services.core.device.reader.DeviceInfoReaderWithFilter
 *  com.unity3d.services.core.device.reader.DeviceInfoReaderWithStorageInfo
 *  com.unity3d.services.core.device.reader.IDeviceInfoReader
 *  com.unity3d.services.core.device.reader.pii.NonBehavioralFlagReader
 *  com.unity3d.services.core.misc.IJsonStorageReader
 *  com.unity3d.services.core.misc.JsonFlattenerRules
 *  com.unity3d.services.core.misc.JsonStorageAggregator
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
import com.unity3d.services.core.device.reader.DeviceInfoReaderFilterProvider;
import com.unity3d.services.core.device.reader.DeviceInfoReaderWithBehavioralFlag;
import com.unity3d.services.core.device.reader.DeviceInfoReaderWithFilter;
import com.unity3d.services.core.device.reader.DeviceInfoReaderWithStorageInfo;
import com.unity3d.services.core.device.reader.IDeviceInfoReader;
import com.unity3d.services.core.device.reader.IGameSessionIdReader;
import com.unity3d.services.core.device.reader.builder.DeviceInfoReaderBuilder;
import com.unity3d.services.core.device.reader.pii.NonBehavioralFlagReader;
import com.unity3d.services.core.misc.IJsonStorageReader;
import com.unity3d.services.core.misc.JsonFlattenerRules;
import com.unity3d.services.core.misc.JsonStorageAggregator;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class DeviceInfoReaderPrivacyBuilder
extends DeviceInfoReaderBuilder {
    public DeviceInfoReaderPrivacyBuilder(ConfigurationReader configurationReader, PrivacyConfigStorage privacyConfigStorage, IGameSessionIdReader iGameSessionIdReader) {
        super(configurationReader, privacyConfigStorage, iGameSessionIdReader);
    }

    private JsonFlattenerRules getPrivacyRequestStorageRules() {
        return new JsonFlattenerRules(Arrays.asList((Object[])new String[]{"privacy", "gdpr", "unity", "pipl"}), Collections.singletonList((Object)"value"), Arrays.asList((Object[])new String[]{"ts", "exclude", "mode"}));
    }

    @Override
    public IDeviceInfoReader build() {
        Storage storage = StorageManager.getStorage((StorageManager.StorageType)StorageManager.StorageType.PRIVATE);
        Storage storage2 = StorageManager.getStorage((StorageManager.StorageType)StorageManager.StorageType.PUBLIC);
        NonBehavioralFlagReader nonBehavioralFlagReader = new NonBehavioralFlagReader((IJsonStorageReader)new JsonStorageAggregator(Arrays.asList((Object[])new IJsonStorageReader[]{storage2, storage})));
        DeviceInfoReaderFilterProvider deviceInfoReaderFilterProvider = new DeviceInfoReaderFilterProvider((IJsonStorageReader)storage);
        return new DeviceInfoReaderWithFilter((IDeviceInfoReader)new DeviceInfoReaderWithStorageInfo((IDeviceInfoReader)new DeviceInfoReaderWithBehavioralFlag(this.buildWithRequestType(InitRequestType.PRIVACY), nonBehavioralFlagReader), this.getPrivacyRequestStorageRules(), new IJsonStorageReader[]{storage, storage2}), deviceInfoReaderFilterProvider.getFilterList());
    }
}

