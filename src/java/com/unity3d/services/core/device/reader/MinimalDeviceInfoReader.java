/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.device.reader.IDeviceInfoReader
 *  com.unity3d.services.core.properties.ClientProperties
 *  com.unity3d.services.core.properties.SdkProperties
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.Map
 */
package com.unity3d.services.core.device.reader;

import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.device.reader.IDeviceInfoReader;
import com.unity3d.services.core.device.reader.IGameSessionIdReader;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import java.util.HashMap;
import java.util.Map;

public class MinimalDeviceInfoReader
implements IDeviceInfoReader {
    final IGameSessionIdReader _gameSessionIdReader;

    public MinimalDeviceInfoReader(IGameSessionIdReader iGameSessionIdReader) {
        this._gameSessionIdReader = iGameSessionIdReader;
    }

    public Map<String, Object> getDeviceInfoData() {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"platform", (Object)"android");
        hashMap.put((Object)"sdkVersion", (Object)SdkProperties.getVersionCode());
        hashMap.put((Object)"sdkVersionName", (Object)SdkProperties.getVersionName());
        hashMap.put((Object)"idfi", (Object)Device.getIdfi());
        hashMap.put((Object)"unifiedconfig.data.gameSessionId", (Object)this._gameSessionIdReader.getGameSessionIdAndStore());
        hashMap.put((Object)"ts", (Object)System.currentTimeMillis());
        hashMap.put((Object)"gameId", (Object)ClientProperties.getGameId());
        return hashMap;
    }
}

