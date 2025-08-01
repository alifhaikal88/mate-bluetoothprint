/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.core.data.model.OperationType
 *  com.unity3d.services.core.network.model.BodyType
 *  com.unity3d.services.core.network.model.HttpRequest
 *  com.unity3d.services.core.network.model.RequestType
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.net.URL
 *  java.util.List
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.services.core.network.mapper;

import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.services.core.network.model.BodyType;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.RequestType;
import com.unity3d.services.core.request.WebRequest;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u00a8\u0006\u0003"}, d2={"toHttpRequest", "Lcom/unity3d/services/core/network/model/HttpRequest;", "Lcom/unity3d/services/core/request/WebRequest;", "unity-ads_release"}, k=2, mv={1, 8, 0}, xi=48)
public final class WebRequestToHttpRequestKt {
    public static final HttpRequest toHttpRequest(WebRequest webRequest) {
        Intrinsics.checkNotNullParameter((Object)webRequest, (String)"<this>");
        String string = webRequest.getUrl().toString();
        String string2 = webRequest.getRequestType();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"requestType");
        RequestType requestType = RequestType.valueOf((String)string2);
        Map<String, List<String>> map = webRequest.getHeaders();
        byte[] arrby = webRequest.getBody();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString()");
        Intrinsics.checkNotNullExpressionValue(map, (String)"headers");
        HttpRequest httpRequest = new HttpRequest(string, null, requestType, (Object)arrby, map, null, null, null, null, 0, 0, 0, 0, false, null, 32738, null);
        return httpRequest;
    }
}

