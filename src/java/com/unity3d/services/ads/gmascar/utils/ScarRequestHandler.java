/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.ads.gmascar.models.BiddingSignals
 *  com.unity3d.services.core.device.Device
 *  com.unity3d.services.core.misc.Utilities
 *  com.unity3d.services.core.network.core.HttpClient
 *  com.unity3d.services.core.network.model.HttpRequest
 *  com.unity3d.services.core.network.model.HttpResponse
 *  com.unity3d.services.core.network.model.RequestType
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.unity3d.services.ads.gmascar.utils;

import com.unity3d.services.ads.gmascar.models.BiddingSignals;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.RequestType;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class ScarRequestHandler {
    private final HttpClient httpClient = (HttpClient)Utilities.getService(HttpClient.class);

    public void makeUploadRequest(String string, BiddingSignals biddingSignals, String string2) throws Exception {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"Content-Type", (Object)Collections.singletonList((Object)"application/json"));
        HashMap hashMap2 = new HashMap();
        hashMap2.put((Object)"idfi", (Object)Device.getIdfi());
        hashMap2.put((Object)"tid", (Object)string);
        hashMap2.putAll(biddingSignals.getMap());
        HttpRequest httpRequest = new HttpRequest(string2, "", RequestType.POST, (Object)new JSONObject((Map)hashMap2).toString().getBytes(StandardCharsets.UTF_8), (Map)hashMap);
        this.httpClient.executeBlocking(httpRequest);
    }
}

