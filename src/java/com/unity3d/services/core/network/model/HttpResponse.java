/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.services.core.network.model;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BS\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0001H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0004H\u00c6\u0003J\u001b\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0007H\u00c6\u0003JW\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u00062\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\u0004H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010\u00a8\u0006#"}, d2={"Lcom/unity3d/services/core/network/model/HttpResponse;", "", "body", "statusCode", "", "headers", "", "", "", "urlString", "protocol", "client", "(Ljava/lang/Object;ILjava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBody", "()Ljava/lang/Object;", "getClient", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", "getProtocol", "getStatusCode", "()I", "getUrlString", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class HttpResponse {
    private final Object body;
    private final String client;
    private final Map<String, List<String>> headers;
    private final String protocol;
    private final int statusCode;
    private final String urlString;

    public HttpResponse(Object object) {
        Intrinsics.checkNotNullParameter((Object)object, (String)"body");
        this(object, 0, null, null, null, null, 62, null);
    }

    public HttpResponse(Object object, int n2) {
        Intrinsics.checkNotNullParameter((Object)object, (String)"body");
        this(object, n2, null, null, null, null, 60, null);
    }

    public HttpResponse(Object object, int n2, Map<String, ? extends List<String>> map) {
        Intrinsics.checkNotNullParameter((Object)object, (String)"body");
        Intrinsics.checkNotNullParameter(map, (String)"headers");
        this(object, n2, map, null, null, null, 56, null);
    }

    public HttpResponse(Object object, int n2, Map<String, ? extends List<String>> map, String string) {
        Intrinsics.checkNotNullParameter((Object)object, (String)"body");
        Intrinsics.checkNotNullParameter(map, (String)"headers");
        Intrinsics.checkNotNullParameter((Object)string, (String)"urlString");
        this(object, n2, map, string, null, null, 48, null);
    }

    public HttpResponse(Object object, int n2, Map<String, ? extends List<String>> map, String string, String string2) {
        Intrinsics.checkNotNullParameter((Object)object, (String)"body");
        Intrinsics.checkNotNullParameter(map, (String)"headers");
        Intrinsics.checkNotNullParameter((Object)string, (String)"urlString");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"protocol");
        this(object, n2, map, string, string2, null, 32, null);
    }

    public HttpResponse(Object object, int n2, Map<String, ? extends List<String>> map, String string, String string2, String string3) {
        Intrinsics.checkNotNullParameter((Object)object, (String)"body");
        Intrinsics.checkNotNullParameter(map, (String)"headers");
        Intrinsics.checkNotNullParameter((Object)string, (String)"urlString");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"protocol");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"client");
        this.body = object;
        this.statusCode = n2;
        this.headers = map;
        this.urlString = string;
        this.protocol = string2;
        this.client = string3;
    }

    public /* synthetic */ HttpResponse(Object object, int n2, Map map, String string, String string2, String string3, int n3, DefaultConstructorMarker defaultConstructorMarker) {
        int n4 = (n3 & 2) != 0 ? 200 : n2;
        if ((n3 & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        Map map2 = map;
        String string4 = (n3 & 8) != 0 ? "" : string;
        String string5 = (n3 & 16) != 0 ? "" : string2;
        if ((n3 & 32) != 0) {
            string3 = "unknown";
        }
        this(object, n4, (Map<String, ? extends List<String>>)map2, string4, string5, string3);
    }

    public static /* synthetic */ HttpResponse copy$default(HttpResponse httpResponse, Object object, int n2, Map map, String string, String string2, String string3, int n3, Object object2) {
        if ((n3 & 1) != 0) {
            object = httpResponse.body;
        }
        if ((n3 & 2) != 0) {
            n2 = httpResponse.statusCode;
        }
        int n4 = n2;
        if ((n3 & 4) != 0) {
            map = httpResponse.headers;
        }
        Map<String, List<String>> map2 = map;
        if ((n3 & 8) != 0) {
            string = httpResponse.urlString;
        }
        String string4 = string;
        if ((n3 & 16) != 0) {
            string2 = httpResponse.protocol;
        }
        String string5 = string2;
        if ((n3 & 32) != 0) {
            string3 = httpResponse.client;
        }
        String string6 = string3;
        return httpResponse.copy(object, n4, map2, string4, string5, string6);
    }

    public final Object component1() {
        return this.body;
    }

    public final int component2() {
        return this.statusCode;
    }

    public final Map<String, List<String>> component3() {
        return this.headers;
    }

    public final String component4() {
        return this.urlString;
    }

    public final String component5() {
        return this.protocol;
    }

    public final String component6() {
        return this.client;
    }

    public final HttpResponse copy(Object object, int n2, Map<String, ? extends List<String>> map, String string, String string2, String string3) {
        Intrinsics.checkNotNullParameter((Object)object, (String)"body");
        Intrinsics.checkNotNullParameter(map, (String)"headers");
        Intrinsics.checkNotNullParameter((Object)string, (String)"urlString");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"protocol");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"client");
        HttpResponse httpResponse = new HttpResponse(object, n2, map, string, string2, string3);
        return httpResponse;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof HttpResponse)) {
            return false;
        }
        HttpResponse httpResponse = (HttpResponse)object;
        if (!Intrinsics.areEqual((Object)this.body, (Object)httpResponse.body)) {
            return false;
        }
        if (this.statusCode != httpResponse.statusCode) {
            return false;
        }
        if (!Intrinsics.areEqual(this.headers, httpResponse.headers)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.urlString, (Object)httpResponse.urlString)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.protocol, (Object)httpResponse.protocol)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.client, (Object)httpResponse.client);
    }

    public final Object getBody() {
        return this.body;
    }

    public final String getClient() {
        return this.client;
    }

    public final Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getUrlString() {
        return this.urlString;
    }

    public int hashCode() {
        return 31 * (31 * (31 * (31 * (31 * this.body.hashCode() + this.statusCode) + this.headers.hashCode()) + this.urlString.hashCode()) + this.protocol.hashCode()) + this.client.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HttpResponse(body=");
        stringBuilder.append(this.body);
        stringBuilder.append(", statusCode=");
        stringBuilder.append(this.statusCode);
        stringBuilder.append(", headers=");
        stringBuilder.append(this.headers);
        stringBuilder.append(", urlString=");
        stringBuilder.append(this.urlString);
        stringBuilder.append(", protocol=");
        stringBuilder.append(this.protocol);
        stringBuilder.append(", client=");
        stringBuilder.append(this.client);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

