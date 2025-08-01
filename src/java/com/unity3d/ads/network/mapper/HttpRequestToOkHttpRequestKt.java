/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.network.model.HttpBody
 *  com.unity3d.ads.network.model.HttpBody$ByteArrayBody
 *  com.unity3d.ads.network.model.HttpBody$EmptyBody
 *  com.unity3d.ads.network.model.HttpBody$StringBody
 *  com.unity3d.ads.network.model.HttpRequest
 *  com.unity3d.ads.network.model.RequestType
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.CharSequence
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  okhttp3.Headers
 *  okhttp3.Headers$Builder
 *  okhttp3.MediaType
 *  okhttp3.Request
 *  okhttp3.Request$Builder
 *  okhttp3.RequestBody
 */
package com.unity3d.ads.network.mapper;

import com.unity3d.ads.network.model.HttpBody;
import com.unity3d.ads.network.model.HttpRequest;
import com.unity3d.ads.network.model.RequestType;
import dalvik.annotation.SourceDebugExtension;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;

@SourceDebugExtension(value="SMAP\nHttpRequestToOkHttpRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpRequestToOkHttpRequest.kt\ncom/unity3d/ads/network/mapper/HttpRequestToOkHttpRequestKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,25:1\n1#2:26\n215#3,2:27\n*S KotlinDebug\n*F\n+ 1 HttpRequestToOkHttpRequest.kt\ncom/unity3d/ads/network/mapper/HttpRequestToOkHttpRequestKt\n*L\n17#1:27,2\n*E\n")
@Metadata(d1={"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0002\u001a\n\u0010\u0007\u001a\u00020\b*\u00020\u0006\u00a8\u0006\t"}, d2={"generateOkHttpBody", "Lokhttp3/RequestBody;", "body", "Lcom/unity3d/ads/network/model/HttpBody;", "generateOkHttpHeaders", "Lokhttp3/Headers;", "Lcom/unity3d/ads/network/model/HttpRequest;", "toOkHttpRequest", "Lokhttp3/Request;", "unity-ads_release"}, k=2, mv={1, 8, 0}, xi=48)
public final class HttpRequestToOkHttpRequestKt {
    private static final RequestBody generateOkHttpBody(HttpBody httpBody) {
        if (httpBody instanceof HttpBody.StringBody) {
            return RequestBody.create((MediaType)MediaType.parse((String)"text/plain;charset=utf-8"), (String)((HttpBody.StringBody)httpBody).getContent());
        }
        if (httpBody instanceof HttpBody.ByteArrayBody) {
            return RequestBody.create((MediaType)MediaType.parse((String)"text/plain;charset=utf-8"), (byte[])((HttpBody.ByteArrayBody)httpBody).getContent());
        }
        if (httpBody instanceof HttpBody.EmptyBody) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final Headers generateOkHttpHeaders(HttpRequest httpRequest) {
        Headers.Builder builder = new Headers.Builder();
        for (Map.Entry entry : httpRequest.getHeaders().entrySet()) {
            builder.add((String)entry.getKey(), CollectionsKt.joinToString$default((Iterable)((Iterable)((List)entry.getValue())), (CharSequence)",", null, null, (int)0, null, null, (int)62, null));
        }
        Headers headers = builder.build();
        Intrinsics.checkNotNullExpressionValue((Object)headers, (String)"Builder()\n    .also { he\u2026ng(\",\")) } }\n    .build()");
        return headers;
    }

    public static final Request toOkHttpRequest(HttpRequest httpRequest) {
        Intrinsics.checkNotNullParameter((Object)httpRequest, (String)"<this>");
        Request.Builder builder = new Request.Builder();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(StringsKt.trim((String)httpRequest.getBaseURL(), (char[])new char[]{'/'}));
        stringBuilder.append('/');
        stringBuilder.append(StringsKt.trim((String)httpRequest.getPath(), (char[])new char[]{'/'}));
        Request request = builder.url(StringsKt.removeSuffix((String)stringBuilder.toString(), (CharSequence)"/")).method(httpRequest.getMethod().toString(), HttpRequestToOkHttpRequestKt.generateOkHttpBody(httpRequest.getBody())).headers(HttpRequestToOkHttpRequestKt.generateOkHttpHeaders(httpRequest)).build();
        Intrinsics.checkNotNullExpressionValue((Object)request, (String)"Builder()\n    .url(\"${ba\u2026tpHeaders())\n    .build()");
        return request;
    }
}

