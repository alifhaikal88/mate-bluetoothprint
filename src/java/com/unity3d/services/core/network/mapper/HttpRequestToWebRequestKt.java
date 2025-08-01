/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.network.model.HttpRequest
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.services.core.network.mapper;

import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.RequestType;
import com.unity3d.services.core.request.WebRequest;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u00a8\u0006\u0003"}, d2={"toWebRequest", "Lcom/unity3d/services/core/request/WebRequest;", "Lcom/unity3d/services/core/network/model/HttpRequest;", "unity-ads_release"}, k=2, mv={1, 8, 0}, xi=48)
public final class HttpRequestToWebRequestKt {
    public static final WebRequest toWebRequest(HttpRequest httpRequest) {
        Intrinsics.checkNotNullParameter((Object)httpRequest, (String)"<this>");
        WebRequest webRequest = new WebRequest(httpRequest.getBaseURL(), httpRequest.getMethod().toString(), (Map<String, List<String>>)httpRequest.getHeaders(), httpRequest.getConnectTimeout(), httpRequest.getReadTimeout());
        Object object = httpRequest.getBody();
        if (object instanceof String) {
            webRequest.setBody((String)httpRequest.getBody());
            return webRequest;
        }
        if (object instanceof byte[]) {
            webRequest.setBody((byte[])httpRequest.getBody());
        }
        return webRequest;
    }
}

