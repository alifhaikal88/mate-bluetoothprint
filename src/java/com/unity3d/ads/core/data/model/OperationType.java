/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Locale
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.ads.core.data.model;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u00a8\u0006\r"}, d2={"Lcom/unity3d/ads/core/data/model/OperationType;", "", "(Ljava/lang/String;I)V", "toString", "", "UNKNOWN", "INITIALIZATION", "LOAD", "SHOW", "REFRESH", "PRIVACY_UPDATE", "INITIALIZATION_COMPLETED", "UNIVERSAL_EVENT", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class OperationType
extends Enum<OperationType> {
    private static final /* synthetic */ OperationType[] $VALUES;
    public static final /* enum */ OperationType INITIALIZATION;
    public static final /* enum */ OperationType INITIALIZATION_COMPLETED;
    public static final /* enum */ OperationType LOAD;
    public static final /* enum */ OperationType PRIVACY_UPDATE;
    public static final /* enum */ OperationType REFRESH;
    public static final /* enum */ OperationType SHOW;
    public static final /* enum */ OperationType UNIVERSAL_EVENT;
    public static final /* enum */ OperationType UNKNOWN;

    static {
        UNKNOWN = new OperationType();
        INITIALIZATION = new OperationType();
        LOAD = new OperationType();
        SHOW = new OperationType();
        REFRESH = new OperationType();
        PRIVACY_UPDATE = new OperationType();
        INITIALIZATION_COMPLETED = new OperationType();
        UNIVERSAL_EVENT = new OperationType();
        $VALUES = arroperationType = new OperationType[]{OperationType.UNKNOWN, OperationType.INITIALIZATION, OperationType.LOAD, OperationType.SHOW, OperationType.REFRESH, OperationType.PRIVACY_UPDATE, OperationType.INITIALIZATION_COMPLETED, OperationType.UNIVERSAL_EVENT};
    }

    public static OperationType valueOf(String string) {
        return (OperationType)Enum.valueOf(OperationType.class, (String)string);
    }

    public static OperationType[] values() {
        return (OperationType[])$VALUES.clone();
    }

    public String toString() {
        String string = super.toString();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue((Object)locale, (String)"getDefault()");
        String string2 = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"this as java.lang.String).toLowerCase(locale)");
        return string2;
    }
}

