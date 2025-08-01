/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 */
package com.unity3d.services.core.network.model;

import kotlin.Metadata;

@Metadata(d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/unity3d/services/core/network/model/RequestType;", "", "(Ljava/lang/String;I)V", "POST", "GET", "HEAD", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class RequestType
extends Enum<RequestType> {
    private static final /* synthetic */ RequestType[] $VALUES;
    public static final /* enum */ RequestType GET;
    public static final /* enum */ RequestType HEAD;
    public static final /* enum */ RequestType POST;

    static {
        POST = new RequestType();
        GET = new RequestType();
        HEAD = new RequestType();
        $VALUES = arrrequestType = new RequestType[]{RequestType.POST, RequestType.GET, RequestType.HEAD};
    }

    public static RequestType valueOf(String string) {
        return (RequestType)Enum.valueOf(RequestType.class, (String)string);
    }

    public static RequestType[] values() {
        return (RequestType[])$VALUES.clone();
    }
}

