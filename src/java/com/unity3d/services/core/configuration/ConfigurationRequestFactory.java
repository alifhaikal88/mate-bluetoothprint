/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.Configuration
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.net.MalformedURLException
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.unity3d.services.core.configuration;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.device.reader.IDeviceInfoDataContainer;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.request.WebRequest;
import java.net.MalformedURLException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConfigurationRequestFactory {
    private final Configuration _configuration;
    private final IDeviceInfoDataContainer _deviceInfoDataContainer;

    public ConfigurationRequestFactory(Configuration configuration) {
        this(configuration, null);
    }

    public ConfigurationRequestFactory(Configuration configuration, IDeviceInfoDataContainer iDeviceInfoDataContainer) {
        this._configuration = configuration;
        this._deviceInfoDataContainer = iDeviceInfoDataContainer;
    }

    public Configuration getConfiguration() {
        return this._configuration;
    }

    public WebRequest getWebRequest() throws MalformedURLException {
        String string = this._configuration.getConfigUrl();
        if (string != null) {
            StringBuilder stringBuilder = new StringBuilder(string);
            HashMap hashMap = new HashMap();
            hashMap.put((Object)"Content-Encoding", (Object)Collections.singletonList((Object)"gzip"));
            WebRequest webRequest = new WebRequest(stringBuilder.toString(), "POST", (Map<String, List<String>>)hashMap);
            IDeviceInfoDataContainer iDeviceInfoDataContainer = this._deviceInfoDataContainer;
            byte[] arrby = iDeviceInfoDataContainer != null ? iDeviceInfoDataContainer.getDeviceData() : null;
            webRequest.setBody(arrby);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Requesting configuration with: ");
            stringBuilder2.append((Object)stringBuilder);
            DeviceLog.debug(stringBuilder2.toString());
            return webRequest;
        }
        throw new MalformedURLException("Base URL is null");
    }
}

