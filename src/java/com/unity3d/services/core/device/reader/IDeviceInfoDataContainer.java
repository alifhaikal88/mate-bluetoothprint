/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.unity3d.services.core.device.reader;

import java.util.Map;

public interface IDeviceInfoDataContainer {
    public byte[] getDeviceData();

    public Map<String, Object> getDeviceInfo();
}

