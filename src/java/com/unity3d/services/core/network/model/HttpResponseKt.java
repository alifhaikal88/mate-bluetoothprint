/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.services.core.network.model;

import com.unity3d.ads.core.data.model.UnityAdsNetworkException;
import com.unity3d.services.core.network.model.HttpResponse;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0002*\u00020\u0004\u00a8\u0006\u0005"}, d2={"isSuccessful", "", "Lcom/unity3d/services/core/network/model/HttpResponse;", "toHttpResponse", "Lcom/unity3d/ads/core/data/model/UnityAdsNetworkException;", "unity-ads_release"}, k=2, mv={1, 8, 0}, xi=48)
public final class HttpResponseKt {
    public static final boolean isSuccessful(HttpResponse httpResponse) {
        Intrinsics.checkNotNullParameter((Object)httpResponse, (String)"<this>");
        int n2 = httpResponse.getStatusCode();
        boolean bl = false;
        if (200 <= n2) {
            bl = false;
            if (n2 < 300) {
                bl = true;
            }
        }
        return bl;
    }

    public static final HttpResponse toHttpResponse(UnityAdsNetworkException unityAdsNetworkException) {
        Intrinsics.checkNotNullParameter((Object)((Object)unityAdsNetworkException), (String)"<this>");
        Integer n2 = unityAdsNetworkException.getCode();
        int n3 = n2 != null ? n2 : 520;
        Map map = MapsKt.emptyMap();
        String string = unityAdsNetworkException.getUrl();
        String string2 = string == null ? "" : string;
        String string3 = unityAdsNetworkException.getProtocol();
        String string4 = string3 == null ? "" : string3;
        String string5 = unityAdsNetworkException.getClient();
        if (string5 == null) {
            string5 = "unknown";
        }
        HttpResponse httpResponse = new HttpResponse("", n3, (Map<String, ? extends List<String>>)map, string2, string4, string5);
        return httpResponse;
    }
}

