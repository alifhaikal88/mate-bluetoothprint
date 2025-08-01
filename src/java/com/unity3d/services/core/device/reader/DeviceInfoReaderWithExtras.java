/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.unity3d.services.core.device.reader;

import com.unity3d.services.core.device.reader.IDeviceInfoReader;
import java.util.Map;

public class DeviceInfoReaderWithExtras
implements IDeviceInfoReader {
    private final IDeviceInfoReader _deviceInfoReader;
    private final Map<String, String> _extras;

    public DeviceInfoReaderWithExtras(IDeviceInfoReader iDeviceInfoReader, Map<String, String> map) {
        this._deviceInfoReader = iDeviceInfoReader;
        this._extras = map;
    }

    @Override
    public Map<String, Object> getDeviceInfoData() {
        Map<String, String> map;
        Map<String, Object> map2 = this._deviceInfoReader.getDeviceInfoData();
        if (map2 != null && (map = this._extras) != null) {
            map2.putAll(map);
        }
        return map2;
    }
}

