/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.core.data.model.OperationType
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.ads.core.data.model;

import com.unity3d.ads.core.data.model.OperationType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002BS\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0004H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0006H\u00c6\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J^\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004H\u00c6\u0001\u00a2\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u00d6\u0003J\t\u0010&\u001a\u00020\bH\u00d6\u0001J\t\u0010'\u001a\u00020\u0004H\u00d6\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f\u00a8\u0006("}, d2={"Lcom/unity3d/ads/core/data/model/UnityAdsNetworkException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "type", "Lcom/unity3d/ads/core/data/model/OperationType;", "code", "", "url", "protocol", "cronetCode", "client", "(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/OperationType;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getClient", "()Ljava/lang/String;", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCronetCode", "getMessage", "getProtocol", "getType", "()Lcom/unity3d/ads/core/data/model/OperationType;", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/OperationType;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/unity3d/ads/core/data/model/UnityAdsNetworkException;", "equals", "", "other", "", "hashCode", "toString", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class UnityAdsNetworkException
extends Exception {
    private final String client;
    private final Integer code;
    private final Integer cronetCode;
    private final String message;
    private final String protocol;
    private final OperationType type;
    private final String url;

    public UnityAdsNetworkException(String string, OperationType operationType, Integer n, String string2, String string3, Integer n2, String string4) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"message");
        Intrinsics.checkNotNullParameter((Object)operationType, (String)"type");
        super(string);
        this.message = string;
        this.type = operationType;
        this.code = n;
        this.url = string2;
        this.protocol = string3;
        this.cronetCode = n2;
        this.client = string4;
    }

    public /* synthetic */ UnityAdsNetworkException(String string, OperationType operationType, Integer n, String string2, String string3, Integer n2, String string4, int n3, DefaultConstructorMarker defaultConstructorMarker) {
        OperationType operationType2 = (n3 & 2) != 0 ? OperationType.UNKNOWN : operationType;
        Integer n4 = (n3 & 4) != 0 ? null : n;
        String string5 = (n3 & 8) != 0 ? null : string2;
        String string6 = (n3 & 16) != 0 ? null : string3;
        Integer n5 = (n3 & 32) != 0 ? null : n2;
        String string7 = (n3 & 64) != 0 ? null : string4;
        this(string, operationType2, n4, string5, string6, n5, string7);
    }

    public static /* synthetic */ UnityAdsNetworkException copy$default(UnityAdsNetworkException unityAdsNetworkException, String string, OperationType operationType, Integer n, String string2, String string3, Integer n2, String string4, int n3, Object object) {
        if ((n3 & 1) != 0) {
            string = unityAdsNetworkException.getMessage();
        }
        if ((n3 & 2) != 0) {
            operationType = unityAdsNetworkException.type;
        }
        OperationType operationType2 = operationType;
        if ((n3 & 4) != 0) {
            n = unityAdsNetworkException.code;
        }
        Integer n4 = n;
        if ((n3 & 8) != 0) {
            string2 = unityAdsNetworkException.url;
        }
        String string5 = string2;
        if ((n3 & 16) != 0) {
            string3 = unityAdsNetworkException.protocol;
        }
        String string6 = string3;
        if ((n3 & 32) != 0) {
            n2 = unityAdsNetworkException.cronetCode;
        }
        Integer n5 = n2;
        if ((n3 & 64) != 0) {
            string4 = unityAdsNetworkException.client;
        }
        String string7 = string4;
        return unityAdsNetworkException.copy(string, operationType2, n4, string5, string6, n5, string7);
    }

    public final String component1() {
        return this.getMessage();
    }

    public final OperationType component2() {
        return this.type;
    }

    public final Integer component3() {
        return this.code;
    }

    public final String component4() {
        return this.url;
    }

    public final String component5() {
        return this.protocol;
    }

    public final Integer component6() {
        return this.cronetCode;
    }

    public final String component7() {
        return this.client;
    }

    public final UnityAdsNetworkException copy(String string, OperationType operationType, Integer n, String string2, String string3, Integer n2, String string4) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"message");
        Intrinsics.checkNotNullParameter((Object)operationType, (String)"type");
        UnityAdsNetworkException unityAdsNetworkException = new UnityAdsNetworkException(string, operationType, n, string2, string3, n2, string4);
        return unityAdsNetworkException;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof UnityAdsNetworkException)) {
            return false;
        }
        UnityAdsNetworkException unityAdsNetworkException = (UnityAdsNetworkException)((Object)object);
        if (!Intrinsics.areEqual((Object)this.getMessage(), (Object)unityAdsNetworkException.getMessage())) {
            return false;
        }
        if (this.type != unityAdsNetworkException.type) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.code, (Object)unityAdsNetworkException.code)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.url, (Object)unityAdsNetworkException.url)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.protocol, (Object)unityAdsNetworkException.protocol)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cronetCode, (Object)unityAdsNetworkException.cronetCode)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.client, (Object)unityAdsNetworkException.client);
    }

    public final String getClient() {
        return this.client;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final Integer getCronetCode() {
        return this.cronetCode;
    }

    public String getMessage() {
        return this.message;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final OperationType getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int n = 31 * (31 * this.getMessage().hashCode() + this.type.hashCode());
        Integer n2 = this.code;
        int n3 = n2 == null ? 0 : n2.hashCode();
        int n4 = 31 * (n + n3);
        String string = this.url;
        int n5 = string == null ? 0 : string.hashCode();
        int n6 = 31 * (n4 + n5);
        String string2 = this.protocol;
        int n7 = string2 == null ? 0 : string2.hashCode();
        int n8 = 31 * (n6 + n7);
        Integer n9 = this.cronetCode;
        int n10 = n9 == null ? 0 : n9.hashCode();
        int n11 = 31 * (n8 + n10);
        String string3 = this.client;
        int n12 = string3 == null ? 0 : string3.hashCode();
        return n11 + n12;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UnityAdsNetworkException(message=");
        stringBuilder.append(this.getMessage());
        stringBuilder.append(", type=");
        stringBuilder.append((Object)this.type);
        stringBuilder.append(", code=");
        stringBuilder.append((Object)this.code);
        stringBuilder.append(", url=");
        stringBuilder.append(this.url);
        stringBuilder.append(", protocol=");
        stringBuilder.append(this.protocol);
        stringBuilder.append(", cronetCode=");
        stringBuilder.append((Object)this.cronetCode);
        stringBuilder.append(", client=");
        stringBuilder.append(this.client);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

