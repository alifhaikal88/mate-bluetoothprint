/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  gateway.v1.ClientInfoOuterClass
 *  gateway.v1.ClientInfoOuterClass$ClientInfo
 *  java.lang.Object
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 */
package com.unity3d.ads.core.domain;

import gateway.v1.ClientInfoOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0002\u001a\u00020\u0003H\u00a6B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0005"}, d2={"Lcom/unity3d/ads/core/domain/GetClientInfo;", "", "invoke", "Lgateway/v1/ClientInfoOuterClass$ClientInfo;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public interface GetClientInfo {
    public Object invoke(Continuation<? super ClientInfoOuterClass.ClientInfo> var1);
}

