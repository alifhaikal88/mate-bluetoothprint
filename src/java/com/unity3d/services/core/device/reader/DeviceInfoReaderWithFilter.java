/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.device.reader.IDeviceInfoReader
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 */
package com.unity3d.services.core.device.reader;

import com.unity3d.services.core.device.reader.IDeviceInfoReader;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class DeviceInfoReaderWithFilter
implements IDeviceInfoReader {
    IDeviceInfoReader _deviceInfoReader;
    List<String> _keysToExclude;

    public DeviceInfoReaderWithFilter(IDeviceInfoReader iDeviceInfoReader, List<String> list) {
        this._deviceInfoReader = iDeviceInfoReader;
        this._keysToExclude = list;
    }

    public Map<String, Object> getDeviceInfoData() {
        Map map = this._deviceInfoReader.getDeviceInfoData();
        List<String> list = this._keysToExclude;
        if (list != null) {
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                map.remove((Object)((String)iterator.next()));
            }
        }
        return map;
    }
}

